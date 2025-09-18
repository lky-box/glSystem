package com.example.service;

import com.example.entity.User;
import com.example.service.impl.UserServiceImpl;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit4.SpringJUnit4ClassRunner;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

import static org.junit.Assert.*;

/**
 * 用户服务测试类
 */
@RunWith(SpringJUnit4ClassRunner.class)
@ContextConfiguration(locations = {"classpath:spring/applicationContext.xml"})
@Transactional
public class UserServiceTest {

    @Autowired
    private UserService userService;

    private User testUser;

    @Before
    public void setUp() {
        testUser = new User();
        testUser.setUsername("testuser");
        testUser.setPassword("testpass");
        testUser.setEmail("test@example.com");
        testUser.setRealName("测试用户");
        testUser.setAge(25);
        testUser.setGender("男");
        testUser.setPhone("13800138000");
        testUser.setAddress("测试地址");
        testUser.setStatus(1);
        testUser.setCreateTime(LocalDateTime.now());
        testUser.setUpdateTime(LocalDateTime.now());
    }

    @Test
    public void testAddUser() {
        boolean result = userService.addUser(testUser);
        assertTrue("添加用户应该成功", result);
        assertNotNull("用户ID应该被设置", testUser.getId());
    }

    @Test
    public void testGetUserById() {
        userService.addUser(testUser);
        User foundUser = userService.getUserById(testUser.getId());
        assertNotNull("应该能找到用户", foundUser);
        assertEquals("用户名应该匹配", testUser.getUsername(), foundUser.getUsername());
    }

    @Test
    public void testGetUserByUsername() {
        userService.addUser(testUser);
        User foundUser = userService.getUserByUsername(testUser.getUsername());
        assertNotNull("应该能找到用户", foundUser);
        assertEquals("用户名应该匹配", testUser.getUsername(), foundUser.getUsername());
    }

    @Test
    public void testGetUserByEmail() {
        userService.addUser(testUser);
        User foundUser = userService.getUserByEmail(testUser.getEmail());
        assertNotNull("应该能找到用户", foundUser);
        assertEquals("邮箱应该匹配", testUser.getEmail(), foundUser.getEmail());
    }

    @Test
    public void testUpdateUser() {
        userService.addUser(testUser);
        
        testUser.setRealName("更新后的姓名");
        testUser.setAge(30);
        boolean result = userService.updateUser(testUser);
        
        assertTrue("更新用户应该成功", result);
        
        User updatedUser = userService.getUserById(testUser.getId());
        assertEquals("真实姓名应该被更新", "更新后的姓名", updatedUser.getRealName());
        assertEquals("年龄应该被更新", Integer.valueOf(30), updatedUser.getAge());
    }

    @Test
    public void testDeleteUser() {
        userService.addUser(testUser);
        Long userId = testUser.getId();
        
        boolean result = userService.deleteUser(userId);
        assertTrue("删除用户应该成功", result);
        
        User deletedUser = userService.getUserById(userId);
        assertNull("用户应该被删除", deletedUser);
    }

    @Test
    public void testLogin() {
        userService.addUser(testUser);
        
        User loginUser = userService.login(testUser.getUsername(), testUser.getPassword());
        assertNotNull("登录应该成功", loginUser);
        assertEquals("用户名应该匹配", testUser.getUsername(), loginUser.getUsername());
    }

    @Test
    public void testLoginWithWrongPassword() {
        userService.addUser(testUser);
        
        User loginUser = userService.login(testUser.getUsername(), "wrongpassword");
        assertNull("错误密码登录应该失败", loginUser);
    }

    @Test
    public void testIsUsernameExists() {
        userService.addUser(testUser);
        
        boolean exists = userService.isUsernameExists(testUser.getUsername());
        assertTrue("用户名应该存在", exists);
        
        boolean notExists = userService.isUsernameExists("nonexistent");
        assertFalse("不存在的用户名应该返回false", notExists);
    }

    @Test
    public void testIsEmailExists() {
        userService.addUser(testUser);
        
        boolean exists = userService.isEmailExists(testUser.getEmail());
        assertTrue("邮箱应该存在", exists);
        
        boolean notExists = userService.isEmailExists("nonexistent@example.com");
        assertFalse("不存在的邮箱应该返回false", notExists);
    }

    @Test
    public void testGetAllUsers() {
        userService.addUser(testUser);
        
        List<User> users = userService.getAllUsers();
        assertNotNull("用户列表不应该为null", users);
        assertTrue("用户列表应该包含至少一个用户", users.size() > 0);
    }

    @Test
    public void testGetUsersByPage() {
        userService.addUser(testUser);
        
        List<User> users = userService.getUsersByPage(1, 10);
        assertNotNull("分页用户列表不应该为null", users);
        assertTrue("分页用户列表应该包含至少一个用户", users.size() > 0);
    }

    @Test
    public void testCountAllUsers() {
        userService.addUser(testUser);
        
        Long count = userService.countAllUsers();
        assertNotNull("用户总数不应该为null", count);
        assertTrue("用户总数应该大于0", count > 0);
    }
}
