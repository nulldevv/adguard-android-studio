package lowered.X2;

/** UserRulesViewModel.kt (X2.c$f) */
public final class UserRulesViewModel$f {
    /** LX2/c; */
    public Object a;

    /** <init>(LX2/c;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.X2.UserRulesViewModel$f) self).a = arg1;
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a([BLandroid/net/Uri;)LX2/c$e; */
    public static Object a(Object self, Object data, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = ((api.X2.UserRulesViewModel$f) self).a;
                        o0 = api.X2.UserRulesViewModel.h(o0);
                        o0 = ((api.l4.FileSystemAdapter) o0).u(arg2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 1:
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 9; continue; }
                case 2:
                    try {
                        ((api.java.io.OutputStream) o0).write(data);
                        data = api.e7.Unit.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 3:
                    try {
                        api.q7.Closeable.a(o0, o1);
                        o1 = api.e7.Unit.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 4:
                    block = 9; continue;
                case 5:
                    data = caughtError;
                case 6:
                    try {
                        throw (Throwable) data;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 7:
                    o1 = caughtError;
                case 8:
                    try {
                        api.q7.Closeable.a(o0, data);
                        throw (Throwable) o1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 9:
                    try {
                        if (o1 == null) { block = 11; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 10:
                    try {
                        data = api.X2.UserRulesViewModel.i();
                        o0 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o0).$init();
                        o1 = "Successfully export User Rules with uri=";
                        ((api.java.lang.StringBuilder) o0).append(o1);
                        ((api.java.lang.StringBuilder) o0).append$2(arg2);
                        o0 = ((api.java.lang.StringBuilder) o0).$toString();
                        ((api.C3.Logger) data).info(o0);
                        data = api.X2.UserRulesViewModel$e$b.a;
                        block = 13; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 11:
                    try {
                        data = api.java.lang.IllegalArgumentException.$allocate();
                        ((api.java.lang.IllegalArgumentException) data).$init();
                        throw (Throwable) data;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 12:
                    data = api.X2.UserRulesViewModel.i();
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Failed to export User Rules with uri=";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append$2(arg2);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.C3.Logger) data).error(o0);
                    data = ((api.X2.UserRulesViewModel$f) self).a;
                    data = api.X2.UserRulesViewModel.h(data);
                    ((api.l4.FileSystemAdapter) data).l(arg2);
                    data = api.X2.UserRulesViewModel$e$a.$allocate();
                    ((api.X2.UserRulesViewModel$e$a) data).$init(arg2);
                case 13:
                    return data;
            }
        }
    }

    /** b(LX2/a;Landroid/net/Uri;)LX2/c$e; */
    public static Object b(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o9 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "type";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "uri";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    o0 = api.X2.UserRulesViewModel$f$a.a;
                    i1 = ((api.java.lang.Enum) arg1).ordinal();
                    i0 = ((int[]) o0)[i1];
                    i1 = 1;
                    if (i0 == i1) { block = 5; continue; }
                case 1:
                    i1 = 2;
                    if (i0 != i1) { block = 4; continue; }
                case 2:
                    o0 = ((api.X2.UserRulesViewModel$f) self).a;
                    o0 = api.X2.UserRulesViewModel.f(o0);
                    o0 = ((api.y.DnsFilteringManager) o0).a();
                case 3:
                    o1 = o0;
                    block = 6; continue;
                case 4:
                    arg1 = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) arg1).$init();
                    throw (Throwable) arg1;
                case 5:
                    o0 = ((api.X2.UserRulesViewModel$f) self).a;
                    o0 = api.X2.UserRulesViewModel.g(o0);
                    o0 = ((api.com.adguard.android.management.filtering.FilteringManager) o0).getAllUserRules();
                    block = 3; continue;
                case 6:
                    o0 = api.X2.UserRulesViewModel.i();
                    i2 = ((api.java.util.Collection) o1).size();
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    o4 = "Start exporting ";
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    ((api.java.lang.StringBuilder) o3).append(i2);
                    o2 = " User Rules for type=";
                    ((api.java.lang.StringBuilder) o3).append(o2);
                    ((api.java.lang.StringBuilder) o3).append$2(arg1);
                    arg1 = " with uri=";
                    ((api.java.lang.StringBuilder) o3).append(arg1);
                    ((api.java.lang.StringBuilder) o3).append$2(arg2);
                    arg1 = ((api.java.lang.StringBuilder) o3).$toString();
                    ((api.C3.Logger) o0).info(arg1);
                    i8 = 62;
                    i9 = 0;
                    o9 = null;
                    o2 = "\n";
                    i3 = 0;
                    o3 = null;
                    i4 = 0;
                    o4 = null;
                    i5 = 0;
                    o5 = null;
                    i6 = 0;
                    o6 = null;
                    i7 = 0;
                    o7 = null;
                    arg1 = api.f7.q.u0(o1, o2, o3, o4, i5, o6, o7, i8, o9);
                    o0 = api.N8.Charsets.b;
                    arg1 = ((api.java.lang.String) arg1).getBytes(o0);
                    o0 = "getBytes(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    arg1 = ((api.X2.UserRulesViewModel$f) self).a(arg1, arg2);
                    return arg1;
            }
        }
    }

    /** c(LX2/a;)Ljava/lang/String; */
    public static Object c(Object self, Object type) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "type";
                    api.kotlin.jvm.internal.Intrinsics.g(type, o0);
                    o0 = api.java.text.SimpleDateFormat.$allocate();
                    o1 = "ddMM_HHmmss";
                    o2 = api.java.util.Locale.US;
                    ((api.java.text.SimpleDateFormat) o0).$init(o1, o2);
                    o1 = api.java.util.Date.$allocate();
                    ((api.java.util.Date) o1).$init();
                    o0 = ((api.java.text.DateFormat) o0).format(o1);
                    o1 = api.X2.UserRulesViewModel$f$a.a;
                    iA1 = ((api.java.lang.Enum) type).ordinal();
                    iA1 = ((int[]) o1)[iA1];
                    i1 = 1;
                    if (iA1 == i1) { block = 4; continue; }
                case 1:
                    i1 = 2;
                    if (iA1 != i1) { block = 3; continue; }
                case 2:
                    type = "dns_user_rules";
                    block = 5; continue;
                case 3:
                    type = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) type).$init();
                    throw (Throwable) type;
                case 4:
                    type = "user_rules";
                case 5:
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "adguard_";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(type);
                    type = "_";
                    ((api.java.lang.StringBuilder) o1).append(type);
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    type = ".";
                    ((api.java.lang.StringBuilder) o1).append(type);
                    type = "txt";
                    ((api.java.lang.StringBuilder) o1).append(type);
                    type = ((api.java.lang.StringBuilder) o1).$toString();
                    o0 = "toString(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(type, o0);
                    return type;
            }
        }
    }

    /** d(Landroid/net/Uri;)Ljava/util/List; */
    public static Object d(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i4 = 0, i5 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                case 1:
                    try {
                        o1 = ((api.X2.UserRulesViewModel$f) self).a;
                        o1 = api.X2.UserRulesViewModel.h(o1);
                        o1 = ((api.l4.FileSystemAdapter) o1).c(arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 2:
                    if (o1 == null) { block = 15; continue; }
                case 3:
                    try {
                        o2 = api.N8.Charsets.b;
                        o3 = api.java.io.InputStreamReader.$allocate();
                        ((api.java.io.InputStreamReader) o3).$init(o1, o2);
                        o2 = api.q7.ReadWrite$o.e(o3);
                        o3 = api.java.util.ArrayList.$allocate();
                        ((api.java.util.ArrayList) o3).$init();
                        o2 = ((api.java.lang.Iterable) o2).iterator();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 4:
                    try {
                        i4 = ((api.java.util.Iterator) o2).hasNext();
                        if (i4 == 0) { block = 9; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 5:
                    try {
                        o4 = ((api.java.util.Iterator) o2).next();
                        o5 = o4;
                        o5 = bridge.Runtime.cast(o5, api.java.lang.String.class);
                        i5 = api.N8.o.y(o5);
                        if (i5 != 0) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 6:
                    try {
                        ((api.java.util.Collection) o3).add(o4);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 7:
                    block = 4; continue;
                case 8:
                    o2 = caughtError;
                    block = 11; continue;
                case 9:
                    try {
                        api.q7.Closeable.a(o1, o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 10:
                    o0 = o3;
                    block = 15; continue;
                case 11:
                    try {
                        throw (Throwable) o2;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 12:
                    o3 = caughtError;
                case 13:
                    try {
                        api.q7.Closeable.a(o1, o2);
                        throw (Throwable) o3;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 14:
                    o1 = api.X2.UserRulesViewModel.i();
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "Failed to import User Rules with uri=";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append$2(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.C3.Logger) o1).error(arg1);
                case 15:
                    return o0;
            }
        }
    }

    /** e(LX2/a;Landroid/net/Uri;)LX2/c$g; */
    public static Object e(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, iA2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "type";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "uri";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    o0 = api.X2.UserRulesViewModel.i();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Start importing User Rules of type=";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$2(arg1);
                    o2 = " with uri=";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$2(arg2);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.C3.Logger) o0).info(o1);
                    o0 = ((api.X2.UserRulesViewModel$f) self).a;
                    o0 = api.X2.UserRulesViewModel.h(o0);
                    o0 = ((api.l4.FileSystemAdapter) o0).e(arg2);
                    i1 = 2;
                case 1:
                    try {
                        o2 = api.g5.FileValidator.a;
                        o3 = "txt";
                        ((api.g5.FileValidator) o2).a(o0, o3);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 2:
                    o0 = ((api.X2.UserRulesViewModel$f) self).d(arg2);
                    if (o0 == null) { block = 9; continue; }
                case 3:
                    o2 = ((api.X2.UserRulesViewModel$f) self).a;
                    o3 = api.X2.UserRulesViewModel$f$a.a;
                    i4 = ((api.java.lang.Enum) arg1).ordinal();
                    i3 = ((int[]) o3)[i4];
                    i4 = 1;
                    if (i3 == i4) { block = 7; continue; }
                case 4:
                    if (i3 == i1) { block = 6; continue; }
                case 5:
                    block = 8; continue;
                case 6:
                    o1 = api.X2.UserRulesViewModel.f(o2);
                    o2 = api.f7.q.m();
                    ((api.y.DnsFilteringManager) o1).b1(o0, o2);
                    block = 8; continue;
                case 7:
                    o1 = api.X2.UserRulesViewModel.g(o2);
                    o2 = api.f7.q.m();
                    ((api.com.adguard.android.management.filtering.FilteringManager) o1).b1(o0, o2);
                case 8:
                    o1 = api.X2.UserRulesViewModel.i();
                    i0 = ((api.java.util.Collection) o0).size();
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "Successfully import ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append(i0);
                    o0 = " rules for type=";
                    ((api.java.lang.StringBuilder) o2).append(o0);
                    ((api.java.lang.StringBuilder) o2).append$2(arg1);
                    arg1 = ", with uri=";
                    ((api.java.lang.StringBuilder) o2).append(arg1);
                    ((api.java.lang.StringBuilder) o2).append$2(arg2);
                    arg1 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.C3.Logger) o1).info(arg1);
                    arg1 = api.X2.UserRulesViewModel$g$b.a;
                    return arg1;
                case 9:
                    arg1 = api.X2.UserRulesViewModel$g$a.$allocate();
                    ((api.X2.UserRulesViewModel$g$a) arg1).$init(arg2);
                    return arg1;
                case 10:
                    arg1 = caughtError;
                    arg2 = api.X2.UserRulesViewModel.i();
                    o2 = "Wrong import file extension";
                    ((api.C3.Logger) arg2).error(o2, arg1);
                    arg1 = api.X2.UserRulesViewModel$g$c.$allocate();
                    iA2 = 0;
                    arg2 = null;
                    if (o0 == null) { block = 12; continue; }
                case 11:
                    o2 = ".";
                    arg2 = api.N8.o.U0(o0, o2, arg2, i1, arg2);
                case 12:
                    ((api.X2.UserRulesViewModel$g$c) arg1).$init(arg2);
                    return arg1;
            }
        }
    }
}
