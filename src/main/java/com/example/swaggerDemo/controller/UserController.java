package com.example.swaggerDemo.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.swaggerDemo.dto.UserDto;
import com.example.swaggerDemo.entity.User;
import com.example.swaggerDemo.mapper.UserMapper;
import com.example.swaggerDemo.service.UserService;

import java.util.List;

@Tag(name = "CRUD REST APIs for User Resource", description = "CRUD REST APIs - Create User, Update User, Get User, Get All Users, Delete User")
@RestController
@AllArgsConstructor
@RequestMapping("api/users")
public class UserController {

        private UserService userService;
        private UserMapper userMapper;

        @Operation(summary = "Create User REST API", description = "Create User REST API is used to save user in a database")
        @ApiResponse(responseCode = "201", description = "HTTP Status 201 CREATED")
        // build create User REST API
        @PostMapping
        public ResponseEntity<UserDto> createUser(@Valid @RequestBody UserDto user) {
                User userEntity = userMapper.toEntity(user);
                User savedUser = userService.createUser(userEntity);
                UserDto savedUserDto = userMapper.toDto(savedUser);
                return new ResponseEntity<>(savedUserDto, HttpStatus.CREATED);
        }

        @Operation(summary = "Get User By ID REST API", description = "Get User By ID REST API is used to get a single user from the database")
        @ApiResponse(responseCode = "200", description = "HTTP Status 200 SUCCESS")
        // build get user by id REST API
        // http://localhost:8080/api/users/1
        @GetMapping("{id}")
        public ResponseEntity<UserDto> getUserById(@PathVariable("id") Long userId) {
                User user = userService.getUserById(userId);
                UserDto userDto = userMapper.toDto(user);
                return new ResponseEntity<>(userDto, HttpStatus.OK);
        }

        @Operation(summary = "Get All Users REST API", description = "Get All Users REST API is used to get a all the users from the database")
        @ApiResponse(responseCode = "200", description = "HTTP Status 200 SUCCESS")
        // Build Get All Users REST API
        // http://localhost:8080/api/users
        @GetMapping
        public ResponseEntity<List<UserDto>> getAllUsers() {
                List<User> users = userService.getAllUsers();
                List<UserDto> userDtos = users.stream()
                                .map(userMapper::toDto)
                                .toList();
                return new ResponseEntity<>(userDtos, HttpStatus.OK);
        }

        @Operation(summary = "Update User REST API", description = "Update User REST API is used to update a particular user in the database")
        @ApiResponse(responseCode = "200", description = "HTTP Status 200 SUCCESS")
        // Build Update User REST API
        @PutMapping("{id}")
        // http://localhost:8080/api/users/1
        public ResponseEntity<UserDto> updateUser(@PathVariable("id") Long userId,
                        @RequestBody @Valid UserDto user) {
                user.setId(userId);
                User userEntity = userMapper.toEntity(user);
                User updatedUser = userService.updateUser(userEntity);
                UserDto updatedUserDto = userMapper.toDto(updatedUser);
                return new ResponseEntity<>(updatedUserDto, HttpStatus.OK);
        }

        @Operation(summary = "Delete User REST API", description = "Delete User REST API is used to delete a particular user from the database")
        @ApiResponse(responseCode = "200", description = "HTTP Status 200 SUCCESS")
        // Build Delete User REST API
        @DeleteMapping("{id}")
        public ResponseEntity<String> deleteUser(@PathVariable("id") Long userId) {
                userService.deleteUser(userId);
                return new ResponseEntity<>("User successfully deleted!", HttpStatus.OK);
        }

}
