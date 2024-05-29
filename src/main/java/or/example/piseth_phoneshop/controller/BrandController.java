package or.example.piseth_phoneshop.controller;

import io.swagger.v3.oas.annotations.Operation;
import or.example.piseth_phoneshop.entity.Brand;
import or.example.piseth_phoneshop.DAO.BrandRequestDAO;
import or.example.piseth_phoneshop.service.BrandService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/brands")
public class BrandController {
    private final BrandService brandService;
    public BrandController(BrandService brandService) {
        this.brandService = brandService;
    }

    @PostMapping("/create")
    @Operation(summary = "create a new brand")
    public ResponseEntity<?> createBrand(@RequestBody BrandRequestDAO brandRequest ){
        Brand brand = new Brand();
        brand.setBrandName(brandRequest.getBrandName());
        brandService.createBrand(brand);
        return new ResponseEntity<>(HttpStatus.OK);
    }

    @GetMapping("{id}")
    @Operation(summary = "Get Brand by ID")
    public ResponseEntity<?> getBrandByID(@PathVariable("id") Integer brandId){
        brandService.getBrandById(brandId);
        return new ResponseEntity<>(HttpStatus.OK);
    }
}
