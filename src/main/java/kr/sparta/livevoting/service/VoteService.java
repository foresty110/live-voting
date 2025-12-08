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
            vote.getCandidates().add(candidate);
        }
       return new VoteCreateResponse(vote.getId());
    }

    public VoteGetOneResponse getVote(long voteId) {
        Vote vote = voteRepository.findById(voteId).orElseThrow(
                ()-> new IllegalStateException("vote not found")
        );

        return new VoteGetOneResponse(vote);
    }

    public VoteRecordGetOneResponse getVoteRecord(Long voteId, Long voterId) {

        VoteRecord voteRecords = voteRecordRepository.findByVoteIdAndUserId(voteId,voterId);
        if(voteRecords == null)
        {
            return null;
        }
        return VoteRecordGetOneResponse.from(voteRecords);
    }

    public VoteRecordGetOneResponse createVoteRecord(Long voteId, VoteRecordeCreateResponse request) {

        User user = userRepository.findById(Long.parseLong(request.getVoterId())).orElseThrow(
                ()-> new IllegalStateException("user not found")
        );
        Candidate candidate = candidateRepository.findById(request.getCandidateId()).orElseThrow(
                ()-> new IllegalStateException("candidate not found")
        );
        Vote vote = voteRepository.findById(voteId).orElseThrow(
                ()-> new IllegalStateException("vote not found")
        );

        if(vote.getStatus().equals("CLOSED")){
            throw new IllegalStateException("vote status is CLOSED");
        }

        VoteRecord voteRecord;
        //이미 투표 기록이 있다면
        boolean hasRecord = voteRecordRepository.existsByUserIdAndVoteId(user.getId(),vote.getId());
        if(hasRecord){
            voteRecord = voteRecordRepository.findByVoteIdAndUserId(voteId,user.getId());
            //이전 후보자 투표수 변경
            voteRecord.getCandidate().updateCount(-1);
            //새로운 후보자 투표수 변경
            candidate.updateCount(+1);

            voteRecord.update(candidate);
        }else{
            // 투표 기록 생성
            voteRecord = new VoteRecord(candidate,user,vote);
            // 후보자 득표 수 업데이트
            candidate.updateCount(1);
        }
        voteRecordRepository.save(voteRecord);

        return VoteRecordGetOneResponse.from(voteRecord);
    }

    public VoteCloseResponse patchVoteStatus(Long voteId, VoteCloseRequest request) {

       boolean existUser = userRepository.existsByLoginId(request.getAuthorId());
       if(!existUser){
           throw new IllegalStateException("user not found");
       }
       User user = userRepository.findByLoginId(request.getAuthorId());
       Vote vote = voteRepository.findByIdAndUserId(voteId,user.getId()).orElseThrow(
               ()-> new IllegalStateException("vote not found")
       );

       vote.setStatus("CLOSED");
       voteRepository.save(vote);
       return VoteCloseResponse.from(vote);
    }
}
