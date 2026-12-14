package lowered.D7;

/** D7.k$a$q */
public final class k$a$q {
    /** LD7/k$a; */
    public Object e;
    /** LD7/k; */
    public Object i;

    /** <init>(LD7/k$a;LD7/k;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.D7.k$a$q) self).e = arg1;
        ((api.D7.k$a$q) self).i = arg2;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.r) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.D7.k$a$q) self).invoke();
        return o0;
    }

    /** invoke()Ljava/util/List; */
    public static Object invoke$2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0, i2 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.D7.k$a$q) self).e;
                    o0 = ((api.D7.k$a) o0).n();
                    o0 = ((api.J7.h) o0).h();
                    o0 = ((api.A8.h0) o0).p();
                    o1 = "getSupertypes(...)";
                    api.kotlin.jvm.internal.p.f(o0, o1);
                    o1 = api.java.util.ArrayList.$allocate();
                    i2 = ((api.java.util.Collection) o0).size();
                    ((api.java.util.ArrayList) o1).$init(i2);
                    o2 = ((api.D7.k$a$q) self).e;
                    o3 = ((api.D7.k$a$q) self).i;
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i4 = ((api.java.util.Iterator) o0).hasNext();
                    if (i4 == 0) { block = 3; continue; }
                case 2:
                    o4 = ((api.java.util.Iterator) o0).next();
                    o4 = bridge.Runtime.cast(o4, api.A8.G.class);
                    o5 = api.D7.C.$allocate();
                    api.kotlin.jvm.internal.p.d(o4);
                    o6 = api.D7.k$a$q$a.$allocate();
                    ((api.D7.k$a$q$a) o6).$init(o4, o2, o3);
                    ((api.D7.C) o5).$init(o4, o6);
                    ((api.java.util.Collection) o1).add(o5);
                    block = 1; continue;
                case 3:
                    o0 = ((api.D7.k$a$q) self).e;
                    o0 = ((api.D7.k$a) o0).n();
                    i0 = api.G7.h.u0(o0);
                    if (i0 != 0) { block = 12; continue; }
                case 4:
                    i0 = ((api.java.util.Collection) o1).isEmpty();
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    block = 11; continue;
                case 6:
                    o0 = ((api.java.lang.Iterable) o1).iterator();
                case 7:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 11; continue; }
                case 8:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.D7.C.class);
                    o2 = ((api.D7.C) o2).n();
                    o2 = api.m8.f.e(o2);
                    o2 = ((api.J7.e) o2).j();
                    o3 = "getKind(...)";
                    api.kotlin.jvm.internal.p.f(o2, o3);
                    o3 = api.J7.f.INTERFACE;
                    if (o2 == o3) { block = 7; continue; }
                case 9:
                    o3 = api.J7.f.ANNOTATION_CLASS;
                    if (o2 != o3) { block = 12; continue; }
                case 10:
                    block = 7; continue;
                case 11:
                    o0 = api.D7.C.$allocate();
                    o2 = ((api.D7.k$a$q) self).e;
                    o2 = ((api.D7.k$a) o2).n();
                    o2 = api.q8.c.j(o2);
                    o2 = ((api.G7.h) o2).i();
                    o3 = "getAnyType(...)";
                    api.kotlin.jvm.internal.p.f(o2, o3);
                    o3 = api.D7.k$a$q$b.e;
                    ((api.D7.C) o0).$init(o2, o3);
                    ((api.java.util.Collection) o1).add(o0);
                case 12:
                    o0 = api.K8.a.c(o1);
                    return o0;
            }
        }
    }
}
