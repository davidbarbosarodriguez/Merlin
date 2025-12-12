package es.merlinsoftware;

import java.util.ArrayList;
import java.util.List;

import org.junit.Assert;
import org.junit.Test;

import es.merlinsoftware.pojo.ProductSales;
import es.merlinsoftware.pojo.ProductStock;

public class SortingScoresTest {

    @Test
    public void testHappyPath() {
        List<ProductSales> productSales = new ArrayList<>();
        productSales.add(new ProductSales(1L, 10000.0));
        productSales.add(new ProductSales(2L, 50000.0));
        productSales.add(new ProductSales(3L, 100000.0));
        productSales.add(new ProductSales(4L, 75000.0));

        List<ProductStock> productStock = new ArrayList<>();
        productStock.add(new ProductStock(1L, 100000L));
        productStock.add(new ProductStock(2L, 400000L));
        productStock.add(new ProductStock(3L, 200000L));
        productStock.add(new ProductStock(4L, 300000L));

        Long[] expectedResult = {2L, 4L, 3L, 1L};

        Assert.assertArrayEquals(Solution.sortProductsByScores(50, 50, productStock, productSales).toArray(),
                expectedResult);
    }

    @Test
    public void testEmptyInputs() {
        List<ProductSales> productSales = new ArrayList<>();
        List<ProductStock> productStock = new ArrayList<>();

        List<Long> expectedResult = new ArrayList<>();

        Assert.assertEquals(expectedResult, Solution.sortProductsByScores(50, 50, productStock, productSales));
    }

    // probaremos si funciona añadiendo productos que solo tienen ventas o solo tienen stock
    @Test
    public void testMissingData() {
        List<ProductSales> productSales = new ArrayList<>();
        productSales.add(new ProductSales(1L, 10000.0));
        productSales.add(new ProductSales(2L, 50000.0));

        List<ProductStock> productStock = new ArrayList<>();
        productStock.add(new ProductStock(2L, 400000L));
        productStock.add(new ProductStock(3L, 200000L));

        Long[] expectedResult = {2L, 3L, 1L};

        Assert.assertArrayEquals(Solution.sortProductsByScores(50, 50, productStock, productSales).toArray(),
                expectedResult);
    }

    // probaremos si funciona poniendo pesos a 0
    // como los pesos son 0, el orden deberia ser el mismo que el de entrada
    @Test
    public void testZeroWeights() {
        List<ProductSales> productSales = new ArrayList<>();
        productSales.add(new ProductSales(1L, 10000.0));
        productSales.add(new ProductSales(2L, 50000.0));

        List<ProductStock> productStock = new ArrayList<>();
        productStock.add(new ProductStock(1L, 100000L));
        productStock.add(new ProductStock(2L, 400000L));

        Long[] expectedResult = {1L, 2L};

        List<Long> result = Solution.sortProductsByScores(0, 0, productStock, productSales);

        System.out.println(result);
        Assert.assertArrayEquals(result.toArray(), expectedResult);
    }

    // probaremos con un solo ventas
    @Test
    public void testOnlySales() {
        List<ProductSales> productSales = new ArrayList<>();
        productSales.add(new ProductSales(1L, 10000.0));
        productSales.add(new ProductSales(2L, 50000.0));

        List<ProductStock> productStock = new ArrayList<>();

        Long[] expectedResult = {2L, 1L};

        Assert.assertArrayEquals(Solution.sortProductsByScores(50, 50, productStock, productSales).toArray(),
                expectedResult);

    }

    // probaremos con un solo stock
    @Test
    public void testOnlyStock() {
        List<ProductSales> productSales = new ArrayList<>();

        List<ProductStock> productStock = new ArrayList<>();
        productStock.add(new ProductStock(1L, 100000L));
        productStock.add(new ProductStock(2L, 400000L));

        Long[] expectedResult = {2L, 1L};
        Assert.assertArrayEquals(Solution.sortProductsByScores(50, 50, productStock, productSales).toArray(),
                expectedResult);
    }
}
