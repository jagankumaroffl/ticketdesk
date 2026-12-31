package com.jk.ticketdesk.ticket;

import jakarta.persistence.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import java.time.Instant;

@Entity
@Table(name = "comments")
public class Comment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "ticket_id")
    private Long ticketId;

    @Column(name = "parent_id")
    private Long parentId;

    @JdbcTypeCode(SqlTypes.LONGVARCHAR)
    private String body;

    @CreationTimestamp
    @Column(name = "created_at", updatable = false)
    private Instant createdAt;

    protected Comment() {
    }

    public Comment(Long ticketId, Long parentId, String body) {
        this.ticketId = ticketId;
        this.parentId = parentId;
        this.body = body;
    }

    public Long getId() { return id; }
    public Long getTicketId() { return ticketId; }
    public Long getParentId() { return parentId; }
    public String getBody() { return body; }
    public Instant getCreatedAt() { return createdAt; }
}
