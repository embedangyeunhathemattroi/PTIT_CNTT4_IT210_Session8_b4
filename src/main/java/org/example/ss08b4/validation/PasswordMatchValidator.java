package org.example.ss08b4.validation;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import org.example.ss08b4.dto.RegisterDTO;


public class PasswordMatchValidator implements ConstraintValidator<PasswordMatch, RegisterDTO> {

    @Override
    public boolean isValid(RegisterDTO dto, ConstraintValidatorContext context) {

        if (dto == null) return true;

        String password = dto.getPassword();
        String confirm = dto.getConfirmPassword();

        // tránh NullPointerException
        if (password == null || confirm == null) return true;

        boolean match = password.equals(confirm);

        if (!match) {
            context.disableDefaultConstraintViolation();
            context.buildConstraintViolationWithTemplate("Mật khẩu không khớp")
                    .addPropertyNode("confirmPassword")
                    .addConstraintViolation();
        }

        return match;
    }
}