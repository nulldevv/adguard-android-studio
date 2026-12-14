package androidx.core.content;

/** R8$$SyntheticClass */
public final class i implements androidx.core.util.Predicate {
    public i() {}

    public final boolean test(Object object) {
        android.content.ComponentName componentName = (android.content.ComponentName) object;
        return androidx.core.content.IntentSanitizer$Builder.j(componentName);
    }
}
