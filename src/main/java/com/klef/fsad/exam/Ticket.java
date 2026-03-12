package com.klef.fsad.exam;

import javax.persistence.*;

@Entity
@Table(name="ticket")
public class Ticket
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String name;
    private String date;
    private String status;

    public int getId() { return id; }

    public void setName(String name) { this.name = name; }

    public void setDate(String date) { this.date = date; }

    public void setStatus(String status) { this.status = status; }
}