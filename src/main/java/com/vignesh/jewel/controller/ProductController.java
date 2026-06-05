package com.vignesh.jewel.controller;

import com.vignesh.jewel.model.Product;
import com.vignesh.jewel.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import com.vignesh.jewel.model.ProductMedia;
import com.vignesh.jewel.repository.ProductMediaRepository;

@Controller
public class ProductController {

    @Autowired
    private ProductService service;

    @Autowired
    private ProductMediaRepository mediaRepository;

    @GetMapping("/add-product")
    public String showForm(Model model) {
        model.addAttribute("product", new Product());
        return "add-product";
    }

    @PostMapping("/save-product")
    public String saveProduct(
            @ModelAttribute Product product,
            @RequestParam("mediaFiles") MultipartFile[] files
    ) {

        try {

            String uploadDir = "uploads/";

            String mainMedia = null;
            boolean imageFound = false;

            for (MultipartFile file : files) {

                if (file.isEmpty()) {
                    continue;
                }

                String fileName = file.getOriginalFilename();

                Path path = Paths.get(uploadDir + fileName);

                Files.createDirectories(path.getParent());

                Files.write(path, file.getBytes());

                if (file.getContentType().startsWith("image")) {

                    if (!imageFound) {

                        mainMedia = fileName;
                        imageFound = true;
                    }

                } else if (mainMedia == null) {

                    // Only use video if no image found yet
                    mainMedia = fileName;
                }
            }

            product.setImage(mainMedia);

            service.saveProduct(product);
            for (MultipartFile file : files) {

                if (file.isEmpty()) {
                    continue;
                }

                ProductMedia media = new ProductMedia();

                media.setFileName(file.getOriginalFilename());

                if (file.getContentType().startsWith("image")) {
                    media.setMediaType("IMAGE");
                } else {
                    media.setMediaType("VIDEO");
                }

                media.setProduct(product);

                mediaRepository.save(media);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return "redirect:/products";
    }
    @GetMapping("/products")
    public String products(
            @RequestParam(required = false) String keyword,
            Model model) {

        if (keyword != null && !keyword.isEmpty()) {

            model.addAttribute(
                    "products",
                    service.searchProducts(keyword)
            );

        } else {

            model.addAttribute(
                    "products",
                    service.getAllProducts()
            );
        }

        return "products";
    }
    @GetMapping("/delete/{id}")
    public String deleteProduct(@PathVariable Long id) {

        service.deleteProduct(id);

        return "redirect:/products";
    }
    @GetMapping("/edit/{id}")
    public String editProduct(
            @PathVariable Long id,
            Model model) {

        Product product =
                service.getProductById(id);

        model.addAttribute("product", product);

        model.addAttribute(
                "mediaList",
                product.getMediaList()
        );

        return "edit-product";
    }
    @GetMapping("/product/{id}")
    public String productDetails(
            @PathVariable Long id,
            Model model) {

        Product product =
                service.getProductById(id);

        model.addAttribute("product", product);

        model.addAttribute(
                "mediaList",
                mediaRepository.findByProductId(id)
        );

        return "product-details";
    }
    @GetMapping("/category/{category}")
    public String categoryProducts(
            @PathVariable String category,
            Model model) {

        model.addAttribute(
                "products",
                service.getProductsByCategory(category)
        );

        return "products";
    }
    @GetMapping("/admin")
    public String adminDashboard(Model model) {

        model.addAttribute(
                "totalProducts",
                service.getAllProducts().size()
        );

        return "admin-dashboard";
    }
    @GetMapping("/delete-media/{id}")
    public String deleteMedia(@PathVariable Long id) {

        ProductMedia media =
                mediaRepository.findById(id).orElse(null);

        Long productId =
                media.getProduct().getId();

        mediaRepository.delete(media);

        return "redirect:/edit/" + productId;
    }

}