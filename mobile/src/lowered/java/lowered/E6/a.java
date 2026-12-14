package lowered.E6;

/** E6.a */
public final class a {
    /** LE6/a$a; */
    public static Object p;
    /** LN8/k; */
    public static Object q;
    /** Ljava/lang/reflect/Field; */
    public Object b;
    public boolean c;
    /** Ljava/lang/ClassLoader; */
    public Object d;
    /** Lcom/squareup/wire/A$a; */
    public Object e;
    public String f;
    public String g;
    public String h;
    public int i;
    public String j;
    public String k;
    public boolean l;
    /** Lkotlin/jvm/functions/Function2; */
    public Object m;
    /** Lkotlin/jvm/functions/Function1; */
    public Object n;
    /** Lkotlin/jvm/functions/Function1; */
    public Object o;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.E6.a$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.E6.a$a) o0).$init(o1);
        api.E6.a.p = o0;
        o0 = api.N8.k.$allocate();
        o1 = "^is[^a-z].*$";
        ((api.N8.k) o0).$init(o1);
        api.E6.a.q = o0;
        return;
    }

    /** <init>(Lcom/squareup/wire/A;Ljava/lang/Class;Ljava/lang/reflect/Field;Ljava/lang/Class;ZLjava/lang/ClassLoader;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, int arg5, Object arg6) throws Throwable {
        Object o0 = null, oA5 = null;
        int iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "wireField";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = "messageType";
                    api.kotlin.jvm.internal.p.g(arg2, o0);
                    o0 = "messageField";
                    api.kotlin.jvm.internal.p.g(arg3, o0);
                    o0 = "builderType";
                    api.kotlin.jvm.internal.p.g(arg4, o0);
                    ((api.E6.b) self).$init();
                    ((api.E6.a) self).b = arg3;
                    ((api.E6.a) self).c = arg5;
                    ((api.E6.a) self).d = arg6;
                    oA5 = ((api.com.squareup.wire.A) arg1).label();
                    ((api.E6.a) self).e = oA5;
                    oA5 = ((api.java.lang.reflect.Field) arg3).getName();
                    arg6 = "getName(...)";
                    api.kotlin.jvm.internal.p.f(oA5, arg6);
                    ((api.E6.a) self).f = oA5;
                    oA5 = ((api.com.squareup.wire.A) arg1).jsonName();
                    ((api.E6.a) self).g = oA5;
                    oA5 = ((api.com.squareup.wire.A) arg1).declaredName();
                    arg5 = ((api.java.lang.CharSequence) oA5).length();
                    if (arg5 != 0) { block = 2; continue; }
                case 1:
                    arg3 = ((api.java.lang.reflect.Field) arg3).getName();
                    api.kotlin.jvm.internal.p.f(arg3, arg6);
                    block = 3; continue;
                case 2:
                    arg3 = ((api.com.squareup.wire.A) arg1).declaredName();
                case 3:
                    ((api.E6.a) self).h = arg3;
                    iA3 = ((api.com.squareup.wire.A) arg1).tag();
                    ((api.E6.a) self).i = iA3;
                    arg3 = ((api.com.squareup.wire.A) arg1).keyAdapter();
                    ((api.E6.a) self).j = arg3;
                    arg3 = ((api.com.squareup.wire.A) arg1).adapter();
                    ((api.E6.a) self).k = arg3;
                    iA3 = ((api.com.squareup.wire.A) arg1).redacted();
                    ((api.E6.a) self).l = iA3;
                    arg3 = ((api.E6.a) self).s(arg4, arg1);
                    ((api.E6.a) self).m = arg3;
                    arg1 = ((api.E6.a) self).r(arg4, arg1);
                    ((api.E6.a) self).n = arg1;
                    arg1 = ((api.E6.a) self).u(arg2);
                    ((api.E6.a) self).o = arg1;
                    return;
            }
        }
    }

    /** p(LE6/a;)Ljava/lang/reflect/Field; */
    public static Object p(Object arg1) throws Throwable {
        arg1 = ((api.E6.a) arg1).b;
        return arg1;
    }

    /** a(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object a(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.com.squareup.wire.m.class);
        arg1 = ((api.E6.a) self).q(arg1);
        return arg1;
    }

    /** c()Ljava/lang/String; */
    public static Object c(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.E6.a) self).h;
        return o0;
    }

    /** d(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object d(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.com.squareup.wire.m$a.class);
        arg1 = ((api.E6.a) self).t(arg1);
        return arg1;
    }

    /** e()Lcom/squareup/wire/q; */
    public static Object e(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = api.com.squareup.wire.q.Companion;
        o1 = ((api.E6.a) self).j;
        o2 = ((api.E6.a) self).d;
        o0 = ((api.com.squareup.wire.q$a) o0).d(o1, o2);
        return o0;
    }

    /** f()Lcom/squareup/wire/A$a; */
    public static Object f(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.E6.a) self).e;
        return o0;
    }

    /** g()Ljava/lang/String; */
    public static Object g(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.E6.a) self).f;
        return o0;
    }

    /** h()Z */
    public static int h(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.E6.a) self).l;
        return i0;
    }

    /** i()Lcom/squareup/wire/q; */
    public static Object i(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = api.com.squareup.wire.q.Companion;
        o1 = ((api.E6.a) self).k;
        o2 = ((api.E6.a) self).d;
        o0 = ((api.com.squareup.wire.q$a) o0).d(o1, o2);
        return o0;
    }

    /** j()I */
    public static int j(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.E6.a) self).i;
        return i0;
    }

    /** k()Ljava/lang/String; */
    public static Object k(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.E6.a) self).g;
        return o0;
    }

    /** l()Z */
    public static int l(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.E6.a) self).j;
                    i0 = ((api.java.lang.CharSequence) o0).length();
                    if (i0 <= 0) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return i0;
            }
        }
    }

    /** m()Z */
    public static int m(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.E6.a) self).i();
                    o0 = ((api.com.squareup.wire.q) o0).getType();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = api.s7.a.c(o0);
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    api.kotlin.jvm.internal.p.d(o0);
                    o1 = api.com.squareup.wire.m.class;
                    i0 = ((api.java.lang.Class) o1).isAssignableFrom(o0);
                    return i0;
            }
        }
    }

    /** n(Ljava/lang/Object;Ljava/lang/Object;)V */
    public static void n(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.com.squareup.wire.m$a.class);
        ((api.E6.a) self).v(arg1, arg2);
        return;
    }

    /** o(Ljava/lang/Object;Ljava/lang/Object;)V */
    public static void o(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.com.squareup.wire.m$a.class);
        ((api.E6.a) self).w(arg1, arg2);
        return;
    }

    /** q(Lcom/squareup/wire/m;)Ljava/lang/Object; */
    public static Object q(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "message";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = ((api.E6.a) self).o;
        arg1 = ((api.kotlin.jvm.functions.Function1) o0).invoke(arg1);
        return arg1;
    }

    /** r(Ljava/lang/Class;Lcom/squareup/wire/A;)Lkotlin/jvm/functions/Function1; */
    public static Object r(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.squareup.wire.h.class;
                    i0 = ((api.java.lang.Class) arg1).isAssignableFrom(o0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = api.E6.a$b.$allocate();
                    ((api.E6.a$b) arg1).$init(arg2);
                    block = 4; continue;
                case 2:
                    try {
                        arg2 = ((api.E6.a) self).g();
                        arg1 = ((api.java.lang.Class) arg1).getField(arg2);
                    } catch (caught.api.java.lang.NoSuchFieldException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 3:
                    arg2 = api.E6.a$c.$allocate();
                    ((api.E6.a$c) arg2).$init(arg1);
                    arg1 = arg2;
                case 4:
                    return arg1;
                case 5:
                    arg2 = api.java.lang.AssertionError.$allocate();
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "No builder field ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    arg1 = ((api.java.lang.Class) arg1).getName();
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    iA1 = 46;
                    ((api.java.lang.StringBuilder) o0).append$3(iA1);
                    arg1 = ((api.E6.a) self).g();
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.java.lang.AssertionError) arg2).$init(arg1);
                    throw (Throwable) arg2;
            }
        }
    }

    /** s(Ljava/lang/Class;Lcom/squareup/wire/A;)Lkotlin/jvm/functions/Function2; */
    public static Object s(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, iA1 = 0, iA2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.squareup.wire.h.class;
                    i0 = ((api.java.lang.Class) arg1).isAssignableFrom(o0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = api.E6.a$d.$allocate();
                    ((api.E6.a$d) arg1).$init(arg2);
                    block = 10; continue;
                case 2:
                    arg2 = ((api.com.squareup.wire.A) arg2).label();
                    iA2 = ((api.com.squareup.wire.A$a) arg2).isOneOf();
                    i0 = 46;
                    if (iA2 == 0) { block = 8; continue; }
                case 3:
                    arg2 = ((api.E6.a) self).b;
                    arg2 = ((api.java.lang.reflect.Field) arg2).getType();
                case 4:
                    try {
                        o1 = ((api.E6.a) self).g();
                        o2 = new api.java.lang.Class[] {(api.java.lang.Class) arg2};
                        arg1 = ((api.java.lang.Class) arg1).getMethod(o1, o2);
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 5:
                    arg2 = api.E6.a$e.$allocate();
                    ((api.E6.a$e) arg2).$init(arg1);
                case 6:
                    arg1 = arg2;
                    block = 10; continue;
                case 7:
                    o1 = api.java.lang.AssertionError.$allocate();
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "No builder method ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    arg1 = ((api.java.lang.Class) arg1).getName();
                    ((api.java.lang.StringBuilder) o2).append(arg1);
                    ((api.java.lang.StringBuilder) o2).append$3(i0);
                    arg1 = ((api.E6.a) self).g();
                    ((api.java.lang.StringBuilder) o2).append(arg1);
                    iA1 = 40;
                    ((api.java.lang.StringBuilder) o2).append$3(iA1);
                    arg1 = ((api.java.lang.Class) arg2).getName();
                    ((api.java.lang.StringBuilder) o2).append(arg1);
                    iA1 = 41;
                    ((api.java.lang.StringBuilder) o2).append$3(iA1);
                    arg1 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.java.lang.AssertionError) o1).$init(arg1);
                    throw (Throwable) o1;
                case 8:
                    try {
                        arg2 = ((api.E6.a) self).g();
                        arg1 = ((api.java.lang.Class) arg1).getField(arg2);
                    } catch (caught.api.java.lang.NoSuchFieldException error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 9:
                    arg2 = api.E6.a$f.$allocate();
                    ((api.E6.a$f) arg2).$init(arg1);
                    block = 6; continue;
                case 10:
                    return arg1;
                case 11:
                    arg2 = api.java.lang.AssertionError.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "No builder field ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    arg1 = ((api.java.lang.Class) arg1).getName();
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    ((api.java.lang.StringBuilder) o1).append$3(i0);
                    arg1 = ((api.E6.a) self).g();
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.AssertionError) arg2).$init(arg1);
                    throw (Throwable) arg2;
            }
        }
    }

    /** t(Lcom/squareup/wire/m$a;)Ljava/lang/Object; */
    public static Object t(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "builder";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = ((api.E6.a) self).n;
        arg1 = ((api.kotlin.jvm.functions.Function1) o0).invoke(arg1);
        return arg1;
    }

    /** u(Ljava/lang/Class;)Lkotlin/jvm/functions/Function1; */
    public static Object u(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.E6.a) self).b;
                    i0 = ((api.java.lang.reflect.Field) o0).getModifiers();
                    i0 = api.java.lang.reflect.Modifier.isPrivate(i0);
                    if (i0 == 0) { block = 7; continue; }
                case 1:
                    o0 = ((api.E6.a) self).b;
                    o0 = ((api.java.lang.reflect.Field) o0).getName();
                    o1 = api.E6.a.q;
                    api.kotlin.jvm.internal.p.d(o0);
                    i1 = ((api.N8.k) o1).e(o0);
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    block = 6; continue;
                case 3:
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "get";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    i2 = ((api.java.lang.CharSequence) o0).length();
                    if (i2 <= 0) { block = 5; continue; }
                case 4:
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    i3 = 0;
                    o3 = null;
                    i3 = ((api.java.lang.String) o0).charAt(i3);
                    o3 = api.java.lang.String.valueOf$2(i3);
                    o4 = "null cannot be cast to non-null type java.lang.String";
                    api.kotlin.jvm.internal.p.e(o3, o4);
                    o4 = api.java.util.Locale.ROOT;
                    o3 = ((api.java.lang.String) o3).toUpperCase(o4);
                    o4 = "toUpperCase(...)";
                    api.kotlin.jvm.internal.p.f(o3, o4);
                    ((api.java.lang.StringBuilder) o2).append$2(o3);
                    i3 = 1;
                    o0 = ((api.java.lang.String) o0).substring(i3);
                    o3 = "substring(...)";
                    api.kotlin.jvm.internal.p.f(o0, o3);
                    ((api.java.lang.StringBuilder) o2).append(o0);
                    o0 = ((api.java.lang.StringBuilder) o2).$toString();
                case 5:
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    o0 = ((api.java.lang.StringBuilder) o1).$toString();
                case 6:
                    i1 = 0;
                    o1 = null;
                    arg1 = ((api.java.lang.Class) arg1).getMethod(o0, o1);
                    o0 = api.E6.a$g.$allocate();
                    ((api.E6.a$g) o0).$init(arg1);
                    return o0;
                case 7:
                    arg1 = api.E6.a$h.$allocate();
                    ((api.E6.a$h) arg1).$init(self);
                    return arg1;
            }
        }
    }

    /** v(Lcom/squareup/wire/m$a;Ljava/lang/Object;)V */
    public static void v(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "builder";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = ((api.E6.a) self).m;
        ((api.kotlin.jvm.functions.Function2) o0).invoke(arg1, arg2);
        return;
    }

    /** w(Lcom/squareup/wire/m$a;Ljava/lang/Object;)V */
    public static void w(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "builder";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = "value";
                    api.kotlin.jvm.internal.p.g(arg2, o0);
                    o0 = ((api.E6.a) self).f();
                    i0 = ((api.com.squareup.wire.A$a) o0).isRepeated();
                    i1 = 46;
                    i2 = 0;
                    o2 = null;
                    if (i0 == 0) { block = 8; continue; }
                case 1:
                    o0 = ((api.E6.a) self).t(arg1);
                    i3 = api.kotlin.jvm.internal.M.n(o0);
                    if (i3 == 0) { block = 3; continue; }
                case 2:
                    arg1 = "null cannot be cast to non-null type kotlin.collections.MutableList<kotlin.Any>";
                    api.kotlin.jvm.internal.p.e(o0, arg1);
                    arg1 = api.kotlin.jvm.internal.M.c(o0);
                    ((api.java.util.List) arg1).add(arg2);
                    block = 17; continue;
                case 3:
                    i3 = (o0 instanceof api.java.util.List ? 1 : 0);
                    if (i3 == 0) { block = 5; continue; }
                case 4:
                    o0 = bridge.Runtime.cast(o0, api.java.util.Collection.class);
                    o0 = api.f7.q.b1(o0);
                    ((api.java.util.List) o0).add(arg2);
                    ((api.E6.a) self).v(arg1, o0);
                    block = 17; continue;
                case 5:
                    if (o0 == null) { block = 7; continue; }
                case 6:
                    o2 = ((api.java.lang.Object) o0).$getClass();
                case 7:
                    arg1 = api.java.lang.ClassCastException.$allocate();
                    arg2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg2).$init();
                    o0 = "Expected a list type, got ";
                    ((api.java.lang.StringBuilder) arg2).append(o0);
                    ((api.java.lang.StringBuilder) arg2).append$2(o2);
                    ((api.java.lang.StringBuilder) arg2).append$3(i1);
                    arg2 = ((api.java.lang.StringBuilder) arg2).$toString();
                    ((api.java.lang.ClassCastException) arg1).$init(arg2);
                    throw (Throwable) arg1;
                case 8:
                    o0 = ((api.E6.a) self).j;
                    i0 = ((api.java.lang.CharSequence) o0).length();
                    if (i0 <= 0) { block = 16; continue; }
                case 9:
                    o0 = ((api.E6.a) self).t(arg1);
                    i3 = api.kotlin.jvm.internal.M.o(o0);
                    if (i3 == 0) { block = 11; continue; }
                case 10:
                    o0 = bridge.Runtime.cast(o0, api.java.util.Map.class);
                    arg2 = bridge.Runtime.cast(arg2, api.java.util.Map.class);
                    ((api.java.util.Map) o0).putAll(arg2);
                    block = 17; continue;
                case 11:
                    i3 = (o0 instanceof api.java.util.Map ? 1 : 0);
                    if (i3 == 0) { block = 13; continue; }
                case 12:
                    o0 = bridge.Runtime.cast(o0, api.java.util.Map.class);
                    o0 = api.f7.L.w(o0);
                    arg2 = bridge.Runtime.cast(arg2, api.java.util.Map.class);
                    ((api.java.util.Map) o0).putAll(arg2);
                    ((api.E6.a) self).v(arg1, o0);
                    block = 17; continue;
                case 13:
                    if (o0 == null) { block = 15; continue; }
                case 14:
                    o2 = ((api.java.lang.Object) o0).$getClass();
                case 15:
                    arg1 = api.java.lang.ClassCastException.$allocate();
                    arg2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg2).$init();
                    o0 = "Expected a map type, got ";
                    ((api.java.lang.StringBuilder) arg2).append(o0);
                    ((api.java.lang.StringBuilder) arg2).append$2(o2);
                    ((api.java.lang.StringBuilder) arg2).append$3(i1);
                    arg2 = ((api.java.lang.StringBuilder) arg2).$toString();
                    ((api.java.lang.ClassCastException) arg1).$init(arg2);
                    throw (Throwable) arg1;
                case 16:
                    ((api.E6.a) self).v(arg1, arg2);
                case 17:
                    return;
            }
        }
    }
}
