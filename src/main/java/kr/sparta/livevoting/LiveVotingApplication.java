package kr.sparta.livevoting;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
// 3개 어노테이션을 하나로 합쳐둔 것
// 주요 구성 1) @SpringBootConfiguration
// 스프링 부트 관련 설정을 나타내는 어노테이션으로 @Configuration을 상속해서 만든다.
// 주요 구성 2) @ComponentScan
// 현재 패키지를 시작으로 하위 패키지 전체를 스캔하고 @Component라는 애너테이션을 가진 클래스들을 찾아 Bean 등록
// @Service, @Controller, @Repository 가 자동으로 스캔
// 컴포넌트 자동 등록의 출발점
// 주요 구성 3) @EnableAutoConfiguration
// 스프링 부트 서버가 실행될 때 자동으로 필요한 Bean들을 구성하도록 '트리거'를 걸어주는 어노테이션
// 프로젝트에 포함된 라이브러리(Jar)와 현재 환경(Properties, yml)을 보고 자동으로 적절한 스프링 설정을 적용
public class LiveVotingApplication {

	public static void main(String[] args) {
		SpringApplication.run(LiveVotingApplication.class, args);
	}

}