package lowered.androidx.activity;

/** BackEventCompat.kt (androidx.activity.BackEventCompat) */
public final class BackEventCompat {
    /** Landroidx/activity/BackEventCompat$Companion; */
    public static Object Companion;
    public static final int EDGE_LEFT = 0;
    public static final int EDGE_RIGHT = 1;
    public float progress;
    public int swipeEdge;
    public float touchX;
    public float touchY;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.androidx.activity.BackEventCompat$Companion.$allocate();
        i1 = 0;
        o1 = null;
        ((api.androidx.activity.BackEventCompat$Companion) o0).$init(o1);
        api.androidx.activity.BackEventCompat.Companion = o0;
        return;
    }

    /** <init>(FFFI)V */
    public static void initialize(Object self, float touchX, float touchY, float progress, int swipeEdge) throws Throwable {
        int bits1 = Float.floatToRawIntBits(touchX);
        int bits2 = Float.floatToRawIntBits(touchY);
        int bits3 = Float.floatToRawIntBits(progress);
        ((api.java.lang.Object) self).$init();
        ((api.androidx.activity.BackEventCompat) self).touchX = Float.intBitsToFloat(bits1);
        ((api.androidx.activity.BackEventCompat) self).touchY = Float.intBitsToFloat(bits2);
        ((api.androidx.activity.BackEventCompat) self).progress = Float.intBitsToFloat(bits3);
        ((api.androidx.activity.BackEventCompat) self).swipeEdge = swipeEdge;
        return;
    }

    /** <init>(Landroid/window/BackEvent;)V */
    public static void initialize$2(Object self, Object backEvent) throws Throwable {
        Object o0 = null;
        int i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        o0 = "backEvent";
        api.kotlin.jvm.internal.Intrinsics.f(backEvent, o0);
        o0 = api.androidx.activity.Api34Impl.INSTANCE;
        i1 = Float.floatToRawIntBits(((api.androidx.activity.Api34Impl) o0).touchX(backEvent));
        i2 = Float.floatToRawIntBits(((api.androidx.activity.Api34Impl) o0).touchY(backEvent));
        i3 = Float.floatToRawIntBits(((api.androidx.activity.Api34Impl) o0).progress(backEvent));
        iA1 = ((api.androidx.activity.Api34Impl) o0).swipeEdge(backEvent);
        ((api.androidx.activity.BackEventCompat) self).$init(Float.intBitsToFloat(i1), Float.intBitsToFloat(i2), Float.intBitsToFloat(i3), iA1);
        return;
    }

    /** getProgress()F */
    public static float getProgress(Object self) throws Throwable {
        int i0 = 0;
        i0 = Float.floatToRawIntBits(((api.androidx.activity.BackEventCompat) self).progress);
        return Float.intBitsToFloat(i0);
    }

    /** getSwipeEdge()I */
    public static int getSwipeEdge(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.activity.BackEventCompat) self).swipeEdge;
        return i0;
    }

    /** getTouchX()F */
    public static float getTouchX(Object self) throws Throwable {
        int i0 = 0;
        i0 = Float.floatToRawIntBits(((api.androidx.activity.BackEventCompat) self).touchX);
        return Float.intBitsToFloat(i0);
    }

    /** getTouchY()F */
    public static float getTouchY(Object self) throws Throwable {
        int i0 = 0;
        i0 = Float.floatToRawIntBits(((api.androidx.activity.BackEventCompat) self).touchY);
        return Float.intBitsToFloat(i0);
    }

    /** toBackEvent()Landroid/window/BackEvent; */
    public static Object toBackEvent(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.android.os.Build$VERSION.SDK_INT;
                    i1 = 34;
                    if (i0 < i1) { block = 2; continue; }
                case 1:
                    o0 = api.androidx.activity.Api34Impl.INSTANCE;
                    i1 = Float.floatToRawIntBits(((api.androidx.activity.BackEventCompat) self).touchX);
                    i2 = Float.floatToRawIntBits(((api.androidx.activity.BackEventCompat) self).touchY);
                    i3 = Float.floatToRawIntBits(((api.androidx.activity.BackEventCompat) self).progress);
                    i4 = ((api.androidx.activity.BackEventCompat) self).swipeEdge;
                    o0 = ((api.androidx.activity.Api34Impl) o0).createOnBackEvent(Float.intBitsToFloat(i1), Float.intBitsToFloat(i2), Float.intBitsToFloat(i3), i4);
                    return o0;
                case 2:
                    o0 = api.java.lang.UnsupportedOperationException.$allocate();
                    o1 = "This method is only supported on API level 34+";
                    ((api.java.lang.UnsupportedOperationException) o0).$init(o1);
                    throw (Throwable) o0;
            }
        }
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = "BackEventCompat{touchX=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        i1 = Float.floatToRawIntBits(((api.androidx.activity.BackEventCompat) self).touchX);
        ((api.java.lang.StringBuilder) o0).append(Float.intBitsToFloat(i1));
        o1 = ", touchY=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        i1 = Float.floatToRawIntBits(((api.androidx.activity.BackEventCompat) self).touchY);
        ((api.java.lang.StringBuilder) o0).append(Float.intBitsToFloat(i1));
        o1 = ", progress=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        i1 = Float.floatToRawIntBits(((api.androidx.activity.BackEventCompat) self).progress);
        ((api.java.lang.StringBuilder) o0).append(Float.intBitsToFloat(i1));
        o1 = ", swipeEdge=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        i1 = ((api.androidx.activity.BackEventCompat) self).swipeEdge;
        ((api.java.lang.StringBuilder) o0).append(i1);
        i1 = 125;
        ((api.java.lang.StringBuilder) o0).append$2(i1);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        return o0;
    }
}
