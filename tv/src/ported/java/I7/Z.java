package I7;

/** TypeAliasExpansion.kt */
public final class Z {
    public static final I7.Z$a e;
    public final I7.Z a;
    public final R6.f0 b;
    public final java.util.List c;
    public final java.util.Map d;

    static {
        I7.Z$a item = new I7.Z$a((kotlin.jvm.internal.h) null);
        e = item;
    }

    public Z(I7.Z item, R6.f0 item2, java.util.List list, java.util.Map map) {
        this.a = item;
        this.b = item2;
        this.c = list;
        this.d = map;
    }

    public Z(I7.Z item, R6.f0 item2, java.util.List list, java.util.Map map, kotlin.jvm.internal.h item3) {
        this(item, item2, list, map);
    }

    public final java.util.List a() {
        return this.c;
    }

    public final R6.f0 b() {
        return this.b;
    }

    public final I7.l0 c(I7.h0 constructor) {
        kotlin.jvm.internal.p.f((Object) constructor, "constructor");
        R6.h item = constructor.q();
        boolean flag = item instanceof R6.g0;
        if (!flag) {
            return null;
        }
        java.util.Map map = this.d;
        Object object = map.get((Object) item);
        I7.l0 item2 = (I7.l0) object;
        return item2;
    }

    public final boolean d(R6.f0 descriptor) {
        kotlin.jvm.internal.p.f((Object) descriptor, "descriptor");
        R6.f0 item = this.b;
        boolean flag = kotlin.jvm.internal.p.a((Object) item, (Object) descriptor);
        if (flag) {
            return true;
        }
        I7.Z item2 = this.a;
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
