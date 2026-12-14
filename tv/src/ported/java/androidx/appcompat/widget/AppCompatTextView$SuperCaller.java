package androidx.appcompat.widget;

/** AppCompatTextView.java */
interface AppCompatTextView$SuperCaller {
    int getAutoSizeMaxTextSize();

    int getAutoSizeMinTextSize();

    int getAutoSizeStepGranularity();

    int[] getAutoSizeTextAvailableSizes();

    int getAutoSizeTextType();

    android.view.textclassifier.TextClassifier getTextClassifier();

    void setAutoSizeTextTypeUniformWithConfiguration(int value, int value2, int value3, int value4);

    void setAutoSizeTextTypeUniformWithPresetSizes(int[] array, int value);

    void setAutoSizeTextTypeWithDefaults(int value);

    void setFirstBaselineToTopHeight(int value);

    void setLastBaselineToBottomHeight(int value);

    void setLineHeight(int value, float value2);

    void setTextClassifier(android.view.textclassifier.TextClassifier textClassifier);
}
