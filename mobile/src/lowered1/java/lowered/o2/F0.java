package lowered.o2;

/** o2.F0 */
public final class F0 {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** <init>(Lkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        ((api.o2.F0) self).$init();
        return;
    }

    /** a(Landroid/content/Context;ILjava/util/Date;)Ljava/lang/CharSequence; */
    public static Object a(Object self, Object arg1, int arg2, Object arg3) throws Throwable {
        Object o0 = null, oA2 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = api.android.text.format.DateFormat.getLongDateFormat(arg1);
                        arg3 = ((api.java.text.DateFormat) o0).format(arg3);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    block = 3; continue;
                case 2:
                    arg3 = "";
                case 3:
                    arg3 = new api.java.lang.Object[] {(api.java.lang.Object) arg3};
                    arg1 = ((api.android.content.Context) arg1).getString(arg2, arg3);
                    oA2 = "getString(...)";
                    api.kotlin.jvm.internal.p.f(arg1, oA2);
                    return arg1;
            }
        }
    }

    /** b(Landroid/content/Context;IILjava/lang/Integer;[Ljava/lang/Object;)Ljava/lang/CharSequence; */
    public static Object b(Object self, Object arg1, int arg2, int arg3, Object arg4, Object arg5) throws Throwable {
        int iA4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg3 != 0) { block = 3; continue; }
                case 1:
                    if (arg4 == null) { block = 3; continue; }
                case 2:
                    arg2 = ((api.java.lang.Integer) arg4).intValue();
                    arg1 = ((api.android.content.Context) arg1).getString(arg2);
                    api.kotlin.jvm.internal.p.d(arg1);
                    block = 4; continue;
                case 3:
                    arg1 = ((api.android.content.Context) arg1).getResources();
                    iA4 = java.lang.reflect.Array.getLength(arg5);
                    arg4 = api.java.util.Arrays.copyOf(arg5, iA4);
                    arg1 = ((api.android.content.res.Resources) arg1).getQuantityString(arg2, arg3, arg4);
                    api.kotlin.jvm.internal.p.d(arg1);
                case 4:
                    return arg1;
            }
        }
    }

    /** c(Landroid/content/Context;)Ljava/lang/CharSequence; */
    public static Object c(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o13 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "context";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    i0 = (self instanceof api.o2.F0$g ? 1 : 0);
                    o1 = "getString(...)";
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = self;
                    o0 = bridge.Runtime.cast(o0, api.o2.F0$g.class);
                    i2 = ((api.o2.F0$g) o0).f();
                    o0 = ((api.o2.F0$g) o0).e();
                    o3 = api.o2.F0$h.$allocate();
                    ((api.o2.F0$h) o3).$init(arg1);
                    o0 = ((api.o2.F0) self).d(o0, o3);
                    i3 = java.lang.reflect.Array.getLength(o0);
                    o0 = api.java.util.Arrays.copyOf(o0, i3);
                    arg1 = ((api.android.content.Context) arg1).getString(i2, o0);
                    api.kotlin.jvm.internal.p.f(arg1, o1);
                    block = 24; continue;
                case 2:
                    i0 = (self instanceof api.o2.F0$d ? 1 : 0);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    o0 = self;
                    o0 = bridge.Runtime.cast(o0, api.o2.F0$d.class);
                    i3 = ((api.o2.F0$d) o0).g();
                    i4 = ((api.o2.F0$d) o0).f();
                    o5 = ((api.o2.F0$d) o0).h();
                    o0 = ((api.o2.F0$d) o0).e();
                    o1 = api.o2.F0$i.$allocate();
                    ((api.o2.F0$i) o1).$init(arg1);
                    o0 = ((api.o2.F0) self).d(o0, o1);
                    i1 = java.lang.reflect.Array.getLength(o0);
                    o6 = api.java.util.Arrays.copyOf(o0, i1);
                    o1 = self;
                    o2 = arg1;
                    arg1 = ((api.o2.F0) o1).b(o2, i3, i4, o5, o6);
                    block = 24; continue;
                case 4:
                    i0 = (self instanceof api.o2.F0$f ? 1 : 0);
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    arg1 = self;
                    arg1 = bridge.Runtime.cast(arg1, api.o2.F0$f.class);
                    arg1 = ((api.o2.F0$f) arg1).f();
                    block = 24; continue;
                case 6:
                    i0 = (self instanceof api.o2.F0$c ? 1 : 0);
                    if (i0 == 0) { block = 18; continue; }
                case 7:
                    o0 = self;
                    o0 = bridge.Runtime.cast(o0, api.o2.F0$c.class);
                    o1 = ((api.o2.F0$c) o0).e();
                    o2 = api.java.util.ArrayList.$allocate();
                    i3 = 10;
                    i4 = api.f7.q.x(o1, i3);
                    ((api.java.util.ArrayList) o2).$init(i4);
                    o1 = ((api.java.lang.Iterable) o1).iterator();
                case 8:
                    i4 = ((api.java.util.Iterator) o1).hasNext();
                    if (i4 == 0) { block = 10; continue; }
                case 9:
                    o4 = ((api.java.util.Iterator) o1).next();
                    o4 = bridge.Runtime.cast(o4, api.o2.F0.class);
                    o4 = ((api.o2.F0) o4).c(arg1);
                    o4 = ((api.java.lang.Object) o4).$toString();
                    ((api.java.util.Collection) o2).add(o4);
                    block = 8; continue;
                case 10:
                    o5 = api.java.util.ArrayList.$allocate();
                    iA1 = api.f7.q.x(o2, i3);
                    ((api.java.util.ArrayList) o5).$init(iA1);
                    arg1 = ((api.java.lang.Iterable) o2).iterator();
                    i1 = 0;
                    o1 = null;
                case 11:
                    i2 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i2 == 0) { block = 17; continue; }
                case 12:
                    o2 = ((api.java.util.Iterator) arg1).next();
                    i3 = i1 + 1;
                    if (i1 >= 0) { block = 14; continue; }
                case 13:
                    api.f7.q.w();
                case 14:
                    o2 = bridge.Runtime.cast(o2, api.java.lang.String.class);
                    if (i1 <= 0) { block = 16; continue; }
                case 15:
                    o1 = ((api.o2.F0$c) o0).f();
                    o2 = api.N8.o.s0(o2, o1);
                case 16:
                    ((api.java.util.Collection) o5).add(o2);
                    i1 = i3;
                    block = 11; continue;
                case 17:
                    o6 = ((api.o2.F0$c) o0).f();
                    i12 = 62;
                    i13 = 0;
                    o13 = null;
                    i7 = 0;
                    o7 = null;
                    i8 = 0;
                    o8 = null;
                    i9 = 0;
                    o9 = null;
                    i10 = 0;
                    o10 = null;
                    i11 = 0;
                    o11 = null;
                    arg1 = api.f7.q.u0(o5, o6, o7, o8, i9, o10, o11, i12, o13);
                    block = 24; continue;
                case 18:
                    i0 = (self instanceof api.o2.F0$b ? 1 : 0);
                    if (i0 == 0) { block = 20; continue; }
                case 19:
                    o0 = self;
                    o0 = bridge.Runtime.cast(o0, api.o2.F0$b.class);
                    i1 = ((api.o2.F0$b) o0).f();
                    o0 = ((api.o2.F0$b) o0).e();
                    arg1 = ((api.o2.F0) self).a(arg1, i1, o0);
                    block = 24; continue;
                case 20:
                    i0 = (self instanceof api.o2.F0$a ? 1 : 0);
                    if (i0 == 0) { block = 22; continue; }
                case 21:
                    o0 = self;
                    o0 = bridge.Runtime.cast(o0, api.o2.F0$a.class);
                    o0 = ((api.o2.F0$a) o0).f();
                    arg1 = ((api.o2.F0) o0).c(arg1);
                    block = 24; continue;
                case 22:
                    i0 = (self instanceof api.o2.F0$e ? 1 : 0);
                    if (i0 == 0) { block = 25; continue; }
                case 23:
                    i0 = api.e.l.Y3;
                    arg1 = ((api.android.content.Context) arg1).getString(i0);
                    api.kotlin.jvm.internal.p.f(arg1, o1);
                case 24:
                    return arg1;
                case 25:
                    arg1 = api.e7.l.$allocate();
                    ((api.e7.l) arg1).$init();
                    throw (Throwable) arg1;
            }
        }
    }

    /** d(Ljava/util/List;Lkotlin/jvm/functions/Function1;)[Ljava/lang/Object; */
    public static Object d(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.ArrayList.$allocate();
                    i1 = 10;
                    i1 = api.f7.q.x(arg1, i1);
                    ((api.java.util.ArrayList) o0).$init(i1);
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i1 == 0) { block = 5; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) arg1).next();
                    i2 = (o1 instanceof api.o2.F0 ? 1 : 0);
                    if (i2 == 0) { block = 4; continue; }
                case 3:
                    o1 = ((api.kotlin.jvm.functions.Function1) arg2).invoke(o1);
                    o1 = ((api.java.lang.Object) o1).$toString();
                case 4:
                    ((api.java.util.Collection) o0).add(o1);
                    block = 1; continue;
                case 5:
                    iA1 = 0;
                    arg1 = null;
                    arg1 = new api.java.lang.Object[iA1];
                    arg1 = ((api.java.util.Collection) o0).toArray(arg1);
                    return arg1;
            }
        }
    }
}
