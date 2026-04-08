package ex2;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    static List<Event> events = new ArrayList<>();
    static Scanner scanner = new Scanner(System.in);
    static DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

    public static void main(String[] args) {
        while (true) {
            System.out.println("--- QUAN LY SU KIEN ---");
            System.out.println("1. Them su kien");
            System.out.println("2. Kiem tra thoi gian su kien");
            System.out.println("3. In danh sach su kien");
            System.out.println("4. Thoat");
            System.out.print("Chon: ");
            String choice = scanner.nextLine();

            switch (choice) {
                case "1":
                    addEvent();
                    break;
                case "2":
                    checkEventTime();
                    break;
                case "3":
                    showEvents();
                    break;
                case "4":
                    System.out.println("Ket thuc.");
                    return;
                default:
                    System.out.println("Chon sai, vui long thu lai!");
            }
        }
    }

    public static void addEvent() {
        try {
            System.out.print("Nhap ten su kien: ");
            String name = scanner.nextLine();
            
            System.out.print("Nhap thoi gian bat dau (dd/MM/yyyy HH:mm): ");
            String startStr = scanner.nextLine();
            LocalDateTime startDate = LocalDateTime.parse(startStr, formatter);
            
            System.out.print("Nhap thoi gian ket thuc (dd/MM/yyyy HH:mm): ");
            String endStr = scanner.nextLine();
            LocalDateTime endDate = LocalDateTime.parse(endStr, formatter);
            
            if (startDate.isAfter(endDate)) {
                System.out.println("Thoi gian bat dau phai truoc thoi gian ket thuc!");
                return;
            }
            
            events.add(new Event(name, startDate, endDate));
            System.out.println("Them su kien thanh cong!");
        } catch (DateTimeParseException e) {
            System.out.println("Loi: Nhap sai dinh dang thoi gian. Vui long nhap dung (dd/MM/yyyy HH:mm)");
        }
    }

    public static void checkEventTime() {
        if (events.isEmpty()) {
            System.out.println("Danh sach su kien trong.");
            return;
        }
        
        LocalDateTime now = LocalDateTime.now();
        System.out.println("Trang thai cac su kien hien tai (" + now.format(formatter) + "):");
        
        for (Event e : events) {
            System.out.print("- " + e.getName() + ": ");
            if (now.isBefore(e.getStartDate())) {
                System.out.println("Sap toi");
            } else if (now.isAfter(e.getEndDate())) {
                System.out.println("Da qua");
            } else {
                System.out.println("Dang dien ra");
            }
        }
    }

    public static void showEvents() {
        if (events.isEmpty()) {
            System.out.println("Danh sach su kien trong.");
            return;
        }
        for (Event e : events) {
            System.out.println(e);
        }
    }
}
