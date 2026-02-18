package org.lilyana.service;

import com.baomidou.mybatisplus.extension.service.IService;
import org.lilyana.dao.entity.UserDO;
import org.lilyana.dto.resp.UserRespDTO;

public interface UserService extends IService<UserDO> {
    /**
     * 根据用户名查询用户信息
     * @param username
     * @return
     */
    UserRespDTO getUserByUsername(String username);
}
