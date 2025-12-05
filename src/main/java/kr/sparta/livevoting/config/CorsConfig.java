package kr.sparta.livevoting.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;


// @Configuration
// ApplicationContext는 @Configuration이 붙은 클래스 내부에서 @Bean이 붙은 메서드들을 찾는다.
// 즉, 빈을 등록할 수 있는 어노테이션 중 하나로 이 어노테이션을 사용하면 하나 이상의 @Bean이 붙은 메서드가 포함된 빈 설정용 클래스를 만들 수 있다.
@Configuration
public class CorsConfig implements WebMvcConfigurer {

    // @Override
    // 상위 타입(부모 타입)의 메서드를 재정의했음을 의미
    // 이를 명시적으로 선언하여 컴파일러에게 문법 체크를 하도록 알린다
    // 매개변수를 부모 클래스의 메서드와 일치시켜야함
    @Override
    public void addCorsMappings(CorsRegistry registry) {
        registry.addMapping("/**") // 모든 경로에 대해 CORS를 적용합니다.
                .allowedOriginPatterns("http://localhost:3000") // 허용할 오리진을 명시합니다. (프론트엔드 개발 서버 주소)
                .allowedMethods("GET", "POST", "PUT", "PATCH") // 허용할 HTTP 메서드를 지정합니다.
                .allowedHeaders("*") // 모든 헤더를 허용합니다.
                .allowCredentials(true) // 자격 증명(쿠키, HTTP 인증 등)을 허용합니다.
                .maxAge(3600); // pre-flight 요청의 결과를 캐시할 시간 (초)
    }
}
