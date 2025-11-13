package org.example;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {


        // CASO 1 - Persona con Lombok
        System.out.println("=== CASO 1 ===");

        Persona p1 = new Persona("Gian", 27);
        Persona p2 = new Persona();
        p2.setNombre("Paula");
        p2.setEdad(31);

        System.out.println(p1.getNombre() + " - " + p1.getEdad());
        System.out.println(p2.getNombre() + " - " + p2.getEdad());



        // CASO 2 - Usuario con @Data y @Builder
        System.out.println("\n=== CASO 2 ===");

        Usuario u1 = Usuario.builder()
                .id(1)
                .nombre("Lucas")
                .email("lucas@mail.com")
                .build();

        Usuario u2 = Usuario.builder()
                .id(2)
                .nombre("María")
                .email("maria@mail.com")
                .build();

        System.out.println(u1);
        System.out.println(u2);


        // CASO 3 - Producto + ProductoDTO
        System.out.println("\n=== CASO 3 ===");

        ProductoDTO dto1 = new ProductoDTO();
        dto1.setCodigo("A1");
        dto1.setNombre("Teclado");
        dto1.setPrecio(15000);

        ProductoDTO dto2 = new ProductoDTO("B2", "Mouse", 8000);

        List<ProductoDTO> listaDTO = new ArrayList<>();
        listaDTO.add(dto1);
        listaDTO.add(dto2);

        for (ProductoDTO dto : listaDTO) {
            System.out.println(dto.getCodigo() + " - " + dto.getNombre() + " - " + dto.getPrecio());
        }


        // CASO 4 - ProductoRecord
        System.out.println("\n=== CASO 4 ===");

        Producto2 pr1 = new Producto2("X1", "Monitor", "Proveedor1", 200000);
        Producto2 pr2 = new Producto2("X2", "Gabinete", "Proveedor2", 80000);

        ProductoRecord rec1 = new ProductoRecord(pr1.getCodigo(), pr1.getNombre(), pr1.getPrecio());
        ProductoRecord rec2 = new ProductoRecord(pr2.getCodigo(), pr2.getNombre(), pr2.getPrecio());

        List<ProductoRecord> listaRecord = new ArrayList<>();
        listaRecord.add(rec1);
        listaRecord.add(rec2);

        listaRecord.forEach(System.out::println);
    }
}
