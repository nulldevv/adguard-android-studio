package kotlinx.datetime.format;

/** LocalDateFormat.kt */
public interface DateFieldContainer {
    Integer getDayOfMonth();

    Integer getDayOfYear();

    Integer getIsoDayOfWeek();

    Integer getMonthNumber();

    Integer getYear();

    void setDayOfMonth(Integer integer);

    void setDayOfYear(Integer integer);

    void setIsoDayOfWeek(Integer integer);

    void setMonthNumber(Integer integer);

    void setYear(Integer integer);
}
