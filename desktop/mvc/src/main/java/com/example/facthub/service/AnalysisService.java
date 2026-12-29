package com.example.facthub.service;
import com.example.facthub.dto.Requests;
import com.example.facthub.model.*;
import com.example.facthub.store.InMemoryStore;
import com.example.facthub.support.AuthSupport;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import java.time.LocalDateTime;
import java.util.*;

@Service
public class AnalysisService {
    private final InMemoryStore store; private final AuthSupport auth;
    public AnalysisService(InMemoryStore store, AuthSupport auth) { this.store=store; this.auth=auth; }
    public AnalysisResult request(Long userId, Requests.AnalysisCreate r) {
        auth.requireUser(userId); validate(r);
        long reqId=store.nextRequestId(); AnalysisRequest req=new AnalysisRequest(reqId,userId,r.inputType(),r.keyword(),r.url(),Types.AnalysisStatus.PROCESSING,LocalDateTime.now()); store.requests.put(reqId,req);
        long resultId=store.nextResultId(); long sourceId=store.nextSourceId();
        Types.SourceType st = r.inputType()==Types.AnalysisInputType.YOUTUBE_URL ? Types.SourceType.YOUTUBE : Types.SourceType.NEWS;
        String title = r.inputType()==Types.AnalysisInputType.TOPIC ? r.keyword()+" 관련 미디어 자료" : "입력 URL 기반 콘텐츠";
        ContentSource source = new ContentSource(sourceId,resultId,st,title, r.url()==null ? "https://example.invalid/search?q="+r.keyword() : r.url(), st==Types.SourceType.NEWS?"Mock News":"Mock Youtube", title+"에 대한 수집 텍스트", LocalDateTime.now());
        store.sources.put(sourceId, source);
        AnalysisResult result = new AnalysisResult(resultId,reqId,title,title+"의 핵심 요약", "객관적 사실 예시", "출처별 주요 주장 예시", "의견/해석 예시", "논쟁점 예시", "AI 분석 결과는 참고용이며 원문 확인이 필요합니다.", List.of(sourceId), false, LocalDateTime.now());
        store.results.put(resultId,result); store.requests.put(reqId, req.status(Types.AnalysisStatus.COMPLETED)); return result;
    }
    public AnalysisResult get(Long id) { AnalysisResult r=store.results.get(id); if(r==null || r.hidden()) throw new ResponseStatusException(HttpStatus.NOT_FOUND,"분석 결과를 찾을 수 없습니다."); return r; }
    public Bookmark save(Long userId, Long resultId) { auth.requireUser(userId); get(resultId); boolean exists=store.bookmarks.values().stream().anyMatch(b -> b.userId().equals(userId) && b.targetType()==Types.TargetType.ANALYSIS_RESULT && b.targetId().equals(resultId)); if(exists) throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"이미 저장한 분석 결과입니다."); long id=store.nextBookmarkId(); Bookmark b=new Bookmark(id,userId,Types.TargetType.ANALYSIS_RESULT,resultId,LocalDateTime.now()); store.bookmarks.put(id,b); return b; }
    public void hide(Long id) { AnalysisResult r=store.results.get(id); if(r==null) throw new ResponseStatusException(HttpStatus.NOT_FOUND,"분석 결과를 찾을 수 없습니다."); store.results.put(id,r.hide()); }
    private void validate(Requests.AnalysisCreate r) { if(r.inputType()==Types.AnalysisInputType.TOPIC && (r.keyword()==null || r.keyword().isBlank())) throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"주제 분석은 키워드가 필요합니다."); if((r.inputType()==Types.AnalysisInputType.NEWS_URL || r.inputType()==Types.AnalysisInputType.YOUTUBE_URL) && (r.url()==null || r.url().isBlank())) throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"URL 분석은 URL이 필요합니다."); if(r.url()!=null && !r.url().isBlank() && !r.url().startsWith("http")) throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"지원하지 않는 URL 형식입니다."); }
}
