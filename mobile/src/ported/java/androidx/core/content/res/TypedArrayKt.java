package androidx.core.content.res;

/** TypedArray.kt */
public final class TypedArrayKt {
    private TypedArrayKt() {}

    private static final void checkAttribute(android.content.res.TypedArray typedArray, int value) {
        boolean flag = typedArray.hasValue(value);
        if (!flag) {
            IllegalArgumentException illegalArgumentException = new IllegalArgumentException("Attribute not defined in set.");
            throw illegalArgumentException;
        }
    }

    public static final boolean getBooleanOrThrow(android.content.res.TypedArray typedArray, int value) {
        androidx.core.content.res.TypedArrayKt.checkAttribute(typedArray, value);
        return typedArray.getBoolean(value, false);
    }

    public static final int getColorOrThrow(android.content.res.TypedArray typedArray, int value) {
        androidx.core.content.res.TypedArrayKt.checkAttribute(typedArray, value);
        return typedArray.getColor(value, 0);
    }

    public static final android.content.res.ColorStateList getColorStateListOrThrow(android.content.res.TypedArray typedArray, int value) {
        androidx.core.content.res.TypedArrayKt.checkAttribute(typedArray, value);
        android.content.res.ColorStateList colorStateList = typedArray.getColorStateList(value);
        if (colorStateList == null) {
            String text = "Attribute value was not a color or color state list.".toString();
            IllegalStateException illegalStateException = new IllegalStateException(text);
            throw illegalStateException;
        }
        return colorStateList;
    }

    public static final float getDimensionOrThrow(android.content.res.TypedArray typedArray, int value) {
        androidx.core.content.res.TypedArrayKt.checkAttribute(typedArray, value);
        return typedArray.getDimension(value, 0.0f);
    }

    public static final int getDimensionPixelOffsetOrThrow(android.content.res.TypedArray typedArray, int value) {
        androidx.core.content.res.TypedArrayKt.checkAttribute(typedArray, value);
        return typedArray.getDimensionPixelOffset(value, 0);
    }

    public static final int getDimensionPixelSizeOrThrow(android.content.res.TypedArray typedArray, int value) {
        androidx.core.content.res.TypedArrayKt.checkAttribute(typedArray, value);
        return typedArray.getDimensionPixelSize(value, 0);
    }

    public static final android.graphics.drawable.Drawable getDrawableOrThrow(android.content.res.TypedArray typedArray, int value) {
        androidx.core.content.res.TypedArrayKt.checkAttribute(typedArray, value);
        android.graphics.drawable.Drawable drawable = typedArray.getDrawable(value);
        kotlin.jvm.internal.p.d((Object) drawable);
        return drawable;
    }

    public static final float getFloatOrThrow(android.content.res.TypedArray typedArray, int value) {
        androidx.core.content.res.TypedArrayKt.checkAttribute(typedArray, value);
        return typedArray.getFloat(value, 0.0f);
    }

    public static final android.graphics.Typeface getFontOrThrow(android.content.res.TypedArray typedArray, int value) {
        androidx.core.content.res.TypedArrayKt.checkAttribute(typedArray, value);
        return androidx.core.content.res.TypedArrayApi26ImplKt.getFont(typedArray, value);
    }

    public static final int getIntOrThrow(android.content.res.TypedArray typedArray, int value) {
        androidx.core.content.res.TypedArrayKt.checkAttribute(typedArray, value);
        return typedArray.getInt(value, 0);
    }

    public static final int getIntegerOrThrow(android.content.res.TypedArray typedArray, int value) {
        androidx.core.content.res.TypedArrayKt.checkAttribute(typedArray, value);
        return typedArray.getInteger(value, 0);
    }

    public static final int getResourceIdOrThrow(android.content.res.TypedArray typedArray, int value) {
        androidx.core.content.res.TypedArrayKt.checkAttribute(typedArray, value);
        return typedArray.getResourceId(value, 0);
    }

    public static final String getStringOrThrow(android.content.res.TypedArray typedArray, int value) {
        androidx.core.content.res.TypedArrayKt.checkAttribute(typedArray, value);
        String text = typedArray.getString(value);
        if (text == null) {
            String text2 = "Attribute value could not be coerced to String.".toString();
            IllegalStateException illegalStateException = new IllegalStateException(text2);
            throw illegalStateException;
        }
        return text;
    }

    public static final CharSequence[] getTextArrayOrThrow(android.content.res.TypedArray typedArray, int value) {
        androidx.core.content.res.TypedArrayKt.checkAttribute(typedArray, value);
        return typedArray.getTextArray(value);
    }

    public static final CharSequence getTextOrThrow(android.content.res.TypedArray typedArray, int value) {
        androidx.core.content.res.TypedArrayKt.checkAttribute(typedArray, value);
        CharSequence charSequence = typedArray.getText(value);
        if (charSequence == null) {
            String text = "Attribute value could not be coerced to CharSequence.".toString();
            IllegalStateException illegalStateException = new IllegalStateException(text);
            throw illegalStateException;
        }
        return charSequence;
    }

    public static final Object use(android.content.res.TypedArray typedArray, kotlin.jvm.functions.Function1 function1) {
        Object object = function1.invoke((Object) typedArray);
        typedArray.recycle();
        return object;
    }
}
