@RestController
@RequestMapping("/products")
public class ProductController {

    @Autowired ProductRepo repo;

    @GetMapping
    public List<Product> getAll() {
        return repo.findAll();
    }

    @PostMapping
    public Product add(@RequestBody Product p) {
        return repo.save(p);
    }
}