package androidx.core.view;

/** R8$$SyntheticClass */
public final class G implements androidx.core.util.Supplier {
    public final android.view.ViewConfiguration a;

    public G(android.view.ViewConfiguration viewConfiguration) {
        this.a = viewConfiguration;
    }

    public final Object get() {
        android.view.ViewConfiguration viewConfiguration = this.a;
        int value = viewConfiguration.getScaledMinimumFlingVelocity();
        Integer integer = Integer.valueOf(value);
        return integer;
    }
}
