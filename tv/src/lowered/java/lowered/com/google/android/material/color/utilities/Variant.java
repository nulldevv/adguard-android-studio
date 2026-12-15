package lowered.com.google.android.material.color.utilities;

/** Variant.java (com.google.android.material.color.utilities.Variant) */
public final class Variant {
    /** [Lcom/google/android/material/color/utilities/Variant; */
    public static Object[] $VALUES;
    /** Lcom/google/android/material/color/utilities/Variant; */
    public static Object CONTENT;
    /** Lcom/google/android/material/color/utilities/Variant; */
    public static Object EXPRESSIVE;
    /** Lcom/google/android/material/color/utilities/Variant; */
    public static Object FIDELITY;
    /** Lcom/google/android/material/color/utilities/Variant; */
    public static Object MONOCHROME;
    /** Lcom/google/android/material/color/utilities/Variant; */
    public static Object NEUTRAL;
    /** Lcom/google/android/material/color/utilities/Variant; */
    public static Object TONAL_SPOT;
    /** Lcom/google/android/material/color/utilities/Variant; */
    public static Object VIBRANT;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0;
        o0 = api.com.google.android.material.color.utilities.Variant.$allocate();
        o1 = "MONOCHROME";
        i2 = 0;
        o2 = null;
        ((api.com.google.android.material.color.utilities.Variant) o0).$init(o1, i2);
        api.com.google.android.material.color.utilities.Variant.MONOCHROME = o0;
        o1 = api.com.google.android.material.color.utilities.Variant.$allocate();
        o2 = "NEUTRAL";
        i3 = 1;
        ((api.com.google.android.material.color.utilities.Variant) o1).$init(o2, i3);
        api.com.google.android.material.color.utilities.Variant.NEUTRAL = o1;
        o2 = api.com.google.android.material.color.utilities.Variant.$allocate();
        o3 = "TONAL_SPOT";
        i4 = 2;
        ((api.com.google.android.material.color.utilities.Variant) o2).$init(o3, i4);
        api.com.google.android.material.color.utilities.Variant.TONAL_SPOT = o2;
        o3 = api.com.google.android.material.color.utilities.Variant.$allocate();
        o4 = "VIBRANT";
        i5 = 3;
        ((api.com.google.android.material.color.utilities.Variant) o3).$init(o4, i5);
        api.com.google.android.material.color.utilities.Variant.VIBRANT = o3;
        o4 = api.com.google.android.material.color.utilities.Variant.$allocate();
        o5 = "EXPRESSIVE";
        i6 = 4;
        ((api.com.google.android.material.color.utilities.Variant) o4).$init(o5, i6);
        api.com.google.android.material.color.utilities.Variant.EXPRESSIVE = o4;
        o5 = api.com.google.android.material.color.utilities.Variant.$allocate();
        o6 = "FIDELITY";
        i7 = 5;
        ((api.com.google.android.material.color.utilities.Variant) o5).$init(o6, i7);
        api.com.google.android.material.color.utilities.Variant.FIDELITY = o5;
        o6 = api.com.google.android.material.color.utilities.Variant.$allocate();
        o7 = "CONTENT";
        i8 = 6;
        ((api.com.google.android.material.color.utilities.Variant) o6).$init(o7, i8);
        api.com.google.android.material.color.utilities.Variant.CONTENT = o6;
        o0 = new api.com.google.android.material.color.utilities.Variant[] {(api.com.google.android.material.color.utilities.Variant) o0, (api.com.google.android.material.color.utilities.Variant) o1, (api.com.google.android.material.color.utilities.Variant) o2, (api.com.google.android.material.color.utilities.Variant) o3, (api.com.google.android.material.color.utilities.Variant) o4, (api.com.google.android.material.color.utilities.Variant) o5, (api.com.google.android.material.color.utilities.Variant) o6};
        api.com.google.android.material.color.utilities.Variant.$VALUES = o0;
        return;
    }

    /** <init>(Ljava/lang/String;I)V */
    public static void initialize(Object self, Object arg1, int arg2) throws Throwable {
        ((api.java.lang.Enum) self).$init(arg1, arg2);
        return;
    }

    /** valueOf(Ljava/lang/String;)Lcom/google/android/material/color/utilities/Variant; */
    public static Object valueOf(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.com.google.android.material.color.utilities.Variant.class;
        arg1 = api.java.lang.Enum.valueOf(o0, arg1);
        arg1 = bridge.Runtime.cast(arg1, api.com.google.android.material.color.utilities.Variant.class);
        return arg1;
    }

    /** values()[Lcom/google/android/material/color/utilities/Variant; */
    public static Object values() throws Throwable {
        Object o0 = null;
        o0 = api.com.google.android.material.color.utilities.Variant.$VALUES;
        o0 = ((api.arrays.api_com_google_android_material_color_utilities_Variant$1) o0).$clone();
        o0 = bridge.Runtime.cast(o0, api.com.google.android.material.color.utilities.Variant[].class);
        return o0;
    }
}
