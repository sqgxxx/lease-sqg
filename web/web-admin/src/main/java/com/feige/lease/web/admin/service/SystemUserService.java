package com.feige.lease.web.admin.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.feige.lease.model.entity.SystemUser;
import com.baomidou.mybatisplus.extension.service.IService;
import com.feige.lease.web.admin.vo.system.user.SystemUserItemVo;
import com.feige.lease.web.admin.vo.system.user.SystemUserQueryVo;

/**
* @author liubo
* @description 针对表【system_user(员工信息表)】的数据库操作Service
* @createDate 2023-07-24 15:48:00
*/
public interface SystemUserService extends IService<SystemUser> {
    /**
     * 根据条件分页查询后台用户列表
     * @param page
     * @param queryVo
     * @return
     */
    IPage<SystemUserItemVo> pageSystemUserByQuery(IPage<SystemUser> page, SystemUserQueryVo queryVo);

    /**
     * 根据id查询后台用户信息
     * @param id
     * @return
     */
    SystemUserItemVo getSystemUserById(Long id);
}
