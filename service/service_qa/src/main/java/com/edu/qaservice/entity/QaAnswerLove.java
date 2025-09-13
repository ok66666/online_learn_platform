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
 * 回答点赞
 * </p>
 *
 * @author testjava
 * @since 2022-05-07
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@ApiModel(value="QaAnswerLove对象", description="回答点赞")
public class QaAnswerLove implements Serializable {

    private static final long serialVersionUID = 1L;

    @ApiModelProperty(value = "id;id")
    @TableId(value = "id", type = IdType.ID_WORKER_STR)
    private String id;

    @ApiModelProperty(value = "用户id;用户id")
    private String userId;

    @ApiModelProperty(value = "关联问题id;关联问题id")
    private String qaId;

    @ApiModelProperty(value = "关联回答;关联回答")
    private String answerId;

    @ApiModelProperty(value = "点赞时间;点赞时间")
    private Date gmtCreate;


}
