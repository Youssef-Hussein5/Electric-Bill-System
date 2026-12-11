package Electric_Bill_project;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
public class Bill {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer Bill_number;

    @Column(precision = 10, scale = 3, nullable = false)
    private BigDecimal Unit_Cost;

    @Column( nullable = false)
    private BigDecimal EAmount;

    @Column( length = 40, nullable = false)
    private String Provider_Name;

    @Column(nullable = false)
    private LocalDate Starting_Period;

    @Column(name = "Ending_Period", nullable = false)
    private LocalDate Ending_Period = LocalDate.now();
    
    @ManyToOne
    @JoinColumn(name = "collector_id",nullable = false)
    private Collector Collector_Id;    //collector relation
    
    @ManyToOne
    @JoinColumn(name = "customer_id",nullable = false)
    private Customer customer;       //customer relation
    /*
    @ManyToOne
    @JoinColumn(nullable = false)
    private Meter Meter_Id;             //meter relation (dont forget make st and get)
    */
    
    
    public Bill() {}            //constractor
    

    public Integer getBill_number() {
        return Bill_number;
    }                                                               // bil number

    public void setBill_number(Integer Bill_number) {
        this.Bill_number = Bill_number;
    }

    public BigDecimal getUnit_Cost() {
        return Unit_Cost;
    }                                                                   //unit cost

    public void setUnit_Cost(BigDecimal Unit_Cost) {
        if (Unit_Cost == null || Unit_Cost.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Unit cost can't be negative number");
        }
        this.Unit_Cost = Unit_Cost;
    }

    public BigDecimal getEAmount() {
        return EAmount;
    }                                                                   //Eamount

    public void setEAmount(BigDecimal EAmount) {
        if (EAmount == null || EAmount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("EAmount can't be negative number");
        }
        this.EAmount = EAmount;
    }

    public String getProvider_Name() {
        return Provider_Name;
    }
                                                                        //provider name
    public void setProvider_Name(String Provider_Name) {
        this.Provider_Name = Provider_Name;
    }

    public LocalDate getStarting_Period() {
        return Starting_Period;
    }
                                                                            //start period
    public void setStarting_Period(LocalDate Starting_Period) {
        this.Starting_Period = Starting_Period;
    }

    public LocalDate getEnding_Period() {
        return Ending_Period;
    }
                                                                    //end priod
    public void setEnding_Period(LocalDate Ending_Period) {
        this.Ending_Period = (Ending_Period != null) ? Ending_Period : LocalDate.now();
    }
    
    public Collector getCollector_Id() {
        return Collector_Id;
    }
                                                                //collector
    public void setCollector_Id(Collector Collector_Id) {
        this.Collector_Id = Collector_Id;
    }                                                   

    public Customer getCustomer() {
        return customer;
    }                                                   // customer

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }
    
    
}
