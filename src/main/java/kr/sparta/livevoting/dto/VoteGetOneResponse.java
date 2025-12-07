package kr.sparta.livevoting.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;

import java.time.LocalDateTime;
import java.util.List;

@Getter
@Builder
@AllArgsConstructor
public class VoteGetOneResponse {

    private Long id;
    private String title;
    private String status;
    private String author;
    private String authorId;
    private LocalDateTime createdAt;
    private LocalDateTime closedAt;
    private List<CandidateGetOneResponse> candidates;
    private int totalVotes;

}
