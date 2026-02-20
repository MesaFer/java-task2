import java.lang.reflect.Array;
import java.util.Calendar;

public class CarPark {
    private static final int CUR_YEAR = Calendar.getInstance().get(java.util.Calendar.YEAR);
    private int[] carYears;

    public CarPark() {
        carYears = new int[50];
    }

    public int[] getCarYears() {
        return carYears;
    }

    public void createCarPark(){
        for (int i = 0; i < carYears.length; i++) {
            carYears[i] = (int) (Math.random() * 25 + 2000);
        }
    }

    public int averageAge(){
        int sum = 0;
        for (int i = 0; i < carYears.length; i++) {
            sum += CUR_YEAR - carYears[i];
        }
        return sum / carYears.length;
    }
}
