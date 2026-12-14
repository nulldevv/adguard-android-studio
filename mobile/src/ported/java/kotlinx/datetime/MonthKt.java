package kotlinx.datetime;

/** Month.kt */
public final class MonthKt {
    private MonthKt() {}

    public static final java.time.Month Month(int value) {
        if (1 > value) {
            String text = "Failed requirement.".toString();
            IllegalArgumentException illegalArgumentException = new IllegalArgumentException(text);
            throw illegalArgumentException;
        }
        if (value >= 13) {
            String text2 = "Failed requirement.".toString();
            IllegalArgumentException illegalArgumentException2 = new IllegalArgumentException(text2);
            throw illegalArgumentException2;
        }
        m7.a item = kotlinx.datetime.MonthKt$EntriesMappings.entries$0;
        int value2 = (value - 1);
        Object object = ((java.util.List) item).get(value2);
        return (java.time.Month) object;
    }

    public static final int getNumber(java.time.Month month) {
        kotlin.jvm.internal.p.g((Object) month, "<this>");
        int value = ((Enum) month).ordinal();
        return (value + 1);
    }
}
