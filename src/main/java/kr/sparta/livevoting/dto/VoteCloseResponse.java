package kr.sparta.livevoting.dto;

import kr.sparta.livevoting.entity.Vote;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@AllArgsConstructor(access = AccessLevel.PROTECTED)
public class VoteCloseResponse {
    private Long voteId;
    private String status;

    public static VoteCloseResponse from(Vote vote) {
       return new VoteCloseResponse(
        vote.getId(),
        vote.getStatus()
       );
    }
}
