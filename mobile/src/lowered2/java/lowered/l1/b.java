package lowered.l1;

/** l1.b */
public final class b {
    /** LE1/Y; */
    public Object c;
    /** Ll1/a$a; */
    public Object d;

    /** <init>(LE1/Y;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        int i2 = 0, i4 = 0, i5 = 0, i6 = 0, i8 = 0;
        o0 = "storage";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        ((api.java.lang.Object) self).$init();
        ((api.l1.b) self).c = arg1;
        arg1 = api.l1.a$a.$allocate();
        o7 = "2001:db8:ad:0:ff::";
        i8 = 0;
        o8 = null;
        i2 = 9000;
        o3 = "172.18.11.218";
        i4 = 1;
        i5 = 0;
        o5 = null;
        i6 = 0;
        o6 = null;
        o1 = arg1;
        ((api.l1.a$a) o1).$init(i2, o3, i4, i5, i6, o7, i8);
        ((api.l1.b) self).d = arg1;
        return;
    }

    /** z(Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Z */
    public static int z(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        int i0 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.lang.CharSequence) arg1).length();
                    if (i0 <= 0) { block = 3; continue; }
                case 1:
                    arg2 = ((api.kotlin.jvm.functions.Function1) arg2).invoke(arg1);
                    arg2 = bridge.Runtime.cast(arg2, api.java.lang.Boolean.class);
                    iA2 = ((api.java.lang.Boolean) arg2).booleanValue();
                    if (iA2 != 0) { block = 3; continue; }
                case 2:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
                case 3:
                    ((api.kotlin.jvm.functions.Function1) arg3).invoke(arg1);
                    iA1 = 1;
                    return iA1;
            }
        }
    }

    /** D(Li0/a;)V */
    public static void D(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "params";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = ((api.i0.a) arg1).g();
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    i0 = ((api.java.lang.Number) o0).intValue();
                    i1 = ((api.l1.b) self).m0();
                    if (i1 == i0) { block = 3; continue; }
                case 2:
                    o0 = api.java.lang.Integer.valueOf(i0);
                    ((api.l1.b) self).e2(o0);
                case 3:
                    o0 = ((api.i0.a) arg1).e();
                    if (o0 == null) { block = 6; continue; }
                case 4:
                    o1 = ((api.l1.b) self).l2();
                    i1 = api.kotlin.jvm.internal.p.b(o1, o0);
                    if (i1 != 0) { block = 6; continue; }
                case 5:
                    ((api.l1.b) self).K1(o0);
                case 6:
                    o0 = ((api.i0.a) arg1).d();
                    if (o0 == null) { block = 9; continue; }
                case 7:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    i1 = ((api.l1.b) self).Q();
                    if (i1 == i0) { block = 9; continue; }
                case 8:
                    ((api.l1.b) self).xa(i0);
                case 9:
                    o0 = ((api.i0.a) arg1).c();
                    if (o0 == null) { block = 12; continue; }
                case 10:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    i1 = ((api.l1.b) self).v2();
                    if (i1 == i0) { block = 12; continue; }
                case 11:
                    ((api.l1.b) self).w8(i0);
                case 12:
                    o0 = ((api.i0.a) arg1).b();
                    if (o0 == null) { block = 15; continue; }
                case 13:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    i1 = ((api.l1.b) self).l();
                    if (i1 == i0) { block = 15; continue; }
                case 14:
                    ((api.l1.b) self).y4(i0);
                case 15:
                    o0 = ((api.i0.a) arg1).f();
                    if (o0 == null) { block = 18; continue; }
                case 16:
                    o1 = ((api.l1.b) self).z0();
                    i1 = api.kotlin.jvm.internal.p.b(o1, o0);
                    if (i1 != 0) { block = 18; continue; }
                case 17:
                    ((api.l1.b) self).c2(o0);
                case 18:
                    arg1 = ((api.i0.a) arg1).h();
                    if (arg1 == null) { block = 21; continue; }
                case 19:
                    iA1 = ((api.java.lang.Boolean) arg1).booleanValue();
                    i0 = ((api.l1.b) self).u2();
                    if (i0 == iA1) { block = 21; continue; }
                case 20:
                    ((api.l1.b) self).z7(iA1);
                case 21:
                    return;
            }
        }
    }

    /** G4()V */
    public static void G4(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = ((api.l1.b) self).c;
        i1 = 0;
        o1 = null;
        ((api.E1.Y) o0).A2(o1);
        return;
    }

    /** K1(Ljava/lang/String;)V */
    public static void K1(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "value";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = ((api.l1.b) self).c;
                    i1 = ((api.java.lang.CharSequence) arg1).length();
                    if (i1 != 0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.l1.b) self).d;
                    arg1 = ((api.l1.a$a) arg1).d();
                case 2:
                    ((api.E1.Y) o0).A2(arg1);
                    return;
            }
        }
    }

    /** M7(Ljava/lang/Integer;)Z */
    public static int M7(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = api.l1.b$e.$allocate();
        ((api.l1.b$e) o0).$init(self);
        iA1 = ((api.l1.b) self).U0(arg1, o0);
        return iA1;
    }

    /** Q()Z */
    public static int Q(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.l1.b) self).c;
                    o0 = ((api.E1.Y) o0).Q();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 3; continue;
                case 2:
                    o0 = ((api.l1.b) self).d;
                    i0 = ((api.l1.a$a) o0).c();
                case 3:
                    return i0;
            }
        }
    }

    /** R0()Li0/a; */
    public static Object R0(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        int i0 = 0;
        o8 = api.i0.a.$allocate();
        i0 = ((api.l1.b) self).m0();
        o1 = api.java.lang.Integer.valueOf(i0);
        o2 = ((api.l1.b) self).l2();
        i0 = ((api.l1.b) self).Q();
        o3 = api.java.lang.Boolean.valueOf(i0);
        i0 = ((api.l1.b) self).v2();
        o4 = api.java.lang.Boolean.valueOf(i0);
        i0 = ((api.l1.b) self).l();
        o5 = api.java.lang.Boolean.valueOf(i0);
        o6 = ((api.l1.b) self).z0();
        i0 = ((api.l1.b) self).u2();
        o7 = api.java.lang.Boolean.valueOf(i0);
        o0 = o8;
        ((api.i0.a) o0).$init(o1, o2, o3, o4, o5, o6, o7);
        return o8;
    }

    /** U0(Ljava/lang/Integer;Lkotlin/jvm/functions/Function1;)Z */
    public static int U0(Object self, Object arg1, Object arg2) throws Throwable {
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 3; continue; }
                case 1:
                    i0 = ((api.java.lang.Integer) arg1).intValue();
                    if (i0 > 0) { block = 3; continue; }
                case 2:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
                case 3:
                    ((api.kotlin.jvm.functions.Function1) arg2).invoke(arg1);
                    iA1 = 1;
                    return iA1;
            }
        }
    }

    /** W4()V */
    public static void W4(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = ((api.l1.b) self).c;
        i1 = 0;
        o1 = null;
        ((api.E1.Y) o0).w2(o1);
        return;
    }

    /** W6()V */
    public static void W6(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = ((api.l1.b) self).c;
        i1 = 0;
        o1 = null;
        ((api.E1.Y) o0).x2(o1);
        return;
    }

    /** c2(Ljava/lang/String;)V */
    public static void c2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "value";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = ((api.l1.b) self).c;
                    i1 = ((api.java.lang.CharSequence) arg1).length();
                    if (i1 != 0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.l1.b) self).d;
                    arg1 = ((api.l1.a$a) arg1).e();
                case 2:
                    ((api.E1.Y) o0).z2(arg1);
                    return;
            }
        }
    }

    /** d9(Lcom/adguard/android/storage/RoutingMode;)Ll1/a$a; */
    public static Object d9(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o7 = null;
        int i0 = 0, i2 = 0, i4 = 0, i5 = 0, i6 = 0, i8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "routingMode";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = api.l1.a$a.$allocate();
                    i2 = ((api.l1.b) self).m0();
                    o3 = ((api.l1.b) self).l2();
                    i4 = ((api.l1.b) self).Q();
                    i5 = ((api.l1.b) self).v2();
                    i6 = ((api.l1.b) self).l();
                    o7 = ((api.l1.b) self).z0();
                    i8 = ((api.l1.b) self).u2();
                    o1 = o0;
                    ((api.l1.a$a) o1).$init(i2, o3, i4, i5, i6, o7, i8);
                    o1 = api.com.adguard.android.storage.RoutingMode.LocalVpn;
                    if (arg1 != o1) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return o0;
            }
        }
    }

    /** e2(Ljava/lang/Integer;)V */
    public static void e2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.l1.b) self).c;
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.l1.b) self).d;
                    iA1 = ((api.l1.a$a) arg1).f();
                    arg1 = api.java.lang.Integer.valueOf(iA1);
                case 2:
                    ((api.E1.Y) o0).y2(arg1);
                    return;
            }
        }
    }

    /** ga()V */
    public static void ga(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = ((api.l1.b) self).c;
        i1 = 0;
        o1 = null;
        ((api.E1.Y) o0).z2(o1);
        return;
    }

    /** h4(Ljava/lang/String;)Z */
    public static int h4(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0;
        o0 = "value";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = api.l1.b$a.e;
        o1 = api.l1.b$b.$allocate();
        ((api.l1.b$b) o1).$init(self);
        iA1 = ((api.l1.b) self).z(arg1, o0, o1);
        return iA1;
    }

    /** l()Z */
    public static int l(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.l1.b) self).c;
                    o0 = ((api.E1.Y) o0).l();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 3; continue;
                case 2:
                    o0 = ((api.l1.b) self).d;
                    i0 = ((api.l1.a$a) o0).a();
                case 3:
                    return i0;
            }
        }
    }

    /** l2()Ljava/lang/String; */
    public static Object l2(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.l1.b) self).c;
                    o0 = ((api.E1.Y) o0).l2();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.l1.b) self).d;
                    o0 = ((api.l1.a$a) o0).d();
                case 2:
                    return o0;
            }
        }
    }

    /** m0()I */
    public static int m0(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.l1.b) self).c;
                    o0 = ((api.E1.Y) o0).m0();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Integer) o0).intValue();
                    block = 3; continue;
                case 2:
                    o0 = ((api.l1.b) self).d;
                    i0 = ((api.l1.a$a) o0).f();
                case 3:
                    return i0;
            }
        }
    }

    /** nb(Ljava/lang/Object;)V */
    public static void nb(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.i0.a.class);
        ((api.l1.b) self).D(arg1);
        return;
    }

    /** q6(Ljava/lang/String;)Z */
    public static int q6(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0;
        o0 = "value";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = api.l1.b$c.e;
        o1 = api.l1.b$d.$allocate();
        ((api.l1.b$d) o1).$init(self);
        iA1 = ((api.l1.b) self).z(arg1, o0, o1);
        return iA1;
    }

    /** q9()V */
    public static void q9(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = ((api.l1.b) self).c;
        i1 = 0;
        o1 = null;
        ((api.E1.Y) o0).B2(o1);
        return;
    }

    /** sb()Ljava/lang/Object; */
    public static Object sb(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.l1.b) self).R0();
        return o0;
    }

    /** t8()V */
    public static void t8(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = ((api.l1.b) self).c;
        i1 = 0;
        o1 = null;
        ((api.E1.Y) o0).C2(o1);
        return;
    }

    /** u2()Z */
    public static int u2(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.l1.b) self).c;
                    o0 = ((api.E1.Y) o0).u2();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 3; continue;
                case 2:
                    o0 = ((api.l1.b) self).d;
                    i0 = ((api.l1.a$a) o0).g();
                case 3:
                    return i0;
            }
        }
    }

    /** v2()Z */
    public static int v2(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.l1.b) self).c;
                    o0 = ((api.E1.Y) o0).v2();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 3; continue;
                case 2:
                    o0 = ((api.l1.b) self).d;
                    i0 = ((api.l1.a$a) o0).b();
                case 3:
                    return i0;
            }
        }
    }

    /** w8(Z)V */
    public static void w8(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.l1.b) self).c;
        oA1 = api.java.lang.Boolean.valueOf(arg1);
        ((api.E1.Y) o0).B2(oA1);
        return;
    }

    /** xa(Z)V */
    public static void xa(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.l1.b) self).c;
        oA1 = api.java.lang.Boolean.valueOf(arg1);
        ((api.E1.Y) o0).w2(oA1);
        return;
    }

    /** y4(Z)V */
    public static void y4(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.l1.b) self).c;
        oA1 = api.java.lang.Boolean.valueOf(arg1);
        ((api.E1.Y) o0).x2(oA1);
        return;
    }

    /** ya()V */
    public static void ya(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = ((api.l1.b) self).c;
        i1 = 0;
        o1 = null;
        ((api.E1.Y) o0).y2(o1);
        return;
    }

    /** z0()Ljava/lang/String; */
    public static Object z0(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.l1.b) self).c;
                    o0 = ((api.E1.Y) o0).z0();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.l1.b) self).d;
                    o0 = ((api.l1.a$a) o0).e();
                case 2:
                    return o0;
            }
        }
    }

    /** z7(Z)V */
    public static void z7(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.l1.b) self).c;
        oA1 = api.java.lang.Boolean.valueOf(arg1);
        ((api.E1.Y) o0).C2(oA1);
        return;
    }
}
