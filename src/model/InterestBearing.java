package model;

import java.math.BigDecimal;

public interface InterestBearing {
    void calculateInterest();
    BigDecimal getInterestRate();
}
