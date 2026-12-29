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
public class ReportService {
    private final InMemoryStore store; private final AuthSupport auth;
    public ReportService(InMemoryStore store, AuthSupport auth) { this.store=store; this.auth=auth; }
    public Report create(Long userId, Requests.ReportCreate r) { auth.requireUser(userId); validateTarget(r.targetType(), r.targetId()); long id=store.nextReportId(); Report report=new Report(id,userId,r.targetType(),r.targetId(),r.reason(),r.detail(),Types.ReportStatus.PENDING,LocalDateTime.now()); store.reports.put(id,report); return report; }
    public List<Report> list() { return new ArrayList<>(store.reports.values()); }
    public Report get(Long id) { Report r=store.reports.get(id); if(r==null) throw new ResponseStatusException(HttpStatus.NOT_FOUND,"신고 내역을 찾을 수 없습니다."); return r; }
    public void save(Report r) { store.reports.put(r.reportId(), r); }
    private void validateTarget(Types.TargetType t, Long id) { boolean ok=switch(t){ case POST -> store.posts.containsKey(id); case COMMENT -> store.comments.containsKey(id); case ANALYSIS_RESULT -> store.results.containsKey(id); }; if(!ok) throw new ResponseStatusException(HttpStatus.NOT_FOUND,"신고 대상을 찾을 수 없습니다."); }
}
