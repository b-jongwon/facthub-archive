package com.example.facthub.store;

import com.example.facthub.model.*;
import org.springframework.stereotype.Component;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Component
public class InMemoryStore {
    private final AtomicLong userSeq = new AtomicLong();
    private final AtomicLong postSeq = new AtomicLong();
    private final AtomicLong commentSeq = new AtomicLong();
    private final AtomicLong requestSeq = new AtomicLong();
    private final AtomicLong resultSeq = new AtomicLong();
    private final AtomicLong sourceSeq = new AtomicLong();
    private final AtomicLong bookmarkSeq = new AtomicLong();
    private final AtomicLong reportSeq = new AtomicLong();

    public final Map<Long, User> users = new ConcurrentHashMap<>();
    public final Map<Long, Post> posts = new ConcurrentHashMap<>();
    public final Map<Long, Comment> comments = new ConcurrentHashMap<>();
    public final Map<Long, AnalysisRequest> requests = new ConcurrentHashMap<>();
    public final Map<Long, AnalysisResult> results = new ConcurrentHashMap<>();
    public final Map<Long, ContentSource> sources = new ConcurrentHashMap<>();
    public final Map<Long, Bookmark> bookmarks = new ConcurrentHashMap<>();
    public final Map<Long, Report> reports = new ConcurrentHashMap<>();

    public long nextUserId(){ return userSeq.incrementAndGet(); }
    public long nextPostId(){ return postSeq.incrementAndGet(); }
    public long nextCommentId(){ return commentSeq.incrementAndGet(); }
    public long nextRequestId(){ return requestSeq.incrementAndGet(); }
    public long nextResultId(){ return resultSeq.incrementAndGet(); }
    public long nextSourceId(){ return sourceSeq.incrementAndGet(); }
    public long nextBookmarkId(){ return bookmarkSeq.incrementAndGet(); }
    public long nextReportId(){ return reportSeq.incrementAndGet(); }
}
