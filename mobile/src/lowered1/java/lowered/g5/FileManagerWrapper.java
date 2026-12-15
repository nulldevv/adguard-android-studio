package lowered.g5;

/** FileManagerWrapper.kt (g5.b) */
public final class FileManagerWrapper {
    /** Lg5/b; */
    public static Object a;
    /** LC3/a; */
    public static Object LOG;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = api.g5.FileManagerWrapper.$allocate();
        ((api.g5.FileManagerWrapper) o0).$init();
        api.g5.FileManagerWrapper.a = o0;
        o0 = api.C3.AsyncLoggerDecorator.$allocate();
        o1 = api.C3.LoggerFactory.a;
        o2 = api.g5.FileManagerWrapper.class;
        o2 = api.kotlin.jvm.internal.Reflection.b(o2);
        o1 = ((api.C3.LoggerFactory) o1).b(o2);
        ((api.C3.AsyncLoggerDecorator) o0).$init(o1);
        api.g5.FileManagerWrapper.LOG = o0;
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
                    ((api.g5.FileManagerWrapper) arg1).d(arg2, arg3, arg4);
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
                    ((api.g5.FileManagerWrapper) arg1).h(arg2, arg3, arg4);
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
                    ((api.g5.FileManagerWrapper) arg1).j(arg2, arg3, arg4, arg5);
                    return;
            }
        }
    }

    /** a(Ljava/lang/String;)Landroid/content/Intent; */
    public static Object a(Object self, Object mimeType) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.android.content.Intent.$allocate();
        o1 = "android.intent.action.OPEN_DOCUMENT";
        ((api.android.content.Intent) o0).$init(o1);
        o1 = "android.intent.category.OPENABLE";
        o0 = ((api.android.content.Intent) o0).addCategory(o1);
        mimeType = ((api.android.content.Intent) o0).setType(mimeType);
        o0 = "setType(...)";
        api.kotlin.jvm.internal.Intrinsics.f(mimeType, o0);
        return mimeType;
    }

    /** b(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent; */
    public static Object b(Object self, Object mimeType, Object fileName) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.android.content.Intent.$allocate();
        o1 = "android.intent.action.CREATE_DOCUMENT";
        ((api.android.content.Intent) o0).$init(o1);
        o1 = "android.intent.category.OPENABLE";
        o0 = ((api.android.content.Intent) o0).addCategory(o1);
        mimeType = ((api.android.content.Intent) o0).setType(mimeType);
        o0 = "android.intent.extra.TITLE";
        mimeType = ((api.android.content.Intent) mimeType).putExtra$2(o0, fileName);
        fileName = "putExtra(...)";
        api.kotlin.jvm.internal.Intrinsics.f(mimeType, fileName);
        return mimeType;
    }

    /** c(Landroidx/fragment/app/Fragment;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)V */
    public static void c(Object self, Object arg1, Object fragmentName, Object fileName, int requestCode, Object mimeType) throws Throwable {
        Object oA4 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        fileName = ((api.g5.FileManagerWrapper) self).b(mimeType, fileName);
                        ((api.androidx.fragment.app.Fragment) arg1).startActivityForResult(fileName, requestCode);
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
                    fragmentName = api.g5.FileManagerWrapper.LOG;
                    fileName = "Failed to execute the \'startActivityForResult\' function";
                    ((api.C3.AsyncLoggerDecorator) fragmentName).error(fileName, arg1);
                    block = 8; continue;
                case 6:
                    fileName = api.g5.FileManagerWrapper.LOG;
                    oA4 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) oA4).$init();
                    mimeType = "Cannot show a CREATE_DOCUMENT dialog, looks like fragment ";
                    ((api.java.lang.StringBuilder) oA4).append(mimeType);
                    ((api.java.lang.StringBuilder) oA4).append(fragmentName);
                    fragmentName = " not attached to Activity";
                    ((api.java.lang.StringBuilder) oA4).append(fragmentName);
                    fragmentName = ((api.java.lang.StringBuilder) oA4).$toString();
                    ((api.C3.AsyncLoggerDecorator) fileName).warn(fragmentName, arg1);
                    block = 8; continue;
                case 7:
                    fileName = api.g5.FileManagerWrapper.LOG;
                    oA4 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) oA4).$init();
                    mimeType = "Cannot show a CREATE_DOCUMENT dialog for a fragment ";
                    ((api.java.lang.StringBuilder) oA4).append(mimeType);
                    ((api.java.lang.StringBuilder) oA4).append(fragmentName);
                    fragmentName = ", looks like DocumentProvider doesn\'t exist";
                    ((api.java.lang.StringBuilder) oA4).append(fragmentName);
                    fragmentName = ((api.java.lang.StringBuilder) oA4).$toString();
                    ((api.C3.AsyncLoggerDecorator) fileName).warn(fragmentName, arg1);
                case 8:
                    return;
            }
        }
    }

    /** d(Landroid/app/Activity;ILjava/lang/String;)V */
    public static void d(Object self, Object arg1, int requestCode, Object mimeType) throws Throwable {
        Object oA2 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        mimeType = ((api.g5.FileManagerWrapper) self).a(mimeType);
                        ((api.android.app.Activity) arg1).startActivityForResult(mimeType, requestCode);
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
                    oA2 = api.g5.FileManagerWrapper.LOG;
                    mimeType = "Failed to execute the \'startActivityForResult\' function";
                    ((api.C3.AsyncLoggerDecorator) oA2).error(mimeType, arg1);
                    block = 6; continue;
                case 5:
                    oA2 = api.g5.FileManagerWrapper.LOG;
                    mimeType = "Cannot show a OPEN_DOCUMENT dialog for an activity, looks like DocumentProvider does not exist";
                    ((api.C3.AsyncLoggerDecorator) oA2).warn(mimeType, arg1);
                case 6:
                    return;
            }
        }
    }

    /** e(Landroidx/fragment/app/Fragment;ILjava/lang/String;)V */
    public static void e(Object self, Object arg1, int requestCode, Object mimeType) throws Throwable {
        Object oA2 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        mimeType = ((api.g5.FileManagerWrapper) self).a(mimeType);
                        ((api.androidx.fragment.app.Fragment) arg1).startActivityForResult(mimeType, requestCode);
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
                    oA2 = api.g5.FileManagerWrapper.LOG;
                    mimeType = "Failed to execute the \'startActivityForResult\' function";
                    ((api.C3.AsyncLoggerDecorator) oA2).error(mimeType, arg1);
                    block = 8; continue;
                case 6:
                    oA2 = api.g5.FileManagerWrapper.LOG;
                    mimeType = "Cannot show a OPEN_DOCUMENT dialog, looks like fragment is not attached to Activity";
                    ((api.C3.AsyncLoggerDecorator) oA2).warn(mimeType, arg1);
                    block = 8; continue;
                case 7:
                    oA2 = api.g5.FileManagerWrapper.LOG;
                    mimeType = "Cannot show a OPEN_DOCUMENT dialog for a fragment, looks like DocumentProvider does not exist";
                    ((api.C3.AsyncLoggerDecorator) oA2).warn(mimeType, arg1);
                case 8:
                    return;
            }
        }
    }

    /** g(Landroid/app/Activity;I)V */
    public static void g(Object self, Object activity, int requestCode) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o6 = null;
        int i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        o0 = "activity";
        api.kotlin.jvm.internal.Intrinsics.g(activity, o0);
        i5 = 4;
        i6 = 0;
        o6 = null;
        i4 = 0;
        o4 = null;
        o1 = self;
        o2 = activity;
        i3 = requestCode;
        api.g5.FileManagerWrapper.f(o1, o2, i3, o4, i5, o6);
        return;
    }

    /** h(Landroidx/fragment/app/Fragment;ILjava/lang/String;)V */
    public static void h(Object self, Object fragment, int requestCode, Object mimeType) throws Throwable {
        Object o0 = null;
        o0 = "fragment";
        api.kotlin.jvm.internal.Intrinsics.g(fragment, o0);
        o0 = "mimeType";
        api.kotlin.jvm.internal.Intrinsics.g(mimeType, o0);
        ((api.g5.FileManagerWrapper) self).e(fragment, requestCode, mimeType);
        return;
    }

    /** j(Landroidx/fragment/app/Fragment;ILt7/a;Ljava/lang/String;)V */
    public static void j(Object self, Object arg1, int requestCode, Object fileNameGetter, Object mimeType) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null, oA2 = null;
        int i5 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "fragment";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "fileNameGetter";
                    api.kotlin.jvm.internal.Intrinsics.g(fileNameGetter, o0);
                    o0 = "mimeType";
                    api.kotlin.jvm.internal.Intrinsics.g(mimeType, o0);
                    o0 = ((api.java.lang.Object) arg1).$getClass();
                    o0 = ((api.java.lang.Class) o0).getCanonicalName();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.java.lang.Object) arg1).$getClass();
                    o0 = ((api.java.lang.Class) o0).getSimpleName();
                case 2:
                    try {
                        fileNameGetter = ((api.t7.Functions$a) fileNameGetter).invoke();
                        o4 = fileNameGetter;
                        o4 = bridge.Runtime.cast(o4, api.java.lang.String.class);
                        api.kotlin.jvm.internal.Intrinsics.d(o0);
                        o1 = self;
                        o2 = arg1;
                        o3 = o0;
                        i5 = requestCode;
                        o6 = mimeType;
                        ((api.g5.FileManagerWrapper) o1).c(o2, o3, o4, i5, o6);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    block = 5; continue;
                case 4:
                    arg1 = caughtError;
                    oA2 = api.g5.FileManagerWrapper.LOG;
                    fileNameGetter = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) fileNameGetter).$init();
                    mimeType = "The error occurred while starting the Android File manager for a fragment ";
                    ((api.java.lang.StringBuilder) fileNameGetter).append(mimeType);
                    ((api.java.lang.StringBuilder) fileNameGetter).append(o0);
                    fileNameGetter = ((api.java.lang.StringBuilder) fileNameGetter).$toString();
                    ((api.C3.AsyncLoggerDecorator) oA2).error(fileNameGetter, arg1);
                case 5:
                    return;
            }
        }
    }
}
