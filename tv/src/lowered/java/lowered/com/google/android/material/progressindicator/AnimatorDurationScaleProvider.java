package lowered.com.google.android.material.progressindicator;

/** AnimatorDurationScaleProvider.java (com.google.android.material.progressindicator.AnimatorDurationScaleProvider) */
public final class AnimatorDurationScaleProvider {
    public static float defaultSystemAnimatorDurationScale;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** setDefaultSystemAnimatorDurationScale(F)V */
    public static void setDefaultSystemAnimatorDurationScale(float arg1) throws Throwable {
        int bits0 = Float.floatToRawIntBits(arg1);
        api.com.google.android.material.progressindicator.AnimatorDurationScaleProvider.defaultSystemAnimatorDurationScale = Float.intBitsToFloat(bits0);
        return;
    }

    /** getSystemAnimatorDurationScale(Landroid/content/ContentResolver;)F */
    public static float getSystemAnimatorDurationScale(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i1 = 0, iA1 = 0;
        o0 = "animator_duration_scale";
        i1 = 0x3f800000;
        iA1 = Float.floatToRawIntBits(api.android.provider.Settings$Global.getFloat(arg1, o0, Float.intBitsToFloat(i1)));
        return Float.intBitsToFloat(iA1);
    }
}
