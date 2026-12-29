package com.example.facthub.controller;
import com.example.facthub.common.ApiResponse;
import com.example.facthub.model.*;
import com.example.facthub.store.InMemoryStore;
import com.example.facthub.support.AuthSupport;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import java.time.LocalDateTime;
import java.util.*;

@RestController @RequestMapping("/api/bookmarks")
public class BookmarkController {
    private final InMemoryStore store; private final AuthSupport auth;
    public BookmarkController(InMemoryStore store, AuthSupport auth){this.store=store; this.auth=auth;}
    @GetMapping public ApiResponse<List<Bookmark>> list(@RequestHeader(value="X-User-Id", required=false) Long userId){ auth.requireUser(userId); return ApiResponse.ok("북마크 목록 조회 성공", store.bookmarks.values().stream().filter(b -> b.userId().equals(userId)).toList()); }
    @PostMapping("/posts/{postId}") public ApiResponse<Bookmark> savePost(@RequestHeader(value="X-User-Id", required=false) Long userId, @PathVariable Long postId){ auth.requireUser(userId); if(!store.posts.containsKey(postId)) throw new ResponseStatusException(HttpStatus.NOT_FOUND,"게시글을 찾을 수 없습니다."); long id=store.nextBookmarkId(); Bookmark b=new Bookmark(id,userId,Types.TargetType.POST,postId,LocalDateTime.now()); store.bookmarks.put(id,b); return ApiResponse.ok("게시글 북마크 성공", b); }
}
