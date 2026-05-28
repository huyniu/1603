package bai1603;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        List<Message> messages = new ArrayList<>();
        Scanner scanner = new Scanner(System.in);

        DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");

        while (true) {
            System.out.println("Nhập tên người gửi (hoặc 'exit' để thoát):");
            String sender = scanner.nextLine().trim();

            if (sender.equalsIgnoreCase("exit")) {
                break;
            }

            System.out.println("Nhập nội dung tin nhắn:");
            String content = scanner.nextLine().trim();

            messages.add(new Message(sender, content, LocalDateTime.now()));

            System.out.println("Nhập 'history' để xem lịch sử, hoặc 'filter' để lọc tin nhắn theo người gửi, hoặc 'date' để lọc theo ngày:");
            String action = scanner.nextLine().trim().toLowerCase();

            switch (action) {
                case "history":
                    System.out.println("Lịch sử chat:");
                    messages.forEach(System.out::println);
                    break;

                case "filter":
                    System.out.println("Nhập tên người gửi để lọc:");
                    String filterName = scanner.nextLine().trim();
                    System.out.println("Tin nhắn từ " + filterName + ":");

                    messages.stream()
                            .filter(m -> m.getSender().equalsIgnoreCase(filterName))
                            .forEach(System.out::println);
                    break;

                case "date":
                    System.out.println("Nhập ngày (dd-MM-yyyy):");
                    String dateStr = scanner.nextLine().trim();

                    try {
                        // Cố gắng parse chuỗi ngày nhập vào
                        LocalDate targetDate = LocalDate.parse(dateStr, dateFormatter);
                        System.out.println("Tin nhắn trong ngày " + targetDate + ":");
                        messages.stream()
                                .filter(m -> m.getTimestamp().toLocalDate().isEqual(targetDate))
                                .forEach(System.out::println);

                    } catch (DateTimeParseException e) {
                        System.out.println("Sai định dạng ngày! Vui lòng nhập theo định dạng dd-MM-yyyy.");
                    }
                    break;

                default:
                    break;
            }
        }

        scanner.close();
    }
}