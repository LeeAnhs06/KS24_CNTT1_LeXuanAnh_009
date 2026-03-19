package ra.entity;

import java.util.Scanner;

public class ChessPlayer {
    private String playerId;
    private String playerName;
    private int age;
    private int elo;

    public ChessPlayer(String playerId, String playerName, int age, int elo) {
        this.playerId = playerId;
        this.playerName = playerName;
        this.age = age;
        this.elo = elo;
    }

    public ChessPlayer() {

    }

    public String getPlayerId() {
        return playerId;
    }

    public void setPlayerId(String playerId) {
        this.playerId = playerId;
    }

    public String getPlayerName() {
        return playerName;
    }

    public void setPlayerName(String playerName) {
        this.playerName = playerName;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public int getElo() {
        return elo;
    }

    public void setElo(int elo) {
        this.elo = elo;
    }

    public ChessPlayer inputData(Scanner scanner) {
        while (true) {
            System.out.println("Nhập mã cờ thủ:");
            String id = scanner.nextLine();
            if (id.matches("CT\\d{3}")) {
                this.playerId = id;
                break;
            } else {
                System.out.println("Mã cờ thủ không hợp lệ");
            }
        }
        while (true) {
            System.out.println("Nhập tên cờ thủ:");
            String name = scanner.nextLine();
            if (!name.trim().isEmpty()) {
                this.playerName = name;
                break;
            } else {
                System.out.println("Tên cờ thủ không được để trống");
            }
        }
        while (true) {
            System.out.println("Nhập tuổi cờ thủ:");
            try {
                int age = Integer.parseInt(scanner.nextLine());
                if (age >= 18) {
                    this.age = age;
                    break;
                } else {
                    System.out.println("Tuổi phải lớn hơn 18");
                }
            } catch (NumberFormatException e) {
                System.out.println("Tuổi phải là một số nguyên");
            }
        }
        while (true) {
            System.out.println("Nhập elo cờ thủ:");
            try {
                int elo = Integer.parseInt(scanner.nextLine());
                if (elo >= 0) {
                    this.elo = elo;
                    break;
                } else {
                    System.out.println("Elo phải là một số nguyên dương");
                }
            } catch (NumberFormatException e) {
                System.out.println("Elo phải là một số nguyên");
            }
        }
        return this;
    }

    public void displayData() {
        System.out.println("ID: " + playerId);
        System.out.println("Tên: " + playerName);
        System.out.println("Tuổi: " + age);
        System.out.println("Elo: " + elo);
    }
}