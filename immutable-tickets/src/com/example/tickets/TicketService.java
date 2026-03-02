package com.example.tickets;

public class TicketService {

    public IncidentTicket createTicket(String id, String reporter, String title) {

        return new IncidentTicket.Builder(id, reporter, title)
                .priority("MEDIUM")
                .customerVisible(true)
                .build();
    }
    public IncidentTicket escalateToCritical(IncidentTicket existing) {

        return existing.toBuilder()
                .priority("CRITICAL")
                .slaMinutes(60)
                .build();
    }
}