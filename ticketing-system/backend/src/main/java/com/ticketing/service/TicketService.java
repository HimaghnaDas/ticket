package com.ticketing.service;

import com.ticketing.domain.Ticket;
import com.ticketing.dto.request.CreateTicketRequest;
import com.ticketing.dto.request.UpdateTicketRequest;
import com.ticketing.dto.response.TicketResponse;
import com.ticketing.dto.response.PagedResponse;
import com.ticketing.security.CustomUserPrincipal;
import org.springframework.data.domain.Pageable;

public interface TicketService {
    TicketResponse createTicket(CreateTicketRequest request, Long creatorId);
    PagedResponse<TicketResponse> getUserTickets(Long userId, Pageable pageable, String status, String priority);
    PagedResponse<TicketResponse> getAllTickets(Pageable pageable, String status, String priority, Long assigneeId);
    TicketResponse getTicketById(Long ticketId, CustomUserPrincipal currentUser);
    TicketResponse updateTicket(Long ticketId, UpdateTicketRequest request, CustomUserPrincipal currentUser);
    TicketResponse assignTicket(Long ticketId, Long assigneeId, CustomUserPrincipal currentUser);
    TicketResponse updateTicketStatus(Long ticketId, String status, CustomUserPrincipal currentUser);
    void deleteTicket(Long ticketId);
}
