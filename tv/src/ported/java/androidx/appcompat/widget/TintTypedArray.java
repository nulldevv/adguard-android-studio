package androidx.appcompat.widget;

/** TintTypedArray.java */
public class TintTypedArray {
    private final android.content.Context mContext;
    private android.util.TypedValue mTypedValue;
    private final android.content.res.TypedArray mWrapped;

    private TintTypedArray(android.content.Context context, android.content.res.TypedArray typedArray) {
        this.mContext = context;
        this.mWrapped = typedArray;
    }

    public static androidx.appcompat.widget.TintTypedArray obtainStyledAttributes(android.content.Context context, int value, int[] array) {
        android.content.res.TypedArray typedArray = context.obtainStyledAttributes(value, array);
        return new androidx.appcompat.widget.TintTypedArray(context, typedArray);
    }

    public static androidx.appcompat.widget.TintTypedArray obtainStyledAttributes(android.content.Context context, android.util.AttributeSet attributeSet, int[] array) {
        android.content.res.TypedArray typedArray = context.obtainStyledAttributes(attributeSet, array);
        return new androidx.appcompat.widget.TintTypedArray(context, typedArray);
    }

    public static androidx.appcompat.widget.TintTypedArray obtainStyledAttributes(android.content.Context context, android.util.AttributeSet attributeSet, int[] array, int value, int value2) {
        android.content.res.TypedArray typedArray = context.obtainStyledAttributes(attributeSet, array, value, value2);
        return new androidx.appcompat.widget.TintTypedArray(context, typedArray);
    }

    public boolean getBoolean(int value, boolean flag) {
        android.content.res.TypedArray typedArray = this.mWrapped;
        return typedArray.getBoolean(value, flag);
    }

    public int getChangingConfigurations() {
        android.content.res.TypedArray typedArray = this.mWrapped;
        return androidx.appcompat.widget.TintTypedArray$Api21Impl.getChangingConfigurations(typedArray);
    }

    public int getColor(int value, int value2) {
        android.content.res.TypedArray typedArray = this.mWrapped;
        return typedArray.getColor(value, value2);
    }

    public android.content.res.ColorStateList getColorStateList(int value) {
        android.content.res.TypedArray typedArray = this.mWrapped;
        boolean flag = typedArray.hasValue(value);
        if (!flag) {
            android.content.res.TypedArray typedArray2 = this.mWrapped;
            return typedArray2.getColorStateList(value);
        }
        android.content.res.TypedArray typedArray3 = this.mWrapped;
        int value2 = typedArray3.getResourceId(value, 0);
        if (value2 == 0) {
            android.content.res.TypedArray typedArray4 = this.mWrapped;
            return typedArray4.getColorStateList(value);
        }
        android.content.Context context = this.mContext;
        android.content.res.ColorStateList colorStateList = androidx.appcompat.content.res.AppCompatResources.getColorStateList(context, value2);
        if (colorStateList == null) {
            android.content.res.TypedArray typedArray5 = this.mWrapped;
            return typedArray5.getColorStateList(value);
        }
        return colorStateList;
    }

    public float getDimension(int value, float value2) {
        android.content.res.TypedArray typedArray = this.mWrapped;
        return typedArray.getDimension(value, value2);
    }

    public int getDimensionPixelOffset(int value, int value2) {
        android.content.res.TypedArray typedArray = this.mWrapped;
        return typedArray.getDimensionPixelOffset(value, value2);
    }

    public int getDimensionPixelSize(int value, int value2) {
        android.content.res.TypedArray typedArray = this.mWrapped;
        return typedArray.getDimensionPixelSize(value, value2);
    }

    public android.graphics.drawable.Drawable getDrawable(int value) {
        android.content.res.TypedArray typedArray = this.mWrapped;
        boolean flag = typedArray.hasValue(value);
        if (!flag) {
            android.content.res.TypedArray typedArray2 = this.mWrapped;
            return typedArray2.getDrawable(value);
        }
        android.content.res.TypedArray typedArray3 = this.mWrapped;
        int value2 = typedArray3.getResourceId(value, 0);
        if (value2 == 0) {
            android.content.res.TypedArray typedArray4 = this.mWrapped;
            return typedArray4.getDrawable(value);
        }
        android.content.Context context = this.mContext;
        return androidx.appcompat.content.res.AppCompatResources.getDrawable(context, value2);
    }

    public android.graphics.drawable.Drawable getDrawableIfKnown(int value) {
        android.content.res.TypedArray typedArray = this.mWrapped;
        boolean flag = typedArray.hasValue(value);
        if (!flag) {
            return null;
        }
        android.content.res.TypedArray typedArray2 = this.mWrapped;
        int value2 = typedArray2.getResourceId(value, 0);
        if (value2 == 0) {
            return null;
        }
        androidx.appcompat.widget.AppCompatDrawableManager appCompatDrawableManager = androidx.appcompat.widget.AppCompatDrawableManager.get();
        android.content.Context context = this.mContext;
        return appCompatDrawableManager.getDrawable(context, value2, true);
    }

    public float getFloat(int value, float value2) {
        android.content.res.TypedArray typedArray = this.mWrapped;
        return typedArray.getFloat(value, value2);
    }

    public android.graphics.Typeface getFont(int value, int value2, androidx.core.content.res.ResourcesCompat$FontCallback fontCallback) {
        android.content.res.TypedArray typedArray = this.mWrapped;
        int value3 = typedArray.getResourceId(value, 0);
        if (value3 != 0) {
            android.util.TypedValue typedValue = this.mTypedValue;
            if (typedValue != null) {
                android.content.Context context = this.mContext;
                android.util.TypedValue typedValue2 = this.mTypedValue;
                return androidx.core.content.res.ResourcesCompat.getFont(context, value3, typedValue2, value2, fontCallback);
            }
            android.util.TypedValue typedValue3 = new android.util.TypedValue();
            this.mTypedValue = typedValue3;
            android.content.Context context2 = this.mContext;
            android.util.TypedValue typedValue4 = this.mTypedValue;
            return androidx.core.content.res.ResourcesCompat.getFont(context2, value3, typedValue4, value2, fontCallback);
        }
        return null;
    }

    public float getFraction(int value, int value2, int value3, float value4) {
        android.content.res.TypedArray typedArray = this.mWrapped;
        return typedArray.getFraction(value, value2, value3, value4);
    }

    public int getIndex(int value) {
        android.content.res.TypedArray typedArray = this.mWrapped;
        return typedArray.getIndex(value);
    }

    public int getIndexCount() {
        android.content.res.TypedArray typedArray = this.mWrapped;
        return typedArray.getIndexCount();
    }

    public int getInt(int value, int value2) {
        android.content.res.TypedArray typedArray = this.mWrapped;
        return typedArray.getInt(value, value2);
    }

    public int getInteger(int value, int value2) {
        android.content.res.TypedArray typedArray = this.mWrapped;
        return typedArray.getInteger(value, value2);
    }

    public int getLayoutDimension(int value, int value2) {
        android.content.res.TypedArray typedArray = this.mWrapped;
        return typedArray.getLayoutDimension(value, value2);
    }

    public int getLayoutDimension(int value, String text) {
        android.content.res.TypedArray typedArray = this.mWrapped;
        return typedArray.getLayoutDimension(value, text);
    }

    public String getNonResourceString(int value) {
        android.content.res.TypedArray typedArray = this.mWrapped;
        return typedArray.getNonResourceString(value);
    }

    public String getPositionDescription() {
        android.content.res.TypedArray typedArray = this.mWrapped;
        return typedArray.getPositionDescription();
    }

    public int getResourceId(int value, int value2) {
        android.content.res.TypedArray typedArray = this.mWrapped;
        return typedArray.getResourceId(value, value2);
    }

    public android.content.res.Resources getResources() {
        android.content.res.TypedArray typedArray = this.mWrapped;
        return typedArray.getResources();
    }

    public String getString(int value) {
        android.content.res.TypedArray typedArray = this.mWrapped;
        return typedArray.getString(value);
    }

    public CharSequence getText(int value) {
        android.content.res.TypedArray typedArray = this.mWrapped;
        return typedArray.getText(value);
    }

    public CharSequence[] getTextArray(int value) {
        android.content.res.TypedArray typedArray = this.mWrapped;
        return typedArray.getTextArray(value);
    }

    public int getType(int value) {
        android.content.res.TypedArray typedArray = this.mWrapped;
        return androidx.appcompat.widget.TintTypedArray$Api21Impl.getType(typedArray, value);
    }

    public boolean getValue(int value, android.util.TypedValue typedValue) {
        android.content.res.TypedArray typedArray = this.mWrapped;
        return typedArray.getValue(value, typedValue);
    }

    public android.content.res.TypedArray getWrappedTypeArray() {
        return this.mWrapped;
    }

    public boolean hasValue(int value) {
        android.content.res.TypedArray typedArray = this.mWrapped;
        return typedArray.hasValue(value);
    }

    public int length() {
        android.content.res.TypedArray typedArray = this.mWrapped;
        return typedArray.length();
    }

    public android.util.TypedValue peekValue(int value) {
        android.content.res.TypedArray typedArray = this.mWrapped;
        return typedArray.peekValue(value);
    }

    public void recycle() {
        android.content.res.TypedArray typedArray = this.mWrapped;
        typedArray.recycle();
    }
}
