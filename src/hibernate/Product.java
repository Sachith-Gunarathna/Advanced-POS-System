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
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private int id;

    @Column(name = "name", length = 50, nullable = false)
    private String name;

    @Column(name = "code", length = 45, nullable = false)
    private String code;

    @Column(name = "barcode", length = 45, nullable = false)
    private String barcode;

    @Column(name = "uom", nullable = false)
    private int uom;

    @Column(name = "description", nullable = false)
    private String description;

    @Column(name = "cost", nullable = false)
    private double cost;

    @Column(name = "markup", nullable = false)
    private int markup;

    @Column(name = "sale_price", nullable = false)
    private double sale_price;

    @Column(name = "created_at", nullable = false)
    private Date created_at;

    @Column(name = "updated_at", nullable = false)
    private Date updated_at;

    @ManyToOne
    @JoinColumn(name = "active_status_id")
    private ActiveStatus active_status;

    @ManyToOne
    @JoinColumn(name = "group_product_id")
    private GroupProduct group_product;

    @Enumerated(EnumType.STRING)
    @Column(name = "include_tax", nullable = false)
    private Include_tax include_tax;

    @Enumerated(EnumType.STRING)
    @Column(name = "changable_price", nullable = false)
    private Changable_price changable_price;

    @Enumerated(EnumType.STRING)
    @Column(name = "default_qty", nullable = false)
    private Default_qty default_qty;

    public enum Include_tax {
        YES, NO
    }

    public enum Changable_price {
        YES, NO
    }

    public enum Default_qty {
        YES, NO
    }

    public Product() {
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getBarcode() {
        return barcode;
    }

    public void setBarcode(String barcode) {
        this.barcode = barcode;
    }

    public int getUom() {
        return uom;
    }

    public void setUom(int uom) {
        this.uom = uom;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public double getCost() {
        return cost;
    }

    public void setCost(double cost) {
        this.cost = cost;
    }

    public int getMarkup() {
        return markup;
    }

    public void setMarkup(int markup) {
        this.markup = markup;
    }

    public double getSale_price() {
        return sale_price;
    }

    public void setSale_price(double sale_price) {
        this.sale_price = sale_price;
    }

    public Date getCreated_at() {
        return created_at;
    }

    public void setCreated_at(Date created_at) {
        this.created_at = created_at;
    }

    public Date getUpdated_at() {
        return updated_at;
    }

    public void setUpdated_at(Date updated_at) {
        this.updated_at = updated_at;
    }

    public ActiveStatus getActive_status() {
        return active_status;
    }

    public void setActive_status(ActiveStatus active_status) {
        this.active_status = active_status;
    }

    public GroupProduct getGroup_product() {
        return group_product;
    }

    public void setGroup_product(GroupProduct group_product) {
        this.group_product = group_product;
    }

    public Include_tax getInclude_tax() {
        return include_tax;
    }

    public void setInclude_tax(Include_tax include_tax) {
        this.include_tax = include_tax;
    }

    public Changable_price getChangable_price() {
        return changable_price;
    }

    public void setChangable_price(Changable_price changable_price) {
        this.changable_price = changable_price;
    }

    public Default_qty getDefault_qty() {
        return default_qty;
    }

    public void setDefault_qty(Default_qty default_qty) {
        this.default_qty = default_qty;
    }
}
