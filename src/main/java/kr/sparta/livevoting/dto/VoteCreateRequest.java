package kr.sparta.livevoting.dto;

import lombok.Getter;

import java.util.List;

@Getter
public class VoteCreateRequest {
    private String title;
    private List<String> candidates;
    private String authorId;
}
