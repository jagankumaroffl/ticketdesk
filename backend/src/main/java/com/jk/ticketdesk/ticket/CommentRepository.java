package com.jk.ticketdesk.ticket;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CommentRepository extends JpaRepository<Comment, Long> {

    List<Comment> findByTicketIdOrderByCreatedAtAsc(Long ticketId);

    boolean existsByIdAndTicketId(Long id, Long ticketId);
}
