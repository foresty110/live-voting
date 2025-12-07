package kr.sparta.livevoting.dto;

import kr.sparta.livevoting.entity.Vote;
import lombok.AllArgsConstructor;

import java.time.LocalDateTime;

@AllArgsConstructor
public class VoteGetOneResponse {

    private Long vote;
    private String title;
    private String status;
    private String author;
    private String authorId;
    private LocalDateTime createdAt;

    public static VoteGetOneResponse from(Vote vote) {
        return new VoteGetOneResponse(
                vote.getId(),
                vote.getTitle(),
                vote.getStatus(),
                vote.getUser().getName(),
                vote.getUser().getLoginId(),
                vote.getCreatedAt()
        );
    }
}
