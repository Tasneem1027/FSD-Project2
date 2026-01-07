package com.main;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Scanner;

import com.dao.*;
import com.entity.*;

public class MainApp {

    static Scanner sc = new Scanner(System.in);

    static Vendordao vendorDao = new Vendordao();
    static Departmentdao departmentDao = new Departmentdao();
    static Employeedao employeeDao = new Employeedao();
    static Invoicedao invoiceDao = new Invoicedao();
    static InvoiceLinedao invoiceLineDao = new InvoiceLinedao();
    static Paymentdao paymentDao = new Paymentdao();
    static AuditLogdao auditLogDao = new AuditLogdao();

    public static void main(String[] args) {

        while (true) {
            System.out.println("\n========== PROCUREPULSE ==========");
            System.out.println("1. Vendor Onboarding");
            System.out.println("2. Create Invoice Draft");
            System.out.println("3. Add Invoice Line");
            System.out.println("4. Submit Invoice");
            System.out.println("5. Approve Invoice");
            System.out.println("6. Reject Invoice");
            System.out.println("7. Cancel Invoice");
            System.out.println("8. Record Payment");
            System.out.println("9. View Invoice by ID");
            System.out.println("10. View Vendor by ID");

            System.out.println("---- DASHBOARD REPORTS ----");
            System.out.println("11. All Vendors");
            System.out.println("12. All Invoices");
            System.out.println("13. Approved Invoices");
            System.out.println("14. Rejected Invoices");
            System.out.println("15. Pending Invoices");
            System.out.println("16. Total Invoice Amount");
            System.out.println("17. Invoices by Vendor");
            System.out.println("18. Payments by Invoice");
            System.out.println("19. Audit Logs");
            System.out.println("20. Invoices by Department");
            System.out.println("21. Overdue Invoices");
            System.out.println("22. Paid Invoices");

            System.out.println("0. Exit");
            System.out.print("Choice: ");

            int ch = sc.nextInt();

            switch (ch) {

                /* ===== USE CASES ===== */
                case 1: vendorOnboard(); break;
                case 2: createInvoiceDraft(); break;
                case 3: addInvoiceLine(); break;
                case 4: submitInvoice(); break;
                case 5: approveInvoice(); break;
                case 6: rejectInvoice(); break;
                case 7: cancelInvoice(); break;
                case 8: recordPayment(); break;
                case 9: viewInvoice(); break;
                case 10: viewVendor(); break;

                /* ===== REPORTS ===== */
                case 11: vendorDao.getAll().forEach(System.out::println); break;
                case 12: invoiceDao.getAll().forEach(System.out::println); break;
                case 13: invoiceDao.getByStatus("APPROVED").forEach(System.out::println); break;
                case 14: invoiceDao.getByStatus("REJECTED").forEach(System.out::println); break;
                case 15: invoiceDao.getByStatus("SUBMITTED").forEach(System.out::println); break;
                case 16: System.out.println("Total Amount = " + invoiceDao.getTotalInvoiceAmount()); break;
                case 17:
                    System.out.print("Vendor ID: ");
                    invoiceDao.getByVendor(sc.nextLong()).forEach(System.out::println);
                    break;
                case 18:
                    System.out.print("Invoice ID: ");
                    paymentDao.getByInvoice(sc.nextLong()).forEach(System.out::println);
                    break;
                case 19: auditLogDao.getAll().forEach(System.out::println); break;
                case 20:
                    System.out.print("Department ID: ");
                    invoiceDao.getByDepartment(sc.nextLong()).forEach(System.out::println);
                    break;
                case 21: invoiceDao.getOverdueInvoices().forEach(System.out::println); break;
                case 22: invoiceDao.getPaidInvoices().forEach(System.out::println); break;

                case 0:
                    System.out.println("Exited ✅");
                    System.exit(0);
                default:
                    System.out.println("Invalid choice ❌");
            }
        }
    }

    /* ================= USE CASE METHODS ================= */

    static void vendorOnboard() {
        Vendor v = new Vendor();
        System.out.print("Vendor Code: ");
        v.setVendorCode(sc.next());
        System.out.print("Name: ");
        v.setName(sc.next());
        System.out.print("GSTIN: ");
        v.setGstin(sc.next());
        v.setStatus("ACTIVE");
        v.setCreatedOn(LocalDate.now());
        vendorDao.save(v);
        log("Vendor", v.getId(), "CREATED");
    }

    static void createInvoiceDraft() {
        Invoice i = new Invoice();
        System.out.print("Invoice No: ");
        i.setInvoiceNo(sc.next());
        System.out.print("Vendor ID: ");
        i.setVendor(vendorDao.getById(sc.nextLong()));
        System.out.print("Department ID: ");
        i.setDepartment(departmentDao.getById(sc.nextLong()));
        System.out.print("Created By (Emp ID): ");
        System.out.print("Amount: ");
        i.setAmount(sc.nextBigDecimal());
        System.out.print("Tax: ");
        i.setTaxAmount(sc.nextBigDecimal());
        i.setInvoiceDate(LocalDate.now());
        i.setDueDate(LocalDate.now().plusDays(30));
        i.setStatus("DRAFT");
        invoiceDao.save(i);
        log("Invoice", i.getId(), "DRAFT_CREATED");
    }

    static void addInvoiceLine() {
        InvoiceLine l = new InvoiceLine();
        System.out.print("Invoice ID: ");
        l.setInvoice(invoiceDao.getById(sc.nextLong()));
        System.out.print("Description: ");
        l.setItemName(sc.next());
        System.out.print("Qty: ");
        l.setQty(sc.nextInt());
        System.out.print("Unit Price: ");
        l.setUnitPrice(sc.nextBigDecimal());
        l.setLineTotal(l.getUnitPrice().multiply(BigDecimal.valueOf(l.getQty())));
    }

    static void submitInvoice() {
        System.out.print("Invoice ID: ");
        Invoice i = invoiceDao.getById(sc.nextLong());
        i.setStatus("SUBMITTED");
        i.setSubmittedOn(LocalDateTime.now());
        invoiceDao.update(i);
        log("Invoice", i.getId(), "SUBMITTED");
    }

    static void approveInvoice() {
        System.out.print("Invoice ID: ");
        Invoice i = invoiceDao.getById(sc.nextLong());
        i.setStatus("APPROVED");
        i.setApprovedOn(LocalDateTime.now());
        System.out.print("Approved By (Emp ID): ");
        invoiceDao.update(i);
        log("Invoice", i.getId(), "APPROVED");
    }

    static void rejectInvoice() {
        System.out.print("Invoice ID: ");
        Invoice i = invoiceDao.getById(sc.nextLong());
        sc.nextLine();
        System.out.print("Reject Reason: ");
        i.setRejectReason(sc.nextLine());
        i.setStatus("REJECTED");
        invoiceDao.update(i);
        log("Invoice", i.getId(), "REJECTED");
    }

    static void cancelInvoice() {
        System.out.print("Invoice ID: ");
        Invoice i = invoiceDao.getById(sc.nextLong());
        i.setStatus("CANCELLED");
        invoiceDao.update(i);
        log("Invoice", i.getId(), "CANCELLED");
    }

    static void recordPayment() {
        Payment p = new Payment();
        System.out.print("Invoice ID: ");
        p.setInvoice(invoiceDao.getById(sc.nextLong()));
        System.out.print("Paid Amount: ");
        p.setPaidAmount(sc.nextBigDecimal());
        p.setPaidOn(LocalDateTime.now());
        System.out.print("Payment Mode: ");
        sc.nextLine();
        p.setMode(sc.nextLine());
        paymentDao.save(p);
        log("Payment", p.getId(), "RECORDED");
    }

    static void viewInvoice() {
        System.out.print("Invoice ID: ");
        System.out.println(invoiceDao.getById(sc.nextLong()));
    }

    static void viewVendor() {
        System.out.print("Vendor ID: ");
        System.out.println(vendorDao.getById(sc.nextLong()));
    }

    static void log(String entity, Long id, String action) {
        AuditLog a = new AuditLog();
        a.setEntityName(entity);
        a.setEntityId(id);
        a.setAction(action);
        a.setActor("SYSTEM"); // Default actor
        a.setAtTime(LocalDateTime.now());
        auditLogDao.save(a);
    }
}