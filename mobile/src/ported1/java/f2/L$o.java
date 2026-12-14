package f2;

/** TabFragment.kt */
public final class L$o extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function2 {
    public final com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView e;
    public final androidx.appcompat.widget.Toolbar i;

    public L$o(com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView collapsingView, androidx.appcompat.widget.Toolbar toolbar) {
        super(2);
        this.e = collapsingView;
        this.i = toolbar;
    }

    public final void a(double value, int value2) {
        com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView collapsingView = this.e;
        int value3 = collapsingView.getOffset();
        if (value3 != 0) {
            androidx.appcompat.widget.Toolbar toolbar = this.i;
            kotlin.jvm.internal.p.f((Object) toolbar, "$toolbar");
            W4.r.c((android.view.View) toolbar);
            return;
        }
        androidx.appcompat.widget.Toolbar toolbar2 = this.i;
        kotlin.jvm.internal.p.f((Object) toolbar2, "$toolbar");
        W4.r.b((android.view.View) toolbar2, false, 1, (Object) null);
    }

    public Object invoke(Object object, Object object2) {
        Number number = (Number) object;
        double value = number.doubleValue();
        Number number2 = (Number) object2;
        int value2 = number2.intValue();
        this.a(value, value2);
        e7.E item = e7.E.a;
        return item;
    }
}
