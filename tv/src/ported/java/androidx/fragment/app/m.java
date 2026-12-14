package androidx.fragment.app;

/** R8$$SyntheticClass */
public final class m implements androidx.activity.contextaware.OnContextAvailableListener {
    public final androidx.fragment.app.FragmentActivity a;

    public m(androidx.fragment.app.FragmentActivity fragmentActivity) {
        this.a = fragmentActivity;
    }

    public final void onContextAvailable(android.content.Context context) {
        androidx.fragment.app.FragmentActivity fragmentActivity = this.a;
        androidx.fragment.app.FragmentActivity.f(fragmentActivity, context);
    }
}
