package lowered.D7;

/** D7.A$f */
public final class A$f {
    /** LD7/A; */
    public Object e;

    /** <init>(LD7/A;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.D7.A$f) self).e = arg1;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.r) self).$init(iA1);
        return;
    }

    /** a()Ljava/lang/reflect/Field; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o9 = null;
        int i0 = 0, i1 = 0, i2 = 0, i5 = 0, i7 = 0, i8 = 0, i9 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.D7.K.a;
                    o1 = ((api.D7.A$f) self).e;
                    o1 = ((api.D7.A) o1).M();
                    o0 = ((api.D7.K) o0).f(o1);
                    i1 = (o0 instanceof api.D7.i$c ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 == 0) { block = 12; continue; }
                case 1:
                    o0 = bridge.Runtime.cast(o0, api.D7.i$c.class);
                    o1 = ((api.D7.i$c) o0).b();
                    o3 = api.h8.i.a;
                    o4 = ((api.D7.i$c) o0).e();
                    o5 = ((api.D7.i$c) o0).d();
                    o6 = ((api.D7.i$c) o0).g();
                    i8 = 8;
                    i9 = 0;
                    o9 = null;
                    i7 = 0;
                    o7 = null;
                    o3 = api.h8.i.d(o3, o4, o5, o6, i7, i8, o9);
                    if (o3 == null) { block = 17; continue; }
                case 2:
                    o4 = ((api.D7.A$f) self).e;
                    i5 = api.S7.k.e(o1);
                    if (i5 != 0) { block = 8; continue; }
                case 3:
                    o0 = ((api.D7.i$c) o0).e();
                    i0 = api.h8.i.f(o0);
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    block = 8; continue;
                case 5:
                    o0 = ((api.J7.j0) o1).b();
                    i1 = (o0 instanceof api.J7.e ? 1 : 0);
                    if (i1 == 0) { block = 7; continue; }
                case 6:
                    o0 = bridge.Runtime.cast(o0, api.J7.e.class);
                    o0 = api.D7.N.s(o0);
                    block = 9; continue;
                case 7:
                    o0 = ((api.D7.A) o4).D();
                    o0 = ((api.kotlin.jvm.internal.e) o0).k();
                    block = 9; continue;
                case 8:
                    o0 = ((api.D7.A) o4).D();
                    o0 = ((api.kotlin.jvm.internal.e) o0).k();
                    o0 = ((api.java.lang.Class) o0).getEnclosingClass();
                case 9:
                    if (o0 == null) { block = 17; continue; }
                case 10:
                    try {
                        o1 = ((api.h8.d$a) o3).c();
                        o2 = ((api.java.lang.Class) o0).getDeclaredField(o1);
                    } catch (caught.api.java.lang.NoSuchFieldException error) {
                        caughtError = error;
                        block = 17; continue;
                    }
                case 11:
                    block = 17; continue;
                case 12:
                    i1 = (o0 instanceof api.D7.i$a ? 1 : 0);
                    if (i1 == 0) { block = 14; continue; }
                case 13:
                    o0 = bridge.Runtime.cast(o0, api.D7.i$a.class);
                    o2 = ((api.D7.i$a) o0).b();
                    block = 17; continue;
                case 14:
                    i1 = (o0 instanceof api.D7.i$b ? 1 : 0);
                    if (i1 == 0) { block = 16; continue; }
                case 15:
                    block = 17; continue;
                case 16:
                    i0 = (o0 instanceof api.D7.i$d ? 1 : 0);
                    if (i0 == 0) { block = 18; continue; }
                case 17:
                    return o2;
                case 18:
                    o0 = api.e7.l.$allocate();
                    ((api.e7.l) o0).$init();
                    throw (Throwable) o0;
            }
        }
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.D7.A$f) self).a();
        return o0;
    }
}
