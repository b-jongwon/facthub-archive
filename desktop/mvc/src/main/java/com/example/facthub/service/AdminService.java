package com.example.facthub.service;
import com.example.facthub.model.*;
import com.example.facthub.store.InMemoryStore;
import com.example.facthub.support.AuthSupport;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import java.util.*;

@Service
public class AdminService {
    private final InMemoryStore store; private final AuthSupport auth; private final ReportService reports; private final PostService posts; private final CommentService comments; private final AnalysisService analyses;
    public AdminService(InMemoryStore store, AuthSupport auth, ReportService reports, PostService posts, CommentService comments, AnalysisService analyses) { this.store=store; this.auth=auth; this.reports=reports; this.posts=posts; this.comments=comments; this.analyses=analyses; }
    public List<Report> reportList(Long adminId, String role) { auth.requireAdmin(adminId, role); return reports.list(); }
    public Report processReport(Long adminId, String role, Long reportId, String action) { auth.requireAdmin(adminId, role); Report r=reports.get(reportId); if(r.status()!=Types.ReportStatus.PENDING) throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"이미 처리된 신고입니다."); Report processed; switch(action.toUpperCase()) { case "ACCEPT" -> { applyTarget(r.targetType(), r.targetId()); processed=r.accept(); } case "REJECT" -> processed=r.reject(); case "RESOLVE" -> processed=r.resolve(); default -> throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"지원하지 않는 처리 방식입니다."); } reports.save(processed); return processed; }
    public User changeUserStatus(Long adminId, String role, Long userId, Types.UserStatus status) { auth.requireAdmin(adminId, role); User u=store.users.get(userId); if(u==null) throw new ResponseStatusException(HttpStatus.NOT_FOUND,"사용자를 찾을 수 없습니다."); u=u.changeStatus(status); store.users.put(userId,u); return u; }
    public void hideAnalysis(Long adminId, String role, Long resultId) { auth.requireAdmin(adminId, role); analyses.hide(resultId); }
    private void applyTarget(Types.TargetType t, Long id) { switch(t){ case POST -> posts.hide(id); case COMMENT -> comments.hide(id); case ANALYSIS_RESULT -> analyses.hide(id); } }
}
