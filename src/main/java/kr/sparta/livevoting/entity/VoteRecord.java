package kr.sparta.livevoting.entity;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;

@Getter
// 모든 필드에 대한 getter 메서드를 자동 생성

@NoArgsConstructor(access = AccessLevel.PROTECTED)
// JPA가 엔티티를 생성할 때 기본 생성자가 필수

@Entity
// JPA에서 데이터베이스 테이블과 매핑되는 자바 클래스를 정의할 때 사용하는 어노테이션
// 스프링 부트가 이 어노테이션을 사용한 클래스를 엔티티로 인식하게 해준다.

@Table(name = "vote_record")
// 엔티티 클래스가 어떤 데이터베이스 테이블과 매핑되는지 지정하는 역할
public class VoteRecord {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @CreationTimestamp
    private LocalDateTime createdAt;

    @UpdateTimestamp
    private LocalDateTime updatedAt;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id")
    private User user;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "candidate_id")
    private Candidate candidate;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "vote_id")
    private Vote vote;

    public VoteRecord(Candidate candidate, User user, Vote vote) {
        this.candidate = candidate;
        this.user = user;
        this.vote = vote;
    }

    public void update(Candidate candidate) {
        this.candidate = candidate;
    }
}
