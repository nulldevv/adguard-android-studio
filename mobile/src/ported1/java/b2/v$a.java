package b2;
import y4.d$f;
import y4.d$c;
import i5.d;
import e7.E;
import e.l;
import e.g;
import b2.v$a$a;
import b2.u;
import b2.t;
import C4.f;
import C4.b;
import C4.a;

/** RelatedToHttpsFilteringExtension.kt */
public final class v$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final t7.a e;
    public final t7.a i;

    public v$a(t7.a item, t7.a item2) {
        super(1);
        this.e = item;
        this.i = item2;
    }

    public static void a(t7.a item, y4.b item2) {
        b2.v$a.d(item, item2);
    }

    public static void b(t7.a item, y4.b item2) {
        b2.v$a.e(item, item2);
    }

    private static final void d(t7.a item, y4.b it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        if (item == null) {
            return;
        }
        item.invoke();
    }

    public static final void e(t7.a item, y4.b it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        if (item == null) {
            return;
        }
        item.invoke();
    }

    public final void c(b item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$defaultDialog");
        int value = g.F;
        b.E(item, value, (kotlin.jvm.functions.Function1) null, 2, (Object) null);
        d item2 = ((a) item).v();
        int value2 = l.Gb;
        item2.h(value2);
        f item3 = ((a) item).o();
        int value3 = l.Fb;
        item3.g(value3);
        v$a$a item4 = v$a$a.e;
        item.A((kotlin.jvm.functions.Function1) item4);
        t7.a item5 = this.e;
        t item6 = new t(item5);
        ((a) item).x((d$f) item6);
        t7.a item7 = this.i;
        u item8 = new u(item7);
        ((a) item).w((d$c) item8);
    }

    public Object invoke(Object object) {
        b item = (b) object;
        this.c(item);
        E item2 = E.a;
        return item2;
    }
}
