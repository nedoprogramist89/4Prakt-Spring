package com.example.springmodels.dto;

import com.example.springmodels.validators.ValidPassword;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Size;

public class RegistrationDto {

    @NotBlank(message = "Имя пользователя не может быть пустым")
    @Size(min = 3, max = 50, message = "Имя пользователя должно содержать от 3 до 50 символов")
    private String username;
    
    @NotBlank(message = "Пароль не может быть пустым")
    @ValidPassword
    private String password;

    public RegistrationDto() {
    }

    public RegistrationDto(String username, String password) {
        this.username = username;
        this.password = password;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}
