package org.battlebuggies.lorebound.model;

import jakarta.persistence.*;

import java.time.LocalDate;
import java.util.Date;

@Entity
public class SessionLog {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String title;

    private String body;

    private LocalDate createdAt;

    @ManyToOne
    @JoinColumn(name = "campaign_id")
    private Campaign campaign;

    public SessionLog(String title, String body, Campaign campaign) {
        this.title = title;
        this.body = body;
        this.campaign = campaign;
        this.createdAt = LocalDate.now();
    }

    public int getId() {
        return id;
    }


}
