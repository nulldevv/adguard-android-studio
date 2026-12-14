package androidx.fragment.app;

/** R8$$SyntheticClass */
public final class k implements androidx.core.util.Consumer {
    public final androidx.fragment.app.FragmentActivity e;

    public k(androidx.fragment.app.FragmentActivity fragmentActivity) {
        this.e = fragmentActivity;
    }

    public final void accept(Object object) {
        androidx.fragment.app.FragmentActivity fragmentActivity = this.e;
        android.content.res.Configuration configuration = (android.content.res.Configuration) object;
        androidx.fragment.app.FragmentActivity.n(fragmentActivity, configuration);
    }
}
