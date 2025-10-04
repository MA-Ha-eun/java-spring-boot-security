package codingon.spring_boot_security.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Builder
@NoArgsConstructor
@AllArgsConstructor
@Data
public class ResponseDTO<T> {
    // error 발생 시 에러 메시지를 반환하도록
    private String error;

    // Generic 을 이용해 2xx 대 응답 시 해당 type 의 리스트를 반환하도록
    private List<T> data;
}

// ResponseDTO 를 사용하는 이유?
// 응답 형식의 일관성을 유지하기 위함 (텍스트/배열/객체 막 혼용되지x)
// HTTP Response 할 때 사용하게 될 DTO
// 서버에서 클라이언트로 응답할 때 사용할 데이터 구조 정의


// 참고
// // 로그인 성공
// "로그인 성공"
// // 투두 조회
// [ { id: 1, title: "밥먹기", done: false }, { id: 2, title: "잠자기", done: false } ]
// // 포스트 생성
// { id: 100, title: "aaa", content: "xxxx" }
// -> 혼용.. 이러면 프론트 열받지

//// 우리가 하려는 응답 구조 규칙
// {
//     error: "",
//     data: []
// }

//// 또 다른 ResponseDTO 예시
// {
//      "status": 200,
//      "message": "성공",
//      "data": {
//      "id": 1,
//      "title": "할 일 작성하기"
//      }
// }