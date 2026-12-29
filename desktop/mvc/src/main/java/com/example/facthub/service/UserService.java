package com.example.facthub.service;
import com.example.facthub.dto.Requests;
import com.example.facthub.model.*;
import com.example.facthub.store.InMemoryStore;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import java.time.LocalDateTime;

@Service
public class UserService {
    private final InMemoryStore store;
    public UserService(InMemoryStore store) { this.store = store; }
    public User register(Requests.Register r) {
        if (store.users.values().stream().anyMatch(u -> u.email().equalsIgnoreCase(r.email()))) throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "이미 사용 중인 이메일입니다.");
        if (store.users.values().stream().anyMatch(u -> u.nickname().equalsIgnoreCase(r.nickname()))) throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "이미 사용 중인 닉네임입니다.");
        long id = store.nextUserId();
        User u = new User(id, r.email(), r.password(), r.nickname(), Types.UserRole.USER, Types.UserStatus.ACTIVE, LocalDateTime.now());
        store.users.put(id, u); return u;
    }
    public User login(Requests.Login r) {
        User u = store.users.values().stream().filter(x -> x.email().equalsIgnoreCase(r.email())).findFirst().orElseThrow(() -> new ResponseStatusException(HttpStatus.BAD_REQUEST, "이메일 또는 비밀번호가 일치하지 않습니다."));
        if (!u.password().equals(r.password())) throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "이메일 또는 비밀번호가 일치하지 않습니다.");
        if (u.status() != Types.UserStatus.ACTIVE) throw new ResponseStatusException(HttpStatus.FORBIDDEN, "정지 또는 탈퇴된 계정입니다.");
        return u;
    }
}
