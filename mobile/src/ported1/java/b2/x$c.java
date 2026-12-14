package b2;

/** RelatedToImportExportSettingsExtensions.kt */
public final class x$c extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final b2.w e;
    public final androidx.fragment.app.Fragment i;
    public final int j;
    public final android.app.Activity k;
    public final android.view.View l;

    public x$c(b2.w item, androidx.fragment.app.Fragment fragment, int value, android.app.Activity activity, android.view.View view) {
        super(1);
        this.e = item;
        this.i = fragment;
        this.j = value;
        this.k = activity;
        this.l = view;
    }

    public final void a(y4.o requestResult) {
        kotlin.jvm.internal.p.g((Object) requestResult, "requestResult");
        int[] array = b2.x$c$a.a;
        int value = ((Enum) requestResult).ordinal();
        int value2 = array[value];
        if (value2 == 1) {
            b2.w item = this.e;
            androidx.fragment.app.Fragment fragment = this.i;
            int value3 = this.j;
            b2.x.o(item, fragment, value3);
            return;
        }
        if (value2 == 2) {
            android.app.Activity activity = this.k;
            android.view.View view = this.l;
            b2.p0 item2 = b2.p0.Import;
            b2.x.e(activity, view, item2);
            return;
        }
        if (value2 == 3) {
            android.view.View view2 = this.l;
            b2.p0 item3 = b2.p0.Import;
            b2.x.d(view2, item3);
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
