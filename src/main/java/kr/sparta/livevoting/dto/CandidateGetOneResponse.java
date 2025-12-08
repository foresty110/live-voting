package kr.sparta.livevoting.dto;

import kr.sparta.livevoting.entity.Candidate;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@AllArgsConstructor
@NoArgsConstructor
public class CandidateGetOneResponse {
    private Long id;
    private String name;
    private int voteCount;

    public static CandidateGetOneResponse from(Candidate candidate) {
        return new CandidateGetOneResponse(
                candidate.getId(),
                candidate.getName(),
                candidate.getCount()
        );
    }
}
