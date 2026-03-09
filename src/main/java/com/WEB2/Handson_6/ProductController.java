package com.WEB2.Handson_6;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/products")
public class ProductController {
    @GetMapping("/add")
    public String showAddForm(Model model){
        model.addAttribute("product", new Product());
        model.addAttribute("categories", Category.values());
        return "product/form";
    }

    @GetMapping
    public String listProducts(Model model){
        return "product/list";
    }

    @PostMapping("/save")
    public String saveProduct(Product product, RedirectAttributes redirectAttributes){
        redirectAttributes.addFlashAttribute("successMassage", "Produk Berhasil Disimpan!");
        System.out.println("Save Product Data");
        System.out.println("- " + product.getName());
        System.out.println("- " + product.getPrice());
        System.out.println("- " + product.getCategory());
        System.out.println("- " + product.getPrice());
        System.out.println("- " + product.getStok());
        System.out.println("- " + product.getDescription());
        System.out.println("- " + product.isActive());

        return "redirect:/products";
    }
}
