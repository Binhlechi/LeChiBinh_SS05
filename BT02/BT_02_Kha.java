package BT02;

public class BT_02_Kha {
    public static void main(String[] args) {
        final int LOOP = 1_000_000;
        String s = "Hello";
        long start = System.currentTimeMillis();
        for (int i = 0; i < LOOP; i++) {
            s = s + "World";
        }
        long end = System.currentTimeMillis();
        long stringTime = end - start;
        System.out.println("Thời gian dùng string: " + stringTime + " ms");
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < LOOP; i++) {
            sb.append("World");
        }
        end = System.currentTimeMillis();
        long stringBuilderTime = end - start;
        System.out.println("Thơi gian dùng StringBuilder: " + stringBuilderTime + " ms");
        StringBuffer sf = new StringBuffer("Hello");
        start = System.currentTimeMillis();
        for (int i = 0; i < LOOP; i++) {
            sf.append(" World");
        }
        end = System.currentTimeMillis();
        long stringBufferTime = end - start;
        System.out.println("Thời gian dùng StringBuffer: " + stringBufferTime + " ms");

        // Nhận xét
        System.out.println("\n--- Nhận xét hiệu suất ---");
        System.out.println("String        : Chậm nhất do bất biến (tạo object mới mỗi lần nối)");
        System.out.println("StringBuilder : Nhanh nhất, phù hợp khi nối chuỗi nhiều, dùng trong single-thread");
        System.out.println("StringBuffer  : Nhanh hơn String nhưng chậm hơn StringBuilder vì có đồng bộ hóa, phù hợp cho multi-thread");
    }
}
