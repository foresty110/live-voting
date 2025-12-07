package kr.sparta.livevoting.service;

import kr.sparta.livevoting.dto.VoteGetOneResponse;
import kr.sparta.livevoting.repository.UserRepository;
import kr.sparta.livevoting.repository.VoteRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class VoteService {

    private final VoteRepository voteRepository;

    public List<VoteGetOneResponse> getAllVotes() {
       return voteRepository.findAll().stream()
                .map(VoteGetOneResponse::from)
                .toList();
    }
}
