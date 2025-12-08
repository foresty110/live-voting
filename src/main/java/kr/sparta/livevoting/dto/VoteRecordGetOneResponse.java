package kr.sparta.livevoting.dto;

import kr.sparta.livevoting.entity.VoteRecord;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Getter
@NoArgsConstructor
@AllArgsConstructor
public class VoteRecordGetOneResponse {
    private Long voteId;
    private Long candidateId;
    private String voterId;
    private String votedAt;
   // private String updatedAt;

    public static VoteRecordGetOneResponse from(VoteRecord voteRecord)
    {
        return new VoteRecordGetOneResponse(
                voteRecord.getVote().getId(),
                voteRecord.getCandidate().getId(),
                voteRecord.getUser().getLoginId(),
                voteRecord.getCreatedAt().toString()
          //      voteRecord.getUpdatedAt().toString()
        );
    }
}
