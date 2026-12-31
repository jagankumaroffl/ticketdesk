package com.jk.ticketdesk.ticket;

import org.junit.jupiter.api.Test;
import org.springframework.web.server.ResponseStatusException;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

class TicketControllerTest {

    private final TicketRepository repository = mock(TicketRepository.class);
    private final TicketController controller = new TicketController(repository);

    @Test
    void missingTicketGivesNotFound() {
        when(repository.findById(99L)).thenReturn(Optional.empty());

        ResponseStatusException ex = assertThrows(ResponseStatusException.class, () -> controller.get(99L));

        assertEquals(404, ex.getStatusCode().value());
    }

    @Test
    void statusIsUpdated() {
        Ticket ticket = new Ticket("VPN", "Down", "NETWORK", Ticket.Priority.HIGH);
        when(repository.findById(1L)).thenReturn(Optional.of(ticket));
        when(repository.saveAndFlush(ticket)).thenReturn(ticket);

        Ticket result = controller.updateStatus(1L,
                new TicketController.UpdateStatus(Ticket.Status.RESOLVED));

        assertEquals(Ticket.Status.RESOLVED, result.getStatus());
    }
}
