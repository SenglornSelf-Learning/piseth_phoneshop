package or.example.piseth_phoneshop.controller;

import io.swagger.v3.oas.annotations.Operation;
import or.example.piseth_phoneshop.entity.Brand;
import or.example.piseth_phoneshop.dto.BrandDTO;
import or.example.piseth_phoneshop.request.BrandRequest;
import or.example.piseth_phoneshop.response.ApiBaseResponse;
import or.example.piseth_phoneshop.service.BrandService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/brands")
public class BrandController {
    private final BrandService brandService;
    public BrandController(BrandService brandService) {
        this.brandService = brandService;
    }

//    @PostMapping("/create")
//    @Operation(summary = "create a new brand")
//    public ResponseEntity<?> createBrand(@RequestBody BrandDTO brandDAO ){
//        Brand brand = new Brand();
//        brand.setBrandName(brandDAO.getBrandName());
//        brandService.createBrand(brand);
//        return new ResponseEntity<>(HttpStatus.OK);
//    }

    @PostMapping("/create")
    @Operation(summary = "create a new brand with brand request")
    public ResponseEntity<?> createBrand(@RequestBody BrandRequest brandRequest){
        BrandDTO dataBrandDTO = brandService.insertBrand(brandRequest);
        ApiBaseResponse<BrandDTO> response = ApiBaseResponse.<BrandDTO>builder()
                .time(LocalDateTime.now())
                .message("Successful insert new brand!!")
                .status(HttpStatus.OK)
                .data(dataBrandDTO)
                .build();
        return ResponseEntity.ok(response);
    }

    @GetMapping("/list")
    @Operation(summary = "Get all Brands")
    public ResponseEntity<?> getAllBrand(){
        List<BrandDTO> dataBrandDTO = brandService.getAllBrand();
        ApiBaseResponse<List<BrandDTO>> response = ApiBaseResponse.<List<BrandDTO>>builder()
                .time(LocalDateTime.now())
                .message("Successful fetch all brand")
                .status(HttpStatus.OK)
                .data(dataBrandDTO)
                .build();
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get Brand by ID")
    public ResponseEntity<?> getBrandByID(@PathVariable Integer id){
        BrandDTO dataBrandDTO = brandService.getBrandById(id);
        ApiBaseResponse<BrandDTO> response = ApiBaseResponse.<BrandDTO>builder()
                .time(LocalDateTime.now())
                .message("Successful fetch data")
                .status(HttpStatus.OK)
                .data(dataBrandDTO)
                .build();
        return ResponseEntity.ok(response);
    }
}
