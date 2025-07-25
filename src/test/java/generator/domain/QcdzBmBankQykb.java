package generator.domain;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.io.Serializable;
import java.util.Date;
import lombok.Data;

/**
 * 
 * @TableName QCDZ_BM_BANK_QYKB
 */
@TableName(value ="QCDZ_BM_BANK_QYKB")
@Data
public class QcdzBmBankQykb implements Serializable {
    /**
     * 
     */
    private Long id;

    /**
     * 
     */
    private Date createTime;

    /**
     * 
     */
    private Date updateTime;

    /**
     * 
     */
    private Integer delflag;

    /**
     * 
     */
    private String code;

    /**
     * 
     */
    private String content;

    /**
     * 
     */
    private String dz;

    /**
     * 
     */
    private String sjcode;

    /**
     * 
     */
    private String lxr;

    /**
     * 
     */
    private String lxdh;

    /**
     * 
     */
    private String dzyx;

    /**
     * 
     */
    private String yhjb;

    /**
     * 
     */
    private String yhqh;

    /**
     * 
     */
    private String city;

    /**
     * 
     */
    private String networkcode;

    /**
     * 
     */
    private String longitude;

    /**
     * 
     */
    private String latitude;

    /**
     * 
     */
    private String bankjc;

    /**
     * 
     */
    private String isdelete;

    @TableField(exist = false)
    private static final long serialVersionUID = 1L;

    @Override
    public boolean equals(Object that) {
        if (this == that) {
            return true;
        }
        if (that == null) {
            return false;
        }
        if (getClass() != that.getClass()) {
            return false;
        }
        QcdzBmBankQykb other = (QcdzBmBankQykb) that;
        return (this.getId() == null ? other.getId() == null : this.getId().equals(other.getId()))
            && (this.getCreateTime() == null ? other.getCreateTime() == null : this.getCreateTime().equals(other.getCreateTime()))
            && (this.getUpdateTime() == null ? other.getUpdateTime() == null : this.getUpdateTime().equals(other.getUpdateTime()))
            && (this.getDelflag() == null ? other.getDelflag() == null : this.getDelflag().equals(other.getDelflag()))
            && (this.getCode() == null ? other.getCode() == null : this.getCode().equals(other.getCode()))
            && (this.getContent() == null ? other.getContent() == null : this.getContent().equals(other.getContent()))
            && (this.getDz() == null ? other.getDz() == null : this.getDz().equals(other.getDz()))
            && (this.getSjcode() == null ? other.getSjcode() == null : this.getSjcode().equals(other.getSjcode()))
            && (this.getLxr() == null ? other.getLxr() == null : this.getLxr().equals(other.getLxr()))
            && (this.getLxdh() == null ? other.getLxdh() == null : this.getLxdh().equals(other.getLxdh()))
            && (this.getDzyx() == null ? other.getDzyx() == null : this.getDzyx().equals(other.getDzyx()))
            && (this.getYhjb() == null ? other.getYhjb() == null : this.getYhjb().equals(other.getYhjb()))
            && (this.getYhqh() == null ? other.getYhqh() == null : this.getYhqh().equals(other.getYhqh()))
            && (this.getCity() == null ? other.getCity() == null : this.getCity().equals(other.getCity()))
            && (this.getNetworkcode() == null ? other.getNetworkcode() == null : this.getNetworkcode().equals(other.getNetworkcode()))
            && (this.getLongitude() == null ? other.getLongitude() == null : this.getLongitude().equals(other.getLongitude()))
            && (this.getLatitude() == null ? other.getLatitude() == null : this.getLatitude().equals(other.getLatitude()))
            && (this.getBankjc() == null ? other.getBankjc() == null : this.getBankjc().equals(other.getBankjc()))
            && (this.getIsdelete() == null ? other.getIsdelete() == null : this.getIsdelete().equals(other.getIsdelete()));
    }

    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((getId() == null) ? 0 : getId().hashCode());
        result = prime * result + ((getCreateTime() == null) ? 0 : getCreateTime().hashCode());
        result = prime * result + ((getUpdateTime() == null) ? 0 : getUpdateTime().hashCode());
        result = prime * result + ((getDelflag() == null) ? 0 : getDelflag().hashCode());
        result = prime * result + ((getCode() == null) ? 0 : getCode().hashCode());
        result = prime * result + ((getContent() == null) ? 0 : getContent().hashCode());
        result = prime * result + ((getDz() == null) ? 0 : getDz().hashCode());
        result = prime * result + ((getSjcode() == null) ? 0 : getSjcode().hashCode());
        result = prime * result + ((getLxr() == null) ? 0 : getLxr().hashCode());
        result = prime * result + ((getLxdh() == null) ? 0 : getLxdh().hashCode());
        result = prime * result + ((getDzyx() == null) ? 0 : getDzyx().hashCode());
        result = prime * result + ((getYhjb() == null) ? 0 : getYhjb().hashCode());
        result = prime * result + ((getYhqh() == null) ? 0 : getYhqh().hashCode());
        result = prime * result + ((getCity() == null) ? 0 : getCity().hashCode());
        result = prime * result + ((getNetworkcode() == null) ? 0 : getNetworkcode().hashCode());
        result = prime * result + ((getLongitude() == null) ? 0 : getLongitude().hashCode());
        result = prime * result + ((getLatitude() == null) ? 0 : getLatitude().hashCode());
        result = prime * result + ((getBankjc() == null) ? 0 : getBankjc().hashCode());
        result = prime * result + ((getIsdelete() == null) ? 0 : getIsdelete().hashCode());
        return result;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append(" [");
        sb.append("Hash = ").append(hashCode());
        sb.append(", id=").append(id);
        sb.append(", createTime=").append(createTime);
        sb.append(", updateTime=").append(updateTime);
        sb.append(", delflag=").append(delflag);
        sb.append(", code=").append(code);
        sb.append(", content=").append(content);
        sb.append(", dz=").append(dz);
        sb.append(", sjcode=").append(sjcode);
        sb.append(", lxr=").append(lxr);
        sb.append(", lxdh=").append(lxdh);
        sb.append(", dzyx=").append(dzyx);
        sb.append(", yhjb=").append(yhjb);
        sb.append(", yhqh=").append(yhqh);
        sb.append(", city=").append(city);
        sb.append(", networkcode=").append(networkcode);
        sb.append(", longitude=").append(longitude);
        sb.append(", latitude=").append(latitude);
        sb.append(", bankjc=").append(bankjc);
        sb.append(", isdelete=").append(isdelete);
        sb.append(", serialVersionUID=").append(serialVersionUID);
        sb.append("]");
        return sb.toString();
    }
}