package com.jk.ticketdesk.ticket;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
@RequestMapping("/api/tickets/{ticketId}/comments")
public class CommentController {

    public record CreateComment(@NotBlank @Size(max = 2000) String body, Long parentId) {
    }

    private final CommentRepository comments;
    private final TicketRepository tickets;

    public CommentController(CommentRepository comments, TicketRepository tickets) {
        this.comments = comments;
        this.tickets = tickets;
    }

    @GetMapping
    public List<Comment> list(@PathVariable("ticketId") Long ticketId) {
        requireTicket(ticketId);
        return comments.findByTicketIdOrderByCreatedAtAsc(ticketId);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Comment create(@PathVariable("ticketId") Long ticketId,
                          @Valid @RequestBody CreateComment request) {
        requireTicket(ticketId);
        if (request.parentId() != null && !comments.existsByIdAndTicketId(request.parentId(), ticketId)) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Parent comment not found");
        }
        return comments.save(new Comment(ticketId, request.parentId(), request.body()));
    }

    private void requireTicket(Long ticketId) {
        if (!tickets.existsById(ticketId)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Ticket not found");
        }
    }
}
