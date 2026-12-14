package lowered.androidx.core.widget;

/** androidx.core.widget.EdgeEffectCompat$Api31Impl */
public final class EdgeEffectCompat$Api31Impl {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** create(Landroid/content/Context;Landroid/util/AttributeSet;)Landroid/widget/EdgeEffect; */
    public static Object create(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = api.android.widget.EdgeEffect.$allocate();
                        ((api.android.widget.EdgeEffect) o0).$init(arg1, arg2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    return o0;
                case 2:
                    arg2 = api.android.widget.EdgeEffect.$allocate();
                    ((api.android.widget.EdgeEffect) arg2).$init(arg1);
                    return arg2;
            }
        }
    }

    /** getDistance(Landroid/widget/EdgeEffect;)F */
    public static float getDistance(Object arg1) throws Throwable {
        int iA0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        iA0 = Float.floatToRawIntBits(((api.android.widget.EdgeEffect) arg1).getDistance());
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    return Float.intBitsToFloat(iA0);
                case 2:
                    iA0 = 0;
                    arg1 = null;
                    return Float.intBitsToFloat(iA0);
            }
        }
    }

    /** onPullDistance(Landroid/widget/EdgeEffect;FF)F */
    public static float onPullDistance(Object arg1, float arg2, float arg3) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg2);
        int bits2 = Float.floatToRawIntBits(arg3);
        int iA0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        iA0 = Float.floatToRawIntBits(((api.android.widget.EdgeEffect) arg1).onPullDistance(Float.intBitsToFloat(bits1), Float.intBitsToFloat(bits2)));
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    return Float.intBitsToFloat(iA0);
                case 2:
                    ((api.android.widget.EdgeEffect) arg1).onPull(Float.intBitsToFloat(bits1), Float.intBitsToFloat(bits2));
                    iA0 = 0;
                    arg1 = null;
                    return Float.intBitsToFloat(iA0);
            }
        }
    }
}
