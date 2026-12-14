package androidx.fragment.app;

/** R8$$SyntheticClass */
public final class p implements androidx.core.util.Consumer {
    public final androidx.fragment.app.FragmentManager e;

    public p(androidx.fragment.app.FragmentManager fragmentManager) {
        this.e = fragmentManager;
    }

    public final void accept(Object object) {
        androidx.fragment.app.FragmentManager fragmentManager = this.e;
        Integer integer = (Integer) object;
        androidx.fragment.app.FragmentManager.a(fragmentManager, integer);
    }
}
