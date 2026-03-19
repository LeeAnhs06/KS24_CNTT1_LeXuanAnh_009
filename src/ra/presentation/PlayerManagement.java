package ra.presentation;


import ra.business.PlayerBusiness;
import ra.entity.ChessPlayer;

import java.util.Scanner;

import static ra.business.PlayerBusiness.getInstance;

public class PlayerManagement {
    public static void main(String[] args) {
        PlayerBusiness PlayerBusiness = ra.business.PlayerBusiness.getInstance();
        Scanner scanner = new Scanner(System.in);
        while (true) {
            System.out.println("1.Hiển thị danh sách toàn bộ cờ thủ");
            System.out.println("2.Thêm mới cờ thủ");
            System.out.println("3.Cập nhật thông tin cờ thủ theo mã");
            System.out.println("4.Xoá cờ thủ theo mã");
            System.out.println("5.Tìm kiếm cờ thủ theo tên");
            System.out.println("6.Lọc theo Elo >=1500");
            System.out.println("7.Sắp xếp");
            System.out.println("8.Thoát");
            System.out.println("Chọn chức năng:");
            int choice = Integer.parseInt(scanner.nextLine());
            switch (choice) {
                case 1:
                    PlayerBusiness.displayAll();
                    break;
                case 2:
                    PlayerBusiness.addPlayer(new ChessPlayer().inputData(scanner));
                    break;
                case 3:
                    System.out.println("Nhập mã cờ thủ cần cập nhật:");
                    String playerId = scanner.nextLine();
                    PlayerBusiness.update(playerId, scanner);
                    break;
                case 4:
                    System.out.println("Nhập mã cờ thủ cần xoá:");
                    String idToDelete = scanner.nextLine();
                    PlayerBusiness.deletePlayer(idToDelete);
                    break;
                case 5:
                    System.out.println("Nhập tên cờ thủ cần tìm kiếm:");
                    String nameToSearch = scanner.nextLine();
                    PlayerBusiness.findByName(nameToSearch);
                    break;
                case 6:
                    System.out.println("Danh sách cờ thủ có Elo >= 1500:");
                    PlayerBusiness.filterByElo(1500);
                    break;
                case 7:
                    System.out.println("Sắp xếp cờ thủ theo Elo:");
                    PlayerBusiness.sortByElo();
                    break;
                case 8:
                    System.out.println("Thoát chương trình");
                    return;
                default:
                    System.out.println("Lựa chọn không hợp lệ, vui lòng chọn lại");
            }
        }
    }
}

