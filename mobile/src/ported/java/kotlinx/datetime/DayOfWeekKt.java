package kotlinx.datetime;

/** DayOfWeek.kt */
public final class DayOfWeekKt {
    private DayOfWeekKt() {}

    public static final java.time.DayOfWeek DayOfWeek(int value) {
        if (1 > value) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Expected ISO day-of-week number in 1..7, got ");
            stringBuilder.append(value);
            String text = stringBuilder.toString();
            String text2 = text.toString();
            IllegalArgumentException illegalArgumentException = new IllegalArgumentException(text2);
            throw illegalArgumentException;
        }
        if (value >= 8) {
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("Expected ISO day-of-week number in 1..7, got ");
            stringBuilder2.append(value);
            String text3 = stringBuilder2.toString();
            String text4 = text3.toString();
            IllegalArgumentException illegalArgumentException2 = new IllegalArgumentException(text4);
            throw illegalArgumentException2;
        }
        m7.a item = kotlinx.datetime.DayOfWeekKt$EntriesMappings.entries$0;
        int value2 = (value - 1);
        Object object = ((java.util.List) item).get(value2);
        return (java.time.DayOfWeek) object;
    }

    public static final int getIsoDayNumber(java.time.DayOfWeek dayOfWeek) {
        kotlin.jvm.internal.p.g((Object) dayOfWeek, "<this>");
        int value = ((Enum) dayOfWeek).ordinal();
        return (value + 1);
    }
}
