package com.example.mapper;

import com.example.entity.User;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 用户数据访问层
 */
public interface UserMapper {

    /**
     * 根据ID查询用户
     */
    User selectById(Long id);

    /**
     * 根据用户名查询用户
     */
    User selectByUsername(String username);

    /**
     * 根据邮箱查询用户
     */
    User selectByEmail(String email);

    /**
     * 查询所有用户
     */
    List<User> selectAll();

    /**
     * 分页查询用户
     */
    List<User> selectByPage(@Param("offset") Integer offset, @Param("limit") Integer limit);

    /**
     * 根据条件查询用户
     */
    List<User> selectByCondition(@Param("username") String username, 
                                @Param("email") String email, 
                                @Param("status") Integer status);

    /**
     * 统计用户总数
     */
    Long countAll();

    /**
     * 根据条件统计用户数量
     */
    Long countByCondition(@Param("username") String username, 
                         @Param("email") String email, 
                         @Param("status") Integer status);

    /**
     * 插入用户
     */
    int insert(User user);

    /**
     * 更新用户
     */
    int update(User user);

    /**
     * 根据ID删除用户
     */
    int deleteById(Long id);

    /**
     * 批量删除用户
     */
    int deleteByIds(@Param("ids") List<Long> ids);
}
