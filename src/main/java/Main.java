import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Race race = new Race();
        Scanner scanner = new Scanner(System.in);

        for (int i = 1; i <= 3; i++) {
            System.out.println("Введите название машины №" + i + ":");
            String name = scanner.nextLine().trim();

            while (name.isEmpty()) {
                System.out.println("Название не может быть пустым. Введите название машины №" + i + ":");
                name = scanner.nextLine().trim();
            }

            int speed;
            while (true) {
                System.out.println("Введите скорость машины №" + i + ":");
                String speedText = scanner.nextLine().trim();
                Scanner speedScanner = new Scanner(speedText);

                if (speedScanner.hasNextInt()) {
                    speed = speedScanner.nextInt();
                    if (speed > 0 && speed <= 250 && !speedScanner.hasNext()) {
                        break;
                    }
                }

                System.out.println("Введите целое число от 1 до 250.");
            }

            Car car = new Car(name, speed);
            race.addCar(car);
        }

        System.out.println("Самая быстрая машина: " + race.leaderName);
    }
}
