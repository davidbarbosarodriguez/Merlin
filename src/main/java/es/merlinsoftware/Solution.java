package es.merlinsoftware;

import java.util.AbstractMap;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

import es.merlinsoftware.pojo.ProductSales;
import es.merlinsoftware.pojo.ProductStock;

public class Solution {

    public static List<Long> sortProductsByScores(int stockWeight, int salesWeight,
            List<ProductStock> productsStockInformation,
            List<ProductSales> productsSalesInformation) {

        // creamos un mapa para ventas y otro para stock
        Map<Long, Double> salesMap = productsSalesInformation.stream().collect(Collectors.toMap(ProductSales::getProductId, ProductSales::getSalesAmount));
        Map<Long, Long> stockMap = productsStockInformation.stream().collect(Collectors.toMap(ProductStock::getProductId, ProductStock::getAvailableStock));

        //obtenemos el conjunto de todos los IDs de productos, sin repetidos
        Set<Long> allProductIds = new HashSet<>();
        allProductIds.addAll(salesMap.keySet());
        allProductIds.addAll(stockMap.keySet());

        return allProductIds.stream()
                .map(id -> {
                    // obtenemos ventas y stock, o 0 si no existe
                    double sales = salesMap.getOrDefault(id, 0.0);
                    long stock = stockMap.getOrDefault(id, 0L);
                    // calculamos la puntuacion ponderada
                    double score = (sales * salesWeight) + (stock * stockWeight);

                    return new AbstractMap.SimpleEntry<>(id, score);
                })
                //ordenamos por puntuacion descendente y devolvemos la lista de IDs
                .sorted(Collections.reverseOrder(Map.Entry.comparingByValue()))
                .map(AbstractMap.SimpleEntry::getKey)
                .collect(Collectors.toList());

    }

}
