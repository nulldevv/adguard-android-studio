package f2;

/** TabFragment.kt */
public final class L$i extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final f2.L e;

    public L$i(f2.L item) {
        super(1);
        this.e = item;
    }

    public final Boolean a(v2.p dialogType) {
        kotlin.jvm.internal.p.g((Object) dialogType, "dialogType");
        f2.L item = this.e;
        androidx.fragment.app.FragmentActivity fragmentActivity = ((androidx.fragment.app.Fragment) item).getActivity();
        f2.L item2 = this.e;
        com.adguard.android.ui.viewmodel.browser.BrowserViewModel browserViewModel = ((f2.l) item2).I();
        f2.L item3 = this.e;
        String text = item3.b1();
        s1.d item4 = browserViewModel.n0(text);
        if (item4 == null) {
            boolean flag = g2.b.c((g2.a) item, (android.app.Activity) fragmentActivity, (android.graphics.drawable.Drawable) null, dialogType);
            return Boolean.valueOf(flag);
        }
        f2.L item5 = this.e;
        android.graphics.drawable.Drawable drawable = f2.L.t0(item5, item4);
        boolean flag2 = g2.b.c((g2.a) item, (android.app.Activity) fragmentActivity, drawable, dialogType);
        return Boolean.valueOf(flag2);
    }

    public Object invoke(Object object) {
        v2.p item = (v2.p) object;
        Boolean item2 = this.a(item);
        return item2;
    }
}
