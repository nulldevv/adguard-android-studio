package lowered.r3;

/** r3.e */
public final class e {
    /** Lr3/e$a; */
    public static Object c;
    /** LF2/n; */
    public static Object d;
    /** Landroid/content/SharedPreferences; */
    public Object a;
    /** Lkotlin/jvm/functions/Function1; */
    public Object b;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.r3.e$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.r3.e$a) o0).$init(o1);
        api.r3.e.c = o0;
        o0 = api.F2.q.a;
        o1 = api.r3.e.class;
        o1 = api.kotlin.jvm.internal.G.b(o1);
        o0 = ((api.F2.q) o0).b(o1);
        api.r3.e.d = o0;
        return;
    }

    /** <init>(Landroid/content/SharedPreferences;Lkotlin/jvm/functions/Function1;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "androidPrefs";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = "storageChangedBlock";
        api.kotlin.jvm.internal.p.f(arg2, o0);
        ((api.java.lang.Object) self).$init();
        ((api.r3.e) self).a = arg1;
        ((api.r3.e) self).b = arg2;
        return;
    }

    /** <init>(Lr3/c$a;Lkotlin/jvm/functions/Function1;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = "info";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = "storageChangedBlock";
        api.kotlin.jvm.internal.p.f(arg2, o0);
        o0 = ((api.r3.c$a) arg1).a();
        arg1 = ((api.r3.c$a) arg1).b();
        i1 = 0;
        o1 = null;
        arg1 = ((api.android.content.Context) o0).getSharedPreferences(arg1, i1);
        o0 = "getSharedPreferences(...)";
        api.kotlin.jvm.internal.p.e(arg1, o0);
        ((api.r3.e) self).$init$2(arg1, arg2);
        return;
    }

    /** a(Lh3/c;Ljava/lang/Boolean;)Ljava/lang/Boolean; */
    public static Object a(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i3 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "key";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = ((api.r3.e) self).u();
                case 1:
                    try {
                        i1 = ((api.r3.e) self).b(arg1);
                        if (i1 != 0) { block = 3; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 2:
                    try {
                        block = 10; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 3:
                    try {
                        o1 = ((api.r3.e) self).a;
                        o2 = ((api.h3.c) arg1).getValue();
                        if (arg2 == null) { block = 6; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    try {
                        i3 = ((api.java.lang.Boolean) arg2).booleanValue();
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 5:
                    try {
                        o1 = caughtError;
                        block = 9; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 6:
                    try {
                        i3 = 0;
                        o3 = null;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 7:
                    try {
                        i1 = ((api.android.content.SharedPreferences) o1).getBoolean(o2, i3);
                        arg2 = api.java.lang.Boolean.valueOf(i1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 8:
                    block = 10; continue;
                case 9:
                    arg1 = ((api.h3.c) arg1).getValue();
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "The error occurred while getting boolean value for key: ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.F2.n) o0).error(arg1, o1);
                case 10:
                    return arg2;
            }
        }
    }

    /** b(Lh3/c;)Z */
    public static int b(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "key";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = ((api.r3.e) self).u();
                case 1:
                    try {
                        o1 = ((api.r3.e) self).a;
                        o2 = ((api.h3.c) arg1).getValue();
                        iA1 = ((api.android.content.SharedPreferences) o1).contains(o2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    block = 4; continue;
                case 3:
                    o1 = caughtError;
                    arg1 = ((api.h3.c) arg1).getValue();
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "The error occurred while checking existence for key: ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.F2.n) o0).error(arg1, o1);
                    iA1 = 0;
                    arg1 = null;
                case 4:
                    return iA1;
            }
        }
    }

    /** c(Lh3/c;Ljava/lang/String;)Ljava/lang/String; */
    public static Object c(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "key";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = ((api.r3.e) self).u();
                case 1:
                    try {
                        i1 = ((api.r3.e) self).b(arg1);
                        if (i1 != 0) { block = 3; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 2:
                    try {
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 3:
                    try {
                        o1 = ((api.r3.e) self).a;
                        o2 = ((api.h3.c) arg1).getValue();
                        arg2 = ((api.android.content.SharedPreferences) o1).getString(o2, arg2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    block = 6; continue;
                case 5:
                    o1 = caughtError;
                    arg1 = ((api.h3.c) arg1).getValue();
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "The error occurred while getting string value for key: ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.F2.n) o0).error(arg1, o1);
                case 6:
                    return arg2;
            }
        }
    }

    /** d(Lh3/c;Ljava/util/Set;)Ljava/util/Set; */
    public static Object d(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "key";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = ((api.r3.e) self).u();
                case 1:
                    try {
                        i1 = ((api.r3.e) self).b(arg1);
                        if (i1 != 0) { block = 3; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 2:
                    try {
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 3:
                    try {
                        o1 = ((api.r3.e) self).a;
                        o2 = ((api.h3.c) arg1).getValue();
                        arg2 = ((api.android.content.SharedPreferences) o1).getStringSet(o2, arg2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    block = 6; continue;
                case 5:
                    o1 = caughtError;
                    arg1 = ((api.h3.c) arg1).getValue();
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "The error occurred while getting string set value for key: ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.F2.n) o0).error(arg1, o1);
                case 6:
                    return arg2;
            }
        }
    }

    /** e(Lh3/c;Ljava/lang/Long;)Ljava/lang/Long; */
    public static Object e(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0;
        long l1 = 0L, l3 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "key";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = ((api.r3.e) self).u();
                case 1:
                    try {
                        i1 = ((api.r3.e) self).b(arg1);
                        if (i1 != 0) { block = 3; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 2:
                    try {
                        block = 10; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 3:
                    try {
                        o1 = ((api.r3.e) self).a;
                        o2 = ((api.h3.c) arg1).getValue();
                        if (arg2 == null) { block = 6; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    try {
                        l3 = ((api.java.lang.Long) arg2).longValue();
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 5:
                    try {
                        o1 = caughtError;
                        block = 9; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 6:
                    try {
                        l3 = 0L;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 7:
                    try {
                        l1 = ((api.android.content.SharedPreferences) o1).getLong(o2, l3);
                        arg2 = api.java.lang.Long.valueOf(l1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 8:
                    block = 10; continue;
                case 9:
                    arg1 = ((api.h3.c) arg1).getValue();
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "The error occurred while getting long value for key: ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.F2.n) o0).error(arg1, o1);
                case 10:
                    return arg2;
            }
        }
    }

    /** f(Lh3/c;Ljava/util/Set;)V */
    public static void f(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "key";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = api.m6.E.a;
                    o0 = ((api.r3.e) self).u();
                case 1:
                    try {
                        o1 = ((api.r3.e) self).a;
                        o1 = ((api.android.content.SharedPreferences) o1).edit();
                        if (arg2 != null) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        arg2 = ((api.h3.c) arg1).getValue();
                        ((api.android.content.SharedPreferences$Editor) o1).remove(arg2);
                        block = 5; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        arg2 = caughtError;
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 4:
                    try {
                        o2 = ((api.h3.c) arg1).getValue();
                        ((api.android.content.SharedPreferences$Editor) o1).putStringSet(o2, arg2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    try {
                        ((api.android.content.SharedPreferences$Editor) o1).apply();
                        arg2 = ((api.r3.e) self).b;
                        ((api.kotlin.jvm.functions.Function1) arg2).invoke(arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 6:
                    block = 8; continue;
                case 7:
                    arg1 = ((api.h3.c) arg1).getValue();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "The error occurred while saving string set value for key: ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.F2.n) o0).error(arg1, arg2);
                case 8:
                    return;
            }
        }
    }

    /** g(Lh3/c;Ljava/lang/Long;)V */
    public static void g(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        long l3 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "key";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = api.m6.E.a;
                    o0 = ((api.r3.e) self).u();
                case 1:
                    try {
                        o1 = ((api.r3.e) self).a;
                        o1 = ((api.android.content.SharedPreferences) o1).edit();
                        if (arg2 != null) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        arg2 = ((api.h3.c) arg1).getValue();
                        ((api.android.content.SharedPreferences$Editor) o1).remove(arg2);
                        block = 5; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        arg2 = caughtError;
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 4:
                    try {
                        o2 = ((api.h3.c) arg1).getValue();
                        l3 = ((api.java.lang.Long) arg2).longValue();
                        ((api.android.content.SharedPreferences$Editor) o1).putLong(o2, l3);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    try {
                        ((api.android.content.SharedPreferences$Editor) o1).apply();
                        arg2 = ((api.r3.e) self).b;
                        ((api.kotlin.jvm.functions.Function1) arg2).invoke(arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 6:
                    block = 8; continue;
                case 7:
                    arg1 = ((api.h3.c) arg1).getValue();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "The error occurred while saving long value for key: ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.F2.n) o0).error(arg1, arg2);
                case 8:
                    return;
            }
        }
    }

    /** h()Lkotlin/jvm/functions/Function1; */
    public static Object h(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.r3.e) self).b;
        return o0;
    }

    /** i(Lh3/c;Lt4/e;Lkotlin/jvm/functions/Function1;)Lt4/e; */
    public static Object i(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i3 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "key";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = "converter";
                    api.kotlin.jvm.internal.p.f(arg3, o0);
                    o0 = ((api.r3.e) self).u();
                case 1:
                    try {
                        i1 = ((api.r3.e) self).b(arg1);
                        if (i1 != 0) { block = 3; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 2:
                    try {
                        block = 12; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 3:
                    try {
                        o1 = ((api.r3.e) self).a;
                        o2 = ((api.h3.c) arg1).getValue();
                        if (arg2 == null) { block = 6; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    try {
                        i3 = ((api.t4.e) arg2).getCode();
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 5:
                    try {
                        arg3 = caughtError;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 6:
                    try {
                        i3 = 0;
                        o3 = null;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 7:
                    try {
                        i1 = ((api.android.content.SharedPreferences) o1).getInt(o2, i3);
                        o1 = api.java.lang.Integer.valueOf(i1);
                        arg3 = ((api.kotlin.jvm.functions.Function1) arg3).invoke(o1);
                        arg3 = bridge.Runtime.cast(arg3, api.t4.e.class);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 8:
                    if (arg3 != null) { block = 10; continue; }
                case 9:
                    block = 12; continue;
                case 10:
                    arg2 = arg3;
                    block = 12; continue;
                case 11:
                    arg1 = ((api.h3.c) arg1).getValue();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "The error occurred while getting enum value for key: ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.F2.n) o0).error(arg1, arg3);
                case 12:
                    return arg2;
            }
        }
    }

    /** j(Lh3/c;Lt4/e$a;)Lt4/e; */
    public static Object j(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = api.r3.b$a.a(self, arg1, arg2);
        return arg1;
    }

    /** k(Lh3/c;Lt4/e$a;)Lh3/a; */
    public static Object k(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = api.r3.b$a.c(self, arg1, arg2);
        return arg1;
    }

    /** l()Ljava/util/Set; */
    public static Object l(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i4 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.n6.V.d();
                    o1 = ((api.r3.e) self).u();
                case 1:
                    try {
                        o2 = ((api.r3.e) self).a;
                        o2 = ((api.android.content.SharedPreferences) o2).getAll();
                        o2 = ((api.java.util.Map) o2).keySet();
                        o3 = api.java.util.ArrayList.$allocate();
                        i4 = 10;
                        i4 = api.n6.q.x(o2, i4);
                        ((api.java.util.ArrayList) o3).$init(i4);
                        o2 = ((api.java.lang.Iterable) o2).iterator();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        i4 = ((api.java.util.Iterator) o2).hasNext();
                        if (i4 == 0) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    try {
                        o4 = ((api.java.util.Iterator) o2).next();
                        o4 = bridge.Runtime.cast(o4, api.java.lang.String.class);
                        o5 = api.h3.d.$allocate();
                        api.kotlin.jvm.internal.p.c(o4);
                        ((api.h3.d) o5).$init(o4);
                        ((api.java.util.Collection) o3).add(o5);
                        block = 2; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 4:
                    try {
                        o2 = caughtError;
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 5:
                    try {
                        o0 = api.n6.q.d1(o3);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 6:
                    block = 8; continue;
                case 7:
                    o3 = "The error occurred while getting all keys";
                    ((api.F2.n) o1).error(o3, o2);
                case 8:
                    return o0;
            }
        }
    }

    /** m(Lh3/c;Lkotlin/jvm/functions/Function1;)Lh3/a; */
    public static Object m(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = api.r3.b$a.b(self, arg1, arg2);
        return arg1;
    }

    /** n(Lh3/c;Ljava/lang/Integer;)V */
    public static void n(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int iA2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "key";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = api.m6.E.a;
                    o0 = ((api.r3.e) self).u();
                case 1:
                    try {
                        o1 = ((api.r3.e) self).a;
                        o1 = ((api.android.content.SharedPreferences) o1).edit();
                        if (arg2 != null) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        arg2 = ((api.h3.c) arg1).getValue();
                        ((api.android.content.SharedPreferences$Editor) o1).remove(arg2);
                        block = 5; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        arg2 = caughtError;
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 4:
                    try {
                        o2 = ((api.h3.c) arg1).getValue();
                        iA2 = ((api.java.lang.Integer) arg2).intValue();
                        ((api.android.content.SharedPreferences$Editor) o1).putInt(o2, iA2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    try {
                        ((api.android.content.SharedPreferences$Editor) o1).apply();
                        arg2 = ((api.r3.e) self).b;
                        ((api.kotlin.jvm.functions.Function1) arg2).invoke(arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 6:
                    block = 8; continue;
                case 7:
                    arg1 = ((api.h3.c) arg1).getValue();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "The error occurred while saving int value for key: ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.F2.n) o0).error(arg1, arg2);
                case 8:
                    return;
            }
        }
    }

    /** o(Lh3/c;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object; */
    public static Object o(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i3 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "key";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = "deserializer";
                    api.kotlin.jvm.internal.p.f(arg3, o0);
                    o0 = ((api.r3.e) self).u();
                case 1:
                    try {
                        i1 = ((api.r3.e) self).b(arg1);
                        if (i1 != 0) { block = 3; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 2:
                    try {
                        block = 10; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 3:
                    try {
                        o1 = ((api.r3.e) self).a;
                        o2 = ((api.h3.c) arg1).getValue();
                        i3 = 0;
                        o3 = null;
                        o1 = ((api.android.content.SharedPreferences) o1).getString(o2, o3);
                        if (o1 != null) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 4:
                    try {
                        block = 10; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 5:
                    try {
                        api.kotlin.jvm.internal.p.c(o1);
                        arg1 = ((api.kotlin.jvm.functions.Function1) arg3).invoke(o1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 6:
                    if (arg1 != null) { block = 8; continue; }
                case 7:
                    block = 10; continue;
                case 8:
                    arg2 = arg1;
                    block = 10; continue;
                case 9:
                    arg3 = caughtError;
                    arg1 = ((api.h3.c) arg1).getValue();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "The error occurred while getting json value for key: ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.F2.n) o0).error(arg1, arg3);
                case 10:
                    return arg2;
            }
        }
    }

    /** p(Lh3/c;Ljava/lang/Integer;)Ljava/lang/Integer; */
    public static Object p(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i3 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "key";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = ((api.r3.e) self).u();
                case 1:
                    try {
                        i1 = ((api.r3.e) self).b(arg1);
                        if (i1 != 0) { block = 3; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 2:
                    try {
                        block = 10; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 3:
                    try {
                        o1 = ((api.r3.e) self).a;
                        o2 = ((api.h3.c) arg1).getValue();
                        if (arg2 == null) { block = 6; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    try {
                        i3 = ((api.java.lang.Integer) arg2).intValue();
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 5:
                    try {
                        o1 = caughtError;
                        block = 9; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 6:
                    try {
                        i3 = 0;
                        o3 = null;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 7:
                    try {
                        i1 = ((api.android.content.SharedPreferences) o1).getInt(o2, i3);
                        arg2 = api.java.lang.Integer.valueOf(i1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 8:
                    block = 10; continue;
                case 9:
                    arg1 = ((api.h3.c) arg1).getValue();
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "The error occurred while getting int value for key: ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.F2.n) o0).error(arg1, o1);
                case 10:
                    return arg2;
            }
        }
    }

    /** q(Lh3/c;Ljava/lang/Boolean;)V */
    public static void q(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int iA2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "key";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = api.m6.E.a;
                    o0 = ((api.r3.e) self).u();
                case 1:
                    try {
                        o1 = ((api.r3.e) self).a;
                        o1 = ((api.android.content.SharedPreferences) o1).edit();
                        if (arg2 != null) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        arg2 = ((api.h3.c) arg1).getValue();
                        ((api.android.content.SharedPreferences$Editor) o1).remove(arg2);
                        block = 5; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        arg2 = caughtError;
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 4:
                    try {
                        o2 = ((api.h3.c) arg1).getValue();
                        iA2 = ((api.java.lang.Boolean) arg2).booleanValue();
                        ((api.android.content.SharedPreferences$Editor) o1).putBoolean(o2, iA2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    try {
                        ((api.android.content.SharedPreferences$Editor) o1).apply();
                        arg2 = ((api.r3.e) self).b;
                        ((api.kotlin.jvm.functions.Function1) arg2).invoke(arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 6:
                    block = 8; continue;
                case 7:
                    arg1 = ((api.h3.c) arg1).getValue();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "The error occurred while saving boolean value for key: ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.F2.n) o0).error(arg1, arg2);
                case 8:
                    return;
            }
        }
    }

    /** r(Lh3/c;Ljava/lang/String;)V */
    public static void r(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "key";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = api.m6.E.a;
                    o0 = ((api.r3.e) self).u();
                case 1:
                    try {
                        o1 = ((api.r3.e) self).a;
                        o1 = ((api.android.content.SharedPreferences) o1).edit();
                        if (arg2 != null) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        arg2 = ((api.h3.c) arg1).getValue();
                        ((api.android.content.SharedPreferences$Editor) o1).remove(arg2);
                        block = 5; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        arg2 = caughtError;
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 4:
                    try {
                        o2 = ((api.h3.c) arg1).getValue();
                        ((api.android.content.SharedPreferences$Editor) o1).putString(o2, arg2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    try {
                        ((api.android.content.SharedPreferences$Editor) o1).apply();
                        arg2 = ((api.r3.e) self).b;
                        ((api.kotlin.jvm.functions.Function1) arg2).invoke(arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 6:
                    block = 8; continue;
                case 7:
                    arg1 = ((api.h3.c) arg1).getValue();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "The error occurred while saving string value for key: ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.F2.n) o0).error(arg1, arg2);
                case 8:
                    return;
            }
        }
    }

    /** s(Lh3/c;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)V */
    public static void s(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "key";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = "serializer";
                    api.kotlin.jvm.internal.p.f(arg3, o0);
                    o0 = api.m6.E.a;
                    o0 = ((api.r3.e) self).u();
                case 1:
                    try {
                        o1 = ((api.r3.e) self).a;
                        o1 = ((api.android.content.SharedPreferences) o1).edit();
                        i2 = 1;
                        if (arg2 != null) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        arg2 = ((api.h3.c) arg1).getValue();
                        ((api.android.content.SharedPreferences$Editor) o1).remove(arg2);
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        arg2 = caughtError;
                        block = 10; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 4:
                    try {
                        arg2 = ((api.kotlin.jvm.functions.Function1) arg3).invoke(arg2);
                        arg2 = bridge.Runtime.cast(arg2, api.java.lang.String.class);
                        if (arg2 != null) { block = 6; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    try {
                        i2 = 0;
                        o2 = null;
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 6:
                    try {
                        arg3 = ((api.h3.c) arg1).getValue();
                        ((api.android.content.SharedPreferences$Editor) o1).putString(arg3, arg2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 7:
                    try {
                        ((api.android.content.SharedPreferences$Editor) o1).apply();
                        if (i2 == 0) { block = 11; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 8:
                    try {
                        arg2 = ((api.r3.e) self).b;
                        ((api.kotlin.jvm.functions.Function1) arg2).invoke(arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 9:
                    block = 11; continue;
                case 10:
                    arg1 = ((api.h3.c) arg1).getValue();
                    arg3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg3).$init();
                    o1 = "The error occurred while saving json value for key: ";
                    ((api.java.lang.StringBuilder) arg3).append(o1);
                    ((api.java.lang.StringBuilder) arg3).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) arg3).$toString();
                    ((api.F2.n) o0).error(arg1, arg2);
                case 11:
                    return;
            }
        }
    }

    /** t(Lh3/c;Lt4/e;)V */
    public static void t(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int iA2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "key";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = api.m6.E.a;
                    o0 = ((api.r3.e) self).u();
                case 1:
                    try {
                        o1 = ((api.r3.e) self).a;
                        o1 = ((api.android.content.SharedPreferences) o1).edit();
                        if (arg2 != null) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        arg2 = ((api.h3.c) arg1).getValue();
                        ((api.android.content.SharedPreferences$Editor) o1).remove(arg2);
                        block = 5; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        arg2 = caughtError;
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 4:
                    try {
                        o2 = ((api.h3.c) arg1).getValue();
                        iA2 = ((api.t4.e) arg2).getCode();
                        ((api.android.content.SharedPreferences$Editor) o1).putInt(o2, iA2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    try {
                        ((api.android.content.SharedPreferences$Editor) o1).apply();
                        arg2 = ((api.r3.e) self).b;
                        ((api.kotlin.jvm.functions.Function1) arg2).invoke(arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 6:
                    block = 8; continue;
                case 7:
                    arg1 = ((api.h3.c) arg1).getValue();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "The error occurred while saving enum value for key: ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.F2.n) o0).error(arg1, arg2);
                case 8:
                    return;
            }
        }
    }

    /** u()LF2/n; */
    public static Object u(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.r3.e.d;
        return o0;
    }
}
