package kr.sparta.livevoting.dto;

import kr.sparta.livevoting.entity.Vote;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.time.LocalDateTime;
import java.util.List;

@Getter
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

    public VoteGetOneResponse(Vote vote) {
        this.id = vote.getId();
        this.title = vote.getTitle();
        this.status = vote.getStatus();
        this.author = vote.getUser().getId().toString();
        this.authorId = vote.getUser().getLoginId();
        this.createdAt = vote.getCreatedAt();
        this.closedAt = vote.getClosedAt();
        this.candidates = vote.getCandidates().stream().map(CandidateGetOneResponse::from).toList();
        this.totalVotes = vote.getTotalVotes();
    }
}
