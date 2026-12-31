package com.jk.ticketdesk.ticket;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
@RequestMapping("/api/tickets")
public class TicketController {

    public record CreateTicket(
            @NotBlank @Size(max = 150) String title,
            @NotBlank @Size(max = 5000) String description,
            @NotBlank @Size(max = 30) String category,
            @NotNull Ticket.Priority priority) {
    }

    public record UpdateStatus(@NotNull Ticket.Status status) {
    }

    private static final Logger log = LoggerFactory.getLogger(TicketController.class);

    private final TicketRepository tickets;

    public TicketController(TicketRepository tickets) {
        this.tickets = tickets;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Ticket create(@Valid @RequestBody CreateTicket body) {
        Ticket ticket = tickets.save(new Ticket(body.title(), body.description(), body.category(), body.priority()));
        log.info("Ticket created id={}", ticket.getId());
        return ticket;
    }

    @GetMapping
    public List<Ticket> list(@RequestParam(name = "status", required = false) Ticket.Status status,
                             @RequestParam(name = "priority", required = false) Ticket.Priority priority,
                             @RequestParam(name = "category", required = false) String category) {
        return tickets.search(status, priority, category);
    }

    @GetMapping("/{id}")
    public Ticket get(@PathVariable("id") Long id) {
        return tickets.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Ticket not found"));
    }

    @PatchMapping("/{id}/status")
    public Ticket updateStatus(@PathVariable("id") Long id, @Valid @RequestBody UpdateStatus body) {
        Ticket ticket = get(id);
        ticket.setStatus(body.status());
        log.info("Ticket status changed id={} status={}", id, body.status());
        return tickets.saveAndFlush(ticket);
    }
}
