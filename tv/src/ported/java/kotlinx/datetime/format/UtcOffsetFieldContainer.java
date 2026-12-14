package kotlinx.datetime.format;

/** UtcOffsetFormat.kt */
public interface UtcOffsetFieldContainer {
    Integer getMinutesOfHour();

    Integer getSecondsOfMinute();

    Integer getTotalHoursAbs();

    Boolean isNegative();

    void setMinutesOfHour(Integer integer);

    void setNegative(Boolean item);

    void setSecondsOfMinute(Integer integer);

    void setTotalHoursAbs(Integer integer);
}
