package com.example.service;

import com.example.entity.User;

import java.util.List;

/**
 * 用户服务接口
 */
public interface UserService {

    /**
     * 根据ID查询用户
     */
    User getUserById(Long id);

    /**
     * 根据用户名查询用户
     */
    User getUserByUsername(String username);

    /**
     * 根据邮箱查询用户
     */
    User getUserByEmail(String email);

    /**
     * 查询所有用户
     */
    List<User> getAllUsers();

    /**
     * 分页查询用户
     */
    List<User> getUsersByPage(Integer pageNum, Integer pageSize);

    /**
     * 根据条件查询用户
     */
    List<User> getUsersByCondition(String username, String email, Integer status);

    /**
     * 统计用户总数
     */
    Long countAllUsers();

    /**
     * 根据条件统计用户数量
     */
    Long countUsersByCondition(String username, String email, Integer status);

    /**
     * 添加用户
     */
    boolean addUser(User user);

    /**
     * 更新用户
     */
    boolean updateUser(User user);

    /**
     * 删除用户
     */
    boolean deleteUser(Long id);

    /**
     * 批量删除用户
     */
    boolean deleteUsers(List<Long> ids);

    /**
     * 用户登录验证
     */
    User login(String username, String password);

    /**
     * 检查用户名是否存在
     */
    boolean isUsernameExists(String username);

    /**
     * 检查邮箱是否存在
     */
    boolean isEmailExists(String email);
}
