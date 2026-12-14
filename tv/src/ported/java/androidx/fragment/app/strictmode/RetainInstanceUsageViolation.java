package androidx.fragment.app.strictmode;

/** RetainInstanceUsageViolation.kt */
public abstract class RetainInstanceUsageViolation extends androidx.fragment.app.strictmode.Violation {
    public RetainInstanceUsageViolation(androidx.fragment.app.Fragment fragment, String text) {
        super(fragment, text);
        kotlin.jvm.internal.p.f((Object) fragment, "fragment");
    }

    public RetainInstanceUsageViolation(androidx.fragment.app.Fragment fragment, String text, int value, kotlin.jvm.internal.h item) {
        this(fragment, ((value & 2) != 0 ? null : text));
    }
}
