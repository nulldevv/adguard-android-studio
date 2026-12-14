package A8;

/** TypeAliasExpansion.kt */
public final class Z {
    public static final A8.Z$a e;
    public final A8.Z a;
    public final J7.f0 b;
    public final java.util.List c;
    public final java.util.Map d;

    static {
        A8.Z$a item = new A8.Z$a((kotlin.jvm.internal.h) null);
        e = item;
    }

    public Z(A8.Z item, J7.f0 item2, java.util.List list, java.util.Map map) {
        this.a = item;
        this.b = item2;
        this.c = list;
        this.d = map;
    }

    public Z(A8.Z item, J7.f0 item2, java.util.List list, java.util.Map map, kotlin.jvm.internal.h item3) {
        this(item, item2, list, map);
    }

    public final java.util.List a() {
        return this.c;
    }

    public final J7.f0 b() {
        return this.b;
    }

    public final A8.l0 c(A8.h0 constructor) {
        kotlin.jvm.internal.p.g((Object) constructor, "constructor");
        J7.h item = constructor.r();
        boolean flag = item instanceof J7.g0;
        if (!flag) {
            return null;
        }
        java.util.Map map = this.d;
        Object object = map.get((Object) item);
        A8.l0 item2 = (A8.l0) object;
        return item2;
    }

    public final boolean d(J7.f0 descriptor) {
        kotlin.jvm.internal.p.g((Object) descriptor, "descriptor");
        J7.f0 item = this.b;
        boolean flag = kotlin.jvm.internal.p.b((Object) item, (Object) descriptor);
        if (flag) {
            return true;
        }
        A8.Z item2 = this.a;
        if (item2 == null) {
            return false;
        }
        boolean flag2 = item2.d(descriptor);
        if (!flag2) {
            return false;
        }
        return true;
    }
}
