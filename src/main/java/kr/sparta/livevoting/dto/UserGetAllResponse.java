package kr.sparta.livevoting.dto;

import kr.sparta.livevoting.entity.User;
public record UserGetAllResponse(
        String  id,
        String name
) {
    public static UserGetAllResponse from(User user) {
        return new UserGetAllResponse(
                user.getId().toString(),
                user.getName()
        );
    }
}
