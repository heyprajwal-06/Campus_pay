package com.campus.campus.finance.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "expenses")
public class Expense {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String description;

    private BigDecimal amount;

    private LocalDateTime timestamp = LocalDateTime.now();

    @ManyToOne
    @JoinColumn(name = "club_id")
    private Club club;

    // getters setters

    public Long getId() { return id; }

    public void setId(Long id) { this.id = id; }

    public String getDescription() { return description; }

    public void setDescription(String description) { this.description = description; }

    public BigDecimal getAmount() { return amount; }

    public void setAmount(BigDecimal amount) { this.amount = amount; }

    public LocalDateTime getTimestamp() { return timestamp; }

    public void setTimestamp(LocalDateTime timestamp) { this.timestamp = timestamp; }

    public Club getClub() { return club; }

    public void setClub(Club club) { this.club = club; }
}


// package com.campus.campus.finance.entity;

// import jakarta.persistence.*;
// import java.math.BigDecimal;

// @Entity
// @Table(name = "expenses")
// public class Expense {

//     @Id
//     @GeneratedValue(strategy = GenerationType.IDENTITY)
//     private Long id;

//     private String title;
//     private BigDecimal amount;

//     @ManyToOne
//     @JoinColumn(name = "club_id")
//     private Club club;

//     // getters & setters
//     public Long getId() { return id; }
//     public void setId(Long id) { this.id = id; }

//     public String getTitle() { return title; }
//     public void setTitle(String title) { this.title = title; }

//     public BigDecimal getAmount() { return amount; }
//     public void setAmount(BigDecimal amount) { this.amount = amount; }

//     public Club getClub() { return club; }
//     public void setClub(Club club) { this.club = club; }
// }
