package com.example.facthub.support;
import com.example.facthub.model.*;
import com.example.facthub.store.InMemoryStore;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ResponseStatusException;

@Component
public class AuthSupport {
    private final InMemoryStore store;
    public AuthSupport(InMemoryStore store) { this.store = store; }
    public User requireUser(Long id) {
        if (id == null) throw new ResponseStatusException(HttpStatus.FORBIDDEN, "로그인이 필요합니다.");
        User u = store.users.get(id);
        if (u == null) throw new ResponseStatusException(HttpStatus.NOT_FOUND, "사용자를 찾을 수 없습니다.");
        if (u.status() != Types.UserStatus.ACTIVE) throw new ResponseStatusException(HttpStatus.FORBIDDEN, "정지 또는 탈퇴된 계정입니다.");
        return u;
    }
    public User requireAdmin(Long id, String roleHeader) {
        User u = requireUser(id);
        if (u.role() != Types.UserRole.ADMIN || !"ADMIN".equalsIgnoreCase(roleHeader)) throw new ResponseStatusException(HttpStatus.FORBIDDEN, "관리자 권한이 필요합니다.");
        return u;
    }
}
