package ex3;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    static List<Message> messages = new ArrayList<>();
    static Scanner scanner = new Scanner(System.in);
    static DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    public static void main(String[] args) {
        while (true) {
            System.out.println("--- UNG DUNG CHAT ---");
            System.out.println("1. Gui tin nhan");
            System.out.println("2. Xem lich su chat");
            System.out.println("3. Loc theo nguoi gui");
            System.out.println("4. Loc theo ngay");
            System.out.println("5. Thoat");
            System.out.print("Chon: ");
            String choice = scanner.nextLine();

            switch (choice) {
                case "1":
                    sendMessage();
                    break;
                case "2":
                    viewHistory();
                    break;
                case "3":
                    filterBySender();
                    break;
                case "4":
                    filterByDate();
                    break;
                case "5":
                    System.out.println("Ket thuc.");
                    return;
                default:
                    System.out.println("Chon sai, vui long thu lai!");
            }
        }
    }

    public static void sendMessage() {
        System.out.print("Nhap ten nguoi gui: ");
        String sender = scanner.nextLine();
        System.out.print("Nhap noi dung: ");
        String content = scanner.nextLine();
        
        messages.add(new Message(sender, content));
        System.out.println("Gui tin nhan thanh cong!");
    }

    public static void viewHistory() {
        if (messages.isEmpty()) {
            System.out.println("Chua co tin nhan nao.");
            return;
        }
        for (Message m : messages) {
            System.out.println(m);
        }
    }

    public static void filterBySender() {
        System.out.print("Nhap ten nguoi gui can loc: ");
        String sender = scanner.nextLine();
        
        System.out.println("Ket qua loc theo " + sender + ":");
        messages.stream()
                .filter(m -> m.getSender().equalsIgnoreCase(sender))
                .forEach(System.out::println);
    }

    public static void filterByDate() {
        try {
            System.out.print("Nhap ngay can loc (dd/MM/yyyy): ");
            String dateStr = scanner.nextLine();
            LocalDate filterDate = LocalDate.parse(dateStr, dateFormatter);
            
            System.out.println("Tin nhan trong ngay " + dateStr + ":");
            messages.stream()
                    .filter(m -> m.getTimestamp().toLocalDate().equals(filterDate))
                    .forEach(System.out::println);
        } catch (DateTimeParseException e) {
            System.out.println("Loi: Nhap sai dinh dang ngay. Vui long nhap dung (dd/MM/yyyy)");
        }
    }
}
