package com.edu.qaservice.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import java.util.Date;
import com.baomidou.mybatisplus.annotation.TableId;
import java.io.Serializable;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

/**
 * <p>
 * 我关注的问题
 * </p>
 *
 * @author testjava
 * @since 2022-05-07
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@ApiModel(value="QaQuestionFollow对象", description="我关注的问题")
public class QaQuestionFollow implements Serializable {

    private static final long serialVersionUID = 1L;

    @ApiModelProperty(value = "id;id")
    @TableId(value = "id", type = IdType.ID_WORKER_STR)
    private String id;

    @ApiModelProperty(value = "关联问题id;关联问题id")
    private String qaId;

    @ApiModelProperty(value = "用户id;用户id")
    private String userId;

    @ApiModelProperty(value = "逻辑删除 1（true）已删除， 0（false）未删除")
    private Boolean isDeleted;

    @ApiModelProperty(value = "点赞时间;点赞时间")
    private Date gmtCreate;


}
