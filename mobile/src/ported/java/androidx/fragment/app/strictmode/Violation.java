package androidx.fragment.app.strictmode;

/** Violation.kt */
public abstract class Violation extends RuntimeException {
    private final androidx.fragment.app.Fragment fragment;

    public Violation(androidx.fragment.app.Fragment fragment, String text) {
        super(text);
        kotlin.jvm.internal.p.g((Object) fragment, "fragment");
        this.fragment = fragment;
    }

    public Violation(androidx.fragment.app.Fragment fragment, String text, int value, kotlin.jvm.internal.h item) {
        this(fragment, ((value & 2) != 0 ? null : text));
    }

    public final androidx.fragment.app.Fragment getFragment() {
        return this.fragment;
    }
}
