package co.istad.spring_api;

public record ProductRequest(
            Integer ID,
            String name,
            String Description,
            double price,
            double qty   ) {

}
