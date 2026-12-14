package B0;
import n6.q;
import m6.E;
import e4.b;
import e.j;
import e.d;
import K3.c;
import J3.a;
import B0.e$e$b;
import B0.e$e$a;

/** SlowDownNotificationManager.kt */
public final class e$e extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function2 {
    public final java.util.List e;

    public e$e(java.util.List list) {
        super(2);
        this.e = list;
    }

    public final void a(a item, android.content.Context context) {
        kotlin.jvm.internal.p.f((Object) item, "$this$null");
        kotlin.jvm.internal.p.f((Object) context, "context");
        java.util.List list = this.e;
        int value = j.T0;
        String text = context.getString(value);
        kotlin.jvm.internal.p.e((Object) text, "getString(...)");
        e$e$b item2 = new e$e$b(context);
        String text2 = q.v0((Iterable) list, (CharSequence) text, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (kotlin.jvm.functions.Function1) item2, 30, (Object) null);
        b item3 = item.p();
        int value2 = j.T1;
        item3.f(value2);
        b item4 = item.j();
        int value3 = j.S1;
        Object[] array = new Object[] {text2};
        String text3 = context.getString(value3, array);
        kotlin.jvm.internal.p.e((Object) text3, "getString(...)");
        item4.g((CharSequence) text3);
        int value4 = d.b;
        item.w(value4);
        c item5 = c.BroadcastReceiver;
        java.util.List list2 = this.e;
        e$e$a item6 = new e$e$a(context, list2);
        item.e(item5, (kotlin.jvm.functions.Function2) item6);
        item.v(true);
    }

    public Object invoke(Object object, Object object2) {
        a item = (a) object;
        android.content.Context context = (android.content.Context) object2;
        this.a(item, context);
        E item2 = E.a;
        return item2;
    }
}
