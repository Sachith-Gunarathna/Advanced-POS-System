package model;

import java.time.LocalDateTime;
import java.util.Date;

public class ProfitMarginDTO {

    private String productCode;
    private String productName;
    private int invoiceNumber;
    private LocalDateTime saleDate;
    private int quantity;
    private double salePrice;
    private double costPrice;
    private double discount;
    private double ourPrice;
    private double profit;
    private double marginPercent;
    private double totalRevenue;
    private double totalCost;

    public ProfitMarginDTO() {
    }

    public ProfitMarginDTO(String productCode, String productName, int invoiceNumber,
            LocalDateTime saleDate, int quantity, double salePrice, double costPrice, double ourPrice,
            double discount) {
        this.productCode = productCode;
        this.productName = productName;
        this.invoiceNumber = invoiceNumber;
        this.saleDate = saleDate;
        this.quantity = quantity;
        this.salePrice = salePrice;
        this.costPrice = costPrice;
        this.ourPrice = ourPrice;
        this.discount = discount;
        calculateProfitAndMargin();
    }

    private void calculateProfitAndMargin() {
        if (ourPrice != 0) {
            salePrice = ourPrice;
        }
        
        double revenue = (salePrice - discount) * quantity;
        double cost = costPrice * quantity;
        this.profit = revenue - cost;
        this.marginPercent = (profit / revenue) * 100;
        this.totalRevenue = revenue;
        this.totalCost = cost;
    }

    public String getProductCode() {
        return productCode;
    }

    public void setProductCode(String productCode) {
        this.productCode = productCode;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public int getInvoiceNumber() {
        return invoiceNumber;
    }

    public void setInvoiceNumber(int invoiceNumber) {
        this.invoiceNumber = invoiceNumber;
    }

    public LocalDateTime getSaleDate() {
        return saleDate;
    }

    public void setSaleDate(LocalDateTime saleDate) {
        this.saleDate = saleDate;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
        calculateProfitAndMargin();
    }

    public double getSalePrice() {
        return salePrice;
    }

    public void setSalePrice(double salePrice) {
        this.salePrice = salePrice;
        calculateProfitAndMargin();
    }

    public double getCostPrice() {
        return costPrice;
    }

    public void setCostPrice(double costPrice) {
        this.costPrice = costPrice;
        calculateProfitAndMargin();
    }

    public double getDiscount() {
        return discount;
    }

    public void setDiscount(double discount) {
        this.discount = discount;
        calculateProfitAndMargin();
    }

    public double getProfit() {
        return profit;
    }

    public double getMarginPercent() {
        return marginPercent;
    }

    public double getTotalRevenue() {
        return totalRevenue;
    }

    public double getTotalCost() {
        return totalCost;
    }

    public double getOurPrice() {
        return ourPrice;
    }

    public void setOurPrice(double ourPrice) {
        this.ourPrice = ourPrice;
    }
}
