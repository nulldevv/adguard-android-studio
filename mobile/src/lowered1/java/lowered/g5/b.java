package lowered.g5;

/** g5.b */
public final class b {
    /** Lg5/b; */
    public static Object a;
    /** LC3/a; */
    public static Object b;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = api.g5.b.$allocate();
        ((api.g5.b) o0).$init();
        api.g5.b.a = o0;
        o0 = api.C3.a.$allocate();
        o1 = api.C3.q.a;
        o2 = api.g5.b.class;
        o2 = api.kotlin.jvm.internal.H.b(o2);
        o1 = ((api.C3.q) o1).b(o2);
        ((api.C3.a) o0).$init(o1);
        api.g5.b.b = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** f(Lg5/b;Landroid/app/Activity;ILjava/lang/String;ILjava/lang/Object;)V */
    public static void f(Object arg1, Object arg2, int arg3, Object arg4, int arg5, Object arg6) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg5 = arg5 & 4;
                    if (arg5 == 0) { block = 2; continue; }
                case 1:
                    arg4 = "*/*";
                case 2:
                    ((api.g5.b) arg1).d(arg2, arg3, arg4);
                    return;
            }
        }
    }

    /** i(Lg5/b;Landroidx/fragment/app/Fragment;ILjava/lang/String;ILjava/lang/Object;)V */
    public static void i(Object arg1, Object arg2, int arg3, Object arg4, int arg5, Object arg6) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg5 = arg5 & 4;
                    if (arg5 == 0) { block = 2; continue; }
                case 1:
                    arg4 = "*/*";
                case 2:
                    ((api.g5.b) arg1).h(arg2, arg3, arg4);
                    return;
            }
        }
    }

    /** k(Lg5/b;Landroidx/fragment/app/Fragment;ILt7/a;Ljava/lang/String;ILjava/lang/Object;)V */
    public static void k(Object arg1, Object arg2, int arg3, Object arg4, Object arg5, int arg6, Object arg7) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg6 = arg6 & 8;
                    if (arg6 == 0) { block = 2; continue; }
                case 1:
                    arg5 = "*/*";
                case 2:
                    ((api.g5.b) arg1).j(arg2, arg3, arg4, arg5);
                    return;
            }
        }
    }

    /** a(Ljava/lang/String;)Landroid/content/Intent; */
    public static Object a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.android.content.Intent.$allocate();
        o1 = "android.intent.action.OPEN_DOCUMENT";
        ((api.android.content.Intent) o0).$init(o1);
        o1 = "android.intent.category.OPENABLE";
        o0 = ((api.android.content.Intent) o0).addCategory(o1);
        arg1 = ((api.android.content.Intent) o0).setType(arg1);
        o0 = "setType(...)";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        return arg1;
    }

    /** b(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent; */
    public static Object b(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.android.content.Intent.$allocate();
        o1 = "android.intent.action.CREATE_DOCUMENT";
        ((api.android.content.Intent) o0).$init(o1);
        o1 = "android.intent.category.OPENABLE";
        o0 = ((api.android.content.Intent) o0).addCategory(o1);
        arg1 = ((api.android.content.Intent) o0).setType(arg1);
        o0 = "android.intent.extra.TITLE";
        arg1 = ((api.android.content.Intent) arg1).putExtra$2(o0, arg2);
        arg2 = "putExtra(...)";
        api.kotlin.jvm.internal.p.f(arg1, arg2);
        return arg1;
    }

    /** c(Landroidx/fragment/app/Fragment;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)V */
    public static void c(Object self, Object arg1, Object arg2, Object arg3, int arg4, Object arg5) throws Throwable {
        Object oA4 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        arg3 = ((api.g5.b) self).b(arg5, arg3);
                        ((api.androidx.fragment.app.Fragment) arg1).startActivityForResult(arg3, arg4);
                    } catch (caught.api.android.content.ActivityNotFoundException error) {
                        caughtError = error;
                        block = 4; continue;
                    } catch (caught.api.java.lang.IllegalStateException error) {
                        caughtError = error;
                        block = 3; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    block = 8; continue;
                case 2:
                    arg1 = caughtError;
                    block = 5; continue;
                case 3:
                    arg1 = caughtError;
                    block = 6; continue;
                case 4:
                    arg1 = caughtError;
                    block = 7; continue;
                case 5:
                    arg2 = api.g5.b.b;
                    arg3 = "Failed to execute the \'startActivityForResult\' function";
                    ((api.C3.a) arg2).error(arg3, arg1);
                    block = 8; continue;
                case 6:
                    arg3 = api.g5.b.b;
                    oA4 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) oA4).$init();
                    arg5 = "Cannot show a CREATE_DOCUMENT dialog, looks like fragment ";
                    ((api.java.lang.StringBuilder) oA4).append(arg5);
                    ((api.java.lang.StringBuilder) oA4).append(arg2);
                    arg2 = " not attached to Activity";
                    ((api.java.lang.StringBuilder) oA4).append(arg2);
                    arg2 = ((api.java.lang.StringBuilder) oA4).$toString();
                    ((api.C3.a) arg3).warn(arg2, arg1);
                    block = 8; continue;
                case 7:
                    arg3 = api.g5.b.b;
                    oA4 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) oA4).$init();
                    arg5 = "Cannot show a CREATE_DOCUMENT dialog for a fragment ";
                    ((api.java.lang.StringBuilder) oA4).append(arg5);
                    ((api.java.lang.StringBuilder) oA4).append(arg2);
                    arg2 = ", looks like DocumentProvider doesn\'t exist";
                    ((api.java.lang.StringBuilder) oA4).append(arg2);
                    arg2 = ((api.java.lang.StringBuilder) oA4).$toString();
                    ((api.C3.a) arg3).warn(arg2, arg1);
                case 8:
                    return;
            }
        }
    }

    /** d(Landroid/app/Activity;ILjava/lang/String;)V */
    public static void d(Object self, Object arg1, int arg2, Object arg3) throws Throwable {
        Object oA2 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        arg3 = ((api.g5.b) self).a(arg3);
                        ((api.android.app.Activity) arg1).startActivityForResult(arg3, arg2);
                    } catch (caught.api.android.content.ActivityNotFoundException error) {
                        caughtError = error;
                        block = 3; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    block = 6; continue;
                case 2:
                    arg1 = caughtError;
                    block = 4; continue;
                case 3:
                    arg1 = caughtError;
                    block = 5; continue;
                case 4:
                    oA2 = api.g5.b.b;
                    arg3 = "Failed to execute the \'startActivityForResult\' function";
                    ((api.C3.a) oA2).error(arg3, arg1);
                    block = 6; continue;
                case 5:
                    oA2 = api.g5.b.b;
                    arg3 = "Cannot show a OPEN_DOCUMENT dialog for an activity, looks like DocumentProvider does not exist";
                    ((api.C3.a) oA2).warn(arg3, arg1);
                case 6:
                    return;
            }
        }
    }

    /** e(Landroidx/fragment/app/Fragment;ILjava/lang/String;)V */
    public static void e(Object self, Object arg1, int arg2, Object arg3) throws Throwable {
        Object oA2 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        arg3 = ((api.g5.b) self).a(arg3);
                        ((api.androidx.fragment.app.Fragment) arg1).startActivityForResult(arg3, arg2);
                    } catch (caught.api.android.content.ActivityNotFoundException error) {
                        caughtError = error;
                        block = 4; continue;
                    } catch (caught.api.java.lang.IllegalStateException error) {
                        caughtError = error;
                        block = 3; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    block = 8; continue;
                case 2:
                    arg1 = caughtError;
                    block = 5; continue;
                case 3:
                    arg1 = caughtError;
                    block = 6; continue;
                case 4:
                    arg1 = caughtError;
                    block = 7; continue;
                case 5:
                    oA2 = api.g5.b.b;
                    arg3 = "Failed to execute the \'startActivityForResult\' function";
                    ((api.C3.a) oA2).error(arg3, arg1);
                    block = 8; continue;
                case 6:
                    oA2 = api.g5.b.b;
                    arg3 = "Cannot show a OPEN_DOCUMENT dialog, looks like fragment is not attached to Activity";
                    ((api.C3.a) oA2).warn(arg3, arg1);
                    block = 8; continue;
                case 7:
                    oA2 = api.g5.b.b;
                    arg3 = "Cannot show a OPEN_DOCUMENT dialog for a fragment, looks like DocumentProvider does not exist";
                    ((api.C3.a) oA2).warn(arg3, arg1);
                case 8:
                    return;
            }
        }
    }

    /** g(Landroid/app/Activity;I)V */
    public static void g(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o6 = null;
        int i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        o0 = "activity";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        i5 = 4;
        i6 = 0;
        o6 = null;
        i4 = 0;
        o4 = null;
        o1 = self;
        o2 = arg1;
        i3 = arg2;
        api.g5.b.f(o1, o2, i3, o4, i5, o6);
        return;
    }

    /** h(Landroidx/fragment/app/Fragment;ILjava/lang/String;)V */
    public static void h(Object self, Object arg1, int arg2, Object arg3) throws Throwable {
        Object o0 = null;
        o0 = "fragment";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "mimeType";
        api.kotlin.jvm.internal.p.g(arg3, o0);
        ((api.g5.b) self).e(arg1, arg2, arg3);
        return;
    }

    /** j(Landroidx/fragment/app/Fragment;ILt7/a;Ljava/lang/String;)V */
    public static void j(Object self, Object arg1, int arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null, oA2 = null;
        int i5 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "fragment";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = "fileNameGetter";
                    api.kotlin.jvm.internal.p.g(arg3, o0);
                    o0 = "mimeType";
                    api.kotlin.jvm.internal.p.g(arg4, o0);
                    o0 = ((api.java.lang.Object) arg1).$getClass();
                    o0 = ((api.java.lang.Class) o0).getCanonicalName();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.java.lang.Object) arg1).$getClass();
                    o0 = ((api.java.lang.Class) o0).getSimpleName();
                case 2:
                    try {
                        arg3 = ((api.t7.a) arg3).invoke();
                        o4 = arg3;
                        o4 = bridge.Runtime.cast(o4, api.java.lang.String.class);
                        api.kotlin.jvm.internal.p.d(o0);
                        o1 = self;
                        o2 = arg1;
                        o3 = o0;
                        i5 = arg2;
                        o6 = arg4;
                        ((api.g5.b) o1).c(o2, o3, o4, i5, o6);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    block = 5; continue;
                case 4:
                    arg1 = caughtError;
                    oA2 = api.g5.b.b;
                    arg3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg3).$init();
                    arg4 = "The error occurred while starting the Android File manager for a fragment ";
                    ((api.java.lang.StringBuilder) arg3).append(arg4);
                    ((api.java.lang.StringBuilder) arg3).append(o0);
                    arg3 = ((api.java.lang.StringBuilder) arg3).$toString();
                    ((api.C3.a) oA2).error(arg3, arg1);
                case 5:
                    return;
            }
        }
    }
}
