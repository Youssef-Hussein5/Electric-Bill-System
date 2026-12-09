package Electric_Bill_project;

import jakarta.persistence.*;
import org.hibernate.annotations.Check;
import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;

@Entity
public class Place {
    
    public enum PropertyType{
    Residential, 
    Commercial
    }   
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer Place_Id;

@Enumerated(EnumType.STRING)
@Column(nullable = false,length = 20)
@Check(constraints = "property_type In('Residential','Commercial')")
    private PropertyType Property_Type;

@Column(nullable = false,length = 30)
private String City;

@Column(nullable = false,length = 30)
private String Street_Name;

@Column(nullable = false,length = 20 )
private String Postal_Code;

    public Place() {
    }

    public Place(PropertyType Property_Type, String City, String Street_Name, String Postal_Code, Customer customer) {
        this.Property_Type = Property_Type;
        this.City = City;
        this.Street_Name = Street_Name;
        this.Postal_Code = Postal_Code;
        this.customer = customer;
    }
 




@ManyToOne
@JoinColumn(name="Customer_id",nullable = false)
@OnDelete(action=OnDeleteAction.CASCADE)
private Customer customer;

    public Integer getPlace_Id() {
        return Place_Id;
    }

    public void setPlace_Id(Integer Place_Id) {
        this.Place_Id = Place_Id;
    }

    public PropertyType getProperty_Type() {
        return Property_Type;
    }

    public void setProperty_Type(PropertyType Property_Type) {
        this.Property_Type = Property_Type;
    }

    public String getCity() {
        return City;
    }

    public void setCity(String City) {
        this.City = City;
    }

    public String getStreet_Name() {
        return Street_Name;
    }

    public void setStreet_Name(String Street_Name) {
        this.Street_Name = Street_Name;
    }

    public String getPostal_Code() {
        return Postal_Code;
    }

    public void setPostal_Code(String Postal_Code) {
        this.Postal_Code = Postal_Code;
    }

    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }
}
