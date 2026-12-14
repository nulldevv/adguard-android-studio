package androidx.core.view;

/** R8$$SyntheticClass */
public final class F implements androidx.core.util.Supplier {
    public final android.view.ViewConfiguration a;

    public F(android.view.ViewConfiguration viewConfiguration) {
        this.a = viewConfiguration;
    }

    public final Object get() {
        android.view.ViewConfiguration viewConfiguration = this.a;
        int value = viewConfiguration.getScaledMaximumFlingVelocity();
        Integer integer = Integer.valueOf(value);
        return integer;
    }
}
