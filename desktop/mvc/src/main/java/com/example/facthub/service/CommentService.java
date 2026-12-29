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
public class CommentService {
    private final InMemoryStore store; private final AuthSupport auth; private final PostService posts;
    public CommentService(InMemoryStore store, AuthSupport auth, PostService posts) { this.store=store; this.auth=auth; this.posts=posts; }
    public List<Comment> list(Long postId) { posts.get(postId); return store.comments.values().stream().filter(c -> c.postId().equals(postId) && c.status()==Types.CommentStatus.PUBLISHED).sorted(Comparator.comparing(Comment::createdAt)).toList(); }
    public Comment create(Long userId, Long postId, Requests.CommentCreate r) { auth.requireUser(userId); posts.get(postId); long id=store.nextCommentId(); Comment c=new Comment(id,postId,userId,r.content(),Types.CommentStatus.PUBLISHED,LocalDateTime.now(),LocalDateTime.now()); store.comments.put(id,c); return c; }
    public Comment update(Long userId, Long id, Requests.CommentCreate r) { auth.requireUser(userId); Comment c=get(id); if(!c.authorId().equals(userId)) throw new ResponseStatusException(HttpStatus.FORBIDDEN,"작성자만 수정할 수 있습니다."); c=c.update(r.content()); store.comments.put(id,c); return c; }
    public void delete(Long userId, Long id) { auth.requireUser(userId); Comment c=get(id); if(!c.authorId().equals(userId)) throw new ResponseStatusException(HttpStatus.FORBIDDEN,"작성자만 삭제할 수 있습니다."); store.comments.put(id,c.delete()); }
    public Comment get(Long id) { Comment c=store.comments.get(id); if(c==null || c.status()!=Types.CommentStatus.PUBLISHED) throw new ResponseStatusException(HttpStatus.NOT_FOUND,"댓글을 찾을 수 없습니다."); return c; }
    public void hide(Long id) { Comment c=store.comments.get(id); if(c==null) throw new ResponseStatusException(HttpStatus.NOT_FOUND,"댓글을 찾을 수 없습니다."); store.comments.put(id,c.hide()); }
}
