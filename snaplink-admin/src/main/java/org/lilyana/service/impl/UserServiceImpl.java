package org.lilyana.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import lombok.extern.slf4j.Slf4j;
import org.lilyana.common.convention.exception.ClientException;
import org.lilyana.common.enums.UserErrorCodeEnum;
import org.lilyana.dao.entity.UserDO;
import org.lilyana.dao.mapper.UserMapper;
import org.lilyana.dto.resp.UserRespDTO;
import org.lilyana.service.UserService;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

@Slf4j
@Service
public class UserServiceImpl extends ServiceImpl<UserMapper, UserDO> implements UserService {
    @Override
    public UserRespDTO getUserByUsername(String username) {
        log.info("查询用户，username: {}", username);
        LambdaQueryWrapper<UserDO> queryWrapper = Wrappers.lambdaQuery(UserDO.class)
                .eq(UserDO::getUsername, username);
        // 如果数据库表中有 del_flag 列，取消下面的注释
        // .eq(UserDO::getDelFlag, 0);
        UserDO userDO = baseMapper.selectOne(queryWrapper);
        log.info("查询结果: {}", userDO);
        if (userDO == null) {
            log.warn("用户不存在，username: {}", username);
            throw new ClientException(UserErrorCodeEnum.USER_NULL);
        }
        UserRespDTO result = new UserRespDTO();
        BeanUtils.copyProperties(userDO, result);
        log.info("返回用户信息: {}", result);
        return result;
    }
}
