package kotlinx.datetime.internal.format;

/** Predicate.kt */
public final class Truth implements kotlinx.datetime.internal.format.Predicate {
    public static final kotlinx.datetime.internal.format.Truth INSTANCE;

    static {
        kotlinx.datetime.internal.format.Truth truth = new kotlinx.datetime.internal.format.Truth();
        INSTANCE = truth;
    }

    private Truth() {}

    public boolean test(Object object) {
        return true;
    }
}
