package com.ticketing.repository;

import com.ticketing.domain.Ticket;
import com.ticketing.domain.User;
import com.ticketing.domain.enums.TicketStatus;
import com.ticketing.domain.enums.TicketPriority;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public interface TicketRepository extends JpaRepository<Ticket, Long> {

    Optional<Ticket> findByTicketNumber(String ticketNumber);

    Page<Ticket> findByCreator(User creator, Pageable pageable);

    Page<Ticket> findByAssignee(User assignee, Pageable pageable);

    Page<Ticket> findByStatus(TicketStatus status, Pageable pageable);

    Page<Ticket> findByPriority(TicketPriority priority, Pageable pageable);

    Page<Ticket> findByCreatorAndStatus(User creator, TicketStatus status, Pageable pageable);

    Page<Ticket> findByCreatorAndPriority(User creator, TicketPriority priority, Pageable pageable);

    @Query("SELECT t FROM Ticket t WHERE t.assignee = :assignee AND t.status IN :statuses")
    Page<Ticket> findByAssigneeAndStatusIn(@Param("assignee") User assignee, 
                                          @Param("statuses") List<TicketStatus> statuses, 
                                          Pageable pageable);

    @Query("SELECT t FROM Ticket t WHERE t.subject LIKE %:keyword% OR t.description LIKE %:keyword%")
    Page<Ticket> findByKeyword(@Param("keyword") String keyword, Pageable pageable);

    @Query("SELECT COUNT(t) FROM Ticket t WHERE t.status = :status")
    Long countByStatus(@Param("status") TicketStatus status);

    @Query("SELECT COUNT(t) FROM Ticket t WHERE t.creator = :creator AND t.status = :status")
    Long countByCreatorAndStatus(@Param("creator") User creator, @Param("status") TicketStatus status);

    @Query("SELECT COUNT(t) FROM Ticket t WHERE t.assignee = :assignee AND t.status IN :statuses")
    Long countByAssigneeAndStatusIn(@Param("assignee") User assignee, @Param("statuses") List<TicketStatus> statuses);

    List<Ticket> findTop10ByOrderByCreatedAtDesc();

    @Query("SELECT t FROM Ticket t WHERE t.createdAt BETWEEN :startDate AND :endDate")
    List<Ticket> findByCreatedAtBetween(@Param("startDate") LocalDateTime startDate, 
                                       @Param("endDate") LocalDateTime endDate);
}
