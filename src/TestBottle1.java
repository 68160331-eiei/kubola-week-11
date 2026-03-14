public class TestBottle1 {
    public static void main(String[] args) {
        Bottle1 b1, b2;
        b1 = new Bottle1(3, 0); // ขวด 3 ลิตร
        b2 = new Bottle1(5, 0); // ขวด 5 ลิตร

        System.out.println("----------- Start -----------");
        b1.showInfo();
        b2.showInfo();

        // Step 1: เติมน้ำขวด 5 ลิตร
        b2.filled();
        System.out.println("----- Fill bottle b2 (5L) -----");
        b1.showInfo();
        b2.showInfo();

        // Step 2: เทจาก 5L ไป 3L จนเต็ม
        b2.pourUntilFull(b1);
        System.out.println("----- Pour from b2 to b1 -----");
        b1.showInfo();
        b2.showInfo(); // b2 จะเหลือ 2 ลิตร

        // Step 3: เทขวด 3 ลิตรทิ้ง
        b1.pourAll();
        System.out.println("----- Empty bottle b1 -----");
        b1.showInfo();
        b2.showInfo();

        // Step 4: เท 2 ลิตรที่เหลือจาก b2 ไป b1
        b2.pourAll(b1);
        System.out.println("----- Pour remaining water to b1 -----");
        b1.showInfo();
        b2.showInfo();

        // Step 5: เติมขวด 5 ลิตรอีกครั้ง
        b2.filled();
        System.out.println("----- Fill bottle b2 again -----");
        b1.showInfo();
        b2.showInfo();

        // Step 6: เทใส่ b1 จนเต็ม (b1 เดิมมีอยู่ 2L เติมได้อีกแค่ 1L)
        b2.pourUntilFull(b1);
        System.out.println("----- Pour from b2 to b1 until full -----");
        b1.showInfo();
        b2.showInfo(); // b2 เดิมมี 5L หักออกไป 1L จะเหลือ 4L พอดี!

        System.out.println("Now bottle b2 has 4 litres!");
    }
}