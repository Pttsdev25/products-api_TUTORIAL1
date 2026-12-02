package uk.ac.westminster.products_api;

import org.springframework.stereotype.Service;
import uk.ac.westminster.products_api.repository.ProductRepository;

import java.util.ArrayList;
import java.util.List;

@Service
public class ProductService {
    private final ProductRepository repository;

    public ProductService(ProductRepository repository) {
        this.repository = repository;
    }


    public List<Product> getAllProducts(){
        return repository.findAll();
    }

    public Product addProduct(Product product){
        return repository.save(product);
    }

    public Product getProductById(Long id) {
        return repository.findById(id).orElseThrow(() -> new ProductNotFoundException(id));
    }


    public void deleteProduct(Long id){
        getProductById(id);
        repository.delete(id);
    }

    public List<Product> findByName(String name){
       return repository.findAll().stream().filter(p->p.getName().contains(name)).toList();
    }

    public List<String> getAllSummaries(){
        List <String> summaries= new ArrayList<>();
        for(Product p: repository.findAll()) {
            //for each Product called p, in product list
            summaries.add(p.getSummary());
            //p.applyDiscount(0.10);- doesnt compile, p of Product type doesn't have applyDiscount() method
            // if (p instanceof Discountable d {d.applyDiscount(0.10);} - compiles because, it checks the object referring p implements,
            // discountable interface. by creating a variable d of discountable, it called discount method
        }
        return  summaries;
    }
}
