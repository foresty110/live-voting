package kr.sparta.livevoting.dto;

import kr.sparta.livevoting.entity.User;
public record UserResponseDto(
        Long id,
        String name
) {
    public static UserResponseDto from(User user) {
        return new UserResponseDto(
                user.getId(),
                user.getName()
        );
    }
}
