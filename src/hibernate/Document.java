package hibernate;

import java.util.Date;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

@Entity
@Table(name = "product")
public class Document {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private int id;

    @Column(name = "number", nullable = false)
    private int number;

    @Enumerated(EnumType.STRING)
    @Column(name = "paid", nullable = false)
    private Paid_status paid_statuc_id;

    @Column(name = "external_document", nullable = false)
    private int external_document;

    @Column(name = "date", nullable = false)
    private Date date;

    @Column(name = "due_date", nullable = false)
    private Date due_date;

    @Column(name = "stock_date", nullable = false)
    private Date stock_date;

    @Column(name = "internal_note", nullable = false)
    private String internal_note;

    @Column(name = "note", nullable = false)
    private String note;

    @ManyToOne
    @JoinColumn(name = "document_type_id")
    private DocumentType document_type_id;

    @ManyToOne
    @JoinColumn(name = "product_id")
    private Product product_id;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user_id;

    @ManyToOne
    @JoinColumn(name = "document_item_payment_id")
    private DocumentItemPayment document_item_payment_id;

    public enum Paid_status {
        YES, NO
    }

    public Document() {
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getNumber() {
        return number;
    }

    public void setNumber(int number) {
        this.number = number;
    }

    public Paid_status getPaid_statuc_id() {
        return paid_statuc_id;
    }

    public void setPaid_statuc_id(Paid_status paid_statuc_id) {
        this.paid_statuc_id = paid_statuc_id;
    }

    public int getExternal_document() {
        return external_document;
    }

    public void setExternal_document(int external_document) {
        this.external_document = external_document;
    }

    public Date getDate() {
        return date;
    }

    public void setDate(Date date) {
        this.date = date;
    }

    public Date getDue_date() {
        return due_date;
    }

    public void setDue_date(Date due_date) {
        this.due_date = due_date;
    }

    public Date getStock_date() {
        return stock_date;
    }

    public void setStock_date(Date stock_date) {
        this.stock_date = stock_date;
    }

    public String getInternal_note() {
        return internal_note;
    }

    public void setInternal_note(String internal_note) {
        this.internal_note = internal_note;
    }

    public String getNote() {
        return note;
    }

    public void setNote(String note) {
        this.note = note;
    }

    public DocumentType getDocument_type_id() {
        return document_type_id;
    }

    public void setDocument_type_id(DocumentType document_type_id) {
        this.document_type_id = document_type_id;
    }

    public Product getProduct_id() {
        return product_id;
    }

    public void setProduct_id(Product product_id) {
        this.product_id = product_id;
    }

    public User getUser_id() {
        return user_id;
    }

    public void setUser_id(User user_id) {
        this.user_id = user_id;
    }

    public DocumentItemPayment getDocument_item_payment_id() {
        return document_item_payment_id;
    }

    public void setDocument_item_payment_id(DocumentItemPayment document_item_payment_id) {
        this.document_item_payment_id = document_item_payment_id;
    }

}
