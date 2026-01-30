package hibernate;

import java.util.Date;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

@Entity
@Table(name = "invoice_items")
public class InvoiceItems {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private int id;

    @Column(name = "created_at", nullable = false)
    private Date created_at;

    @ManyToOne
    @JoinColumn(name = "invoice_id")
    private Invoices invoice_id;

    @ManyToOne
    @JoinColumn(name = "product_id")
    private Product product_id;

    @Column(name = "our_price", nullable = false)
    private Double our_price;

    @Column(name = "discount_price", nullable = false)
    private Double discount_price;

    @Column(name = "qty", nullable = false)
    private int qty;

    @Column(name = "comment", nullable = false)
    private String comment;
    
     @Column(name = "total", nullable = false)
    private Double total;

    public InvoiceItems() {
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Date getCreated_at() {
        return created_at;
    }

    public void setCreated_at(Date created_at) {
        this.created_at = created_at;
    }

    public Invoices getInvoice_id() {
        return invoice_id;
    }

    public void setInvoice_id(Invoices invoice_id) {
        this.invoice_id = invoice_id;
    }

    public Product getProduct_id() {
        return product_id;
    }

    public void setProduct_id(Product product_id) {
        this.product_id = product_id;
    }

    public Double getOur_price() {
        return our_price;
    }

    public void setOur_price(Double our_price) {
        this.our_price = our_price;
    }

    public Double getDiscount_price() {
        return discount_price;
    }

    public void setDiscount_price(Double discount_price) {
        this.discount_price = discount_price;
    }

    public int getQty() {
        return qty;
    }

    public void setQty(int qty) {
        this.qty = qty;
    }

    public String getComment() {
        return comment;
    }

    public void setComment(String comment) {
        this.comment = comment;
    }

    public Double getTotal() {
        return total;
    }

    public void setTotal(Double total) {
        this.total = total;
    }

}
