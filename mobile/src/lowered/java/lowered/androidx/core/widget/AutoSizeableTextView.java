package lowered.androidx.core.widget;

/** AutoSizeableTextView.java (androidx.core.widget.AutoSizeableTextView) */
public abstract class AutoSizeableTextView {
    public static boolean PLATFORM_SUPPORTS_AUTOSIZE;

    /** getAutoSizeMaxTextSize()I */
    public abstract int getAutoSizeMaxTextSize();

    /** getAutoSizeMinTextSize()I */
    public abstract int getAutoSizeMinTextSize();

    /** getAutoSizeStepGranularity()I */
    public abstract int getAutoSizeStepGranularity();

    /** getAutoSizeTextAvailableSizes()[I */
    public abstract int[] getAutoSizeTextAvailableSizes();

    /** getAutoSizeTextType()I */
    public abstract int getAutoSizeTextType();

    /** setAutoSizeTextTypeUniformWithConfiguration(IIII)V */
    public abstract void setAutoSizeTextTypeUniformWithConfiguration(int arg1, int arg2, int arg3, int arg4);

    /** setAutoSizeTextTypeUniformWithPresetSizes([II)V */
    public abstract void setAutoSizeTextTypeUniformWithPresetSizes(int[] arg1, int arg2);

    /** setAutoSizeTextTypeWithDefaults(I)V */
    public abstract void setAutoSizeTextTypeWithDefaults(int arg1);

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        int i0 = 0;
        i0 = 1;
        api.androidx.core.widget.AutoSizeableTextView.PLATFORM_SUPPORTS_AUTOSIZE = i0;
        return;
    }
}
