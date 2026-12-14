package c8;

/** LimitedDispatcher.kt */
public final class n {
    private n() {}

    public static final void a(int value) {
        if (value < 1) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Expected positive parallelism level, but got ");
            stringBuilder.append(value);
            String text = stringBuilder.toString();
            String text2 = text.toString();
            IllegalArgumentException illegalArgumentException = new IllegalArgumentException(text2);
            throw illegalArgumentException;
        }
    }
}
