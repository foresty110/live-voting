package kr.sparta.livevoting.controller;

import kr.sparta.livevoting.dto.UserGetAllResponse;
import kr.sparta.livevoting.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
// RESTful 웹 서비스를 정의하는 데 사용되는 특수 클래스로 @Controller에 @ResponseBody가 결합된 형태
// @Controller 는 reponse가 주로 HTML 페이지인 UI 기반의 애플리케이션에서 사용된다.
// 메서드가 view name을 리턴하면 view resolver 가 해당하는 view를 찾아 응답한다.
// = 이 어노테이션 추가로 제공하는 기능 =
// HTTP 요청(GET, POST, PUT, DELETE) 처리
// 추가 구성 없이 Java 객체를 JSON/XML로 반환
// 클라이언트-서버 통신의 엔드포인트 역할

@RequiredArgsConstructor
// 필수 인자(=final, @NonNull로 표시된 필드)만 받는 생성자를 자동으로 만들어주는 어노테이션
// 스프링이 이 생성자를 보고 의존성 주입을 자동으로 해줌

@RequestMapping("/api/members")
// 클라이언트의 요청(URL + HTTP METHOD)을 특정 컨트롤러 메서드와 연결(매핑)해주는 역할
// - 어떤 주소로 요청이 오면 이 메서드가 실행될지 지정
// Controller 내부의 모든 메서드가 같은 URL을 공유하게 된다.
public class UserController {

    private final UserService userService;

    /**
     * 사용자 목록 조회
     * @return
     */
    @GetMapping
    // GET 요청만 받도록 세팅된 어노테이션
    // @GetMapping = @RequestMapping(method = RequestMethod.GET)
    public ResponseEntity<List<UserGetAllResponse>> getUsers() {
        List<UserGetAllResponse> users = userService.getUsers();
        return ResponseEntity.ok(users);
    }
}
