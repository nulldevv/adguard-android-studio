package androidx.core.content;

/** R8$$SyntheticClass */
public final class e implements androidx.core.util.Predicate {
    public final String a;

    public e(String text) {
        this.a = text;
    }

    public final boolean test(Object object) {
        String text = this.a;
        android.content.ComponentName componentName = (android.content.ComponentName) object;
        return androidx.core.content.IntentSanitizer$Builder.c(text, componentName);
    }
}
