package com.whatmin.tools.commons.cache;

import cn.hutool.core.collection.CollectionUtil;
import com.whatmin.tools.commons.utils.RedisUtils;
import org.springframework.data.util.Pair;
import org.springframework.util.CollectionUtils;

import java.lang.reflect.ParameterizedType;
import java.util.*;
import java.util.stream.Collectors;

/**
 * Description: redis string 类型的批量缓存框架
 * Author: jf.sun
 */
public abstract class AbstractRedisStringCache<IN, OUT> implements BatchCache<IN, OUT> {

    private final Class<OUT> outClass;

    @SuppressWarnings("unchecked")
    protected AbstractRedisStringCache() {
        ParameterizedType genericSuperclass = (ParameterizedType) this.getClass().getGenericSuperclass();
        this.outClass = (Class<OUT>) genericSuperclass.getActualTypeArguments()[1];
    }

    protected abstract String getKey(IN req);

    protected abstract Long getExpireSeconds();

    protected abstract Map<IN, OUT> load(List<IN> req);

    @Override
    public OUT get(IN req) {
        return getBatch(Collections.singletonList(req)).get(req);
    }

    @Override
    public Map<IN, OUT> getBatch(List<IN> req) {
        if (CollectionUtils.isEmpty(req)) { // 防御性编程
            return Collections.emptyMap();
        }
        // 去重
        List<IN> distinctReq = req.stream().distinct().toList();
        // 组装key
        List<String> keys = distinctReq.stream().map(this::getKey).collect(Collectors.toList());
        // 批量get
        List<OUT> valueList = RedisUtils.mget(keys, outClass);
        // 差集计算
        List<IN> loadReqs = new ArrayList<>();
        for (int i = 0; i < valueList.size(); i++) {
            if (Objects.isNull(valueList.get(i))) {
                loadReqs.add(distinctReq.get(i));
            }
        }
        Map<IN, OUT> load = Collections.emptyMap();
        // 不足的重新加载进redis
        if (CollectionUtil.isNotEmpty(loadReqs)) {
            // 批量load
            load = load(loadReqs);
            Map<String, OUT> loadMap = load.entrySet().stream()
                    .map(entry -> Pair.of(getKey(entry.getKey()), entry.getValue()))
                    .collect(Collectors.toMap(Pair::getFirst, Pair::getSecond));
            RedisUtils.mset(loadMap, getExpireSeconds());
        }

        // 组装最后的结果
        Map<IN, OUT> resultMap = new HashMap<>();
        for (int i = 0; i < distinctReq.size(); i++) {
            IN in = distinctReq.get(i);
            OUT out = Optional.ofNullable(valueList.get(i)).orElse(load.get(in));
            resultMap.put(in, out);
        }
        return resultMap;
    }

    @Override
    public void delete(IN req) {
        deleteBatch(Collections.singletonList(req));
    }

    @Override
    public void deleteBatch(List<IN> req) {
        List<String> keys = req.stream().map(this::getKey).collect(Collectors.toList());
        RedisUtils.del(keys);
    }
}
