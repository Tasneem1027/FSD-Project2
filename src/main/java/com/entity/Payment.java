package com.entity;

import javax.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "payments")
public class Payment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "invoice_id", nullable = false)
    private Invoice invoice;

    @Column(name = "paid_amount", nullable = false)
    private BigDecimal paidAmount;

    @Column(name = "paid_on", nullable = false)
    private LocalDateTime paidOn;

    @Column(nullable = false)
    private String mode;

    @Column(name = "reference_no")
    private String referenceNo;

    public Payment() {}

    public Payment(Invoice invoice, BigDecimal paidAmount, LocalDateTime paidOn, String mode, String referenceNo) {
        this.invoice = invoice;
        this.paidAmount = paidAmount;
        this.paidOn = paidOn;
        this.mode = mode;
        this.referenceNo = referenceNo;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Invoice getInvoice() { return invoice; }
    public void setInvoice(Invoice invoice) { this.invoice = invoice; }

    public BigDecimal getPaidAmount() { return paidAmount; }
    public void setPaidAmount(BigDecimal paidAmount) { this.paidAmount = paidAmount; }

    public LocalDateTime getPaidOn() { return paidOn; }
    public void setPaidOn(LocalDateTime paidOn) { this.paidOn = paidOn; }

    public String getMode() { return mode; }
    public void setMode(String mode) { this.mode = mode; }

    public String getReferenceNo() { return referenceNo; }
    public void setReferenceNo(String referenceNo) { this.referenceNo = referenceNo; }
}