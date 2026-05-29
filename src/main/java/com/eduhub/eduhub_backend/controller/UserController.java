package com.eduhub.eduhub_backend.controller;

import com.eduhub.eduhub_backend.component.User;
import com.eduhub.eduhub_backend.exceptions.ResourceNotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/user")
public class UserController {
    static List<User> userList=new ArrayList<>();

    static {
        userList.add(new User(1,"kavyasri","kavya123"));
        userList.add(new User(2,"harsha","Harsha123"));
        userList.add(new User(3,"Jeeva","Jeeva123"));
        userList.add(new User(4,"Dhamu","Dhamu123"));
        userList.add(new User(5,"John","John123"));
    }

    @GetMapping("/get")
    public ResponseEntity<List<User>> getAlluser(){
        return new ResponseEntity<>(userList, HttpStatus.OK);
    }

    @GetMapping("/get/{id}")
    public ResponseEntity<User> getUserbyId(@PathVariable("id") int userId){
        for(User u:userList){
            if(u.getUserId()==userId){
                return new ResponseEntity<>(u,HttpStatus.OK);
            }
        }
        throw new ResourceNotFoundException("User","userId",String.valueOf(userId));
    }

    @GetMapping("/get/query")
    public ResponseEntity<User> getUserbyParam(@RequestParam String userId) {
        if (userId.startsWith("*")) {
            throw new IllegalArgumentException("It is having a special character");
        }
        int num=Integer.parseInt(userId);
            for (User u : userList) {
                if (u.getUserId() == num) {
                    return new ResponseEntity<>(u, HttpStatus.OK);
                }
            }
        throw new ResourceNotFoundException("User","userId",String.valueOf(userId));
    }

    @PostMapping("/create")
    public ResponseEntity<List<User>> createUser(@RequestBody User user){
        userList.add(new User(user.getUserId(), user.getUserName(), user.getPassword()));
        return new ResponseEntity<>(userList,HttpStatus.OK);
    }
//updating the user by id
    @PutMapping("/update/{id}")
    public ResponseEntity<List<User>> updateUser(@RequestBody User user,@PathVariable("id") int userId){
        for(User u :userList){
            if(u.getUserId()==userId){
                u.setUserId(user.getUserId());
                u.setUserName(user.getUserName());
                u.setPassword(user.getPassword());
                return new ResponseEntity<>(userList,HttpStatus.OK);
            }
        }
        throw new ResourceNotFoundException("User","userId",String.valueOf(userId));
    }

    //deteling the user with using ths id
    @DeleteMapping("/delete/{id}")
    public String deleteuser(@PathVariable("id") int userId)throws Exception{
        for(int i=0;i<userList.size();i++){
            if(userList.get(i).getUserId()==userId){
                userList.remove(i);
                return "Deleted successfully";
            }
        }
        throw new RuntimeException();
    }
}
