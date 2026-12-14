package lowered.D7;

/** D7.A */
public abstract class A {
    /** LD7/A$b; */
    public static Object t;
    /** Ljava/lang/Object; */
    public static Object u;
    /** LD7/n; */
    public Object n;
    public String o;
    public String p;
    /** Ljava/lang/Object; */
    public Object q;
    /** Le7/g; */
    public Object r;
    /** LD7/H$a; */
    public Object s;

    /** N()LD7/A$c; */
    public abstract Object N();

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.D7.A$b.$allocate();
        i1 = 0;
        o1 = null;
        ((api.D7.A$b) o0).$init(o1);
        api.D7.A.t = o0;
        o0 = api.java.lang.Object.$allocate();
        ((api.java.lang.Object) o0).$init();
        api.D7.A.u = o0;
        return;
    }

    /** <init>(LD7/n;LJ7/V;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        o0 = "container";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "descriptor";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = ((api.J7.J) arg2).getName();
        o3 = ((api.i8.f) o0).d();
        o0 = "asString(...)";
        api.kotlin.jvm.internal.p.f(o3, o0);
        o0 = api.D7.K.a;
        o0 = ((api.D7.K) o0).f(arg2);
        o4 = ((api.D7.i) o0).a();
        o6 = api.kotlin.jvm.internal.d.NO_RECEIVER;
        o1 = self;
        o2 = arg1;
        o5 = arg2;
        ((api.D7.A) o1).$init(o2, o3, o4, o5, o6);
        return;
    }

    /** <init>(LD7/n;Ljava/lang/String;Ljava/lang/String;LJ7/V;Ljava/lang/Object;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        ((api.D7.j) self).$init();
        ((api.D7.A) self).n = arg1;
        ((api.D7.A) self).o = arg2;
        ((api.D7.A) self).p = arg3;
        ((api.D7.A) self).q = arg5;
        arg1 = api.e7.k.PUBLICATION;
        arg2 = api.D7.A$f.$allocate();
        ((api.D7.A$f) arg2).$init(self);
        arg1 = api.e7.h.a(arg1, arg2);
        ((api.D7.A) self).r = arg1;
        arg1 = api.D7.A$e.$allocate();
        ((api.D7.A$e) arg1).$init(self);
        arg1 = api.D7.H.b(arg4, arg1);
        arg2 = "lazySoft(...)";
        api.kotlin.jvm.internal.p.f(arg1, arg2);
        ((api.D7.A) self).s = arg1;
        return;
    }

    /** <init>(LD7/n;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V */
    public static void initialize$3(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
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
        ((api.D7.A) o1).$init(o2, o3, o4, o5, o6);
        return;
    }

    /** C()LE7/e; */
    public static Object C(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.D7.A) self).N();
        o0 = ((api.D7.A$c) o0).C();
        return o0;
    }

    /** D()LD7/n; */
    public static Object D(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.D7.A) self).n;
        return o0;
    }

    /** E()LE7/e; */
    public static Object E(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.D7.A) self).N();
        o0 = ((api.D7.A$a) o0).E();
        return o0;
    }

    /** F()LJ7/b; */
    public static Object F(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.D7.A) self).M();
        return o0;
    }

    /** I()Z */
    public static int I(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        o0 = ((api.D7.A) self).q;
        o1 = api.kotlin.jvm.internal.d.NO_RECEIVER;
        i0 = api.kotlin.jvm.internal.p.b(o0, o1);
        i0 = i0 ^ 1;
        return i0;
    }

    /** J()Ljava/lang/reflect/Member; */
    public static Object J(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.D7.A) self).M();
                    i0 = ((api.J7.m0) o0).L();
                    i1 = 0;
                    o1 = null;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return o1;
                case 2:
                    o0 = api.D7.K.a;
                    o2 = ((api.D7.A) self).M();
                    o0 = ((api.D7.K) o0).f(o2);
                    i2 = (o0 instanceof api.D7.i$c ? 1 : 0);
                    if (i2 == 0) { block = 9; continue; }
                case 3:
                    o0 = bridge.Runtime.cast(o0, api.D7.i$c.class);
                    o2 = ((api.D7.i$c) o0).f();
                    i2 = ((api.g8.a$d) o2).E();
                    if (i2 == 0) { block = 9; continue; }
                case 4:
                    o2 = ((api.D7.i$c) o0).f();
                    o2 = ((api.g8.a$d) o2).z();
                    i3 = ((api.g8.a$c) o2).z();
                    if (i3 == 0) { block = 8; continue; }
                case 5:
                    i3 = ((api.g8.a$c) o2).y();
                    if (i3 != 0) { block = 7; continue; }
                case 6:
                    block = 8; continue;
                case 7:
                    o1 = ((api.D7.i$c) o0).d();
                    i3 = ((api.g8.a$c) o2).x();
                    o1 = ((api.f8.c) o1).getString(i3);
                    o0 = ((api.D7.i$c) o0).d();
                    i2 = ((api.g8.a$c) o2).w();
                    o0 = ((api.f8.c) o0).getString(i2);
                    o2 = ((api.D7.A) self).D();
                    o0 = ((api.D7.n) o2).A(o1, o0);
                    return o0;
                case 8:
                    return o1;
                case 9:
                    o0 = ((api.D7.A) self).O();
                    return o0;
            }
        }
    }

    /** K()Ljava/lang/Object; */
    public static Object K(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.D7.A) self).q;
        o1 = ((api.D7.A) self).M();
        o0 = api.E7.k.g(o0, o1);
        return o0;
    }

    /** L(Ljava/lang/reflect/Member;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object L(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, iA3 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = api.D7.A.u;
                        if (arg2 == o0) { block = 2; continue; }
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 1:
                    try {
                        if (arg3 != o0) { block = 3; continue; }
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 2:
                    try {
                        o1 = ((api.D7.A) self).M();
                        o1 = ((api.J7.a) o1).e0();
                        if (o1 == null) { block = 41; continue; }
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 3:
                    try {
                        i1 = ((api.D7.A) self).I();
                        if (i1 == 0) { block = 6; continue; }
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    try {
                        o1 = ((api.D7.A) self).K();
                        block = 7; continue;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 5:
                    try {
                        arg1 = caughtError;
                        block = 42; continue;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 6:
                    try {
                        o1 = arg2;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 7:
                    try {
                        i2 = 0;
                        o2 = null;
                        if (o1 == o0) { block = 9; continue; }
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 8:
                    try {
                        block = 10; continue;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 9:
                    try {
                        o1 = o2;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 10:
                    try {
                        i3 = ((api.D7.A) self).I();
                        if (i3 == 0) { block = 12; continue; }
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 11:
                    try {
                        block = 13; continue;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 12:
                    try {
                        arg2 = arg3;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 13:
                    try {
                        if (arg2 == o0) { block = 15; continue; }
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 14:
                    try {
                        block = 16; continue;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 15:
                    try {
                        arg2 = o2;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 16:
                    try {
                        iA3 = (arg1 instanceof api.java.lang.reflect.AccessibleObject ? 1 : 0);
                        if (iA3 == 0) { block = 18; continue; }
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 17:
                    try {
                        arg3 = arg1;
                        arg3 = bridge.Runtime.cast(arg3, api.java.lang.reflect.AccessibleObject.class);
                        block = 19; continue;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 18:
                    try {
                        arg3 = o2;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 19:
                    try {
                        if (arg3 != null) { block = 21; continue; }
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 20:
                    try {
                        block = 22; continue;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 21:
                    try {
                        i0 = api.C7.a.a(self);
                        ((api.java.lang.reflect.AccessibleObject) arg3).setAccessible(i0);
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 22:
                    try {
                        if (arg1 != null) { block = 24; continue; }
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 23:
                    try {
                        block = 39; continue;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 24:
                    try {
                        iA3 = (arg1 instanceof api.java.lang.reflect.Field ? 1 : 0);
                        if (iA3 == 0) { block = 26; continue; }
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 25:
                    try {
                        arg1 = bridge.Runtime.cast(arg1, api.java.lang.reflect.Field.class);
                        o2 = ((api.java.lang.reflect.Field) arg1).get(o1);
                        block = 39; continue;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 26:
                    try {
                        iA3 = (arg1 instanceof api.java.lang.reflect.Method ? 1 : 0);
                        if (iA3 == 0) { block = 40; continue; }
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 27:
                    try {
                        arg3 = arg1;
                        arg3 = bridge.Runtime.cast(arg3, api.java.lang.reflect.Method.class);
                        arg3 = ((api.java.lang.reflect.Method) arg3).getParameterTypes();
                        iA3 = java.lang.reflect.Array.getLength(arg3);
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 28:
                    if (iA3 == 0) { block = 38; continue; }
                case 29:
                    o0 = "get(...)";
                    i3 = 1;
                    if (iA3 == i3) { block = 35; continue; }
                case 30:
                    i4 = 2;
                    if (iA3 != i4) { block = 34; continue; }
                case 31:
                    try {
                        arg3 = arg1;
                        arg3 = bridge.Runtime.cast(arg3, api.java.lang.reflect.Method.class);
                        if (arg2 != null) { block = 33; continue; }
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 32:
                    try {
                        arg1 = bridge.Runtime.cast(arg1, api.java.lang.reflect.Method.class);
                        arg1 = ((api.java.lang.reflect.Method) arg1).getParameterTypes();
                        arg1 = ((Object[]) arg1)[i3];
                        api.kotlin.jvm.internal.p.f(arg1, o0);
                        arg2 = api.D7.N.g(arg1);
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 33:
                    try {
                        arg1 = new api.java.lang.Object[] {(api.java.lang.Object) o1, (api.java.lang.Object) arg2};
                        o2 = ((api.java.lang.reflect.Method) arg3).invoke(o2, arg1);
                        block = 39; continue;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 34:
                    try {
                        arg2 = api.java.lang.AssertionError.$allocate();
                        arg3 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) arg3).$init();
                        o0 = "delegate method ";
                        ((api.java.lang.StringBuilder) arg3).append(o0);
                        ((api.java.lang.StringBuilder) arg3).append$2(arg1);
                        arg1 = " should take 0, 1, or 2 parameters";
                        ((api.java.lang.StringBuilder) arg3).append(arg1);
                        arg1 = ((api.java.lang.StringBuilder) arg3).$toString();
                        ((api.java.lang.AssertionError) arg2).$init(arg1);
                        throw (Throwable) arg2;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 35:
                    try {
                        arg2 = arg1;
                        arg2 = bridge.Runtime.cast(arg2, api.java.lang.reflect.Method.class);
                        if (o1 != null) { block = 37; continue; }
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 36:
                    try {
                        arg1 = bridge.Runtime.cast(arg1, api.java.lang.reflect.Method.class);
                        arg1 = ((api.java.lang.reflect.Method) arg1).getParameterTypes();
                        iA3 = 0;
                        arg3 = null;
                        arg1 = ((Object[]) arg1)[iA3];
                        api.kotlin.jvm.internal.p.f(arg1, o0);
                        o1 = api.D7.N.g(arg1);
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 37:
                    try {
                        arg1 = new api.java.lang.Object[] {(api.java.lang.Object) o1};
                        o2 = ((api.java.lang.reflect.Method) arg2).invoke(o2, arg1);
                        block = 39; continue;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 38:
                    try {
                        arg1 = bridge.Runtime.cast(arg1, api.java.lang.reflect.Method.class);
                        o2 = ((api.java.lang.reflect.Method) arg1).invoke(o2, o2);
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 39:
                    try {
                        return o2;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 40:
                    try {
                        arg2 = api.java.lang.AssertionError.$allocate();
                        arg3 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) arg3).$init();
                        o0 = "delegate field/method ";
                        ((api.java.lang.StringBuilder) arg3).append(o0);
                        ((api.java.lang.StringBuilder) arg3).append$2(arg1);
                        arg1 = " neither field nor method";
                        ((api.java.lang.StringBuilder) arg3).append(arg1);
                        arg1 = ((api.java.lang.StringBuilder) arg3).$toString();
                        ((api.java.lang.AssertionError) arg2).$init(arg1);
                        throw (Throwable) arg2;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 41:
                    try {
                        arg1 = api.java.lang.RuntimeException.$allocate();
                        arg2 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) arg2).$init();
                        iA3 = 39;
                        ((api.java.lang.StringBuilder) arg2).append$3(iA3);
                        ((api.java.lang.StringBuilder) arg2).append$2(self);
                        arg3 = "\' is not an extension property and thus getExtensionDelegate() is not going to work, use getDelegate() instead";
                        ((api.java.lang.StringBuilder) arg2).append(arg3);
                        arg2 = ((api.java.lang.StringBuilder) arg2).$toString();
                        ((api.java.lang.RuntimeException) arg1).$init(arg2);
                        throw (Throwable) arg1;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 42:
                    arg2 = api.B7.b.$allocate();
                    ((api.B7.b) arg2).$init(arg1);
                    throw (Throwable) arg2;
            }
        }
    }

    /** M()LJ7/V; */
    public static Object M(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.D7.A) self).s;
        o0 = ((api.D7.H$a) o0).invoke();
        o1 = "invoke(...)";
        api.kotlin.jvm.internal.p.f(o0, o1);
        o0 = bridge.Runtime.cast(o0, api.J7.V.class);
        return o0;
    }

    /** O()Ljava/lang/reflect/Field; */
    public static Object O(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.D7.A) self).r;
        o0 = ((api.e7.g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.java.lang.reflect.Field.class);
        return o0;
    }

    /** P()Ljava/lang/String; */
    public static Object P(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.D7.A) self).p;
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
                    arg1 = api.D7.N.d(arg1);
                    i0 = 0;
                    o0 = null;
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    o1 = ((api.D7.A) self).D();
                    o2 = ((api.D7.A) arg1).D();
                    i1 = api.kotlin.jvm.internal.p.b(o1, o2);
                    if (i1 == 0) { block = 7; continue; }
                case 3:
                    o1 = ((api.D7.A) self).getName();
                    o2 = ((api.D7.A) arg1).getName();
                    i1 = api.kotlin.jvm.internal.p.b(o1, o2);
                    if (i1 == 0) { block = 7; continue; }
                case 4:
                    o1 = ((api.D7.A) self).p;
                    o2 = ((api.D7.A) arg1).p;
                    i1 = api.kotlin.jvm.internal.p.b(o1, o2);
                    if (i1 == 0) { block = 7; continue; }
                case 5:
                    o1 = ((api.D7.A) self).q;
                    arg1 = ((api.D7.A) arg1).q;
                    iA1 = api.kotlin.jvm.internal.p.b(o1, arg1);
                    if (iA1 == 0) { block = 7; continue; }
                case 6:
                    i0 = 1;
                case 7:
                    return i0;
            }
        }
    }

    /** getName()Ljava/lang/String; */
    public static Object getName(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.D7.A) self).o;
        return o0;
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        o0 = ((api.D7.A) self).D();
        i0 = ((api.java.lang.Object) o0).$hashCode();
        i0 = i0 * 31;
        o1 = ((api.D7.A) self).getName();
        i1 = ((api.java.lang.String) o1).$hashCode();
        i0 = i0 + i1;
        i0 = i0 * 31;
        o1 = ((api.D7.A) self).p;
        i1 = ((api.java.lang.String) o1).$hashCode();
        i0 = i0 + i1;
        return i0;
    }

    /** isConst()Z */
    public static int isConst(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.D7.A) self).M();
        i0 = ((api.J7.l0) o0).isConst();
        return i0;
    }

    /** isLateinit()Z */
    public static int isLateinit(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.D7.A) self).M();
        i0 = ((api.J7.l0) o0).k0();
        return i0;
    }

    /** isSuspend()Z */
    public static int isSuspend(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return i0;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.D7.J.a;
        o1 = ((api.D7.A) self).M();
        o0 = ((api.D7.J) o0).g(o1);
        return o0;
    }
}
