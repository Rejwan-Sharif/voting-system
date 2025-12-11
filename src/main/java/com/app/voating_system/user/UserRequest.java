package com.app.voating_system.user;

import lombok.Data;

@Data
public class UserRequest {

    private String name;
    private String email;
    private String password;

}
