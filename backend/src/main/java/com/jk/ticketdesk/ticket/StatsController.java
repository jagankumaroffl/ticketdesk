package com.jk.ticketdesk.ticket;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.LinkedHashMap;
import java.util.Map;

@RestController
public class StatsController {

    public record Stats(long total, Map<Ticket.Status, Long> byStatus) {
    }

    private final TicketRepository tickets;

    public StatsController(TicketRepository tickets) {
        this.tickets = tickets;
    }

    @GetMapping("/api/stats")
    public Stats stats() {
        Map<Ticket.Status, Long> byStatus = new LinkedHashMap<>();
        for (Ticket.Status status : Ticket.Status.values()) {
            byStatus.put(status, tickets.countByStatus(status));
        }
        return new Stats(tickets.count(), byStatus);
    }
}
