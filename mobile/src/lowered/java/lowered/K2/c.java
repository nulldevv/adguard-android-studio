package lowered.K2;

/** K2.c */
public final class c {
    /** LK2/c$a; */
    public static Object m;
    /** Landroid/content/Context; */
    public Object i;
    /** LO0/a; */
    public Object j;
    /** Lg5/l; */
    public Object k;
    /** LC5/b; */
    public Object l;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.K2.c$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.K2.c$a) o0).$init(o1);
        api.K2.c.m = o0;
        return;
    }

    /** <init>(Landroid/content/Context;LO0/a;Lg5/l;LC5/b;Lv2/A;Lm3/N;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6) throws Throwable {
        Object o0 = null;
        o0 = "context";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "privateBrowserManager";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = "configurationLiveData";
        api.kotlin.jvm.internal.p.g(arg3, o0);
        o0 = "configurationHolder";
        api.kotlin.jvm.internal.p.g(arg4, o0);
        o0 = "suggestionProvider";
        api.kotlin.jvm.internal.p.g(arg5, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.p.g(arg6, o0);
        o0 = "browser-home";
        ((api.K2.d) self).$init(o0, arg2, arg5, arg6);
        ((api.K2.c) self).i = arg1;
        ((api.K2.c) self).j = arg2;
        ((api.K2.c) self).k = arg3;
        ((api.K2.c) self).l = arg4;
        return;
    }

    /** r(LK2/c;)LC5/b; */
    public static Object r(Object arg1) throws Throwable {
        arg1 = ((api.K2.c) arg1).l;
        return arg1;
    }

    /** s(LK2/c;)Lg5/l; */
    public static Object s(Object arg1) throws Throwable {
        arg1 = ((api.K2.c) arg1).k;
        return arg1;
    }

    /** t(LK2/c;)Landroid/content/Context; */
    public static Object t(Object arg1) throws Throwable {
        arg1 = ((api.K2.c) arg1).i;
        return arg1;
    }

    /** u(LK2/c;)LO0/a; */
    public static Object u(Object arg1) throws Throwable {
        arg1 = ((api.K2.c) arg1).j;
        return arg1;
    }

    /** l(Ljava/lang/String;)V */
    public static void l(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null;
        int i0 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i8 = 0, i9 = 0, i10 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    o0 = "";
                    block = 3; continue;
                case 2:
                    o0 = arg1;
                case 3:
                    o1 = ((api.K2.c) self).l;
                    o2 = ((api.K2.c) self).j;
                    i4 = ((api.O0.a) o2).f3();
                    o6 = ((api.K2.d) self).h(arg1);
                    arg1 = ((api.K2.c) self).l;
                    arg1 = ((api.C5.b) arg1).a();
                    i2 = (arg1 instanceof api.K2.a$b ? 1 : 0);
                    i3 = 0;
                    o3 = null;
                    if (i2 == 0) { block = 5; continue; }
                case 4:
                    arg1 = bridge.Runtime.cast(arg1, api.K2.a$b.class);
                    block = 6; continue;
                case 5:
                    arg1 = o3;
                case 6:
                    i2 = 0;
                    o2 = null;
                    i5 = 1;
                    if (arg1 == null) { block = 15; continue; }
                case 7:
                    arg1 = ((api.K2.a$b) arg1).a();
                    if (arg1 == null) { block = 15; continue; }
                case 8:
                    arg1 = api.f7.q.e0(arg1, i5);
                    if (arg1 == null) { block = 15; continue; }
                case 9:
                    o7 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o7).$init();
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 10:
                    i8 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i8 == 0) { block = 13; continue; }
                case 11:
                    o8 = ((api.java.util.Iterator) arg1).next();
                    o9 = o8;
                    o9 = bridge.Runtime.cast(o9, api.java.lang.String.class);
                    i10 = 2;
                    i9 = api.N8.o.P(o9, o0, i2, i10, o3);
                    if (i9 == 0) { block = 10; continue; }
                case 12:
                    ((api.java.util.Collection) o7).add(o8);
                    block = 10; continue;
                case 13:
                    arg1 = api.f7.q.I0(o7, o0);
                    if (arg1 == null) { block = 15; continue; }
                case 14:
                    block = 16; continue;
                case 15:
                    arg1 = api.f7.q.e(o0);
                case 16:
                    o0 = ((api.K2.c) self).j;
                    o0 = ((api.O0.a) o0).x1();
                    o7 = ((api.java.lang.Enum) o0).name();
                    o0 = ((api.K2.c) self).j;
                    i0 = ((api.O0.a) o0).g();
                    if (i0 != 0) { block = 20; continue; }
                case 17:
                    o0 = ((api.K2.c) self).j;
                    i0 = ((api.O0.a) o0).f3();
                    if (i0 == 0) { block = 19; continue; }
                case 18:
                    block = 20; continue;
                case 19:
                    i8 = i2;
                    block = 21; continue;
                case 20:
                    i8 = i5;
                case 21:
                    o0 = api.K2.a$b.$allocate();
                    o3 = o0;
                    o5 = arg1;
                    ((api.K2.a$b) o3).$init(i4, o5, o6, o7, i8);
                    ((api.C5.b) o1).e(o0);
                    arg1 = ((api.K2.c) self).k;
                    o0 = ((api.K2.c) self).l;
                    ((api.androidx.lifecycle.MutableLiveData) arg1).postValue(o0);
                    return;
            }
        }
    }

    /** n(Ljava/lang/String;Ljava/util/List;)V */
    public static void n(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o5 = null, o6 = null;
        int i3 = 0, i7 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "suggestions";
                    api.kotlin.jvm.internal.p.g(arg2, o0);
                    o0 = ((api.K2.c) self).l;
                    o1 = ((api.K2.c) self).j;
                    i3 = ((api.O0.a) o1).f3();
                    o5 = ((api.K2.d) self).h(arg1);
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    arg1 = "";
                case 2:
                    o4 = api.f7.q.I0(arg2, arg1);
                    arg1 = ((api.K2.c) self).j;
                    arg1 = ((api.O0.a) arg1).x1();
                    o6 = ((api.java.lang.Enum) arg1).name();
                    arg1 = ((api.K2.c) self).j;
                    iA1 = ((api.O0.a) arg1).g();
                    if (iA1 != 0) { block = 7; continue; }
                case 3:
                    arg1 = ((api.K2.c) self).j;
                    iA1 = ((api.O0.a) arg1).f3();
                    if (iA1 == 0) { block = 5; continue; }
                case 4:
                    block = 7; continue;
                case 5:
                    iA1 = 0;
                    arg1 = null;
                case 6:
                    i7 = iA1;
                    block = 8; continue;
                case 7:
                    iA1 = 1;
                    block = 6; continue;
                case 8:
                    arg1 = api.K2.a$b.$allocate();
                    o2 = arg1;
                    ((api.K2.a$b) o2).$init(i3, o4, o5, o6, i7);
                    ((api.C5.b) o0).e(arg1);
                    arg1 = ((api.K2.c) self).k;
                    arg2 = ((api.K2.c) self).l;
                    ((api.androidx.lifecycle.MutableLiveData) arg1).postValue(arg2);
                    return;
            }
        }
    }

    /** v(I)V */
    public static void v(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.K2.d) self).g();
        o1 = api.K2.c$b.$allocate();
        ((api.K2.c$b) o1).$init(self, arg1);
        ((api.m3.P) o0).d(o1);
        return;
    }
}
