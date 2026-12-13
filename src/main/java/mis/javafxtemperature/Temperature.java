package mis.javafxtemperature;

public class Temperature {

    private double celsius;

    // 建構子
    public Temperature() {
        System.out.println("新溫度物件產生！");
    }

    public Temperature(double c) {
        celsius = c;
    }

    // 計算華氏溫度
    public double toFahrenheit() {
        return celsius * 9 / 5 + 32;
    }

    // 判斷溫度評語
    public String suggest() {
        if (celsius < 15) {
            return "天氣寒冷！";
        } else if (celsius <= 27) {
            return "天氣舒適！";
        } else {
            return "天氣炎熱！";
        }
    }

    // 設定攝氏溫度
    public void setCelsius(double c) {
        celsius = c;
    }

    // 顯示資料
    public void info() {
        System.out.println("攝氏溫度：" + celsius);
        System.out.println("華氏溫度：" + toFahrenheit());
        System.out.println("溫度評語：" + suggest());
    }
}