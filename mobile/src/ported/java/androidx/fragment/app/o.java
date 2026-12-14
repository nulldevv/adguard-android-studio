package androidx.fragment.app;

/** R8$$SyntheticClass */
public final class o implements androidx.core.util.Consumer {
    public final androidx.fragment.app.FragmentManager e;

    public o(androidx.fragment.app.FragmentManager fragmentManager) {
        this.e = fragmentManager;
    }

    public final void accept(Object object) {
        androidx.fragment.app.FragmentManager fragmentManager = this.e;
        android.content.res.Configuration configuration = (android.content.res.Configuration) object;
        androidx.fragment.app.FragmentManager.e(fragmentManager, configuration);
    }
}
