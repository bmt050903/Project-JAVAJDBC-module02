package com.ra.presentation;

import com.ra.model.entity.Product;
import com.ra.service.ProductService;
import com.ra.service.impl.ProductServiceImpl;

import java.sql.SQLOutput;
import java.util.List;
import java.util.Scanner;

public class ProductView {
    private final ProductService productService = new ProductServiceImpl();
    private final Scanner sc = new Scanner(System.in);

    public void productMenu() {
        while (true) {
            System.out.println("***** QUẢN LÝ ĐIỆN THOẠI *****");
            System.out.println("[1]. Xem danh sách");
            System.out.println("[2]. Thêm mới");
            System.out.println("[3]. Chỉnh sửa");
            System.out.println("[4]. Xóa");
            System.out.println("[5]. Tìm kiếm");
            System.out.println("[6]. Quay về menu chính");
            System.out.println("********************************");

            System.out.println("Lựa chọn: ");

            try {
                int choice = Integer.parseInt(sc.nextLine());

                switch (choice) {
                    case 1:
                        showProduct();
                        break;
                    case 2:
                        addProduct();
                        break;
                    case 3:
                        updateProduct();
                        break;
                    case 4:
                        deleteProduct();
                        break;
                    case 5:
                        searchMenu();
                        break;
                    case 6:
                        return;
                    default:
                        System.out.println("Lựa chọn không hợp lệ");
                }

            } catch (NumberFormatException e) {
                System.out.println("Lựa chọn không hợp lệ");
            }
        }
    }

    //Xem danh sách
    public void showProduct() {
        List<Product> products = productService.getProducts();

        if (products.isEmpty()) {
            System.out.println("Danh sách sản phẩm trống");
        }

        products.forEach(System.out::println);
    }

    //Thêm mới
    public void addProduct() {
        try {
            System.out.print("Nhập tên sản phẩm: ");
            String name = sc.nextLine();

            System.out.print("Nhập nhãn hàng: ");
            String brand = sc.nextLine();

            System.out.print("Nhập giá: ");
            double price = Double.parseDouble(sc.nextLine());

            System.out.print("Nhập số lượng tồn kho: ");
            int stock = Integer.parseInt(sc.nextLine());

            Product product = new Product(0,name, brand, price, stock);

            if (productService.addProduct(product)) {
                System.out.println("Thêm sản phẩm thành công.");
            } else {
                System.out.println("Thêm sản phẩm thất bại.");
            }

        } catch (Exception e) {
            System.out.println("Lỗi nhập dữ liệu");
        }
    }

    //Chỉnh sửa
    public void updateProduct() {
        try {
             Product oldProduct;

            while (true) {
                System.out.print("Nhập ID sản phẩm cần sửa: ");
                int id = Integer.parseInt(sc.nextLine());

                oldProduct = productService.findById(id);

                if (oldProduct == null) {
                    System.out.println("Không tìm thấy sản phẩm. Vui lòng nhập lại.");
                } else {
                    break;
                }
            }

            System.out.println("Thông tin hiện tại:");
            System.out.println(oldProduct);

            System.out.print("Nhập tên mới: ");
            String name = sc.nextLine();

            System.out.print("Nhập nhãn hàng mới: ");
            String brand = sc.nextLine();

            System.out.print("Nhập giá mới: ");
            double price = Double.parseDouble(sc.nextLine());

            System.out.print("Nhập tồn kho mới: ");
            int stock = Integer.parseInt(sc.nextLine());

            Product product = new Product(oldProduct.getId(), name, brand, price, stock);

            if (productService.updateProduct(product)) {
                System.out.println("Cập nhật sản phẩm thành công.");
            } else {
                System.out.println("Cập nhật sản phẩm thất bại.");
            }
        }catch (Exception e){
            System.out.println("Lỗi nhập dữ liệu");
        }
    }

    //Xóa
    public void deleteProduct() {
        try {
            System.out.println("Nhập ID sản phẩm cần xóa: ");
            int id = Integer.parseInt(sc.nextLine());

            Product product = productService.findById(id);
            if (product == null) {
                System.out.println("Không tìm thấy sản phẩm với ID: " + id);
                return;
            }

            System.out.println("Thông tin sản phẩm cần xóa:");
            System.out.println(product);

            System.out.print("Bạn có chắc chắn muốn xóa sản phẩm này? (y/n): ");
            String confirmation = sc.nextLine();

            if (confirmation.equalsIgnoreCase("y")) {
                if (productService.deleteProduct(id)) {
                    System.out.println("Xóa sản phẩm thành công.");
                } else {
                    System.out.println("Xóa sản phẩm thất bại.");
                }
            } else {
                System.out.println("Hủy xóa sản phẩm.");
            }

        }catch (Exception e){
            System.out.println("Lỗi nhập dữ liệu");
        }
    }

    //Tìm kiếm
    public void searchMenu() {
        while (true ) {
            System.out.println("***** TÌM KIẾM SẢN PHẨM *****");
            System.out.println("[1]. Tìm kiếm theo nhãn hàng");
            System.out.println("[2]. Tìm kiếm theo khoảng giá");
            System.out.println("[3]. Tìm kiếm sản phẩm còn hàng");
            System.out.println("[4]. Quay về menu chính");
            System.out.println("********************************");

            System.out.print("Lựa chọn: ");

            try {
                int choice = Integer.parseInt(sc.nextLine());

                switch (choice) {
                    case 1:
                        searchByBrand();
                        break;
                    case 2:
                        searchByPriceRange();
                        break;
                    case 3:
                        searchAvailableProducts();
                        break;
                    case 4:
                        return;
                    default:
                        System.out.println("Lựa chọn không hợp lệ.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Lựa chọn không hợp lệ.");
            }
        }
    }

    //tìm kiếm theo brand
    public void searchByBrand () {
        System.out.print("Nhập nhãn hàng cần tìm: ");
        String brand = sc.nextLine();

        List<Product> products = productService.findByBrand(brand);
        if (products.isEmpty()) {
            System.out.println("Không tìm thấy sản phẩm nào với nhãn hàng: " + brand);
        } else {
            products.forEach(System.out::println);
        }
    }

    //Tìm theo khoảng giá
    public void searchByPriceRange() {
        try {
            System.out.print("Nhập giá tối thiểu: ");
            double minPrice = Double.parseDouble(sc.nextLine());

            System.out.print("Nhập giá tối đa: ");
            double maxPrice = Double.parseDouble(sc.nextLine());

            List<Product> products = productService.findByPriceRange(minPrice, maxPrice);
            if (products.isEmpty()) {
                System.out.println("Không tìm thấy sản phẩm nào trong khoảng giá: " + minPrice + " - " + maxPrice);
            } else {
                products.forEach(System.out::println);
            }
        }catch (Exception e){
            System.out.println("Lỗi nhập dữ liệu");
        }
    }

    //Tìm kiếm điện thoại theo tên sp kèm Stock availability(Tồn kho).
    public void searchAvailableProducts() {
        System.out.print("Nhập từ khóa tìm kiếm: ");
        String keyword = sc.nextLine();

        List<Product> products = productService.findAvailableProducts(keyword);
        if (products.isEmpty()) {
            System.out.println("Không tìm thấy sản phẩm nào với từ khóa: " + keyword);
        } else {
            products.forEach(System.out::println);
        }
    }

}
