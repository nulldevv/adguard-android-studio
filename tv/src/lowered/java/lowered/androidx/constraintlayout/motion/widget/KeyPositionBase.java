package lowered.androidx.constraintlayout.motion.widget;

/** KeyPositionBase.java (androidx.constraintlayout.motion.widget.KeyPositionBase) */
public abstract class KeyPositionBase {
    public static final float SELECTION_SLOPE = 0x1.4000000000000p+4f;
    public int mCurveFit;

    /** calcPosition(IIFFFF)V */
    public abstract void calcPosition(int arg1, int arg2, float arg3, float arg4, float arg5, float arg6);

    /** getPositionX()F */
    public abstract float getPositionX();

    /** getPositionY()F */
    public abstract float getPositionY();

    /** intersects(IILandroid/graphics/RectF;Landroid/graphics/RectF;FF)Z */
    public abstract boolean intersects(int arg1, int arg2, Object arg3, Object arg4, float arg5, float arg6);

    /** positionAttributes(Landroid/view/View;Landroid/graphics/RectF;Landroid/graphics/RectF;FF[Ljava/lang/String;[F)V */
    public abstract void positionAttributes(Object arg1, Object arg2, Object arg3, float arg4, float arg5, String[] arg6, float[] arg7);

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        int i0 = 0;
        ((api.androidx.constraintlayout.motion.widget.Key) self).$init();
        i0 = api.androidx.constraintlayout.motion.widget.Key.UNSET;
        ((api.androidx.constraintlayout.motion.widget.KeyPositionBase) self).mCurveFit = i0;
        return;
    }

    /** getAttributeNames(Ljava/util/HashSet;)V */
    public static void getAttributeNames(Object self, Object arg1) throws Throwable {
        return;
    }
}
