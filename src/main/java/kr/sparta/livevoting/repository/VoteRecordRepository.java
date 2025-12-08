package kr.sparta.livevoting.repository;

import kr.sparta.livevoting.entity.VoteRecord;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;


public interface VoteRecordRepository extends JpaRepository<VoteRecord, Long> {
    boolean existsByUserId(Long voterId);

    List<VoteRecord> findAllByVoteIdAndUserId(Long voteId, Long voterId);

    VoteRecord findByVoteIdAndUserId(Long voteId, Long voterId);

    boolean existsByUserIdAndVoteId(Long id, Long id1);
}
