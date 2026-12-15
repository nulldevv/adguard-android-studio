package lowered.androidx.core.view;

/** WindowInsetsCompat.java (androidx.core.view.WindowInsetsCompat$Api21ReflectionHolder) */
public final class WindowInsetsCompat$Api21ReflectionHolder {
    /** Ljava/lang/reflect/Field; */
    public static Object sContentInsets;
    public static boolean sReflectionSucceeded;
    /** Ljava/lang/reflect/Field; */
    public static Object sStableInsets;
    /** Ljava/lang/reflect/Field; */
    public static Object sViewAttachInfoField;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = api.android.view.View.class;
                        o1 = "mAttachInfo";
                        o0 = ((api.java.lang.Class) o0).getDeclaredField(o1);
                        api.androidx.core.view.WindowInsetsCompat$Api21ReflectionHolder.sViewAttachInfoField = o0;
                        i1 = 1;
                        ((api.java.lang.reflect.AccessibleObject) o0).setAccessible(i1);
                        o0 = "android.view.View$AttachInfo";
                        o0 = api.java.lang.Class.forName(o0);
                        o2 = "mStableInsets";
                        o2 = ((api.java.lang.Class) o0).getDeclaredField(o2);
                        api.androidx.core.view.WindowInsetsCompat$Api21ReflectionHolder.sStableInsets = o2;
                        ((api.java.lang.reflect.AccessibleObject) o2).setAccessible(i1);
                        o2 = "mContentInsets";
                        o0 = ((api.java.lang.Class) o0).getDeclaredField(o2);
                        api.androidx.core.view.WindowInsetsCompat$Api21ReflectionHolder.sContentInsets = o0;
                        ((api.java.lang.reflect.AccessibleObject) o0).setAccessible(i1);
                        api.androidx.core.view.WindowInsetsCompat$Api21ReflectionHolder.sReflectionSucceeded = i1;
                    } catch (caught.api.java.lang.ReflectiveOperationException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    block = 3; continue;
                case 2:
                    o0 = caughtError;
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Failed to get visible insets from AttachInfo ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o2 = ((api.java.lang.Throwable) o0).getMessage();
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    o2 = "WindowInsetsCompat";
                    api.io.sentry.android.core.SentryLogcatAdapter.g(o2, o1, o0);
                case 3:
                    return;
            }
        }
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** getRootWindowInsets(Landroid/view/View;)Landroidx/core/view/WindowInsetsCompat; */
    public static Object getRootWindowInsets(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.androidx.core.view.WindowInsetsCompat$Api21ReflectionHolder.sReflectionSucceeded;
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 10; continue; }
                case 1:
                    i0 = ((api.android.view.View) arg1).isAttachedToWindow();
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    block = 10; continue;
                case 3:
                    o0 = ((api.android.view.View) arg1).getRootView();
                case 4:
                    try {
                        o2 = api.androidx.core.view.WindowInsetsCompat$Api21ReflectionHolder.sViewAttachInfoField;
                        o0 = ((api.java.lang.reflect.Field) o2).get(o0);
                        if (o0 == null) { block = 10; continue; }
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 5:
                    try {
                        o2 = api.androidx.core.view.WindowInsetsCompat$Api21ReflectionHolder.sStableInsets;
                        o2 = ((api.java.lang.reflect.Field) o2).get(o0);
                        o2 = bridge.Runtime.cast(o2, api.android.graphics.Rect.class);
                        o3 = api.androidx.core.view.WindowInsetsCompat$Api21ReflectionHolder.sContentInsets;
                        o0 = ((api.java.lang.reflect.Field) o3).get(o0);
                        o0 = bridge.Runtime.cast(o0, api.android.graphics.Rect.class);
                        if (o2 == null) { block = 10; continue; }
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 6:
                    try {
                        if (o0 == null) { block = 10; continue; }
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 7:
                    try {
                        o3 = api.androidx.core.view.WindowInsetsCompat$Builder.$allocate();
                        ((api.androidx.core.view.WindowInsetsCompat$Builder) o3).$init();
                        o2 = api.androidx.core.graphics.Insets.of(o2);
                        o2 = ((api.androidx.core.view.WindowInsetsCompat$Builder) o3).setStableInsets(o2);
                        o0 = api.androidx.core.graphics.Insets.of(o0);
                        o0 = ((api.androidx.core.view.WindowInsetsCompat$Builder) o2).setSystemWindowInsets(o0);
                        o0 = ((api.androidx.core.view.WindowInsetsCompat$Builder) o0).build();
                        ((api.androidx.core.view.WindowInsetsCompat) o0).setRootWindowInsets(o0);
                        arg1 = ((api.android.view.View) arg1).getRootView();
                        ((api.androidx.core.view.WindowInsetsCompat) o0).copyRootViewBounds(arg1);
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 8:
                    return o0;
                case 9:
                    arg1 = caughtError;
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o2 = "Failed to get insets from AttachInfo. ";
                    ((api.java.lang.StringBuilder) o0).append(o2);
                    o2 = ((api.java.lang.Throwable) arg1).getMessage();
                    ((api.java.lang.StringBuilder) o0).append(o2);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    o2 = "WindowInsetsCompat";
                    api.io.sentry.android.core.SentryLogcatAdapter.g(o2, o0, arg1);
                case 10:
                    return o1;
            }
        }
    }
}
