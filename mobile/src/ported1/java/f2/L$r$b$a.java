package f2;

/** TabFragment.kt */
public final class L$r$b$a extends kotlin.jvm.internal.r implements t7.a {
    public final f2.L e;

    public L$r$b$a(f2.L item) {
        super(0);
        this.e = item;
    }

    public Object invoke() {
        this.invokeTyped();
        e7.E item = e7.E.a;
        return item;
    }

    public final void invokeTyped() {
        f2.L item = this.e;
        androidx.fragment.app.FragmentActivity fragmentActivity = ((androidx.fragment.app.Fragment) item).getActivity();
        if (fragmentActivity != null) {
            g5.k item2 = g5.k.a;
            Boolean item3 = Boolean.TRUE;
            e7.n item4 = e7.t.a((Object) "navigate to private browser settings", (Object) item3);
            e7.n[] array = new e7.n[] {item4};
            android.os.Bundle bundle = androidx.core.os.BundleKt.bundleOf(array);
            Class type = com.adguard.android.ui.activity.MainActivity.class;
            g5.k.x(item2, (android.content.Context) fragmentActivity, type, bundle, (android.content.Intent) null, (android.net.Uri) null, 0x10000000, 24, (Object) null);
            return;
        }
    }
}
