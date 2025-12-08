package kr.sparta.livevoting.service;

import kr.sparta.livevoting.dto.*;
import kr.sparta.livevoting.entity.Candidate;
import kr.sparta.livevoting.entity.User;
import kr.sparta.livevoting.entity.Vote;
import kr.sparta.livevoting.entity.VoteRecord;
import kr.sparta.livevoting.repository.CandidateRepository;
import kr.sparta.livevoting.repository.UserRepository;
import kr.sparta.livevoting.repository.VoteRecordRepository;
import kr.sparta.livevoting.repository.VoteRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.core.io.ResourceLoader;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class VoteService {

    private final UserRepository userRepository;
    private final VoteRepository voteRepository;
    private final VoteRecordRepository voteRecordRepository;
    private final CandidateRepository candidateRepository;

    public List<VoteGetOneResponse> getAllVotes() {

        List<Vote> votes = voteRepository.findAll();

        List<VoteGetOneResponse> responses = new ArrayList<>();
        for(Vote vote : votes) {
            VoteGetOneResponse response = new VoteGetOneResponse(vote);
            responses.add(response);
        }

        return responses;
    }

    @Transactional
    public VoteCreateResponse createVote(VoteCreateRequest request) {

        System.out.println("request: " + request.getAuthorId());
        User user = userRepository.findById(Long.parseLong(request.getAuthorId())).orElseThrow(
                ()-> new IllegalStateException("user not found")
        );

       Vote vote = new Vote(
               request.getTitle(),
               user
       );
       voteRepository.save(vote);

       // 후보 데이터 생성
        for(String candidateName : request.getCandidates()) {
            Candidate candidate = new Candidate(candidateName,vote);
            candidateRepository.save(candidate);
        }

        System.out.println("vote id: "+vote.getId());
       return new VoteCreateResponse(vote.getId());
    }

    public VoteGetOneResponse getVote(long voteId) {
        Vote vote = voteRepository.findById(voteId).orElseThrow(
                ()-> new IllegalStateException("vote not found")
        );

        return new VoteGetOneResponse(vote);
    }

    public List<VoteRecordGetOneResponse> getVoteRecordList(Long voteId, Long voterId) {

        List<VoteRecord> voteRecords = voteRecordRepository.findAllByVoteIdAndUserId(voteId,voterId);

        return voteRecords.stream()
                .map(VoteRecordGetOneResponse::from)
                .toList();
    }

    public VoteRecordGetOneResponse getVoteRecord(Long voteId, Long voterId) {

        VoteRecord voteRecords = voteRecordRepository.findByVoteIdAndUserId(voteId,voterId);

        return VoteRecordGetOneResponse.from(voteRecords);
    }
}
