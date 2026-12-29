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
public class PostService {
    private final InMemoryStore store; private final AuthSupport auth;
    public PostService(InMemoryStore store, AuthSupport auth) { this.store=store; this.auth=auth; }
    public List<Post> list() { return store.posts.values().stream().filter(p -> p.status()==Types.PostStatus.PUBLISHED).sorted(Comparator.comparing(Post::createdAt).reversed()).toList(); }
    public Post get(Long id) { Post p=store.posts.get(id); if(p==null || p.status()!=Types.PostStatus.PUBLISHED) throw new ResponseStatusException(HttpStatus.NOT_FOUND,"게시글을 찾을 수 없습니다."); p=p.viewed(); store.posts.put(id,p); return p; }
    public Post create(Long userId, Requests.PostCreate r) { auth.requireUser(userId); if(r.analysisResultId()!=null && !store.results.containsKey(r.analysisResultId())) throw new ResponseStatusException(HttpStatus.NOT_FOUND,"분석 결과를 찾을 수 없습니다."); long id=store.nextPostId(); Post p=new Post(id,userId,r.analysisResultId(),r.title(),r.content(),r.category(),0,Types.PostStatus.PUBLISHED,LocalDateTime.now(),LocalDateTime.now()); store.posts.put(id,p); return p; }
    public Post update(Long userId, Long id, Requests.PostUpdate r) { auth.requireUser(userId); Post p=get(id); if(!p.authorId().equals(userId)) throw new ResponseStatusException(HttpStatus.FORBIDDEN,"작성자만 수정할 수 있습니다."); p=p.update(r.title(),r.content(),r.category()); store.posts.put(id,p); return p; }
    public void delete(Long userId, Long id) { auth.requireUser(userId); Post p=get(id); if(!p.authorId().equals(userId)) throw new ResponseStatusException(HttpStatus.FORBIDDEN,"작성자만 삭제할 수 있습니다."); store.posts.put(id,p.delete()); }
    public void hide(Long id) { Post p=store.posts.get(id); if(p==null) throw new ResponseStatusException(HttpStatus.NOT_FOUND,"게시글을 찾을 수 없습니다."); store.posts.put(id,p.hide()); }
}
