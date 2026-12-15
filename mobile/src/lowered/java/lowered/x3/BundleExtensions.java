package lowered.x3;

/** BundleExtensions.kt (x3.c) */
public final class BundleExtensions {

    /** a(Landroid/os/Bundle;)Ljava/lang/Integer; */
    public static Object a(Object arg1) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    o0 = "back_destination_id";
                    arg1 = api.x3.BundleExtensions.c(arg1, o0);
                    block = 3; continue;
                case 2:
                    iA0 = 0;
                    arg1 = null;
                case 3:
                    return arg1;
            }
        }
    }

    /** b(Landroid/os/Bundle;Ljava/lang/String;)Ljava/lang/Boolean; */
    public static Object b(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "key";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    i0 = ((api.android.os.BaseBundle) arg1).containsKey(arg2);
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    iA0 = 0;
                    arg1 = null;
                    return arg1;
                case 2:
                    iA0 = ((api.android.os.BaseBundle) arg1).getBoolean(arg2);
                    arg1 = api.java.lang.Boolean.valueOf(iA0);
                    return arg1;
            }
        }
    }

    /** c(Landroid/os/Bundle;Ljava/lang/String;)Ljava/lang/Integer; */
    public static Object c(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "key";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    i0 = ((api.android.os.BaseBundle) arg1).containsKey(arg2);
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    iA0 = 0;
                    arg1 = null;
                    return arg1;
                case 2:
                    iA0 = ((api.android.os.BaseBundle) arg1).getInt(arg2);
                    arg1 = api.java.lang.Integer.valueOf(iA0);
                    return arg1;
            }
        }
    }

    /** d(Landroid/os/Bundle;)Ljava/lang/String; */
    public static Object d(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o9 = null;
        int i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0;
        o0 = "<this>";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o1 = ((api.android.os.BaseBundle) arg1).keySet();
        arg1 = "keySet(...)";
        api.kotlin.jvm.internal.Intrinsics.f(o1, arg1);
        i8 = 62;
        i9 = 0;
        o9 = null;
        o2 = " :: ";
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
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = "{";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append(arg1);
        arg1 = "}";
        ((api.java.lang.StringBuilder) o0).append(arg1);
        arg1 = ((api.java.lang.StringBuilder) o0).$toString();
        return arg1;
    }

    /** e(Landroid/os/Bundle;Ljava/lang/String;)Ljava/lang/Long; */
    public static Object e(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA0 = 0;
        long lA0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "key";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    i0 = ((api.android.os.BaseBundle) arg1).containsKey(arg2);
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    iA0 = 0;
                    arg1 = null;
                    return arg1;
                case 2:
                    lA0 = ((api.android.os.BaseBundle) arg1).getLong(arg2);
                    arg1 = api.java.lang.Long.valueOf(lA0);
                    return arg1;
            }
        }
    }

    /** f(Landroid/os/Bundle;)LJ3/k; */
    public static Object f(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "referrer_page";
                    arg1 = ((api.android.os.Bundle) arg1).getSerializable(o0);
                    i0 = (arg1 instanceof api.J3.EventRefPage ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.J3.EventRefPage.class);
                    block = 3; continue;
                case 2:
                    iA0 = 0;
                    arg1 = null;
                case 3:
                    return arg1;
            }
        }
    }

    /** g(Landroid/os/Bundle;Ljava/lang/String;Lt7/o;)Ljava/lang/String; */
    public static Object g(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "key";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                case 1:
                    try {
                        arg1 = ((api.android.os.BaseBundle) arg1).getString(arg2);
                    } catch (caught.api.java.lang.RuntimeException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    block = 8; continue;
                case 3:
                    arg1 = caughtError;
                    o0 = api.java.lang.String.class;
                    o0 = api.kotlin.jvm.internal.Reflection.b(o0);
                    o0 = ((api.kotlin.reflect.KClass) o0).getSimpleName();
                    if (o0 != null) { block = 5; continue; }
                case 4:
                    o0 = "UnknownType";
                case 5:
                    if (arg3 == null) { block = 7; continue; }
                case 6:
                    ((api.t7.Functions$o) arg3).invoke(arg2, o0, arg1);
                case 7:
                    iA0 = 0;
                    arg1 = null;
                case 8:
                    return arg1;
            }
        }
    }

    /** h(Landroid/os/Bundle;I)Landroid/os/Bundle; */
    public static Object h(Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        o0 = "<this>";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = "back_destination_id";
        ((api.android.os.BaseBundle) arg1).putInt(o0, arg2);
        return arg1;
    }

    /** i(Landroid/os/Bundle;LJ3/k;)Landroid/os/Bundle; */
    public static Object i(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "page";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    i0 = (arg2 instanceof api.java.io.Serializable ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = "referrer_page";
                    arg2 = bridge.Runtime.cast(arg2, api.java.io.Serializable.class);
                    ((api.android.os.Bundle) arg1).putSerializable(o0, arg2);
                case 2:
                    return arg1;
            }
        }
    }
}
