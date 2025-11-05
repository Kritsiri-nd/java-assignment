
interface Playable {
    void play();
}

abstract class MusicDevice {
    String brand;

    void info() {
        System.out.println("เครื่องเล่นเพลงยี่ห้อ " + brand);
    }

    abstract void connect();
}

class CDPlayer extends MusicDevice implements Playable {

    @Override
    void connect() {
        System.out.println("เชื่อมต่อแผ่น CD...");
    }

    @Override
    public void play() {
        System.out.println("กำลังเล่นเพลงจาก CD");
    }
}

class Smartphone extends MusicDevice implements Playable {

    @Override
    void connect() {
        System.out.println("เชื่อมต่อผ่าน Bluetooth...");
    }

    @Override
    public void play() {
        System.out.println("กำลังเล่นเพลงจาก Spotify");
    }
}

public class MyInfo {
    public static void main(String[] args) {

        CDPlayer cd = new CDPlayer();
        cd.brand = "Sony";
        cd.connect();
        cd.info();
        cd.play();

        System.out.println("-------------------");

        Smartphone phone = new Smartphone();
        phone.brand = "Samsung";
        phone.connect();
        phone.info();
        phone.play();
    }
}
