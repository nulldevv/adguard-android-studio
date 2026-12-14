package androidx.core.content.res;

/** TypedArrayUtils.java */
public class TypedArrayUtils {
    private static final String NAMESPACE = "http://schemas.android.com/apk/res/android";

    private TypedArrayUtils() {}

    public static int getAttr(android.content.Context context, int value, int value2) {
        android.util.TypedValue typedValue = new android.util.TypedValue();
        android.content.res.Resources.Theme theme = context.getTheme();
        theme.resolveAttribute(value, typedValue, true);
        int value3 = typedValue.resourceId;
        if (value3 == 0) {
            return value2;
        }
        return value;
    }

    public static boolean getBoolean(android.content.res.TypedArray typedArray, int value, int value2, boolean flag) {
        boolean flag2 = typedArray.getBoolean(value2, flag);
        return typedArray.getBoolean(value, flag2);
    }

    public static android.graphics.drawable.Drawable getDrawable(android.content.res.TypedArray typedArray, int value, int value2) {
        android.graphics.drawable.Drawable drawable = typedArray.getDrawable(value);
        if (drawable != null) {
            return drawable;
        }
        return typedArray.getDrawable(value2);
    }

    public static int getInt(android.content.res.TypedArray typedArray, int value, int value2, int value3) {
        int value4 = typedArray.getInt(value2, value3);
        return typedArray.getInt(value, value4);
    }

    public static boolean getNamedBoolean(android.content.res.TypedArray typedArray, org.xmlpull.v1.XmlPullParser xmlPullParser, String text, int value, boolean flag) {
        boolean flag2 = androidx.core.content.res.TypedArrayUtils.hasAttribute(xmlPullParser, text);
        if (flag2) {
            return typedArray.getBoolean(value, flag);
        }
        return flag;
    }

    public static int getNamedColor(android.content.res.TypedArray typedArray, org.xmlpull.v1.XmlPullParser xmlPullParser, String text, int value, int value2) {
        boolean flag = androidx.core.content.res.TypedArrayUtils.hasAttribute(xmlPullParser, text);
        if (flag) {
            return typedArray.getColor(value, value2);
        }
        return value2;
    }

    public static android.content.res.ColorStateList getNamedColorStateList(android.content.res.TypedArray typedArray, org.xmlpull.v1.XmlPullParser xmlPullParser, android.content.res.Resources.Theme theme, String text, int value) {
        boolean flag = androidx.core.content.res.TypedArrayUtils.hasAttribute(xmlPullParser, text);
        if (!flag) {
            return null;
        }
        android.util.TypedValue typedValue = new android.util.TypedValue();
        typedArray.getValue(value, typedValue);
        int value2 = typedValue.type;
        if (value2 == 2) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Failed to resolve attribute at index ");
            stringBuilder.append(value);
            stringBuilder.append(": ");
            stringBuilder.append((Object) typedValue);
            String text2 = stringBuilder.toString();
            UnsupportedOperationException unsupportedOperationException = new UnsupportedOperationException(text2);
            throw unsupportedOperationException;
        }
        if (value2 < 28) {
            android.content.res.Resources resources = typedArray.getResources();
            int value3 = typedArray.getResourceId(value, 0);
            return androidx.core.content.res.ColorStateListInflaterCompat.inflate(resources, value3, theme);
        }
        if (value2 > 31) {
            android.content.res.Resources resources2 = typedArray.getResources();
            int value4 = typedArray.getResourceId(value, 0);
            return androidx.core.content.res.ColorStateListInflaterCompat.inflate(resources2, value4, theme);
        }
        return androidx.core.content.res.TypedArrayUtils.getNamedColorStateListFromInt(typedValue);
    }

    private static android.content.res.ColorStateList getNamedColorStateListFromInt(android.util.TypedValue typedValue) {
        int value = typedValue.data;
        return android.content.res.ColorStateList.valueOf(value);
    }

    public static androidx.core.content.res.ComplexColorCompat getNamedComplexColor(android.content.res.TypedArray typedArray, org.xmlpull.v1.XmlPullParser xmlPullParser, android.content.res.Resources.Theme theme, String text, int value, int value2) {
        boolean flag = androidx.core.content.res.TypedArrayUtils.hasAttribute(xmlPullParser, text);
        if (!flag) {
            return androidx.core.content.res.ComplexColorCompat.from(value2);
        }
        android.util.TypedValue typedValue = new android.util.TypedValue();
        typedArray.getValue(value, typedValue);
        int value3 = typedValue.type;
        if (value3 < 28) {
            android.content.res.Resources resources = typedArray.getResources();
            int value4 = typedArray.getResourceId(value, 0);
            androidx.core.content.res.ComplexColorCompat complexColorCompat = androidx.core.content.res.ComplexColorCompat.inflate(resources, value4, theme);
            if (complexColorCompat == null) {
                return androidx.core.content.res.ComplexColorCompat.from(value2);
            }
            return complexColorCompat;
        }
        if (value3 > 31) {
            android.content.res.Resources resources2 = typedArray.getResources();
            int value5 = typedArray.getResourceId(value, 0);
            androidx.core.content.res.ComplexColorCompat complexColorCompat2 = androidx.core.content.res.ComplexColorCompat.inflate(resources2, value5, theme);
            if (complexColorCompat2 == null) {
                return androidx.core.content.res.ComplexColorCompat.from(value2);
            }
            return complexColorCompat2;
        }
        int value6 = typedValue.data;
        return androidx.core.content.res.ComplexColorCompat.from(value6);
    }

    public static float getNamedFloat(android.content.res.TypedArray typedArray, org.xmlpull.v1.XmlPullParser xmlPullParser, String text, int value, float value2) {
        boolean flag = androidx.core.content.res.TypedArrayUtils.hasAttribute(xmlPullParser, text);
        if (flag) {
            return typedArray.getFloat(value, value2);
        }
        return value2;
    }

    public static int getNamedInt(android.content.res.TypedArray typedArray, org.xmlpull.v1.XmlPullParser xmlPullParser, String text, int value, int value2) {
        boolean flag = androidx.core.content.res.TypedArrayUtils.hasAttribute(xmlPullParser, text);
        if (flag) {
            return typedArray.getInt(value, value2);
        }
        return value2;
    }

    public static int getNamedResourceId(android.content.res.TypedArray typedArray, org.xmlpull.v1.XmlPullParser xmlPullParser, String text, int value, int value2) {
        boolean flag = androidx.core.content.res.TypedArrayUtils.hasAttribute(xmlPullParser, text);
        if (flag) {
            return typedArray.getResourceId(value, value2);
        }
        return value2;
    }

    public static String getNamedString(android.content.res.TypedArray typedArray, org.xmlpull.v1.XmlPullParser xmlPullParser, String text, int value) {
        boolean flag = androidx.core.content.res.TypedArrayUtils.hasAttribute(xmlPullParser, text);
        if (flag) {
            return typedArray.getString(value);
        }
        return null;
    }

    public static int getResourceId(android.content.res.TypedArray typedArray, int value, int value2, int value3) {
        int value4 = typedArray.getResourceId(value2, value3);
        return typedArray.getResourceId(value, value4);
    }

    public static String getString(android.content.res.TypedArray typedArray, int value, int value2) {
        String text = typedArray.getString(value);
        if (text != null) {
            return text;
        }
        return typedArray.getString(value2);
    }

    public static CharSequence getText(android.content.res.TypedArray typedArray, int value, int value2) {
        CharSequence charSequence = typedArray.getText(value);
        if (charSequence != null) {
            return charSequence;
        }
        return typedArray.getText(value2);
    }

    public static CharSequence[] getTextArray(android.content.res.TypedArray typedArray, int value, int value2) {
        CharSequence[] array = typedArray.getTextArray(value);
        if (array != null) {
            return array;
        }
        return typedArray.getTextArray(value2);
    }

    public static boolean hasAttribute(org.xmlpull.v1.XmlPullParser xmlPullParser, String text) {
        String text2 = xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", text);
        if (text2 == null) {
            return false;
        }
        return true;
    }

    public static android.content.res.TypedArray obtainAttributes(android.content.res.Resources resources, android.content.res.Resources.Theme theme, android.util.AttributeSet attributeSet, int[] array) {
        if (theme != null) {
            return theme.obtainStyledAttributes(attributeSet, array, 0, 0);
        }
        return resources.obtainAttributes(attributeSet, array);
    }

    public static android.util.TypedValue peekNamedValue(android.content.res.TypedArray typedArray, org.xmlpull.v1.XmlPullParser xmlPullParser, String text, int value) {
        boolean flag = androidx.core.content.res.TypedArrayUtils.hasAttribute(xmlPullParser, text);
        if (flag) {
            return typedArray.peekValue(value);
        }
        return null;
    }
}
