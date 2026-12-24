import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class FlatRateStrategy implements PricingStrategy{
    public int chargesTillNow(LocalDate date){
        int pricePerDay = 10;
        int freeDays = 14;

        long daysKept = ChronoUnit.DAYS.between(date, LocalDate.now());

        if(daysKept > freeDays){
            return (int) (pricePerDay * (daysKept - freeDays));
        }
        return 0;
    }
}
