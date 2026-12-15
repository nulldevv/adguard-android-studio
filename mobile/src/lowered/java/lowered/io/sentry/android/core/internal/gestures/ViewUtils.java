package lowered.io.sentry.android.core.internal.gestures;

/** ViewUtils.java (io.sentry.android.core.internal.gestures.i) */
public final class ViewUtils {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a(Lio/sentry/android/core/SentryAndroidOptions;Landroid/view/View;FFLio/sentry/internal/gestures/b$a;)Lio/sentry/internal/gestures/b; */
    public static Object a(Object arg1, Object arg2, float arg3, float arg4, Object arg5) throws Throwable {
        int bits2 = Float.floatToRawIntBits(arg3);
        int bits3 = Float.floatToRawIntBits(arg4);
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.LinkedList.$allocate();
                    ((api.java.util.LinkedList) o0).$init();
                    ((api.java.util.Queue) o0).add(arg2);
                    iA1 = 0;
                    arg2 = null;
                case 1:
                    i1 = ((api.java.util.Collection) o0).size();
                    if (i1 <= 0) { block = 12; continue; }
                case 2:
                    o1 = ((api.java.util.Queue) o0).poll();
                    o1 = bridge.Runtime.cast(o1, api.android.view.View.class);
                    o2 = "view is required";
                    o1 = api.io.sentry.util.Objects.c(o1, o2);
                    o1 = bridge.Runtime.cast(o1, api.android.view.View.class);
                    i2 = (o1 instanceof api.android.view.ViewGroup ? 1 : 0);
                    if (i2 == 0) { block = 6; continue; }
                case 3:
                    o2 = o1;
                    o2 = bridge.Runtime.cast(o2, api.android.view.ViewGroup.class);
                    i3 = 0;
                    o3 = null;
                case 4:
                    i4 = ((api.android.view.ViewGroup) o2).getChildCount();
                    if (i3 >= i4) { block = 6; continue; }
                case 5:
                    o4 = ((api.android.view.ViewGroup) o2).getChildAt(i3);
                    ((api.java.util.Queue) o0).add(o4);
                    i3 = i3 + 1;
                    block = 4; continue;
                case 6:
                    o2 = ((api.io.sentry.SentryOptions) arg1).getGestureTargetLocators();
                    o2 = ((api.java.util.List) o2).iterator();
                case 7:
                    i3 = ((api.java.util.Iterator) o2).hasNext();
                    if (i3 == 0) { block = 1; continue; }
                case 8:
                    o3 = ((api.java.util.Iterator) o2).next();
                    o3 = bridge.Runtime.cast(o3, api.io.sentry.internal.gestures.GestureTargetLocator.class);
                    o3 = ((api.io.sentry.internal.gestures.GestureTargetLocator) o3).a(o1, Float.intBitsToFloat(bits2), Float.intBitsToFloat(bits3), arg5);
                    if (o3 == null) { block = 7; continue; }
                case 9:
                    arg2 = api.io.sentry.internal.gestures.UiElement$a.CLICKABLE;
                    if (arg5 != arg2) { block = 11; continue; }
                case 10:
                    arg2 = o3;
                    block = 7; continue;
                case 11:
                    return o3;
                case 12:
                    return arg2;
            }
        }
    }

    /** b(Landroid/view/View;)Ljava/lang/String; */
    public static Object b(Object arg1) throws Throwable {
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.android.view.View) arg1).getId();
                    i1 = -1;
                    if (i0 == i1) { block = 5; continue; }
                case 1:
                    i1 = api.io.sentry.android.core.internal.gestures.ViewUtils.c(i0);
                    if (i1 != 0) { block = 5; continue; }
                case 2:
                    arg1 = ((api.android.view.View) arg1).getContext();
                    arg1 = ((api.android.content.Context) arg1).getResources();
                    if (arg1 == null) { block = 4; continue; }
                case 3:
                    arg1 = ((api.android.content.res.Resources) arg1).getResourceEntryName(i0);
                    return arg1;
                case 4:
                    arg1 = "";
                    return arg1;
                case 5:
                    arg1 = api.android.content.res.Resources$NotFoundException.$allocate();
                    ((api.android.content.res.Resources$NotFoundException) arg1).$init();
                    throw (Throwable) arg1;
            }
        }
    }

    /** c(I)Z */
    public static int c(int arg1) throws Throwable {
        Object oA0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = -16777216;
                    i0 = i0 & arg1;
                    if (i0 != 0) { block = 3; continue; }
                case 1:
                    i0 = 0xffffff;
                    arg1 = arg1 & i0;
                    if (arg1 == 0) { block = 3; continue; }
                case 2:
                    arg1 = 1;
                    block = 4; continue;
                case 3:
                    arg1 = 0;
                    oA0 = null;
                case 4:
                    return arg1;
            }
        }
    }
}
