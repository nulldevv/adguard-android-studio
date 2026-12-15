package lowered.io.sentry.android.replay.viewhierarchy;

/** ViewHierarchyNode.kt (io.sentry.android.replay.viewhierarchy.b) */
public final class ViewHierarchyNode {
    /** Lio/sentry/android/replay/viewhierarchy/b$a; */
    public static Object m;
    public static int n;
    public float a;
    public float b;
    public int width;
    public int height;
    public float elevation;
    public int distance;
    /** Lio/sentry/android/replay/viewhierarchy/b; */
    public Object parent;
    public boolean shouldMask;
    public boolean isImportantForContentCapture;
    public boolean isVisible;
    /** Landroid/graphics/Rect; */
    public Object visibleRect;
    /** Ljava/util/List; */
    public Object children;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        o0 = api.io.sentry.android.replay.viewhierarchy.ViewHierarchyNode$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.io.sentry.android.replay.viewhierarchy.ViewHierarchyNode$a) o0).$init(o1);
        api.io.sentry.android.replay.viewhierarchy.ViewHierarchyNode.m = o0;
        i0 = 8;
        api.io.sentry.android.replay.viewhierarchy.ViewHierarchyNode.n = i0;
        return;
    }

    /** <init>(FFIIFILio/sentry/android/replay/viewhierarchy/b;ZZZLandroid/graphics/Rect;)V */
    public static void initialize(Object self, float arg1, float arg2, int width, int height, float elevation, int distance, Object parent, int shouldMask, int isImportantForContentCapture, int isVisible, Object visibleRect) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        int bits2 = Float.floatToRawIntBits(arg2);
        int bits5 = Float.floatToRawIntBits(elevation);
        ((api.java.lang.Object) self).$init();
        ((api.io.sentry.android.replay.viewhierarchy.ViewHierarchyNode) self).a = Float.intBitsToFloat(bits1);
        ((api.io.sentry.android.replay.viewhierarchy.ViewHierarchyNode) self).b = Float.intBitsToFloat(bits2);
        ((api.io.sentry.android.replay.viewhierarchy.ViewHierarchyNode) self).width = width;
        ((api.io.sentry.android.replay.viewhierarchy.ViewHierarchyNode) self).height = height;
        ((api.io.sentry.android.replay.viewhierarchy.ViewHierarchyNode) self).elevation = Float.intBitsToFloat(bits5);
        ((api.io.sentry.android.replay.viewhierarchy.ViewHierarchyNode) self).distance = distance;
        ((api.io.sentry.android.replay.viewhierarchy.ViewHierarchyNode) self).parent = parent;
        ((api.io.sentry.android.replay.viewhierarchy.ViewHierarchyNode) self).shouldMask = shouldMask;
        ((api.io.sentry.android.replay.viewhierarchy.ViewHierarchyNode) self).isImportantForContentCapture = isImportantForContentCapture;
        ((api.io.sentry.android.replay.viewhierarchy.ViewHierarchyNode) self).isVisible = isVisible;
        ((api.io.sentry.android.replay.viewhierarchy.ViewHierarchyNode) self).visibleRect = visibleRect;
        return;
    }

    /** <init>(FFIIFILio/sentry/android/replay/viewhierarchy/b;ZZZLandroid/graphics/Rect;Lkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, float arg1, float arg2, int arg3, int arg4, float arg5, int arg6, Object arg7, int arg8, int arg9, int arg10, Object arg11, Object arg12) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        int bits2 = Float.floatToRawIntBits(arg2);
        int bits5 = Float.floatToRawIntBits(arg5);
        ((api.io.sentry.android.replay.viewhierarchy.ViewHierarchyNode) self).$init(Float.intBitsToFloat(bits1), Float.intBitsToFloat(bits2), arg3, arg4, Float.intBitsToFloat(bits5), arg6, arg7, arg8, arg9, arg10, arg11);
        return;
    }

    /** a()F */
    public static float getElevation(Object self) throws Throwable {
        int i0 = 0;
        i0 = Float.floatToRawIntBits(((api.io.sentry.android.replay.viewhierarchy.ViewHierarchyNode) self).elevation);
        return Float.intBitsToFloat(i0);
    }

    /** b()I */
    public static int getHeight(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.io.sentry.android.replay.viewhierarchy.ViewHierarchyNode) self).height;
        return i0;
    }

    /** c()Z */
    public static int getShouldMask(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.io.sentry.android.replay.viewhierarchy.ViewHierarchyNode) self).shouldMask;
        return i0;
    }

    /** d()Landroid/graphics/Rect; */
    public static Object getVisibleRect(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.android.replay.viewhierarchy.ViewHierarchyNode) self).visibleRect;
        return o0;
    }

    /** e()I */
    public static int getWidth(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.io.sentry.android.replay.viewhierarchy.ViewHierarchyNode) self).width;
        return i0;
    }

    /** f(Ljava/util/List;)V */
    public static void setChildren(Object self, Object arg1) throws Throwable {
        ((api.io.sentry.android.replay.viewhierarchy.ViewHierarchyNode) self).children = arg1;
        return;
    }

    /** g(Z)V */
    public static void g(Object self, int isImportant) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.android.replay.viewhierarchy.ViewHierarchyNode) self).parent;
                case 1:
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    ((api.io.sentry.android.replay.viewhierarchy.ViewHierarchyNode) o0).isImportantForContentCapture = isImportant;
                    o0 = ((api.io.sentry.android.replay.viewhierarchy.ViewHierarchyNode) o0).parent;
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** h(Lkotlin/jvm/functions/Function1;)V */
    public static void h(Object self, Object callback) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "callback";
                    api.kotlin.jvm.internal.Intrinsics.g(callback, o0);
                    o0 = ((api.kotlin.jvm.functions.Function1) callback).invoke(self);
                    o0 = bridge.Runtime.cast(o0, api.java.lang.Boolean.class);
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    if (i0 == 0) { block = 5; continue; }
                case 1:
                    o0 = ((api.io.sentry.android.replay.viewhierarchy.ViewHierarchyNode) self).children;
                    if (o0 == null) { block = 5; continue; }
                case 2:
                    api.kotlin.jvm.internal.Intrinsics.d(o0);
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 3:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 5; continue; }
                case 4:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.io.sentry.android.replay.viewhierarchy.ViewHierarchyNode.class);
                    ((api.io.sentry.android.replay.viewhierarchy.ViewHierarchyNode) o1).h(callback);
                    block = 3; continue;
                case 5:
                    return;
            }
        }
    }
}
