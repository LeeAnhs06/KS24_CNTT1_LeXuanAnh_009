package ra.business;

import ra.entity.ChessPlayer;

import java.util.*;

public class PlayerBusiness {
    public static PlayerBusiness instance;
    private List<ChessPlayer> ChessPlayerList = new ArrayList<>();

    public static PlayerBusiness getInstance() {
        if (instance == null) {
            instance = new PlayerBusiness();
        }
        return instance;
    }

    public void displayAll() {
        if (ChessPlayerList.isEmpty()) {
            System.out.println("Danh sách cờ thủ trống");
        } else {
            System.out.println("Danh sách cờ thủ:");
            ChessPlayerList.forEach(ChessPlayer::displayData);
        }
    }

    public void addPlayer(ChessPlayer player) {
        boolean exists = ChessPlayerList.stream()
                .anyMatch(p -> p.getPlayerId().equals(player.getPlayerId()));
        if (exists) {
            System.out.println("Mã cờ thủ đã tồn tại");
        } else {
            ChessPlayerList.add(player);
            System.out.println("Thêm cờ thủ thành công.");
        }
    }

    public <Optional> java.util.Optional<ChessPlayer> updatePlayer(String playerId) {
        return ChessPlayerList.stream().filter(p -> p.getPlayerId().equals(playerId))
                .findFirst();
    }

    public void update(String playerId, Scanner scanner) {
        Optional<ChessPlayer> playerOptional = updatePlayer(playerId);
        if (!playerOptional.isPresent()) {
            System.out.println("Không tìm thấy cờ thủ với mã: " + playerId);
            return;
        }
        ChessPlayer player = playerOptional.get();
        System.out.println("1.Tên\n2.Tuổi\n3.Elo\n4.Thoát");
        while (true) {
            System.out.println("Chọn thông tin muốn cập nhật:");
            int choice = Integer.parseInt(scanner.nextLine());
            switch (choice) {
                case 1:
                    System.out.println("Cập nhật tên mới:");
                    String newName = scanner.nextLine();
                    player.setPlayerName(newName);
                    System.out.println("Cập nhật tên thành công.");
                    break;
                case 2:
                    System.out.println("Cập nhật tuổi mới:");
                    int newAge = Integer.parseInt(scanner.nextLine());
                    if (newAge >= 18) { // <-- SỬA: điều kiện đúng
                        player.setAge(newAge);
                        System.out.println("Cập nhật tuổi thành công.");
                    } else {
                        System.out.println("Tuổi cờ thủ phải lớn hơn hoặc bằng 18."); // <-- SỬA thông báo
                    }
                    break;
                case 3:
                    System.out.println("Cập nhật elo mới:");
                    int newElo = Integer.parseInt(scanner.nextLine());
                    player.setElo(newElo);
                    System.out.println("Cập nhật elo thành công.");
                    break;
                case 4:
                    System.out.println("Thoát cập nhật.");
                    return;
                default:
                    System.out.println("Lựa chọn không hợp lệ. Vui lòng chọn lại.");
            }
        }
    }

    public void findByName(String name) {
        List<ChessPlayer> foundPlayers = new ArrayList<>();
        for (ChessPlayer player : ChessPlayerList) {
            if (player.getPlayerName().toLowerCase().contains(name.toLowerCase())) {
                foundPlayers.add(player);
            }
        }
        if (foundPlayers.isEmpty()) {
            System.out.println("Không tìm thấy cờ thủ với tên: " + name);
        } else {
            System.out.println("Danh sách cờ thủ tìm thấy:");
            foundPlayers.forEach(ChessPlayer::displayData);
        }
    }

    public void deletePlayer(String playerId) {
        Optional<ChessPlayer> playerOptional = ChessPlayerList.stream()
                .filter(p -> p.getPlayerId().equals(playerId))
                .findFirst();
        if (!playerOptional.isPresent()) {
            System.out.println("Không tìm thấy cờ thủ với mã: " + playerId);
            return;
        }
        ChessPlayerList.remove(playerOptional.get());
        System.out.println("Xóa cờ thủ thành công.");
    }

    public void sortByElo() {
        ChessPlayerList.sort(Comparator.comparingInt(ChessPlayer::getElo).reversed());
        System.out.println("Danh sách cờ thủ đã được sắp xếp theo elo giảm dần:");
        displayAll();
    }

    public void filterByElo(int i) {
        List<ChessPlayer> filteredPlayers = new ArrayList<>();
        for (ChessPlayer player : ChessPlayerList) {
            if (player.getElo() >= 1500) {
                filteredPlayers.add(player);
            }
        }
        if (filteredPlayers.isEmpty()) {
            System.out.println("Không có cờ thủ nào có elo >= 1500.");
        } else {
            System.out.println("Danh sách cờ thủ có elo >= 1500:");
            filteredPlayers.forEach(ChessPlayer::displayData);
        }
    }
}