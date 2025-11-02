// Main.java
public class Main {
    public static void main(String[] args) {
        GameServer server = new GameServer();

        Player p1 = new Player("Nurbek");
        Player p2 = new Player("Aruzhan");
        Player p3 = new Player("Dias");

        server.attach(p1);
        server.attach(p2);
        server.attach(p3);

        server.newEvent("Новый уровень разблокирован!");
        server.newEvent("Началось PvP-сражение!");

        server.detach(p2);
        server.newEvent("Обновление игры доступно!");
    }
}