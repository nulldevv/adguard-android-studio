package androidx.fragment.app;

/** R8$$SyntheticClass */
public final class q implements androidx.core.util.Consumer {
    public final androidx.fragment.app.FragmentManager e;

    public q(androidx.fragment.app.FragmentManager fragmentManager) {
        this.e = fragmentManager;
    }

    public final void accept(Object object) {
        androidx.fragment.app.FragmentManager fragmentManager = this.e;
        androidx.core.app.MultiWindowModeChangedInfo multiWindowModeChangedInfo = (androidx.core.app.MultiWindowModeChangedInfo) object;
        androidx.fragment.app.FragmentManager.d(fragmentManager, multiWindowModeChangedInfo);
    }
}
