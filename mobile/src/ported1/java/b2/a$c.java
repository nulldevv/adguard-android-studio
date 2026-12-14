package b2;
import y4.d$f;
import e7.E;
import e.g;
import b2.d;
import b2.a$c$b;
import b2.a$c$a;
import C4.b;
import C4.a;

/** AdGuardVPNIntegrationSupport.kt */
public final class a$c extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final t7.a e;
    public final t7.a i;

    public a$c(t7.a item, t7.a item2) {
        super(1);
        this.e = item;
        this.i = item2;
    }

    public static void a(t7.a item, y4.b item2) {
        b2.a$c.c(item, item2);
    }

    private static final void c(t7.a item, y4.b it) {
        kotlin.jvm.internal.p.g((Object) item, "$onShow");
        kotlin.jvm.internal.p.g((Object) it, "it");
        item.invoke();
    }

    public final void b(b item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$defaultDialog");
        int value = g.V4;
        a$c$a item2 = a$c$a.e;
        item.C(value, (kotlin.jvm.functions.Function1) item2);
        t7.a item3 = this.e;
        a$c$b item4 = new a$c$b(item3);
        item.A((kotlin.jvm.functions.Function1) item4);
        t7.a item5 = this.i;
        d item6 = new d(item5);
        ((a) item).x((d$f) item6);
    }

    public Object invoke(Object object) {
        b item = (b) object;
        this.b(item);
        E item2 = E.a;
        return item2;
    }
}
