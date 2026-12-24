import java.time.LocalDate;

public interface PricingStrategy {
    int chargesTillNow(LocalDate date);
}
