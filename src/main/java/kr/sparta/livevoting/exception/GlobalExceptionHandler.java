package kr.sparta.livevoting.exception;


import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
// 모든 REST 컨트롤러에 대한 예외를 전역적으로 처리할 수 있게한다.
// 이 주석은 @ControllerAdvice와 유사하지만 REST 컨트롤러에만 적용
public class GlobalExceptionHandler {

    @ExceptionHandler(Exception.class)
    // 이 어노테이션이 붙어 있는 핸들러 메소드를 통해 예외를 처리할 수 있다.
    // 예외를 던질 수 있는 핸들러 메소드와 동일한 컨트롤러 내에 존재하므로, 다른 여러 컨트롤러에서 발생하는 예외는 처리할 수 없다.
    public ResponseEntity<String> handleAllUncaughtException(Exception ex) {
        return new ResponseEntity<>("예상치 못한 오류가 발생했습니다.", HttpStatus.INTERNAL_SERVER_ERROR);
    }
}
