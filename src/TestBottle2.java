public class TestBottle2 {
    public static void main(String[] args) {
        Bottle2 b1, b2;
        b1 = new Bottle2(3, 0); // ขวด 3 ลิตร เริ่มต้นที่ 0
        b2 = new Bottle2(5, 0); // ขวด 5 ลิตร เริ่มต้นที่ 0

        System.out.println("---------- Start ----------");
        b1.showInfo();
        b2.showInfo();

        // Step 1 เติมน้ำเต็มขวด 5 ลิตร
        System.out.println("\nStep 1: Fill bottle 5 litre");
        b2.filled();
        b1.showInfo();
        b2.showInfo();

        // Step 2 เทจาก 5L -> 3L ให้เต็ม
        System.out.println("\nStep 2: Pour from bottle 5L to bottle 3L until full");
        b2.pourUntilFull(b1);
        b1.showInfo();
        b2.showInfo();

        System.out.println("\n Result: Bottle 5 litre now has 2 litres.");
    }
}