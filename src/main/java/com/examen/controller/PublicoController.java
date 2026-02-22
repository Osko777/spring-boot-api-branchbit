package com.examen.controller;

import com.examen.modelo.Producto;
import com.examen.service.ProductoService;

import java.util.Base64;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping("/publico")
public class PublicoController {

    @Autowired
    private ProductoService productoService;

    @GetMapping
    public String verProducto(@RequestParam("code") String code, Model model) {
        Producto producto = productoService.buscarPorCode(code);
        if (producto == null) {
            model.addAttribute("mensaje", "Producto no encontrado");
        } else {
            model.addAttribute("producto", producto);
            if (producto.getImagen() != null && producto.getImagenTipo() != null) {
                String base64 = Base64.getEncoder().encodeToString(producto.getImagen());
                model.addAttribute("imagenSrc", "data:" + producto.getImagenTipo() + ";base64," + base64);
            }
        }
        return "publico";
    }
}