package lowered.com.google.android.material.color.utilities;

/** TonePolarity.java (com.google.android.material.color.utilities.TonePolarity) */
public final class TonePolarity {
    /** [Lcom/google/android/material/color/utilities/TonePolarity; */
    public static Object[] $VALUES;
    /** Lcom/google/android/material/color/utilities/TonePolarity; */
    public static Object DARKER;
    /** Lcom/google/android/material/color/utilities/TonePolarity; */
    public static Object LIGHTER;
    /** Lcom/google/android/material/color/utilities/TonePolarity; */
    public static Object NO_PREFERENCE;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i2 = 0, i3 = 0, i4 = 0;
        o0 = api.com.google.android.material.color.utilities.TonePolarity.$allocate();
        o1 = "DARKER";
        i2 = 0;
        o2 = null;
        ((api.com.google.android.material.color.utilities.TonePolarity) o0).$init(o1, i2);
        api.com.google.android.material.color.utilities.TonePolarity.DARKER = o0;
        o1 = api.com.google.android.material.color.utilities.TonePolarity.$allocate();
        o2 = "LIGHTER";
        i3 = 1;
        ((api.com.google.android.material.color.utilities.TonePolarity) o1).$init(o2, i3);
        api.com.google.android.material.color.utilities.TonePolarity.LIGHTER = o1;
        o2 = api.com.google.android.material.color.utilities.TonePolarity.$allocate();
        o3 = "NO_PREFERENCE";
        i4 = 2;
        ((api.com.google.android.material.color.utilities.TonePolarity) o2).$init(o3, i4);
        api.com.google.android.material.color.utilities.TonePolarity.NO_PREFERENCE = o2;
        o0 = new api.com.google.android.material.color.utilities.TonePolarity[] {(api.com.google.android.material.color.utilities.TonePolarity) o0, (api.com.google.android.material.color.utilities.TonePolarity) o1, (api.com.google.android.material.color.utilities.TonePolarity) o2};
        api.com.google.android.material.color.utilities.TonePolarity.$VALUES = o0;
        return;
    }

    /** <init>(Ljava/lang/String;I)V */
    public static void initialize(Object self, Object arg1, int arg2) throws Throwable {
        ((api.java.lang.Enum) self).$init(arg1, arg2);
        return;
    }

    /** valueOf(Ljava/lang/String;)Lcom/google/android/material/color/utilities/TonePolarity; */
    public static Object valueOf(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.com.google.android.material.color.utilities.TonePolarity.class;
        arg1 = api.java.lang.Enum.valueOf(o0, arg1);
        arg1 = bridge.Runtime.cast(arg1, api.com.google.android.material.color.utilities.TonePolarity.class);
        return arg1;
    }

    /** values()[Lcom/google/android/material/color/utilities/TonePolarity; */
    public static Object values() throws Throwable {
        Object o0 = null;
        o0 = api.com.google.android.material.color.utilities.TonePolarity.$VALUES;
        o0 = ((api.arrays.api_com_google_android_material_color_utilities_TonePolarity$1) o0).$clone();
        o0 = bridge.Runtime.cast(o0, api.com.google.android.material.color.utilities.TonePolarity[].class);
        return o0;
    }
}
