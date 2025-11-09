package h3;

public class H3_main {
    public static void main(String[] args) {

        float celsiusFloat = 25.4f;
        double celsiusDouble = 25.4;

        float fahrenheitFloat = celsiusFloat * (9f / 5f) + 32f;
        double fahrenheitDouble = celsiusDouble * (9.0 / 5.0) + 32.0;

        System.out.println("Temperaturkonvertierung");
        System.out.println(celsiusFloat + "°C ->" + fahrenheitFloat + "°F");
        System.out.println(celsiusDouble + "°C ->" + fahrenheitDouble + "°F");
    }
}
