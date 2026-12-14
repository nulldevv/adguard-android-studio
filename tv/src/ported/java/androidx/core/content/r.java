package androidx.core.content;

/** R8$$SyntheticClass */
public final class r implements androidx.core.util.Predicate {
    public r() {}

    public final boolean test(Object object) {
        android.content.ComponentName componentName = (android.content.ComponentName) object;
        return androidx.core.content.IntentSanitizer$Builder.a(componentName);
    }
}
