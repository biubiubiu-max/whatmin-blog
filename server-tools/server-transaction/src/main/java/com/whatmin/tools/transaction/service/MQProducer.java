package com.whatmin.tools.transaction.service;

import com.whatmin.tools.transaction.annotation.SecureInvoke;
import org.apache.rocketmq.spring.core.RocketMQTemplate;
import org.apache.rocketmq.spring.support.RocketMQHeaders;
import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.messaging.Message;
import org.springframework.messaging.support.MessageBuilder;
import org.springframework.stereotype.Service;

import java.util.Objects;


@Service
public class MQProducer {

    @Autowired
    private RocketMQTemplate rocketMQTemplate;

    public void sendMsg(String topic, Object body) {
        Message<Object> message = MessageBuilder.withPayload(body).build();
        rocketMQTemplate.send(topic, message);
    }

    @SecureInvoke
    public void sendSecureMsg(String topic, Object body, Object key) {
        Objects.requireNonNull(key, "Message key must not be null");

        Message<Object> message = MessageBuilder
                .withPayload(body)
                .setHeader(RocketMQHeaders.KEYS, key)
                .build();

        rocketMQTemplate.send(topic, message);
    }
}