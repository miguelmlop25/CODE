package com.miguel_monroy.ejercicios_ciclos.model;

import java.math.BigDecimal;
import java.text.NumberFormat;
import java.util.Locale;

public class Record {
    private String item;
    private BigDecimal revenue;
    private BigDecimal cost;

    public Record(String item, BigDecimal revenue, BigDecimal cost) {
        this.item = item;
        this.revenue = revenue;
        this.cost = cost;
    }

    public String getItem() {
        return item;
    }

    public void setItem(String item) {
        this.item = item;
    }

    public BigDecimal getRevenue() {
        return revenue;
    }

    public void setRevenue(BigDecimal revenue) {
        this.revenue = revenue;
    }

    public BigDecimal getCost() {
        return cost;
    }

    public void setCost(BigDecimal cost) {
        this.cost = cost;
    }

    // Método para calcular la ganancia
    public BigDecimal getProfit() {
        return revenue.subtract(cost);
    }

    // Métodos para formatear en moneda mexicana
    public String getRevenueFormatted() {
        return formatCurrency(revenue);
    }

    public String getCostFormatted() {
        return formatCurrency(cost);
    }

    public String getProfitFormatted() {
        return formatCurrency(getProfit());
    }

    private String formatCurrency(BigDecimal amount) {
        NumberFormat currencyFormat = NumberFormat.getCurrencyInstance(new Locale("es", "MX"));
        return currencyFormat.format(amount);
    }
}