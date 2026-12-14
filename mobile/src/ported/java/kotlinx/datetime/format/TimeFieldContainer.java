package kotlinx.datetime.format;

/** LocalTimeFormat.kt */
public interface TimeFieldContainer {
    kotlinx.datetime.format.AmPmMarker getAmPm();

    kotlinx.datetime.internal.DecimalFraction getFractionOfSecond();

    Integer getHour();

    Integer getHourOfAmPm();

    Integer getMinute();

    Integer getNanosecond();

    Integer getSecond();

    void setAmPm(kotlinx.datetime.format.AmPmMarker amPmMarker);

    void setFractionOfSecond(kotlinx.datetime.internal.DecimalFraction decimalFraction);

    void setHour(Integer integer);

    void setHourOfAmPm(Integer integer);

    void setMinute(Integer integer);

    void setNanosecond(Integer integer);

    void setSecond(Integer integer);
}
