package ex1;

import java.util.HashMap;
import java.util.Scanner;

public class Main {
    static HashMap<Integer, Product> products = new HashMap<>();
    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        while (true) {
            System.out.println("--- MENU ---");
            System.out.println("1. Them san pham");
            System.out.println("2. Sua san pham");
            System.out.println("3. Xoa san pham");
            System.out.println("4. Hien thi san pham");
            System.out.println("5. Loc san pham gia > 100");
            System.out.println("6. Tinh tong gia tri");
            System.out.println("7. Thoat");
            System.out.print("Chon: ");
            int choice = Integer.parseInt(scanner.nextLine());

            switch (choice) {
                case 1:
                    addProduct();
                    break;
                case 2:
                    updateProduct();
                    break;
                case 3:
                    deleteProduct();
                    break;
                case 4:
                    showProducts();
                    break;
                case 5:
                    filterProducts();
                    break;
                case 6:
                    sumTotal();
                    break;
                case 7:
                    System.out.println("Ket thuc.");
                    return;
                default:
                    System.out.println("Chon sai, vui long thu lai!");
            }
        }
    }

    public static void addProduct() {
        System.out.print("Nhap id: ");
        int id = Integer.parseInt(scanner.nextLine());
        System.out.print("Nhap ten san pham: ");
        String name = scanner.nextLine();
        System.out.print("Nhap gia san pham: ");
        double price = Double.parseDouble(scanner.nextLine());

        Product p = new Product(id, name, price);
        products.put(id, p);
        System.out.println("Them thanh cong!");
    }

    public static void updateProduct() {
        System.out.print("Nhap id can sua: ");
        int id = Integer.parseInt(scanner.nextLine());

        if (products.containsKey(id)) {
            System.out.print("Nhap ten moi: ");
            String name = scanner.nextLine();
            System.out.print("Nhap gia moi: ");
            double price = Double.parseDouble(scanner.nextLine());

            Product p = products.get(id);
            p.setName(name);
            p.setPrice(price);
            System.out.println("Sua thanh cong!");
        } else {
            System.out.println("Khong tim thay san pham voi id nay.");
        }
    }

    public static void deleteProduct() {
        System.out.print("Nhap id can xoa: ");
        int id = Integer.parseInt(scanner.nextLine());

        if (products.containsKey(id)) {
            products.remove(id);
            System.out.println("Xoa thanh cong!");
        } else {
            System.out.println("Khong tim thay san pham voi id nay.");
        }
    }

    public static void showProducts() {
        if (products.isEmpty()) {
            System.out.println("Danh sach trong.");
            return;
        }
        for (Product p : products.values()) {
            System.out.println(p);
        }
    }

    public static void filterProducts() {
        System.out.println("Cac san pham co gia > 100:");
        products.values().stream()
                .filter(p -> p.getPrice() > 100)
                .forEach(System.out::println);
    }

    public static void sumTotal() {
        double total = products.values().stream()
                .mapToDouble(Product::getPrice)
                .sum();
        System.out.println("Tong gia tri tat ca san pham: " + total);
    }
}
