package lowered.I0;

/** I0.c */
public final class c {
    /** Ljava/lang/Integer; */
    public Object e;
    public String i;
    /** LI0/c$a; */
    public Object j;
    public boolean k;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        i5 = 15;
        i6 = 0;
        o6 = null;
        i1 = 0;
        o1 = null;
        i2 = 0;
        o2 = null;
        i3 = 0;
        o3 = null;
        i4 = 0;
        o4 = null;
        o0 = self;
        ((api.I0.c) o0).$init(o1, o2, o3, i4, i5, o6);
        return;
    }

    /** <init>(Ljava/lang/Integer;Ljava/lang/String;LI0/c$a;Z)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3, int arg4) throws Throwable {
        Object o0 = null;
        o0 = "name";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = "settings";
        api.kotlin.jvm.internal.p.g(arg3, o0);
        ((api.java.lang.Object) self).$init();
        ((api.I0.c) self).e = arg1;
        ((api.I0.c) self).i = arg2;
        ((api.I0.c) self).j = arg3;
        ((api.I0.c) self).k = arg4;
        return;
    }

    /** <init>(Ljava/lang/Integer;Ljava/lang/String;LI0/c$a;ZILkotlin/jvm/internal/h;)V */
    public static void initialize$3(Object self, Object arg1, Object arg2, Object arg3, int arg4, int arg5, Object arg6) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o14 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = arg5 & 1;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    block = 3; continue;
                case 2:
                    o0 = arg1;
                case 3:
                    i1 = arg5 & 2;
                    if (i1 == 0) { block = 5; continue; }
                case 4:
                    o1 = "";
                    block = 6; continue;
                case 5:
                    o1 = arg2;
                case 6:
                    i2 = arg5 & 4;
                    if (i2 == 0) { block = 8; continue; }
                case 7:
                    o2 = api.I0.c$a.$allocate();
                    i13 = 511;
                    i14 = 0;
                    o14 = null;
                    i4 = 0;
                    o4 = null;
                    i5 = 0;
                    o5 = null;
                    i6 = 0;
                    o6 = null;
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
                    i12 = 0;
                    o12 = null;
                    o3 = o2;
                    ((api.I0.c$a) o3).$init(o4, i5, o6, o7, o8, i9, i10, i11, i12, i13, o14);
                    block = 9; continue;
                case 8:
                    o2 = arg3;
                case 9:
                    i3 = arg5 & 8;
                    if (i3 == 0) { block = 11; continue; }
                case 10:
                    i3 = 0;
                    o3 = null;
                    o4 = self;
                    block = 12; continue;
                case 11:
                    o4 = self;
                    i3 = arg4;
                case 12:
                    ((api.I0.c) self).$init(o0, o1, o2, i3);
                    return;
            }
        }
    }

    /** c(LI0/c;Ljava/lang/Integer;Ljava/lang/String;LI0/c$a;ZILjava/lang/Object;)LI0/c; */
    public static Object c(Object arg1, Object arg2, Object arg3, Object arg4, int arg5, int arg6, Object arg7) throws Throwable {
        int iA6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA6 = arg6 & 1;
                    if (iA6 == 0) { block = 2; continue; }
                case 1:
                    arg2 = ((api.I0.c) arg1).e;
                case 2:
                    iA6 = arg6 & 2;
                    if (iA6 == 0) { block = 4; continue; }
                case 3:
                    arg3 = ((api.I0.c) arg1).i;
                case 4:
                    iA6 = arg6 & 4;
                    if (iA6 == 0) { block = 6; continue; }
                case 5:
                    arg4 = ((api.I0.c) arg1).j;
                case 6:
                    arg6 = arg6 & 8;
                    if (arg6 == 0) { block = 8; continue; }
                case 7:
                    arg5 = ((api.I0.c) arg1).k;
                case 8:
                    arg1 = ((api.I0.c) arg1).b(arg2, arg3, arg4, arg5);
                    return arg1;
            }
        }
    }

    /** a(Lc4/a;)Ljava/lang/Object; */
    public static Object a(Object self, Object arg1) throws Throwable {
        arg1 = ((api.I0.c) self).d(arg1);
        return arg1;
    }

    /** b(Ljava/lang/Integer;Ljava/lang/String;LI0/c$a;Z)LI0/c; */
    public static Object b(Object self, Object arg1, Object arg2, Object arg3, int arg4) throws Throwable {
        Object o0 = null;
        o0 = "name";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = "settings";
        api.kotlin.jvm.internal.p.g(arg3, o0);
        o0 = api.I0.c.$allocate();
        ((api.I0.c) o0).$init(arg1, arg2, arg3, arg4);
        return o0;
    }

    /** d(Lc4/a;)LI0/c; */
    public static Object d(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null;
        int i0 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0, i15 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = arg1;
                    o1 = "view";
                    api.kotlin.jvm.internal.p.g(o0, o1);
                    o1 = "id";
                    o1 = ((api.c4.a) o0).b(o1);
                    o2 = "name";
                    o2 = ((api.c4.a) o0).p(o2);
                    if (o2 != null) { block = 2; continue; }
                case 1:
                    o2 = "";
                case 2:
                    o15 = api.I0.c$a.$allocate();
                    i13 = 511;
                    i14 = 0;
                    o14 = null;
                    i4 = 0;
                    o4 = null;
                    i5 = 0;
                    o5 = null;
                    i6 = 0;
                    o6 = null;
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
                    i12 = 0;
                    o12 = null;
                    o3 = o15;
                    ((api.I0.c$a) o3).$init(o4, i5, o6, o7, o8, i9, i10, i11, i12, i13, o14);
                    o3 = "settings";
                    o3 = ((api.c4.a) o0).q(o3, o15);
                    o3 = bridge.Runtime.cast(o3, api.I0.c$a.class);
                    if (o3 != null) { block = 4; continue; }
                case 3:
                    o3 = api.I0.c$a.$allocate();
                    i14 = 511;
                    i15 = 0;
                    o15 = null;
                    i5 = 0;
                    o5 = null;
                    i6 = 0;
                    o6 = null;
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
                    i12 = 0;
                    o12 = null;
                    i13 = 0;
                    o13 = null;
                    o4 = o3;
                    ((api.I0.c$a) o4).$init(o5, i6, o7, o8, o9, i10, i11, i12, i13, i14, o15);
                case 4:
                    o4 = "orbotIntegration";
                    o0 = ((api.c4.a) o0).g(o4);
                    if (o0 == null) { block = 6; continue; }
                case 5:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 7; continue;
                case 6:
                    i0 = 0;
                    o0 = null;
                case 7:
                    o4 = api.I0.c.$allocate();
                    ((api.I0.c) o4).$init(o1, o2, o3, i0);
                    return o4;
            }
        }
    }

    /** e()Ljava/lang/Integer; */
    public static Object e(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.I0.c) self).e;
        return o0;
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object arg1) throws Throwable {
        Object o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    if (self != arg1) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    i1 = (arg1 instanceof api.I0.c ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    return i2;
                case 4:
                    arg1 = bridge.Runtime.cast(arg1, api.I0.c.class);
                    o1 = ((api.I0.c) self).e;
                    o3 = ((api.I0.c) arg1).e;
                    i1 = api.kotlin.jvm.internal.p.b(o1, o3);
                    if (i1 != 0) { block = 6; continue; }
                case 5:
                    return i2;
                case 6:
                    o1 = ((api.I0.c) self).i;
                    o3 = ((api.I0.c) arg1).i;
                    i1 = api.kotlin.jvm.internal.p.b(o1, o3);
                    if (i1 != 0) { block = 8; continue; }
                case 7:
                    return i2;
                case 8:
                    o1 = ((api.I0.c) self).j;
                    o3 = ((api.I0.c) arg1).j;
                    i1 = api.kotlin.jvm.internal.p.b(o1, o3);
                    if (i1 != 0) { block = 10; continue; }
                case 9:
                    return i2;
                case 10:
                    i1 = ((api.I0.c) self).k;
                    iA1 = ((api.I0.c) arg1).k;
                    if (i1 == iA1) { block = 12; continue; }
                case 11:
                    return i2;
                case 12:
                    return i0;
            }
        }
    }

    /** f()Ljava/lang/String; */
    public static Object f(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.I0.c) self).i;
        return o0;
    }

    /** g()Z */
    public static int g(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.I0.c) self).k;
        return i0;
    }

    /** h()LI0/c$a; */
    public static Object h(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.I0.c) self).j;
        return o0;
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.I0.c) self).e;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    block = 3; continue;
                case 2:
                    i0 = ((api.java.lang.Object) o0).$hashCode();
                case 3:
                    i0 = i0 * 31;
                    o1 = ((api.I0.c) self).i;
                    i1 = ((api.java.lang.String) o1).$hashCode();
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    o1 = ((api.I0.c) self).j;
                    i1 = ((api.I0.c$a) o1).$hashCode();
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    i1 = ((api.I0.c) self).k;
                    i1 = api.java.lang.Boolean.$hashCode(i1);
                    i0 = i0 + i1;
                    return i0;
            }
        }
    }

    /** i(Ljava/lang/Integer;)V */
    public static void i(Object self, Object arg1) throws Throwable {
        ((api.I0.c) self).e = arg1;
        return;
    }

    /** j(Ljava/lang/String;)V */
    public static void j(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "<set-?>";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        ((api.I0.c) self).i = arg1;
        return;
    }

    /** k(Z)V */
    public static void k(Object self, int arg1) throws Throwable {
        ((api.I0.c) self).k = arg1;
        return;
    }

    /** l(LI0/c$a;)V */
    public static void l(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "<set-?>";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        ((api.I0.c) self).j = arg1;
        return;
    }

    /** serialize(Lc4/b;)V */
    public static void serialize(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        o0 = "view";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "id";
        o1 = ((api.I0.c) self).e;
        ((api.c4.b) arg1).j(o0, o1);
        o0 = "name";
        o1 = ((api.I0.c) self).i;
        ((api.c4.b) arg1).e(o0, o1);
        o0 = "settings";
        o1 = ((api.I0.c) self).j;
        ((api.c4.b) arg1).c(o0, o1);
        i0 = ((api.I0.c) self).k;
        o0 = api.java.lang.Boolean.valueOf(i0);
        o1 = "orbotIntegration";
        ((api.c4.b) arg1).o(o1, o0);
        return;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o5 = null;
        int i3 = 0;
        o0 = ((api.I0.c) self).e;
        o1 = ((api.I0.c) self).i;
        o2 = ((api.I0.c) self).j;
        i3 = ((api.I0.c) self).k;
        o4 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o4).$init();
        o5 = "OutboundProxy(id=";
        ((api.java.lang.StringBuilder) o4).append(o5);
        ((api.java.lang.StringBuilder) o4).append$2(o0);
        o0 = ", name=";
        ((api.java.lang.StringBuilder) o4).append(o0);
        ((api.java.lang.StringBuilder) o4).append(o1);
        o0 = ", settings=";
        ((api.java.lang.StringBuilder) o4).append(o0);
        ((api.java.lang.StringBuilder) o4).append$2(o2);
        o0 = ", orbotIntegration=";
        ((api.java.lang.StringBuilder) o4).append(o0);
        ((api.java.lang.StringBuilder) o4).append$2(i3);
        o0 = ")";
        ((api.java.lang.StringBuilder) o4).append(o0);
        o0 = ((api.java.lang.StringBuilder) o4).$toString();
        return o0;
    }
}
