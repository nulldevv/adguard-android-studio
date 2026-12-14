package lowered.D7;

/** D7.o */
public final class o {
    /** [LA7/k; */
    public static Object[] t;
    /** LD7/n; */
    public Object n;
    public String o;
    /** Ljava/lang/Object; */
    public Object p;
    /** LD7/H$a; */
    public Object q;
    /** Le7/g; */
    public Object r;
    /** Le7/g; */
    public Object s;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0;
        o0 = api.kotlin.jvm.internal.B.$allocate();
        o1 = api.D7.o.class;
        o1 = api.kotlin.jvm.internal.H.b(o1);
        o2 = "descriptor";
        o3 = "getDescriptor()Lorg/jetbrains/kotlin/descriptors/FunctionDescriptor;";
        ((api.kotlin.jvm.internal.B) o0).$init(o1, o2, o3);
        o0 = api.kotlin.jvm.internal.H.h(o0);
        i1 = 1;
        o1 = new api.A7.k[i1];
        i2 = 0;
        o2 = null;
        ((Object[]) o1)[i2] = o0;
        api.D7.o.t = o1;
        return;
    }

    /** <init>(LD7/n;LJ7/y;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o8 = null;
        int i6 = 0, i7 = 0, i8 = 0;
        o0 = "container";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "descriptor";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = ((api.J7.J) arg2).getName();
        o3 = ((api.i8.f) o0).d();
        o0 = "asString(...)";
        api.kotlin.jvm.internal.p.f(o3, o0);
        o0 = api.D7.K.a;
        o0 = ((api.D7.K) o0).g(arg2);
        o4 = ((api.D7.h) o0).a();
        i7 = 16;
        i8 = 0;
        o8 = null;
        i6 = 0;
        o6 = null;
        o1 = self;
        o2 = arg1;
        o5 = arg2;
        ((api.D7.o) o1).$init(o2, o3, o4, o5, o6, i7, o8);
        return;
    }

    /** <init>(LD7/n;Ljava/lang/String;Ljava/lang/String;LJ7/y;Ljava/lang/Object;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        ((api.D7.j) self).$init();
        ((api.D7.o) self).n = arg1;
        ((api.D7.o) self).o = arg3;
        ((api.D7.o) self).p = arg5;
        arg1 = api.D7.o$c.$allocate();
        ((api.D7.o$c) arg1).$init(self, arg2);
        arg1 = api.D7.H.b(arg4, arg1);
        ((api.D7.o) self).q = arg1;
        arg1 = api.e7.k.PUBLICATION;
        arg2 = api.D7.o$a.$allocate();
        ((api.D7.o$a) arg2).$init(self);
        arg2 = api.e7.h.a(arg1, arg2);
        ((api.D7.o) self).r = arg2;
        arg2 = api.D7.o$b.$allocate();
        ((api.D7.o$b) arg2).$init(self);
        arg1 = api.e7.h.a(arg1, arg2);
        ((api.D7.o) self).s = arg1;
        return;
    }

    /** <init>(LD7/n;Ljava/lang/String;Ljava/lang/String;LJ7/y;Ljava/lang/Object;ILkotlin/jvm/internal/h;)V */
    public static void initialize$3(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, int arg6, Object arg7) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg6 = arg6 & 16;
                    if (arg6 == 0) { block = 2; continue; }
                case 1:
                    arg5 = api.kotlin.jvm.internal.d.NO_RECEIVER;
                case 2:
                    o5 = arg5;
                    o0 = self;
                    o1 = arg1;
                    o2 = arg2;
                    o3 = arg3;
                    o4 = arg4;
                    ((api.D7.o) o0).$init(o1, o2, o3, o4, o5);
                    return;
            }
        }
    }

    /** <init>(LD7/n;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V */
    public static void initialize$4(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i5 = 0;
        o0 = "container";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "name";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = "signature";
        api.kotlin.jvm.internal.p.g(arg3, o0);
        i5 = 0;
        o5 = null;
        o1 = self;
        o2 = arg1;
        o3 = arg2;
        o4 = arg3;
        o6 = arg4;
        ((api.D7.o) o1).$init(o2, o3, o4, o5, o6);
        return;
    }

    /** J(LD7/o;Ljava/lang/reflect/Constructor;LJ7/y;Z)LE7/f; */
    public static Object J(Object arg1, Object arg2, Object arg3, int arg4) throws Throwable {
        arg1 = ((api.D7.o) arg1).O(arg2, arg3, arg4);
        return arg1;
    }

    /** K(LD7/o;Ljava/lang/reflect/Method;)LE7/f$h; */
    public static Object K(Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.D7.o) arg1).P(arg2);
        return arg1;
    }

    /** L(LD7/o;Ljava/lang/reflect/Method;)LE7/f$h; */
    public static Object L(Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.D7.o) arg1).Q(arg2);
        return arg1;
    }

    /** M(LD7/o;Ljava/lang/reflect/Method;)LE7/f$h; */
    public static Object M(Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.D7.o) arg1).R(arg2);
        return arg1;
    }

    /** N(LD7/o;)Ljava/lang/String; */
    public static Object N(Object arg1) throws Throwable {
        arg1 = ((api.D7.o) arg1).o;
        return arg1;
    }

    /** S()Ljava/lang/Object; */
    public static Object S(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.D7.o) self).p;
        o1 = ((api.D7.o) self).T();
        o0 = api.E7.k.g(o0, o1);
        return o0;
    }

    /** C()LE7/e; */
    public static Object C(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.D7.o) self).r;
        o0 = ((api.e7.g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.E7.e.class);
        return o0;
    }

    /** D()LD7/n; */
    public static Object D(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.D7.o) self).n;
        return o0;
    }

    /** E()LE7/e; */
    public static Object E(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.D7.o) self).s;
        o0 = ((api.e7.g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.E7.e.class);
        return o0;
    }

    /** F()LJ7/b; */
    public static Object F(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.D7.o) self).T();
        return o0;
    }

    /** I()Z */
    public static int I(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        o0 = ((api.D7.o) self).p;
        o1 = api.kotlin.jvm.internal.d.NO_RECEIVER;
        i0 = api.kotlin.jvm.internal.p.b(o0, o1);
        i0 = i0 ^ 1;
        return i0;
    }

    /** O(Ljava/lang/reflect/Constructor;LJ7/y;Z)LE7/f; */
    public static Object O(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object oA3 = null;
        int iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg3 != 0) { block = 5; continue; }
                case 1:
                    iA2 = api.r8.b.f(arg2);
                    if (iA2 == 0) { block = 5; continue; }
                case 2:
                    iA2 = ((api.D7.o) self).I();
                    if (iA2 == 0) { block = 4; continue; }
                case 3:
                    arg2 = api.E7.f$a.$allocate();
                    oA3 = ((api.D7.o) self).S();
                    ((api.E7.f$a) arg2).$init(arg1, oA3);
                    block = 8; continue;
                case 4:
                    arg2 = api.E7.f$b.$allocate();
                    ((api.E7.f$b) arg2).$init(arg1);
                    block = 8; continue;
                case 5:
                    iA2 = ((api.D7.o) self).I();
                    if (iA2 == 0) { block = 7; continue; }
                case 6:
                    arg2 = api.E7.f$c.$allocate();
                    oA3 = ((api.D7.o) self).S();
                    ((api.E7.f$c) arg2).$init(arg1, oA3);
                    block = 8; continue;
                case 7:
                    arg2 = api.E7.f$e.$allocate();
                    ((api.E7.f$e) arg2).$init(arg1);
                case 8:
                    return arg2;
            }
        }
    }

    /** P(Ljava/lang/reflect/Method;)LE7/f$h; */
    public static Object P(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.D7.o) self).I();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = api.E7.f$h$a.$allocate();
                    o1 = ((api.D7.o) self).S();
                    ((api.E7.f$h$a) o0).$init(arg1, o1);
                    block = 3; continue;
                case 2:
                    o0 = api.E7.f$h$e.$allocate();
                    ((api.E7.f$h$e) o0).$init(arg1);
                case 3:
                    return o0;
            }
        }
    }

    /** Q(Ljava/lang/reflect/Method;)LE7/f$h; */
    public static Object Q(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.D7.o) self).I();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = api.E7.f$h$b.$allocate();
                    ((api.E7.f$h$b) o0).$init(arg1);
                    block = 3; continue;
                case 2:
                    o0 = api.E7.f$h$f.$allocate();
                    ((api.E7.f$h$f) o0).$init(arg1);
                case 3:
                    return o0;
            }
        }
    }

    /** R(Ljava/lang/reflect/Method;)LE7/f$h; */
    public static Object R(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.D7.o) self).I();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = api.E7.f$h$c.$allocate();
                    o1 = ((api.D7.o) self).S();
                    ((api.E7.f$h$c) o0).$init(arg1, o1);
                    block = 3; continue;
                case 2:
                    o0 = api.E7.f$h$g.$allocate();
                    ((api.E7.f$h$g) o0).$init(arg1);
                case 3:
                    return o0;
            }
        }
    }

    /** T()LJ7/y; */
    public static Object T(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0;
        o0 = ((api.D7.o) self).q;
        o1 = api.D7.o.t;
        i2 = 0;
        o2 = null;
        o1 = ((Object[]) o1)[i2];
        o0 = ((api.D7.H$b) o0).b(self, o1);
        o1 = "getValue(...)";
        api.kotlin.jvm.internal.p.f(o0, o1);
        o0 = bridge.Runtime.cast(o0, api.J7.y.class);
        return o0;
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = api.D7.N.c(arg1);
                    i0 = 0;
                    o0 = null;
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    o1 = ((api.D7.o) self).D();
                    o2 = ((api.D7.o) arg1).D();
                    i1 = api.kotlin.jvm.internal.p.b(o1, o2);
                    if (i1 == 0) { block = 7; continue; }
                case 3:
                    o1 = ((api.D7.o) self).getName();
                    o2 = ((api.D7.o) arg1).getName();
                    i1 = api.kotlin.jvm.internal.p.b(o1, o2);
                    if (i1 == 0) { block = 7; continue; }
                case 4:
                    o1 = ((api.D7.o) self).o;
                    o2 = ((api.D7.o) arg1).o;
                    i1 = api.kotlin.jvm.internal.p.b(o1, o2);
                    if (i1 == 0) { block = 7; continue; }
                case 5:
                    o1 = ((api.D7.o) self).p;
                    arg1 = ((api.D7.o) arg1).p;
                    iA1 = api.kotlin.jvm.internal.p.b(o1, arg1);
                    if (iA1 == 0) { block = 7; continue; }
                case 6:
                    i0 = 1;
                case 7:
                    return i0;
            }
        }
    }

    /** getArity()I */
    public static int getArity(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.D7.o) self).C();
        i0 = api.E7.g.a(o0);
        return i0;
    }

    /** getName()Ljava/lang/String; */
    public static Object getName(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.D7.o) self).T();
        o0 = ((api.J7.J) o0).getName();
        o0 = ((api.i8.f) o0).d();
        o1 = "asString(...)";
        api.kotlin.jvm.internal.p.f(o0, o1);
        return o0;
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        o0 = ((api.D7.o) self).D();
        i0 = ((api.java.lang.Object) o0).$hashCode();
        i0 = i0 * 31;
        o1 = ((api.D7.o) self).getName();
        i1 = ((api.java.lang.String) o1).$hashCode();
        i0 = i0 + i1;
        i0 = i0 * 31;
        o1 = ((api.D7.o) self).o;
        i1 = ((api.java.lang.String) o1).$hashCode();
        i0 = i0 + i1;
        return i0;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.D7.g$a.a(self);
        return o0;
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke$2(Object self, Object arg1) throws Throwable {
        arg1 = api.D7.g$a.b(self, arg1);
        return arg1;
    }

    /** invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke$3(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = api.D7.g$a.c(self, arg1, arg2);
        return arg1;
    }

    /** invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke$4(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = api.D7.g$a.d(self, arg1, arg2, arg3);
        return arg1;
    }

    /** invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke$5(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        arg1 = api.D7.g$a.e(self, arg1, arg2, arg3, arg4);
        return arg1;
    }

    /** invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke$6(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6) throws Throwable {
        arg1 = api.D7.g$a.f(self, arg1, arg2, arg3, arg4, arg5, arg6);
        return arg1;
    }

    /** isExternal()Z */
    public static int isExternal(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.D7.o) self).T();
        i0 = ((api.J7.D) o0).isExternal();
        return i0;
    }

    /** isInfix()Z */
    public static int isInfix(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.D7.o) self).T();
        i0 = ((api.J7.y) o0).isInfix();
        return i0;
    }

    /** isInline()Z */
    public static int isInline(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.D7.o) self).T();
        i0 = ((api.J7.y) o0).isInline();
        return i0;
    }

    /** isOperator()Z */
    public static int isOperator(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.D7.o) self).T();
        i0 = ((api.J7.y) o0).isOperator();
        return i0;
    }

    /** isSuspend()Z */
    public static int isSuspend(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.D7.o) self).T();
        i0 = ((api.J7.y) o0).isSuspend();
        return i0;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.D7.J.a;
        o1 = ((api.D7.o) self).T();
        o0 = ((api.D7.J) o0).d(o1);
        return o0;
    }
}
