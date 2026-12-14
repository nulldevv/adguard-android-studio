package o2;

/** LowLevelSettingActions.kt */
public final class O$s$a extends kotlin.jvm.internal.r implements t7.a {
    public final o2.O$e e;
    public final t7.a i;
    public final y4.b j;
    public final C5.c k;
    public final android.content.Context l;

    public O$s$a(o2.O$e item, t7.a item2, y4.b item3, C5.c item4, android.content.Context context) {
        super(0);
        this.e = item;
        this.i = item2;
        this.j = item3;
        this.k = item4;
        this.l = context;
    }

    public Object invoke() {
        this.invokeTyped();
        e7.E item = e7.E.a;
        return item;
    }

    public final void invokeTyped() {
        o2.O$e item = this.e;
        if (item != null) {
            C5.c item2 = this.k;
            Object object = item2.a();
            com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT constructLEIT = (com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) object;
            if (constructLEIT == null) {
                return;
            }
            android.content.Context context = this.l;
            o2.O$e item3 = this.e;
            int value = item3.b();
            o2.O$e item4 = this.e;
            java.util.List list = item4.a();
            Object[] array = new Object[0];
            Object[] array2 = ((java.util.Collection) list).toArray(array);
            int length = array2.length;
            Object[] array3 = java.util.Arrays.copyOf(array2, length);
            String text = context.getString(value, array3);
            kotlin.jvm.internal.p.f((Object) text, "getString(...)");
            constructLEIT.z((CharSequence) text, 1);
            return;
        }
        t7.a item5 = this.i;
        if (item5 == null) {
            y4.b item6 = this.j;
            ((y4.d) item6).dismiss();
            return;
        }
        item5.invoke();
        y4.b item7 = this.j;
        ((y4.d) item7).dismiss();
    }
}
