public class Race {
    String leaderName = "";
    int leaderDistance = 0;
    void addCar(Car car){
        int distance = 24 * car.speed;
        if(distance>leaderDistance){
            leaderDistance = distance;
            leaderName = car.name;
        }

    }
}