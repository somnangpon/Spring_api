package co.istad.spring_api;

import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("api/v1/products")
@Slf4j
public class ProductController {
    @GetMapping
    public void GetAllProduct(){
        log.info("Get All Products.");
    }
    //@ResponseStatus(HttpStatus.CREATED)
    @PostMapping
    public ResponseEntity<?> creatNewProduct(@RequestBody
                                ProductRequest productRequest){
        log.info("Create New Product Succeed.{}",productRequest);
        if(productRequest.price()>1000){
            return new ResponseEntity<>("Price Cannot greater than 10000",HttpStatus.BAD_REQUEST);
        } else if (productRequest.price()<0) {
            return  new ResponseEntity<>("Price Cannot less than zero",HttpStatus.BAD_REQUEST);

        }else return new ResponseEntity<>("Create new product succeed",HttpStatus.CREATED);
    }
    @PutMapping("/{id}")
    public void UpdateProduct(@PathVariable Integer id,@RequestBody ProductRequest productRequest){
        log.info("Update Product by ID:{}", id);
        log.info("Updated Product Data: {}", productRequest);
    }
    @PatchMapping("/{id}")
    public void patchProductByID(@PathVariable Integer id){
        log.info("Update Partially Product by ID:{}",id);
    }
    @DeleteMapping("/{id}")
    public  void deleteProduct(@PathVariable Integer id){
        log.info("Delete Product by ID:{}",id);

         
    }

}
