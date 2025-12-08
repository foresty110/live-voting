package kr.sparta.livevoting.dto;

import lombok.Getter;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@Getter
public class VoteRecordeCreateResponse {
    private Long candidateId;
    private String voterId;
}
