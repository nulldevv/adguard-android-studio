package lowered.q2;

/** q2.b */
public final class b {
    /** Lq2/b$a; */
    public static Object g;
    /** LC3/a; */
    public static Object h;
    /** Landroid/content/Context; */
    public Object a;
    /** LF5/d; */
    public Object b;
    /** Ljava/util/HashMap; */
    public Object c;
    /** Lq2/b$b; */
    public Object d;
    public String e;
    /** Lq2/b$b; */
    public Object f;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        o0 = api.q2.b$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.q2.b$a) o0).$init(o1);
        api.q2.b.g = o0;
        o0 = api.C3.a.$allocate();
        o1 = api.C3.q.a;
        o2 = api.q2.e.class;
        o2 = api.kotlin.jvm.internal.H.b(o2);
        o1 = ((api.C3.q) o1).b(o2);
        ((api.C3.a) o0).$init(o1);
        api.q2.b.h = o0;
        return;
    }

    /** <init>(Landroid/content/Context;LF5/d;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "context";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = "localeConnector";
                    api.kotlin.jvm.internal.p.g(arg2, o0);
                    ((api.java.lang.Object) self).$init();
                    ((api.q2.b) self).a = arg1;
                    ((api.q2.b) self).b = arg2;
                    o0 = api.java.util.HashMap.$allocate();
                    ((api.java.util.HashMap) o0).$init();
                    ((api.q2.b) self).c = o0;
                    o0 = ((api.android.content.Context) arg1).getResources();
                    o1 = "getResources(...)";
                    api.kotlin.jvm.internal.p.f(o0, o1);
                    o0 = ((api.q2.b) self).f(o0);
                    ((api.q2.b) self).d = o0;
                    arg2 = ((api.F5.d) arg2).a();
                    arg2 = ((api.F5.e) arg2).c();
                    ((api.q2.b) self).e = arg2;
                    arg1 = ((api.q2.b) self).h(arg1);
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.q2.b) self).f(arg1);
                    if (arg1 != null) { block = 3; continue; }
                case 2:
                    arg1 = ((api.q2.b) self).d;
                case 3:
                    ((api.q2.b) self).f = arg1;
                    return;
            }
        }
    }

    /** b(Landroid/content/res/Resources;I[Ljava/lang/Object;)Ljava/lang/String; */
    public static Object b(Object arg1, int arg2, Object arg3) throws Throwable {
        arg1 = api.q2.b.g(arg1, arg2, arg3);
        return arg1;
    }

    /** c(Lq2/b;)Lq2/b$b; */
    public static Object c(Object arg1) throws Throwable {
        arg1 = ((api.q2.b) arg1).f;
        return arg1;
    }

    /** d(Lq2/b;)Lq2/b$b; */
    public static Object d(Object arg1) throws Throwable {
        arg1 = ((api.q2.b) arg1).d;
        return arg1;
    }

    /** e(Lq2/b;Lo2/F0;Lq2/b$b;)Ljava/lang/String; */
    public static Object e(Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = ((api.q2.b) arg1).j(arg2, arg3);
        return arg1;
    }

    /** g(Landroid/content/res/Resources;I[Ljava/lang/Object;)Ljava/lang/String; */
    public static Object g(Object arg1, int arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i0 = 0, iA0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "$this_asStringSource";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = "formatArgs";
                    api.kotlin.jvm.internal.p.g(arg3, o0);
                case 1:
                    try {
                        i0 = java.lang.reflect.Array.getLength(arg3);
                        arg3 = api.java.util.Arrays.copyOf(arg3, i0);
                        arg1 = ((api.android.content.res.Resources) arg1).getString(arg2, arg3);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    block = 4; continue;
                case 3:
                    arg1 = caughtError;
                    arg3 = api.q2.b.h;
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Failed to resolve the string resource ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append(arg2);
                    oA1 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.C3.a) arg3).warn(oA1, arg1);
                    iA0 = 0;
                    arg1 = null;
                case 4:
                    return arg1;
            }
        }
    }

    /** a(Lo2/F0;)Ljava/util/List; */
    public static Object a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "text";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = ((api.q2.b) self).b;
                    o0 = ((api.F5.d) o0).a();
                    o0 = ((api.F5.e) o0).c();
                    o1 = ((api.q2.b) self).e;
                    i1 = api.kotlin.jvm.internal.p.b(o0, o1);
                    if (i1 != 0) { block = 2; continue; }
                case 1:
                    ((api.q2.b) self).e = o0;
                    o0 = ((api.q2.b) self).a;
                    o0 = ((api.android.content.Context) o0).getResources();
                    o1 = "getResources(...)";
                    api.kotlin.jvm.internal.p.f(o0, o1);
                    o0 = ((api.q2.b) self).f(o0);
                    ((api.q2.b) self).d = o0;
                    o0 = ((api.q2.b) self).c;
                    ((api.java.util.HashMap) o0).clear();
                case 2:
                    o0 = ((api.q2.b) self).c;
                    o1 = ((api.java.util.Map) o0).get(arg1);
                    if (o1 != null) { block = 4; continue; }
                case 3:
                    o1 = ((api.q2.b) self).k(arg1);
                    ((api.java.util.Map) o0).put(arg1, o1);
                case 4:
                    o1 = bridge.Runtime.cast(o1, api.java.util.List.class);
                    return o1;
            }
        }
    }

    /** f(Landroid/content/res/Resources;)Lq2/b$b; */
    public static Object f(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.q2.a.$allocate();
        ((api.q2.a) o0).$init(arg1);
        return o0;
    }

    /** h(Landroid/content/Context;)Landroid/content/res/Resources; */
    public static Object h(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = api.android.content.res.Configuration.$allocate();
                        o1 = ((api.android.content.Context) arg1).getResources();
                        o1 = ((api.android.content.res.Resources) o1).getConfiguration();
                        ((api.android.content.res.Configuration) o0).$init(o1);
                        o1 = api.java.util.Locale.ENGLISH;
                        ((api.android.content.res.Configuration) o0).setLocale(o1);
                        arg1 = ((api.android.content.Context) arg1).createConfigurationContext(o0);
                        arg1 = ((api.android.content.Context) arg1).getResources();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    block = 3; continue;
                case 2:
                    arg1 = caughtError;
                    o0 = api.q2.b.h;
                    o1 = "Failed to create English resources, the settings search will use the app language only";
                    ((api.C3.a) o0).warn(o1, arg1);
                    iA1 = 0;
                    arg1 = null;
                case 3:
                    return arg1;
            }
        }
    }

    /** i(Ljava/util/List;Lkotlin/jvm/functions/Function1;)[Ljava/lang/Object; */
    public static Object i(Object self, Object arg1, Object arg2) throws Throwable {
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

    /** j(Lo2/F0;Lq2/b$b;)Ljava/lang/String; */
    public static Object j(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.o2.F0$g ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.o2.F0$g.class);
                    i0 = ((api.o2.F0$g) arg1).f();
                    arg1 = ((api.o2.F0$g) arg1).e();
                    o1 = api.q2.b$c.$allocate();
                    ((api.q2.b$c) o1).$init(self, arg2);
                    arg1 = ((api.q2.b) self).i(arg1, o1);
                    i1 = java.lang.reflect.Array.getLength(arg1);
                    arg1 = api.java.util.Arrays.copyOf(arg1, i1);
                    arg1 = ((api.q2.b$b) arg2).a(i0, arg1);
                    block = 10; continue;
                case 2:
                    i0 = (arg1 instanceof api.o2.F0$f ? 1 : 0);
                    if (i0 == 0) { block = 7; continue; }
                case 3:
                    o0 = ((api.q2.b) self).f;
                    iA2 = api.kotlin.jvm.internal.p.b(arg2, o0);
                    arg1 = bridge.Runtime.cast(arg1, api.o2.F0$f.class);
                    if (iA2 == 0) { block = 5; continue; }
                case 4:
                    arg2 = ((api.o2.F0$f) arg1).e();
                    if (arg2 != null) { block = 6; continue; }
                case 5:
                    arg1 = ((api.o2.F0$f) arg1).f();
                    block = 10; continue;
                case 6:
                    arg1 = arg2;
                    block = 10; continue;
                case 7:
                    i0 = (arg1 instanceof api.o2.F0$a ? 1 : 0);
                    if (i0 == 0) { block = 9; continue; }
                case 8:
                    arg1 = bridge.Runtime.cast(arg1, api.o2.F0$a.class);
                    arg1 = ((api.o2.F0$a) arg1).f();
                    arg1 = ((api.q2.b) self).j(arg1, arg2);
                    block = 10; continue;
                case 9:
                    iA1 = 0;
                    arg1 = null;
                case 10:
                    return arg1;
            }
        }
    }

    /** k(Lo2/F0;)Ljava/util/List; */
    public static Object k(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.o2.F0$g ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.q2.b) self).d;
                    arg1 = bridge.Runtime.cast(arg1, api.o2.F0$g.class);
                    i1 = ((api.o2.F0$g) arg1).f();
                    o2 = ((api.o2.F0$g) arg1).e();
                    o3 = api.q2.b$d.$allocate();
                    ((api.q2.b$d) o3).$init(self);
                    o2 = ((api.q2.b) self).i(o2, o3);
                    i3 = java.lang.reflect.Array.getLength(o2);
                    o2 = api.java.util.Arrays.copyOf(o2, i3);
                    o0 = ((api.q2.b$b) o0).a(i1, o2);
                    o1 = ((api.q2.b) self).f;
                    i2 = ((api.o2.F0$g) arg1).f();
                    arg1 = ((api.o2.F0$g) arg1).e();
                    o3 = api.q2.b$e.$allocate();
                    ((api.q2.b$e) o3).$init(self);
                    arg1 = ((api.q2.b) self).i(arg1, o3);
                    i3 = java.lang.reflect.Array.getLength(arg1);
                    arg1 = api.java.util.Arrays.copyOf(arg1, i3);
                    arg1 = ((api.q2.b$b) o1).a(i2, arg1);
                    arg1 = new api.java.lang.String[] {(api.java.lang.String) o0, (api.java.lang.String) arg1};
                    arg1 = api.f7.q.r(arg1);
                    block = 14; continue;
                case 2:
                    i0 = (arg1 instanceof api.o2.F0$d ? 1 : 0);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    arg1 = api.f7.q.m();
                    block = 14; continue;
                case 4:
                    i0 = (arg1 instanceof api.o2.F0$f ? 1 : 0);
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    arg1 = bridge.Runtime.cast(arg1, api.o2.F0$f.class);
                    o0 = ((api.o2.F0$f) arg1).f();
                    arg1 = ((api.o2.F0$f) arg1).e();
                    arg1 = new api.java.lang.String[] {(api.java.lang.String) o0, (api.java.lang.String) arg1};
                    arg1 = api.f7.q.r(arg1);
                    block = 14; continue;
                case 6:
                    i0 = (arg1 instanceof api.o2.F0$c ? 1 : 0);
                    if (i0 == 0) { block = 8; continue; }
                case 7:
                    arg1 = api.f7.q.m();
                    block = 14; continue;
                case 8:
                    i0 = (arg1 instanceof api.o2.F0$b ? 1 : 0);
                    if (i0 == 0) { block = 10; continue; }
                case 9:
                    arg1 = api.f7.q.m();
                    block = 14; continue;
                case 10:
                    i0 = (arg1 instanceof api.o2.F0$a ? 1 : 0);
                    if (i0 == 0) { block = 12; continue; }
                case 11:
                    arg1 = bridge.Runtime.cast(arg1, api.o2.F0$a.class);
                    arg1 = ((api.o2.F0$a) arg1).f();
                    arg1 = ((api.q2.b) self).a(arg1);
                    block = 14; continue;
                case 12:
                    iA1 = (arg1 instanceof api.o2.F0$e ? 1 : 0);
                    if (iA1 == 0) { block = 19; continue; }
                case 13:
                    arg1 = api.f7.q.m();
                case 14:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 15:
                    i1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i1 == 0) { block = 18; continue; }
                case 16:
                    o1 = ((api.java.util.Iterator) arg1).next();
                    o2 = o1;
                    o2 = bridge.Runtime.cast(o2, api.java.lang.String.class);
                    i2 = api.N8.o.y(o2);
                    i2 = i2 ^ 1;
                    if (i2 == 0) { block = 15; continue; }
                case 17:
                    ((api.java.util.Collection) o0).add(o1);
                    block = 15; continue;
                case 18:
                    arg1 = api.f7.q.c0(o0);
                    return arg1;
                case 19:
                    arg1 = api.e7.l.$allocate();
                    ((api.e7.l) arg1).$init();
                    throw (Throwable) arg1;
            }
        }
    }
}
