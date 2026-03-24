@Entity
public class Product {
    @Id @GeneratedValue
    public Long id;
    public String name;
    public double price;
}