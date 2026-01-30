package model;

import hibernate.StockControl;

public class InvoiceItem {
    
    private String product_name;
    private int qty;
    private double selling_price;
    private double discout;
    private String comment;
    private double change_price;
    private double tax_price;
    private StockControl stockId;
    private int product_weight;
    private int product_id;

    public String getProduct_name() {
        return product_name;
    }

    public void setProduct_name(String product_name) {
        this.product_name = product_name;
    }

    public int getQty() {
        return qty;
    }

    public void setQty(int qty) {
        this.qty = qty;
    }

    public double getSelling_price() {
        return selling_price;
    }

    public void setSelling_price(double selling_price) {
        this.selling_price = selling_price;
    }

    public double getDiscout() {
        return discout;
    }

    public void setDiscout(double discout) {
        this.discout = discout;
    }

    public String getComment() {
        return comment;
    }

    public void setComment(String comment) {
        this.comment = comment;
    }

    public double getChange_price() {
        return change_price;
    }

    public void setChange_price(double change_price) {
        this.change_price = change_price;
    }

    public double getTax_price() {
        return tax_price;
    }

    public void setTax_price(double tax_price) {
        this.tax_price = tax_price;
    }

    public StockControl getStockId() {
        return stockId;
    }

    public void setStockId(StockControl stockId) {
        this.stockId = stockId;
    }

    public int getProduct_weight() {
        return product_weight;
    }

    public void setProduct_weight(int product_weight) {
        this.product_weight = product_weight;
    }

    public int getProduct_id() {
        return product_id;
    }

    public void setProduct_id(int product_id) {
        this.product_id = product_id;
    }
    
    
}
