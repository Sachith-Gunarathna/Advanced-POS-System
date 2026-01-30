package hibernate;

import java.time.LocalDateTime;
import javax.persistence.Column;
import javax.persistence.Convert;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;
import model.LocalDateTimeConverter;

@Entity
@Table(name = "invoice")
public class Invoices {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private int id;

    @Column(name = "recipt_number", nullable = false)
    private int recipt_number;

    @Column(name = "issue_date_time", nullable = false)
    @Convert(converter = LocalDateTimeConverter.class)
    private LocalDateTime issues_date_time;

    @Column(name = "item_count", nullable = false)
    private int item_count;

    @Column(name = "subtotal", nullable = false)
    private Double subtotal;

    @Column(name = "total", nullable = false)
    private Double total_price;

    @Column(name = "balance", nullable = false)
    private Double balance;

    @Column(name = "total_tax_price", nullable = false)
    private Double total_tax_price;

    @Column(name = "due_price", nullable = false)
    private Double due_price;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user_id;

    @ManyToOne
    @JoinColumn(name = "payment_method_id")
    private PaymentMethod payment_method_id;

    @ManyToOne
    @JoinColumn(name = "admin_id")
    private Admin admin;
    
    public Invoices() {
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getRecipt_number() {
        return recipt_number;
    }

    public void setRecipt_number(int recipt_number) {
        this.recipt_number = recipt_number;
    }

    public LocalDateTime getIssues_date_time() {
        return issues_date_time;
    }

    public void setIssues_date_time(LocalDateTime issues_date_time) {
        this.issues_date_time = issues_date_time;
    }

    public int getItem_count() {
        return item_count;
    }

    public void setItem_count(int item_count) {
        this.item_count = item_count;
    }

    public Double getTotal_price() {
        return total_price;
    }

    public void setTotal_price(Double total_price) {
        this.total_price = total_price;
    }

    public Double getBalance() {
        return balance;
    }

    public void setBalance(Double balance) {
        this.balance = balance;
    }

    public Double getDue_price() {
        return due_price;
    }

    public void setDue_price(Double due_price) {
        this.due_price = due_price;
    }

    public User getUser_id() {
        return user_id;
    }

    public void setUser_id(User user_id) {
        this.user_id = user_id;
    }

    public Double getSubtotal() {
        return subtotal;
    }

    public void setSubtotal(Double subtotal) {
        this.subtotal = subtotal;
    }

    public Double getTotal_tax_price() {
        return total_tax_price;
    }

    public void setTotal_tax_price(Double total_tax_price) {
        this.total_tax_price = total_tax_price;
    }

    public PaymentMethod getPayment_method_id() {
        return payment_method_id;
    }

    public void setPayment_method_id(PaymentMethod payment_method_id) {
        this.payment_method_id = payment_method_id;
    }

    public Admin getAdmin() {
        return admin;
    }

    public void setAdmin(Admin admin) {
        this.admin = admin;
    }

}
