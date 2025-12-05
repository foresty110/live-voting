package kr.sparta.livevoting.entity;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
// 모든 필드에 대한 getter 메서드를 자동 생성
// 특정 필드에만 붙이면 그 필드의 getter만 생성
// Java 컴파일러는 롬복을 불러서 getter 메서드를 생성해달라고 요청함
// 그럼 롬복이 바이트코드 수준에서 getter 메서드를 삽입함
// 그래서 실제 .class 파일에는 getId(), getName() 메서드가 존재

@Entity
// JPA에서 데이터베이스 테이블과 매핑되는 자바 클래스를 정의할 때 사용하는 어노테이션
// 스프링 부트가 이 어노테이션을 사용한 클래스를 엔티티로 인식하게 해준다.

@NoArgsConstructor(access = AccessLevel.PROTECTED)
// 파라미터가 없는 기본 생성자를 자동으로 만들어주되, 접근 제어자를 protected로 설정
// JPA가 엔티티를 생성할 때 기본 생성자가 필수
// 엔티티는 무조건 불완전한 상태로 생성되면 안 되는 객체, 기본 생성자를 public으로 열어두면 엔티티 무결성이 위험해짐

@Table(name = "users")
// 엔티티 클래스가 어떤 데이터베이스 테이블과 매핑되는지 지정하는 역할
// 스프링 부팅 시 @Entity가 붙은 모든 클래스를 스캔
// @Table이 붙어 있다면 테이블 이름/인덱스/제약조건 정보를 메타데이터에 넣음
// Hibernate가 이 정보를 기반으로 SQL을 생성하거나, DB 테이블과 매핑
public class User {

    //TODO:: 본인이 작성한 컬럼명과 특성에 맞게 작성해보세요.

    @Id
    // JPA 엔티티에서 “PRIMARY KEY(기본 키)”를 지정하는 어노테이션
    // JPA가 엔티티를 DB 테이블과 매핑하기 위해 반드시 하나의 @Id 필드가 있어야 한다
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    // 새 엔티티 저장할 때 id를 자동 생성한다
    // DB가 Primary Key 생성 책임을 맡기 때문에 무결성이 안전하다는 장점이 있다
    private Long id;

    private String loginId;
    private String name;

   /* 예시
   @Column(nullable = false, length = 20)
    private String loginId;
   */

}
