package uts.edu.java.eldesvare.servicio;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import uts.edu.java.eldesvare.modelo.Producto;
import uts.edu.java.eldesvare.repositorio.ProductoRepositorio;

@Service
public class ProductoServicio implements IProductoServicio {

    @Autowired
    private ProductoRepositorio productoRepositorio;

    @Override
    public List<Producto> listar() {
        return productoRepositorio.findAll();
    }

    @Override
    public void guardar(Producto producto) {
        productoRepositorio.save(producto);
    }

    @Override
    public Producto buscarPorId(int codigo) {
        return productoRepositorio.findById(codigo).orElse(null);
    }

    @Override
    public boolean existe(int codigo) {
        return productoRepositorio.existsById(codigo);
    }

    @Override
    public void eliminar(int codigo) {
        productoRepositorio.deleteById(codigo);
    }
    
    @Override
    public List<Producto> listarStockBajo(int limite) {
        return productoRepositorio.findByStockLessThanEqual(limite);
    }
    
}