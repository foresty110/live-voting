package kr.sparta.livevoting.controller;

import kr.sparta.livevoting.dto.VoteCreateRequest;
import kr.sparta.livevoting.dto.VoteCreateResponse;
import kr.sparta.livevoting.dto.VoteGetOneResponse;
import kr.sparta.livevoting.dto.VoteRecordGetOneResponse;
import kr.sparta.livevoting.service.VoteService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
// RESTful 웹 서비스를 정의하는 데 사용되는 특수 클래스로 @Controller에 @ResponseBody가 결합된 형태
@RequestMapping("api/votes")
// 클라이언트의 요청(URL + HTTP METHOD)을 특정 컨트롤러 메서드와 연결(매핑)해주는 역할
// - 어떤 주소로 요청이 오면 이 메서드가 실행될지 지정
@RequiredArgsConstructor
// 필수 인자(=final, @NonNull로 표시된 필드)만 받는 생성자를 자동으로 만들어주는 어노테이션
// 스프링이 이 생성자를 보고 의존성 주입을 자동으로 해줌
public class VoteController {

    private final VoteService voteService;

    @GetMapping
    // GET 요청만 받도록 세팅된 어노테이션
    public ResponseEntity<List<VoteGetOneResponse>> getAllVotes() {
        List<VoteGetOneResponse> response = voteService.getAllVotes();
        return ResponseEntity.ok(response);
    }

    @PostMapping
    // POST 요청만 받도록 세팅된 어노테이션
    public ResponseEntity<VoteCreateResponse> createVote(@RequestBody VoteCreateRequest request){
        VoteCreateResponse response = voteService.createVote(request);
        System.out.println("create vote id: "+ response.getId());
        return ResponseEntity.status(HttpStatus.CREATED) // 201 Created
                            .body(response);
    }

    @GetMapping("/{voteId}")
    public ResponseEntity<VoteGetOneResponse> getVote(@PathVariable long voteId){
        VoteGetOneResponse response = voteService.getVote(voteId);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{voteId}/vote-record")
    public ResponseEntity<VoteRecordGetOneResponse> getVoteRecord (@PathVariable Long voteId, @RequestParam Long voterId){
        System.out.println("get vote record id: "+ voterId);
        VoteRecordGetOneResponse response = voteService.getVoteRecord(voteId, voterId);
        if(response == null){
            System.out.println("get vote record response is null");
            //return null;
            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.ok(response);
    }
/*
    @GetMapping("/{voteId}/vote-record")
    public ResponseEntity<List<VoteRecordGetOneResponse>> getVoteRecord (@PathVariable Long voteId, @RequestParam Long voterId){
        System.out.println("get vote record id: "+ voterId);
        List<VoteRecordGetOneResponse> response = voteService.getVoteRecord(voteId, voterId);
        if(response == null){
            System.out.println("get vote record response is null");
            //return null;
            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.ok(response);
    }
    */
}
