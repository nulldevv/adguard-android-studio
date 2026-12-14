package o2;
import o2.O$t$d;
import o2.O$t$c;
import o2.O$t$b;
import o2.O$t$a;
import o2.O$b;
import o2.O$a;
import i5.d;
import e7.E;
import e.g;
import C5.c;
import C4.f;
import C4.b;
import C4.a;

/** LowLevelSettingActions.kt */
public final class O$t extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final int e;
    public final int i;
    public final O$b j;
    public final O$a k;
    public final Object l;
    public final t7.a m;
    public final android.app.Activity n;

    public O$t(int value, int value2, O$b item, O$a item2, Object object, t7.a item3, android.app.Activity activity) {
        super(1);
        this.e = value;
        this.i = value2;
        this.j = item;
        this.k = item2;
        this.l = object;
        this.m = item3;
        this.n = activity;
    }

    public final void a(b item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$defaultDialog");
        d item2 = ((a) item).v();
        int value = this.e;
        O$t$a item3 = new O$t$a(value);
        item2.j((kotlin.jvm.functions.Function1) item3);
        f item4 = ((a) item).o();
        int value2 = this.i;
        O$b item5 = this.j;
        O$t$b item6 = new O$t$b(value2, item5);
        item4.j((kotlin.jvm.functions.Function1) item6);
        c item7 = new c((Object) null, 1, (kotlin.jvm.internal.h) null);
        int value3 = g.P3;
        O$a item8 = this.k;
        O$b item9 = this.j;
        Object object = this.l;
        t7.a item10 = this.m;
        android.app.Activity activity = this.n;
        O$t$c item11 = new O$t$c(item8, item7, item9, object, item10, activity);
        item.C(value3, (kotlin.jvm.functions.Function1) item11);
        O$b item12 = this.j;
        t7.a item13 = this.m;
        android.app.Activity activity2 = this.n;
        O$t$d item14 = new O$t$d(item7, item12, item13, activity2);
        item.A((kotlin.jvm.functions.Function1) item14);
    }

    public Object invoke(Object object) {
        b item = (b) object;
        this.a(item);
        E item2 = E.a;
        return item2;
    }
}
