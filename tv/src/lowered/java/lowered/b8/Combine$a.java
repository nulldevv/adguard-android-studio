package lowered.b8;

/** Combine.kt (b8.i$a) */
public final class Combine$a {
    /** Ljava/lang/Object; */
    public Object e;
    /** Ljava/lang/Object; */
    public Object i;
    public int j;
    public int k;
    public int l;
    /** Ljava/lang/Object; */
    public Object m;
    /** [La8/e; */
    public Object[] n;
    /** LB6/a; */
    public Object o;
    /** LB6/o; */
    public Object p;
    /** La8/f; */
    public Object q;

    /** <init>([La8/e;LB6/a;LB6/o;La8/f;Lr6/d;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        int iA1 = 0;
        ((api.b8.Combine$a) self).n = arg1;
        ((api.b8.Combine$a) self).o = arg2;
        ((api.b8.Combine$a) self).p = arg3;
        ((api.b8.Combine$a) self).q = arg4;
        iA1 = 2;
        ((api.t6.ContinuationImpl$l) self).$init(iA1, arg5);
        return;
    }

    /** create(Ljava/lang/Object;Lr6/d;)Lr6/d; */
    public static Object create(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        o6 = api.b8.Combine$a.$allocate();
        o1 = ((api.b8.Combine$a) self).n;
        o2 = ((api.b8.Combine$a) self).o;
        o3 = ((api.b8.Combine$a) self).p;
        o4 = ((api.b8.Combine$a) self).q;
        o0 = o6;
        o5 = arg2;
        ((api.b8.Combine$a) o0).$init(o1, o2, o3, o4, o5);
        ((api.b8.Combine$a) o6).m = arg1;
        return o6;
    }

    /** invoke(LX7/G;Lr6/d;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.b8.Combine$a) self).create(arg1, arg2);
        arg1 = bridge.Runtime.cast(arg1, api.b8.Combine$a.class);
        arg2 = api.m6.Unit.a;
        arg1 = ((api.b8.Combine$a) arg1).invokeSuspend(arg2);
        return arg1;
    }

    /** invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke$2(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.X7.CoroutineScope$G.class);
        arg2 = bridge.Runtime.cast(arg2, api.r6.Continuation$d.class);
        arg1 = ((api.b8.Combine$a) self).invoke(arg1, arg2);
        return arg1;
    }

    /** invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invokeSuspend(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o17 = null, o18 = null, o19 = null, o20 = null, o21 = null, o22 = null;
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0, i15 = 0, i16 = 0, i17 = 0, i19 = 0, i21 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o1 = api.s6.b.d();
                    i2 = ((api.b8.Combine$a) o0).l;
                    i3 = 3;
                    i4 = 2;
                    i5 = 1;
                    if (i2 == 0) { block = 8; continue; }
                case 1:
                    if (i2 == i5) { block = 7; continue; }
                case 2:
                    if (i2 == i4) { block = 6; continue; }
                case 3:
                    if (i2 != i3) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    o1 = api.java.lang.IllegalStateException.$allocate();
                    o2 = "call to \'resume\' before \'invoke\' with coroutine";
                    ((api.java.lang.IllegalStateException) o1).$init(o2);
                    throw (Throwable) o1;
                case 6:
                    i2 = ((api.b8.Combine$a) o0).k;
                    i6 = ((api.b8.Combine$a) o0).j;
                    o7 = ((api.b8.Combine$a) o0).i;
                    o7 = bridge.Runtime.cast(o7, byte[].class);
                    o8 = ((api.b8.Combine$a) o0).e;
                    o8 = bridge.Runtime.cast(o8, api.Z7.Channel$d.class);
                    o9 = ((api.b8.Combine$a) o0).m;
                    o9 = bridge.Runtime.cast(o9, api.java.lang.Object[].class);
                    api.m6.Result$p.b(arg1);
                    i21 = i2;
                    o2 = o7;
                    o7 = o8;
                    block = 30; continue;
                case 7:
                    i2 = ((api.b8.Combine$a) o0).k;
                    i6 = ((api.b8.Combine$a) o0).j;
                    o7 = ((api.b8.Combine$a) o0).i;
                    o7 = bridge.Runtime.cast(o7, byte[].class);
                    o8 = ((api.b8.Combine$a) o0).e;
                    o8 = bridge.Runtime.cast(o8, api.Z7.Channel$d.class);
                    o9 = ((api.b8.Combine$a) o0).m;
                    o9 = bridge.Runtime.cast(o9, api.java.lang.Object[].class);
                    api.m6.Result$p.b(arg1);
                    o10 = arg1;
                    o10 = bridge.Runtime.cast(o10, api.Z7.Channel$h.class);
                    o10 = ((api.Z7.Channel$h) o10).k();
                    o22 = o8;
                    i8 = i2;
                    o2 = o7;
                    o7 = o22;
                    block = 17; continue;
                case 8:
                    api.m6.Result$p.b(arg1);
                    o2 = ((api.b8.Combine$a) o0).m;
                    o2 = bridge.Runtime.cast(o2, api.X7.CoroutineScope$G.class);
                    o6 = ((api.b8.Combine$a) o0).n;
                    i12 = java.lang.reflect.Array.getLength(o6);
                    if (i12 != 0) { block = 10; continue; }
                case 9:
                    o1 = api.m6.Unit.a;
                    return o1;
                case 10:
                    o13 = new api.java.lang.Object[i12];
                    o7 = api.b8.NullSurrogate.b;
                    i10 = 6;
                    i11 = 0;
                    o11 = null;
                    i8 = 0;
                    o8 = null;
                    i9 = 0;
                    o9 = null;
                    o6 = o13;
                    api.n6.i.o(o6, o7, i8, i9, i10, o11);
                    i6 = 6;
                    i7 = 0;
                    o7 = null;
                    o20 = api.Z7.Channel$g.b(i12, o7, o7, i6, o7);
                    o11 = api.java.util.concurrent.atomic.AtomicInteger.$allocate();
                    ((api.java.util.concurrent.atomic.AtomicInteger) o11).$init(i12);
                    i21 = 0;
                    o21 = null;
                    i10 = i21;
                case 11:
                    if (i10 >= i12) { block = 13; continue; }
                case 12:
                    o9 = api.b8.Combine$a$a.$allocate();
                    o15 = ((api.b8.Combine$a) o0).n;
                    i19 = 0;
                    o19 = null;
                    o14 = o9;
                    i16 = i10;
                    o17 = o11;
                    o18 = o20;
                    ((api.b8.Combine$a$a) o14).$init(o15, i16, o17, o18, o19);
                    i14 = 3;
                    i15 = 0;
                    o15 = null;
                    i7 = 0;
                    o7 = null;
                    i8 = 0;
                    o8 = null;
                    o6 = o2;
                    i10 = i14;
                    o14 = o11;
                    o11 = o15;
                    api.X7.g.b(o6, o7, o8, o9, i10, o11);
                    i10 = i16 + 1;
                    o11 = o14;
                    block = 11; continue;
                case 13:
                    o2 = new byte[i12];
                    i6 = i12;
                    o7 = o20;
                case 14:
                    i8 = i21 + 1;
                    i8 = (byte) i8;
                    ((api.b8.Combine$a) o0).m = o13;
                    ((api.b8.Combine$a) o0).e = o7;
                    ((api.b8.Combine$a) o0).i = o2;
                    ((api.b8.Combine$a) o0).j = i6;
                    ((api.b8.Combine$a) o0).k = i8;
                    ((api.b8.Combine$a) o0).l = i5;
                    o10 = ((api.Z7.Channel$t) o7).g(o0);
                    if (o10 != o1) { block = 16; continue; }
                case 15:
                    return o1;
                case 16:
                    o9 = o13;
                case 17:
                    o10 = api.Z7.Channel$h.f(o10);
                    o10 = bridge.Runtime.cast(o10, api.n6.IndexedValue.class);
                    if (o10 != null) { block = 19; continue; }
                case 18:
                    o1 = api.m6.Unit.a;
                    return o1;
                case 19:
                    i11 = ((api.n6.IndexedValue) o10).c();
                    o12 = ((Object[]) o9)[i11];
                    o10 = ((api.n6.IndexedValue) o10).d();
                    ((Object[]) o9)[i11] = o10;
                    o10 = api.b8.NullSurrogate.b;
                    if (o12 != o10) { block = 21; continue; }
                case 20:
                    i6 = i6 + -1;
                case 21:
                    i10 = ((byte[]) o2)[i11];
                    if (i10 == i8) { block = 23; continue; }
                case 22:
                    i10 = (byte) i8;
                    ((byte[]) o2)[i11] = (byte) i10;
                    o10 = ((api.Z7.Channel$t) o7).a();
                    o10 = api.Z7.Channel$h.f(o10);
                    o10 = bridge.Runtime.cast(o10, api.n6.IndexedValue.class);
                    if (o10 != null) { block = 19; continue; }
                case 23:
                    if (i6 != 0) { block = 29; continue; }
                case 24:
                    o10 = ((api.b8.Combine$a) o0).o;
                    o10 = ((api.B6.Functions$a) o10).invoke();
                    o10 = bridge.Runtime.cast(o10, api.java.lang.Object[].class);
                    if (o10 != null) { block = 27; continue; }
                case 25:
                    o10 = ((api.b8.Combine$a) o0).p;
                    o11 = ((api.b8.Combine$a) o0).q;
                    ((api.b8.Combine$a) o0).m = o9;
                    ((api.b8.Combine$a) o0).e = o7;
                    ((api.b8.Combine$a) o0).i = o2;
                    ((api.b8.Combine$a) o0).j = i6;
                    ((api.b8.Combine$a) o0).k = i8;
                    ((api.b8.Combine$a) o0).l = i4;
                    o10 = ((api.B6.Functions$o) o10).invoke(o11, o9, o0);
                    if (o10 != o1) { block = 29; continue; }
                case 26:
                    return o1;
                case 27:
                    i16 = 14;
                    i17 = 0;
                    o17 = null;
                    i13 = 0;
                    o13 = null;
                    i14 = 0;
                    o14 = null;
                    i15 = 0;
                    o15 = null;
                    o11 = o9;
                    o12 = o10;
                    api.n6.i.j(o11, o12, i13, i14, i15, i16, o17);
                    o11 = ((api.b8.Combine$a) o0).p;
                    o12 = ((api.b8.Combine$a) o0).q;
                    ((api.b8.Combine$a) o0).m = o9;
                    ((api.b8.Combine$a) o0).e = o7;
                    ((api.b8.Combine$a) o0).i = o2;
                    ((api.b8.Combine$a) o0).j = i6;
                    ((api.b8.Combine$a) o0).k = i8;
                    ((api.b8.Combine$a) o0).l = i3;
                    o10 = ((api.B6.Functions$o) o11).invoke(o12, o10, o0);
                    if (o10 != o1) { block = 29; continue; }
                case 28:
                    return o1;
                case 29:
                    i21 = i8;
                case 30:
                    o13 = o9;
                    block = 14; continue;
            }
        }
    }
}
