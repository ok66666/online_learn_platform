package com.edu.educenter.service;

import com.edu.educenter.entity.UcenterMember;
import com.baomidou.mybatisplus.extension.service.IService;
import com.edu.educenter.entity.vo.RegisterVo;
import org.apache.velocity.runtime.parser.node.ASTEscape;

/**
 * <p>
 * 会员表 服务类
 * </p>
 *
 * @author testjava
 * @since 2022-02-24
 */
public interface UcenterMemberService extends IService<UcenterMember> {

    String login(UcenterMember member);

    void register(RegisterVo registerVo);

    UcenterMember getOpenIdMember(String openid);

    Integer countRegisterDay(String day);


}
