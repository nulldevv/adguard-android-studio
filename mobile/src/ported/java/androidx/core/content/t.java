package androidx.core.content;

/** R8$$SyntheticClass */
public final class t implements androidx.core.util.Predicate {
    public t() {}

    public final boolean test(Object object) {
        android.content.ClipData clipData = (android.content.ClipData) object;
        return androidx.core.content.IntentSanitizer$Builder.q(clipData);
    }
}
