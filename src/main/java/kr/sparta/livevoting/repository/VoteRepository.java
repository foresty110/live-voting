package kr.sparta.livevoting.repository;

import kr.sparta.livevoting.entity.Vote;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface VoteRepository extends JpaRepository<Vote,Long> {
    Optional<Vote> findByIdAndUserId(Long voteId,Long userId);
}
