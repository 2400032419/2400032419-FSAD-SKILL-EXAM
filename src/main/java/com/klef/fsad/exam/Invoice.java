package com.klef.fsad.exam;

import javax.persistence.*;
import java.time.LocalDate;

/**
 * Invoice Entity Class
 * Mapped to the "invoices" table in the "fsadexam" database.
 *
 * Properties:
 *   - id        : Auto-generated primary key
 *   - name      : Invoice / client name
 *   - invoiceDate : Date of the invoice
 *   - status    : Current status (e.g., PENDING, PAID, CANCELLED)
 *   - amount    : Invoice amount
 *   - description : Optional description / notes
 *   - customerEmail : Customer's email address
 */
@Entity
@Table(name = "invoices")
public class Invoice {

    // ─────────────────────────────────────────────────────────────
    // Fields
    // ─────────────────────────────────────────────────────────────

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "invoice_id")
    private int id;

    @Column(name = "invoice_name", nullable = false, length = 100)
    private String name;

    @Column(name = "invoice_date", nullable = false)
    private LocalDate invoiceDate;

    @Column(name = "status", nullable = false, length = 20)
    private String status;           // e.g., PENDING | PAID | CANCELLED

    @Column(name = "amount", nullable = false)
    private double amount;

    @Column(name = "description", length = 255)
    private String description;

    @Column(name = "customer_email", length = 100)
    private String customerEmail;

    // ─────────────────────────────────────────────────────────────
    // Constructors
    // ─────────────────────────────────────────────────────────────

    /** No-arg constructor required by Hibernate */
    public Invoice() {}

    /** Convenience constructor for inserting records */
    public Invoice(String name, LocalDate invoiceDate, String status,
                   double amount, String description, String customerEmail) {
        this.name          = name;
        this.invoiceDate   = invoiceDate;
        this.status        = status;
        this.amount        = amount;
        this.description   = description;
        this.customerEmail = customerEmail;
    }

    // ─────────────────────────────────────────────────────────────
    // Getters & Setters
    // ─────────────────────────────────────────────────────────────

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public LocalDate getInvoiceDate() { return invoiceDate; }
    public void setInvoiceDate(LocalDate invoiceDate) { this.invoiceDate = invoiceDate; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public double getAmount() { return amount; }
    public void setAmount(double amount) { this.amount = amount; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getCustomerEmail() { return customerEmail; }
    public void setCustomerEmail(String customerEmail) { this.customerEmail = customerEmail; }

    // ─────────────────────────────────────────────────────────────
    // toString
    // ─────────────────────────────────────────────────────────────

    @Override
    public String toString() {
        return "Invoice {" +
               "  id="             + id             +
               ", name='"          + name           + '\'' +
               ", invoiceDate="    + invoiceDate    +
               ", status='"        + status         + '\'' +
               ", amount="         + amount         +
               ", description='"   + description    + '\'' +
               ", customerEmail='" + customerEmail  + '\'' +
               " }";
    }
}
