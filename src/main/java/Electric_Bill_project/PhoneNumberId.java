//package
package Electric_Bill_project;

//Libraries
import java.io.Serializable;
import java.util.Objects;

//class
public class PhoneNumberId implements Serializable 
{
    private String Pnumber;
    private Integer customer;

    public PhoneNumberId(){}

    public PhoneNumberId(String Pnumber, Integer customer) {
        this.Pnumber = Pnumber;
        this.customer = customer;
    }
    
    
    @Override
    public boolean equals(Object o){
        if(this == o) return true;
     
        //كلاسين من نوعين مختلفين او كلاس منهم  فاضي
        if(o == null || getClass() != o.getClass()) return false;
 
        PhoneNumberId that =(PhoneNumberId) o;
        return Objects.equals(Pnumber,that.Pnumber) &&
                Objects.equals(customer, that.customer);
    
    }
    @Override
    public int hashCode(){
        return Objects.hash(Pnumber,customer);
    }
    
    
    
}
