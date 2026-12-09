 package Electric_Bill_project;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import java.math.BigDecimal;
import java.time.LocalDate;
 
 
public class Elictric_projecth {
    public static void main (String[] args){
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("ElectricBillPU");
        EntityManager em = emf.createEntityManager();
        
        try{
            em.getTransaction().begin();
            
            Customer c1 = new Customer("Youssef","Hussein","Zein");
            em.persist(c1);
            
            Phone_number p1 = new Phone_number("01128330957",c1);
            em.persist(p1);
            
            Place place1 = new Place(Place.PropertyType.Residential,"Giza","El Malika","0115",c1);
            em.persist(place1);
            
            Collector col1 = new Collector();
            col1.setFirst_Name("Youssef");
            col1.setLast_Name("Ali");
            col1.setPhone_Number("01120333981");
            em.persist(col1);
            
            Bill b1 = new Bill();
            b1.setCollector_Id(col1);
            b1.setProvider_Name("North Cairo Electricity");
            b1.setStarting_Period(LocalDate.of(2026, 11, 1));
            b1.setEnding_Period(LocalDate.of(2026, 12, 1));
            b1.setEAmount(new BigDecimal("250.50"));
            b1.setUnit_Cost(new BigDecimal("1.50"));
            b1.setCustomer(c1);
            em.persist(b1);
            
            em.getTransaction().commit();
            System.out.println("=== ALL 5 Entities Saved Successfully ===");
         
           /* em.clear();
            Customer fetched = em.find(Customer.class, c1.getCustomer_id())
            System.out.println("Fetched Customer: " + fetched.getFname());
            System.out.println("Phones Count: " + fetched.getPhoneNumbers().size());
            System.out.println("Places Count: " + fetched.getPlaces().size());
         */
                 }
        catch(Exception e) {
            if(em.getTransaction().isActive()){
                em.getTransaction().rollback();
            }
            e.printStackTrace();
                
        }
        finally {
               em.close();
              emf.close();
        }
    }
}