package model;

import java.math.BigDecimal;
import java.time.LocalDate;

public class Bill {
    private int billId, serviceId, customerId;
    private BigDecimal amount;
    private String paymentStatus;
    private LocalDate billDate;

    public Bill() {}
    public Bill(int id,int serviceId,int customerId,BigDecimal amount,String status,LocalDate date){
        this.billId=id;this.serviceId=serviceId;this.customerId=customerId;this.amount=amount;
        this.paymentStatus=status;this.billDate=date;
    }
    public int getBillId(){return billId;} public void setBillId(int v){billId=v;}
    public int getServiceId(){return serviceId;} public void setServiceId(int v){serviceId=v;}
    public int getCustomerId(){return customerId;} public void setCustomerId(int v){customerId=v;}
    public BigDecimal getAmount(){return amount;} public void setAmount(BigDecimal v){amount=v;}
    public String getPaymentStatus(){return paymentStatus;} public void setPaymentStatus(String v){paymentStatus=v;}
    public LocalDate getBillDate(){return billDate;} public void setBillDate(LocalDate v){billDate=v;}
}
