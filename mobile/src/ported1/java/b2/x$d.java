package b2;

/** RelatedToImportExportSettingsExtensions.kt */
public final class x$d extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final b2.w e;
    public final androidx.fragment.app.Fragment i;
    public final int j;
    public final t7.a k;
    public final android.app.Activity l;
    public final android.view.View m;

    public x$d(b2.w item, androidx.fragment.app.Fragment fragment, int value, t7.a item2, android.app.Activity activity, android.view.View view) {
        super(1);
        this.e = item;
        this.i = fragment;
        this.j = value;
        this.k = item2;
        this.l = activity;
        this.m = view;
    }

    public final void a(y4.o requestResult) {
        kotlin.jvm.internal.p.g((Object) requestResult, "requestResult");
        int[] array = b2.x$d$a.a;
        int value = ((Enum) requestResult).ordinal();
        int value2 = array[value];
        if (value2 == 1) {
            b2.w item = this.e;
            androidx.fragment.app.Fragment fragment = this.i;
            int value3 = this.j;
            t7.a item2 = this.k;
            b2.x.n(item, fragment, value3, item2);
            return;
        }
        if (value2 == 2) {
            android.app.Activity activity = this.l;
            android.view.View view = this.m;
            b2.p0 item3 = b2.p0.Export;
            b2.x.e(activity, view, item3);
            return;
        }
        if (value2 == 3) {
            android.view.View view2 = this.m;
            b2.p0 item4 = b2.p0.Export;
            b2.x.d(view2, item4);
            return;
        }
    }

    public Object invoke(Object object) {
        y4.o item = (y4.o) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
