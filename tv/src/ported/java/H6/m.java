package H6;

/** Ranges.kt */
public class m {
    public m() {}

    public static final void a(boolean flag, Number step) {
        kotlin.jvm.internal.p.f((Object) step, "step");
        if (!flag) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Step must be positive, was: ");
            stringBuilder.append((Object) step);
            stringBuilder.append((char) 46);
            String text = stringBuilder.toString();
            IllegalArgumentException illegalArgumentException = new IllegalArgumentException(text);
            throw illegalArgumentException;
        }
    }
}
