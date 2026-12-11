package Electric_Bill_project;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;


@Entity
@Table(name="Collector",
uniqueConstraints={
        @UniqueConstraint(name = "uk_Collector_Phone_n",columnNames={"Phone_Number"})
                  }
)
     

public class Collector {
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private long Collector_id;
    
    @Column(nullable=false,length=11)
    private String Phone_Number;
    
    @Column(nullable=false,length=120)
    private String First_Name;
    
    @Column(nullable=false,length=120)
    private String Last_Name;
    
   @OneToMany(mappedBy = "Collector_Id")
private List<Bill> Bills = new ArrayList<>();
    

  
   public Collector(){}
   

    public String getFirst_Name() {
        return First_Name;
    }

    public void setFirst_Name(String First_Name) {
        this.First_Name = First_Name;
    }
    

    public String getPhone_Number() {
        return Phone_Number;
    }

    public void setPhone_Number(String Phone_Number) {
        if( Phone_Number.length()!=11)
        {
            throw new IllegalArgumentException(" this is not a phone number!!");  //Exception
        }
        this.Phone_Number = Phone_Number;
    }
   
    public long getCollector_id() {
        return Collector_id;
    }

    public void setCollector_id(int Collector_id) {
        this.Collector_id = Collector_id;
    }
    
    public String getLast_Name() {
        return Last_Name;
    }

    public void setLast_Name(String Last_Name) {
        this.Last_Name = Last_Name;
    }

    public List<Bill> getBills() {
        return Bills;
    }

    public void setBills(List<Bill> Bills) {
        this.Bills = Bills;
    }
    
    
}
