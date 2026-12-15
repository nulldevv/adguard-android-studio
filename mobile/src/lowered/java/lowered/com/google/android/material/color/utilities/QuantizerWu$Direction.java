package lowered.com.google.android.material.color.utilities;

/** QuantizerWu.java (com.google.android.material.color.utilities.QuantizerWu$Direction) */
public final class QuantizerWu$Direction {
    /** [Lcom/google/android/material/color/utilities/QuantizerWu$Direction; */
    public static Object[] $VALUES;
    /** Lcom/google/android/material/color/utilities/QuantizerWu$Direction; */
    public static Object BLUE;
    /** Lcom/google/android/material/color/utilities/QuantizerWu$Direction; */
    public static Object GREEN;
    /** Lcom/google/android/material/color/utilities/QuantizerWu$Direction; */
    public static Object RED;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i2 = 0, i3 = 0, i4 = 0;
        o0 = api.com.google.android.material.color.utilities.QuantizerWu$Direction.$allocate();
        o1 = "RED";
        i2 = 0;
        o2 = null;
        ((api.com.google.android.material.color.utilities.QuantizerWu$Direction) o0).$init(o1, i2);
        api.com.google.android.material.color.utilities.QuantizerWu$Direction.RED = o0;
        o1 = api.com.google.android.material.color.utilities.QuantizerWu$Direction.$allocate();
        o2 = "GREEN";
        i3 = 1;
        ((api.com.google.android.material.color.utilities.QuantizerWu$Direction) o1).$init(o2, i3);
        api.com.google.android.material.color.utilities.QuantizerWu$Direction.GREEN = o1;
        o2 = api.com.google.android.material.color.utilities.QuantizerWu$Direction.$allocate();
        o3 = "BLUE";
        i4 = 2;
        ((api.com.google.android.material.color.utilities.QuantizerWu$Direction) o2).$init(o3, i4);
        api.com.google.android.material.color.utilities.QuantizerWu$Direction.BLUE = o2;
        o0 = new api.com.google.android.material.color.utilities.QuantizerWu$Direction[] {(api.com.google.android.material.color.utilities.QuantizerWu$Direction) o0, (api.com.google.android.material.color.utilities.QuantizerWu$Direction) o1, (api.com.google.android.material.color.utilities.QuantizerWu$Direction) o2};
        api.com.google.android.material.color.utilities.QuantizerWu$Direction.$VALUES = o0;
        return;
    }

    /** <init>(Ljava/lang/String;I)V */
    public static void initialize(Object self, Object arg1, int arg2) throws Throwable {
        ((api.java.lang.Enum) self).$init(arg1, arg2);
        return;
    }

    /** valueOf(Ljava/lang/String;)Lcom/google/android/material/color/utilities/QuantizerWu$Direction; */
    public static Object valueOf(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.com.google.android.material.color.utilities.QuantizerWu$Direction.class;
        arg1 = api.java.lang.Enum.valueOf(o0, arg1);
        arg1 = bridge.Runtime.cast(arg1, api.com.google.android.material.color.utilities.QuantizerWu$Direction.class);
        return arg1;
    }

    /** values()[Lcom/google/android/material/color/utilities/QuantizerWu$Direction; */
    public static Object values() throws Throwable {
        Object o0 = null;
        o0 = api.com.google.android.material.color.utilities.QuantizerWu$Direction.$VALUES;
        o0 = ((api.arrays.api_com_google_android_material_color_utilities_QuantizerWu$Direction$1) o0).$clone();
        o0 = bridge.Runtime.cast(o0, api.com.google.android.material.color.utilities.QuantizerWu$Direction[].class);
        return o0;
    }
}
