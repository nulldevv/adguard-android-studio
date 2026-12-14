package o2;
import o2.O$u$d$a;
import i5.d;
import e7.E;
import e.l;
import e.g;
import F4.c;
import C4.f;

/** LowLevelSettingActions.kt */
public final class O$u$d extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final android.app.Activity e;
    public final int i;

    public O$u$d(android.app.Activity activity, int value) {
        super(1);
        this.e = activity;
        this.i = value;
    }

    public final void a(c item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$defaultAct");
        int value = g.T;
        item.k(value);
        d item2 = item.j();
        int value2 = l.zo;
        item2.h(value2);
        f item3 = item.h();
        int value3 = l.yo;
        item3.g(value3);
        android.app.Activity activity = this.e;
        int value4 = this.i;
        O$u$d$a item4 = new O$u$d$a(activity, value4);
        item.d((kotlin.jvm.functions.Function1) item4);
    }

    public Object invoke(Object object) {
        c item = (c) object;
        this.a(item);
        E item2 = E.a;
        return item2;
    }
}
