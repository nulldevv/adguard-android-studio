package androidx.core.content;

/** R8$$SyntheticClass */
public final class h implements androidx.core.util.Predicate {
    public final android.content.ComponentName a;

    public h(android.content.ComponentName componentName) {
        this.a = componentName;
    }

    public final boolean test(Object object) {
        android.content.ComponentName componentName = this.a;
        android.content.ComponentName componentName2 = (android.content.ComponentName) object;
        return componentName.equals((Object) componentName2);
    }
}
