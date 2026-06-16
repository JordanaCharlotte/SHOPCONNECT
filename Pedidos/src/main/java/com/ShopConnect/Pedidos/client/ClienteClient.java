package com.ShopConnect.Pedidos.client;

import com.ShopConnect.Pedidos.dto.UsuarioResponseDTO;
import com.ShopConnect.Pedidos.dto.ProductoResponseDTO;
import com.ShopConnect.Pedidos.dto.InventarioResponseDTO;
import com.ShopConnect.Pedidos.dto.PagoRequestDTO;
import com.ShopConnect.Pedidos.dto.PagoResponseDTO;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.client.RestClientException;

@Component
public class ClienteClient {

    @Autowired
    private RestTemplate restTemplate;

    // URLs de los microservicios (cuando están en Docker)
    private static final String USUARIOS_URL = "http://usuarios:8082/api/usuarios";
    private static final String PRODUCTOS_URL = "http://productos:8085/productos";
    private static final String INVENTARIO_URL = "http://inventario:8081/inventario";
    private static final String PAGOS_URL = "http://pagos:8083/pagos";

    // Para desarrollo local
    // private static final String USUARIOS_URL = "http://localhost:8082/api/usuarios";
    // private static final String PRODUCTOS_URL = "http://localhost:8085/productos";
    // private static final String INVENTARIO_URL = "http://localhost:8081/inventario";
    // private static final String PAGOS_URL = "http://localhost:8083/pagos";

    public UsuarioResponseDTO obtenerUsuario(Long id) {
        try {
            String url = USUARIOS_URL + "/" + id;
            return restTemplate.getForObject(url, UsuarioResponseDTO.class);
        } catch (RestClientException e) {
            throw new RuntimeException("Error al obtener usuario: " + e.getMessage());
        }
    }

    public ProductoResponseDTO obtenerProducto(Long id) {
        try {
            String url = PRODUCTOS_URL + "/" + id;
            return restTemplate.getForObject(url, ProductoResponseDTO.class);
        } catch (RestClientException e) {
            throw new RuntimeException("Error al obtener producto: " + e.getMessage());
        }
    }

    public InventarioResponseDTO obtenerInventario(Long productoId) {
        try {
            String url = INVENTARIO_URL + "/producto/" + productoId;
            return restTemplate.getForObject(url, InventarioResponseDTO.class);
        } catch (RestClientException e) {
            throw new RuntimeException("Error al obtener inventario: " + e.getMessage());
        }
    }

    public PagoResponseDTO procesarPago(PagoRequestDTO pagoRequest) {
        try {
            String url = PAGOS_URL;
            return restTemplate.postForObject(url, pagoRequest, PagoResponseDTO.class);
        } catch (RestClientException e) {
            throw new RuntimeException("Error al procesar pago: " + e.getMessage());
        }
    }

    public boolean validarStock(Long productoId, Integer cantidad) {
        try {
            InventarioResponseDTO inventario = obtenerInventario(productoId);
            return inventario != null && inventario.getStock() >= cantidad;
        } catch (Exception e) {
            return false;
        }
    }
}