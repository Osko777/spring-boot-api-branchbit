package com.examen.controller;

import com.examen.modelo.Producto;
import com.examen.service.ProductoService;

import java.util.Base64;
import java.util.HashMap;
import java.util.Map;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@Controller
@RequestMapping("/productos")
public class ProductoController {

    @Autowired
    private ProductoService productoService;

    @GetMapping
    public String listar(Model model) {
        List<Producto> productos = productoService.listarTodos();

        Map<Long, String> imagenes = new HashMap<>();
        for (Producto p : productos) {
            if (p.getImagen() != null && p.getImagenTipo() != null) {
                String base64 = Base64.getEncoder().encodeToString(p.getImagen());
                imagenes.put(p.getId(), "data:" + p.getImagenTipo() + ";base64," + base64);
            }
        }

        model.addAttribute("productos", productos);
        model.addAttribute("imagenes", imagenes);
        model.addAttribute("producto", new Producto());
        return "productos";
    }

    @PostMapping("/guardar")
    public String guardar(@ModelAttribute Producto producto,
                          @RequestParam("file") MultipartFile file) throws Exception {
        if (!file.isEmpty()) {
            producto.setImagen(file.getBytes());
            producto.setImagenTipo(file.getContentType());
        }
        productoService.guardar(producto);
        return "redirect:/productos";
    }

    @GetMapping("/editar/{id}")
    public String editar(@PathVariable Long id, Model model) {
        List<Producto> productos = productoService.listarTodos();

        Map<Long, String> imagenes = new HashMap<>();
        for (Producto p : productos) {
            if (p.getImagen() != null && p.getImagenTipo() != null) {
                String base64 = Base64.getEncoder().encodeToString(p.getImagen());
                imagenes.put(p.getId(), "data:" + p.getImagenTipo() + ";base64," + base64);
            }
        }

        model.addAttribute("producto", productoService.buscarPorId(id));
        model.addAttribute("productos", productos);
        model.addAttribute("imagenes", imagenes);
        return "productos";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminar(@PathVariable Long id) {
        productoService.eliminar(id);
        return "redirect:/productos";
    }
}