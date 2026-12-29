package com.example.facthub;

import com.example.facthub.model.Types;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.*;
import java.util.Map;
import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class FacthubApplicationTests {
    private static final String TEST_ONLY = java.util.UUID.randomUUID().toString();
    @Autowired TestRestTemplate rest;

    @Test
    void TC01_회원가입_성공() {
        assertThat(register("tc01@example.invalid", "tc01")).isGreaterThan(0);
    }

    @Test
    void TC02_로그인_성공() {
        register("tc02@example.invalid", "tc02");

        ResponseEntity<Map<String, Object>> response =
                post("/api/users/login",
                        Map.of("email", "tc02@example.invalid", "password", TEST_ONLY));

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
    }

    @Test
    void TC03_로그인_실패() {
        register("tc03@example.invalid", "tc03");

        ResponseEntity<Map<String, Object>> response =
                post("/api/users/login",
                        Map.of("email", "tc03@example.invalid", "password", java.util.UUID.randomUUID().toString()));

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.BAD_REQUEST);
    }

    @Test
    void TC04_게시글작성_성공() {
        Long userId = register("tc04@example.invalid", "tc04");

        ResponseEntity<Map<String, Object>> response =
                postUser("/api/posts", userId,
                        Map.of("title", "제목", "content", "본문", "category", "일반"));

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
    }

    @Test
    void TC05_게시글작성_실패_제목누락() {
        Long userId = register("tc05@example.invalid", "tc05");

        ResponseEntity<Map<String, Object>> response =
                postUser("/api/posts", userId,
                        Map.of("title", "", "content", "본문", "category", "일반"));

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.BAD_REQUEST);
    }

    @Test
    void TC06_댓글작성_성공() {
        Long userId = register("tc06@example.invalid", "tc06");
        Long postId = createPost(userId);

        ResponseEntity<Map<String, Object>> response =
                postUser("/api/posts/" + postId + "/comments", userId,
                        Map.of("content", "댓글"));

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
    }

    @Test
    void TC07_AI분석요청_성공() {
        Long userId = register("tc07@example.invalid", "tc07");

        assertThat(createAnalysis(userId)).isGreaterThan(0);
    }

    @Test
    void TC08_AI분석요청_실패_키워드누락() {
        Long userId = register("tc08@example.invalid", "tc08");

        ResponseEntity<Map<String, Object>> response =
                postUser("/api/analysis/request", userId,
                        Map.of("inputType", Types.AnalysisInputType.TOPIC.name(),
                                "keyword", ""));

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.BAD_REQUEST);
    }

    @Test
    void TC09_분석결과저장_성공() {
        Long userId = register("tc09@example.invalid", "tc09");
        Long resultId = createAnalysis(userId);

        ResponseEntity<Map<String, Object>> response =
                postUser("/api/analysis/" + resultId + "/save", userId, Map.of());

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
    }

    @Test
    void TC10_분석결과기반게시글작성_성공() {
        Long userId = register("tc10@example.invalid", "tc10");
        Long resultId = createAnalysis(userId);

        ResponseEntity<Map<String, Object>> response =
                postUser("/api/analysis/" + resultId + "/post", userId,
                        Map.of("title", "분석 공유",
                                "content", "분석 결과 첨부",
                                "category", "AI"));

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
    }

    @Test
    void TC11_신고하기_성공() {
        Long userId = register("tc11@example.invalid", "tc11");
        Long postId = createPost(userId);

        assertThat(createReport(userId, postId)).isGreaterThan(0);
    }

    @Test
    void TC12_관리자신고처리_성공() {
        Long userId = register("tc12@example.invalid", "tc12");
        Long postId = createPost(userId);
        Long reportId = createReport(userId, postId);

        HttpHeaders headers = json();
        headers.set("X-User-Id", "1");
        headers.set("X-Role", "ADMIN");

        ResponseEntity<Map<String, Object>> response =
                rest.exchange("/api/admin/reports/" + reportId + "/process",
                        HttpMethod.POST,
                        new HttpEntity<>(Map.of("action", "ACCEPT"), headers),
                        new ParameterizedTypeReference<>() {});

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
    }
    private Long register(String email,String nick){ ResponseEntity<Map<String,Object>> res=post("/api/users/register",Map.of("email",email,"password",TEST_ONLY,"nickname",nick)); return id(res,"userId"); }
    private Long createPost(Long u){ return id(postUser("/api/posts",u,Map.of("title","테스트","content","본문","category","일반")),"postId"); }
    private Long createAnalysis(Long u){ return id(postUser("/api/analysis/request",u,Map.of("inputType",Types.AnalysisInputType.TOPIC.name(),"keyword","AI 뉴스 분석")),"resultId"); }
    private Long createReport(Long u,Long p){ return id(postUser("/api/reports",u,Map.of("targetType",Types.TargetType.POST.name(),"targetId",p,"reason","부적절","detail","상세")),"reportId"); }
    private Long id(ResponseEntity<Map<String,Object>> res,String key){ Map<String,Object> data=(Map<String,Object>)res.getBody().get("data"); return Long.valueOf(data.get(key).toString()); }
    private ResponseEntity<Map<String,Object>> post(String url,Map<String,Object> body){ return rest.exchange(url,HttpMethod.POST,new HttpEntity<>(body,json()),new ParameterizedTypeReference<>(){}); }
    private ResponseEntity<Map<String,Object>> postUser(String url,Long id,Map<String,Object> body){ HttpHeaders h=json(); h.set("X-User-Id",id.toString()); return rest.exchange(url,HttpMethod.POST,new HttpEntity<>(body,h),new ParameterizedTypeReference<>(){}); }
    private HttpHeaders json(){ HttpHeaders h=new HttpHeaders(); h.setContentType(MediaType.APPLICATION_JSON); return h; }
}
