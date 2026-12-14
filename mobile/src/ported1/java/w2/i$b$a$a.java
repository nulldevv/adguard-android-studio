package w2;

/** RelatedToLicenseExtensions.kt */
public final class i$b$a$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final t7.a e;
    public final int i;
    public final android.app.Activity j;
    public final z.e k;

    public i$b$a$a(t7.a item, int value, android.app.Activity activity, z.e item2) {
        super(1);
        this.e = item;
        this.i = value;
        this.j = activity;
        this.k = item2;
    }

    public static void a(t7.a item, int value, android.app.Activity activity, z.e item2, android.view.View view, y4.p item3) {
        w2.i$b$a$a.c(item, value, activity, item2, view, item3);
    }

    public static final void c(t7.a item, int value, android.app.Activity activity, z.e item2, android.view.View view, y4.p dialog) {
        kotlin.jvm.internal.p.g((Object) item, "$onCheckLicenseState");
        kotlin.jvm.internal.p.g((Object) activity, "$activity");
        kotlin.jvm.internal.p.g((Object) item2, "$refPage");
        kotlin.jvm.internal.p.g((Object) view, "<anonymous parameter 0>");
        kotlin.jvm.internal.p.g((Object) dialog, "dialog");
        v3.d item3 = v3.d.a;
        Class type = m3.N.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.H.b(type);
        Object object = item3.f((Object) kClass, (String) null);
        m3.N item4 = (m3.N) object;
        m3.P item5 = item4.getBackground();
        w2.i$b$a$a$a item6 = new w2.i$b$a$a$a(item, dialog, value, activity, item2);
        item5.d((t7.a) item6);
    }

    public final void b(E4.e item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$preview");
        t7.a item2 = this.e;
        int value = this.i;
        android.app.Activity activity = this.j;
        z.e item3 = this.k;
        w2.l item4 = new w2.l(item2, value, activity, item3);
        item.a((E4.f) item4);
    }

    public Object invoke(Object object) {
        E4.e item = (E4.e) object;
        this.b(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
