package androidx.fragment.app.strictmode;

/** TargetFragmentUsageViolation.kt */
public abstract class TargetFragmentUsageViolation extends androidx.fragment.app.strictmode.Violation {
    public TargetFragmentUsageViolation(androidx.fragment.app.Fragment fragment, String text) {
        super(fragment, text);
        kotlin.jvm.internal.p.f((Object) fragment, "fragment");
    }

    public TargetFragmentUsageViolation(androidx.fragment.app.Fragment fragment, String text, int value, kotlin.jvm.internal.h item) {
        this(fragment, ((value & 2) != 0 ? null : text));
    }
}
