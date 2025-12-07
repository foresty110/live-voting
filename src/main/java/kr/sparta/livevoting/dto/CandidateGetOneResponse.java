package kr.sparta.livevoting.dto;

import kr.sparta.livevoting.entity.Candidate;
import lombok.AllArgsConstructor;

@AllArgsConstructor
public class CandidateGetOneResponse {
    private final Long id;
    private final String name;
    private final int voteCount;

    public static CandidateGetOneResponse from(Candidate candidate) {
        return new CandidateGetOneResponse(
                candidate.getId(),
                candidate.getName(),
                candidate.getCount()
        );
    }
}
