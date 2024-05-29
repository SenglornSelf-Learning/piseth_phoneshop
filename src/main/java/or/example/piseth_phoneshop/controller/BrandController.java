package or.example.piseth_phoneshop.controller;

import or.example.piseth_phoneshop.entity.brand.Brand;
import or.example.piseth_phoneshop.entity.brand.BrandRequest;
import or.example.piseth_phoneshop.service.BrandService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/brands")
public class BrandController {
    private final BrandService brandService;

    public BrandController(BrandService brandService) {
        this.brandService = brandService;
    }

    @PostMapping("/create")
    public ResponseEntity<?> createBrand(@RequestBody BrandRequest brandRequest ){
        Brand brand = new Brand();
        brand.setBrandName(brandRequest.getBrandName());
        brandService.createBrand(brand);
        return new ResponseEntity<>(HttpStatus.OK);
    }
}
