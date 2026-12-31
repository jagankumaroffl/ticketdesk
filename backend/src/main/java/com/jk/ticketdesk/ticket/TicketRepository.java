package com.jk.ticketdesk.ticket;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface TicketRepository extends JpaRepository<Ticket, Long> {

    long countByStatus(Ticket.Status status);

    @Query("""
            select t from Ticket t
            where (:status is null or t.status = :status)
              and (:priority is null or t.priority = :priority)
              and (:category is null or t.category = :category)
            order by t.createdAt desc
            """)
    List<Ticket> search(@Param("status") Ticket.Status status,
                        @Param("priority") Ticket.Priority priority,
                        @Param("category") String category);
}
