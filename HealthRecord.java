// Papitchaya Homjan 650610875
public class HealthRecord {
    private int height;
    private static final int MIN_PERMITTED_HEIGHT = 30;
    private static final int MAX_PERMITTED_HEIGHT = 275;
    private static final int DEFAULT_HEIGHT = 165;
    private static int tallestHeight = MIN_PERMITTED_HEIGHT;
    private static int shortestHeight = MAX_PERMITTED_HEIGHT;
    private static int counter = 0;             // count number of objects created
    private static double averageHeight = 0.0;  // track average height

    public HealthRecord(int height) {
        this.setHeight(height);                 // เรียก setHeight() เพื่อตรวจสอบค่าและอัปเดตสถิติ
        counter++;                              // เพื่อนจำนวนนับหลีง setHeight() เพื่อให้สูตร average ใช้ n เดิม
    }

    public int getHeight() {
        return height;
    }

    public void setHeight(int height) {
        //กำหนดค่าความสูง แล้วก็ตรวจสอบเงื่อนไขว่าความสูงที่รับมาอยู่ในช่วง 30-275
        if (MIN_PERMITTED_HEIGHT <= height && height <= MAX_PERMITTED_HEIGHT)
            this.height = height;
        else
            this.height = DEFAULT_HEIGHT;       //  ถ้าอยู่นอกช่วงใช้ 165

        // อัปเดตความสูงสูงสุดเดิม หากค่าที่รับเข้ามามากกว่าสถิติเดิม
        if(this.height > tallestHeight) {
            tallestHeight = this.height;
        }


        // อัปเดตความสูงต่ำสุดเดิม หากค่าที่รับเข้ามาต่ำกว่าสถิติเดิม
        if (this.height < shortestHeight) {
            shortestHeight = this.height;
        }

        // อัปเดตค่าความสูง
        averageHeight = (averageHeight * counter + this.height) / (counter + 1);
    }

    // ดึึงค่าความสูงมากสุดจากทุก object ที่เคยสร้างผ่าน class
    public static int getTallestHeight() {
        return tallestHeight;
    }

    // ดึึงค่าความสูงน้อยสุดจากทุก object ที่เคยสร้างผ่าน class
    public static int getShortestHeight() {
        return shortestHeight;
    }

    // ดึงค่าเฉลี่ยความสูงจากทุก object ที่เคยสร้าง
    public static double getAverageHeight() {
        return averageHeight;
    }

    // คืนค่าข้อมูลความสูงเป็นข้อความ
    public String getDetails() {
        return "Height (cm): " + getHeight();
    }

    // คืนค่าสถิติรวมของทั้งห้อง (สูงสุด ต่ำสุด และค่าเฉลี่ยทศนิยม 2 ตำแหน่ง)
    public static String getClassDetails() {
        return "The tallest height (cm): " + getTallestHeight() + "\n" +
                "The shortest height (cm): " + getShortestHeight() + "\n" +
        String.format("The average height (cm): %.2f", getAverageHeight());
    }
}
