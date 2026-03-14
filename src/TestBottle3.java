public class TestBottle3 {
    public static void main(String[] args) {
        Bottle3 b1, b2;
        b1 = new Bottle3(3, 0); // ขวด 3 ลิตร
        b2 = new Bottle3(5, 0); // ขวด 5 ลิตร

        System.out.println("---------- Start ----------");
        b1.showInfo();
        b2.showInfo();

        // nStep 1: เติมน้ำเต็มขวด 3 ลิตร
        System.out.println("\nnStep 1: Fill bottle 3 litre");
        b1.filled();
        b1.showInfo();
        b2.showInfo();

        // nStep 2: เทน้ำทั้งหมดจากขวด 3L ไปขวด 5L
        System.out.println("\nnStep 2: Pour all water from bottle 3L to bottle 5L");
        b1.pourAll(b2);
        b1.showInfo();
        b2.showInfo();

        // nStep 3: เติมน้ำเต็มขวด 3 ลิตรอีกครั้ง
        System.out.println("\nnStep 3: Fill bottle 3 litre again");
        b1.filled();
        b1.showInfo();
        b2.showInfo();

        // nStep 4: เทจากขวด 3L ไปขวด 5L จนกว่าขวด 5L จะเต็ม
        System.out.println("\nnStep 4: Pour from bottle 3L to bottle 5L until full");
        b1.pourUntilFull(b2);
        b1.showInfo();
        b2.showInfo();

        System.out.println("\nn Result: Bottle 3 litre now has 1 litre.");
    }
}