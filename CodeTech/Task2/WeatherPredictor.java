import java.util.Scanner;

public class WeatherPredictor {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter a city name: ");
        String city = scanner.nextLine().trim();

        String temp, feelsLike, humidity, description;

        switch (city.toLowerCase()) {
            case "chennai":
                temp = "32.1";
                feelsLike = "36.0";
                humidity = "70";
                description = "Humid and partly cloudy";
                break;
            case "mumbai":
                temp = "30.5";
                feelsLike = "33.4";
                humidity = "80";
                description = "Cloudy with light showers";
                break;
            case "delhi":
                temp = "35.2";
                feelsLike = "38.5";
                humidity = "45";
                description = "Sunny and dry";
                break;
            case "bengaluru":
                temp = "27.6";
                feelsLike = "28.0";
                humidity = "60";
                description = "Cool with scattered clouds";
                break;
            case "kolkata":
                temp = "33.4";
                feelsLike = "36.1";
                humidity = "75";
                description = "Hot and humid";
                break;
            default:
                temp = "29.0";
                feelsLike = "30.0";
                humidity = "65";
                description = "Data not found, showing default values";
                break;
        }
        System.out.println("\nWeather Report for " + capitalize(city) + ":");
        System.out.println("---------------------------------------------");
        System.out.println("Temperature : " + temp + "°C");
        System.out.println("Feels Like  : " + feelsLike + "°C");
        System.out.println("Humidity    : " + humidity + "%");
        System.out.println("Condition   : " + description);
        
        scanner.close();
    }

    private static String capitalize(String city) {
        if (city == null || city.isEmpty()) return city;
        return city.substring(0, 1).toUpperCase() + city.substring(1).toLowerCase();
    }
}
