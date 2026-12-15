package lowered.i7;

/** AbstractSignatureParts.kt (i7.a$d) */
public final class AbstractSignatureParts$d {
    /** Li7/a; */
    public Object e;
    /** LM7/o; */
    public Object i;

    /** <init>(Li7/a;LM7/o;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.i7.AbstractSignatureParts$d) self).e = arg1;
        ((api.i7.AbstractSignatureParts$d) self).i = arg2;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(Li7/a$a;)Ljava/lang/Iterable; */
    public static Object a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null;
        int i0 = 0, i1 = 0, i2 = 0, i8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "it";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = ((api.i7.AbstractSignatureParts$d) self).e;
                    i0 = ((api.i7.AbstractSignatureParts) o0).u();
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    o0 = ((api.i7.AbstractSignatureParts$a) arg1).b();
                    if (o0 == null) { block = 4; continue; }
                case 2:
                    o2 = ((api.i7.AbstractSignatureParts$d) self).i;
                    i0 = ((api.M7.TypeSystemContext$o) o2).s0(o0);
                    i2 = 1;
                    if (i0 != i2) { block = 4; continue; }
                case 3:
                    return o1;
                case 4:
                    o0 = ((api.i7.AbstractSignatureParts$a) arg1).b();
                    if (o0 == null) { block = 15; continue; }
                case 5:
                    o2 = ((api.i7.AbstractSignatureParts$d) self).i;
                    o0 = ((api.M7.TypeSystemContext$o) o2).n(o0);
                    if (o0 == null) { block = 15; continue; }
                case 6:
                    o2 = ((api.i7.AbstractSignatureParts$d) self).i;
                    o0 = ((api.M7.TypeSystemContext$o) o2).f0(o0);
                    if (o0 == null) { block = 15; continue; }
                case 7:
                    o2 = ((api.i7.AbstractSignatureParts$d) self).i;
                    o3 = ((api.i7.AbstractSignatureParts$a) arg1).b();
                    o2 = ((api.M7.TypeSystemContext$o) o2).v0(o3);
                    o3 = ((api.i7.AbstractSignatureParts$d) self).i;
                    o4 = ((api.i7.AbstractSignatureParts$d) self).e;
                    o5 = ((api.java.lang.Iterable) o0).iterator();
                    o6 = ((api.java.lang.Iterable) o2).iterator();
                    o7 = api.java.util.ArrayList.$allocate();
                    i8 = 10;
                    i0 = api.n6.q.x(o0, i8);
                    i2 = api.n6.q.x(o2, i8);
                    i0 = api.java.lang.Math.min(i0, i2);
                    ((api.java.util.ArrayList) o7).$init(i0);
                case 8:
                    i0 = ((api.java.util.Iterator) o5).hasNext();
                    if (i0 == 0) { block = 14; continue; }
                case 9:
                    i0 = ((api.java.util.Iterator) o6).hasNext();
                    if (i0 == 0) { block = 14; continue; }
                case 10:
                    o0 = ((api.java.util.Iterator) o5).next();
                    o2 = ((api.java.util.Iterator) o6).next();
                    o2 = bridge.Runtime.cast(o2, api.M7.TypeSystemContext$l.class);
                    o0 = bridge.Runtime.cast(o0, api.M7.TypeSystemContext$n.class);
                    i8 = ((api.M7.TypeSystemContext$o) o3).F(o2);
                    if (i8 == 0) { block = 12; continue; }
                case 11:
                    o2 = api.i7.AbstractSignatureParts$a.$allocate();
                    o8 = ((api.i7.AbstractSignatureParts$a) arg1).a();
                    ((api.i7.AbstractSignatureParts$a) o2).$init(o1, o8, o0);
                    block = 13; continue;
                case 12:
                    o2 = ((api.M7.TypeSystemContext$o) o3).H(o2);
                    o8 = api.i7.AbstractSignatureParts$a.$allocate();
                    o9 = ((api.i7.AbstractSignatureParts$a) arg1).a();
                    o9 = api.i7.AbstractSignatureParts.a(o4, o2, o9);
                    ((api.i7.AbstractSignatureParts$a) o8).$init(o2, o9, o0);
                    o2 = o8;
                case 13:
                    ((api.java.util.ArrayList) o7).add(o2);
                    block = 8; continue;
                case 14:
                    o1 = o7;
                case 15:
                    return o1;
            }
        }
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.i7.AbstractSignatureParts$a.class);
        arg1 = ((api.i7.AbstractSignatureParts$d) self).a(arg1);
        return arg1;
    }
}
