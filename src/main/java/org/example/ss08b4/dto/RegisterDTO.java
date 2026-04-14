package org.example.ss08b4.dto;



import jakarta.validation.constraints.NotBlank;
import org.example.ss08b4.validation.PasswordMatch;

@PasswordMatch
public class RegisterDTO {

    @NotBlank(message = "Username không được trống")
    private String username;

    @NotBlank(message = "Password không được trống")
    private String password;

    @NotBlank(message = "Confirm password không được trống")
    private String confirmPassword;

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public String getConfirmPassword() { return confirmPassword; }
    public void setConfirmPassword(String confirmPassword) { this.confirmPassword = confirmPassword; }
}