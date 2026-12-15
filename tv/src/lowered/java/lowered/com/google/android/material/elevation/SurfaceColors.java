package lowered.com.google.android.material.elevation;

/** SurfaceColors.java (com.google.android.material.elevation.SurfaceColors) */
public final class SurfaceColors {
    /** [Lcom/google/android/material/elevation/SurfaceColors; */
    public static Object[] $VALUES;
    /** Lcom/google/android/material/elevation/SurfaceColors; */
    public static Object SURFACE_0;
    /** Lcom/google/android/material/elevation/SurfaceColors; */
    public static Object SURFACE_1;
    /** Lcom/google/android/material/elevation/SurfaceColors; */
    public static Object SURFACE_2;
    /** Lcom/google/android/material/elevation/SurfaceColors; */
    public static Object SURFACE_3;
    /** Lcom/google/android/material/elevation/SurfaceColors; */
    public static Object SURFACE_4;
    /** Lcom/google/android/material/elevation/SurfaceColors; */
    public static Object SURFACE_5;
    public int elevationResId;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        o0 = api.com.google.android.material.elevation.SurfaceColors.$allocate();
        i1 = 0;
        o1 = null;
        i2 = api.com.google.android.material.R$dimen.m3_sys_elevation_level0;
        o3 = "SURFACE_0";
        ((api.com.google.android.material.elevation.SurfaceColors) o0).$init(o3, i1, i2);
        api.com.google.android.material.elevation.SurfaceColors.SURFACE_0 = o0;
        o1 = api.com.google.android.material.elevation.SurfaceColors.$allocate();
        i2 = 1;
        i3 = api.com.google.android.material.R$dimen.m3_sys_elevation_level1;
        o4 = "SURFACE_1";
        ((api.com.google.android.material.elevation.SurfaceColors) o1).$init(o4, i2, i3);
        api.com.google.android.material.elevation.SurfaceColors.SURFACE_1 = o1;
        o2 = api.com.google.android.material.elevation.SurfaceColors.$allocate();
        i3 = 2;
        i4 = api.com.google.android.material.R$dimen.m3_sys_elevation_level2;
        o5 = "SURFACE_2";
        ((api.com.google.android.material.elevation.SurfaceColors) o2).$init(o5, i3, i4);
        api.com.google.android.material.elevation.SurfaceColors.SURFACE_2 = o2;
        o3 = api.com.google.android.material.elevation.SurfaceColors.$allocate();
        i4 = 3;
        i5 = api.com.google.android.material.R$dimen.m3_sys_elevation_level3;
        o6 = "SURFACE_3";
        ((api.com.google.android.material.elevation.SurfaceColors) o3).$init(o6, i4, i5);
        api.com.google.android.material.elevation.SurfaceColors.SURFACE_3 = o3;
        o4 = api.com.google.android.material.elevation.SurfaceColors.$allocate();
        i5 = 4;
        i6 = api.com.google.android.material.R$dimen.m3_sys_elevation_level4;
        o7 = "SURFACE_4";
        ((api.com.google.android.material.elevation.SurfaceColors) o4).$init(o7, i5, i6);
        api.com.google.android.material.elevation.SurfaceColors.SURFACE_4 = o4;
        o5 = api.com.google.android.material.elevation.SurfaceColors.$allocate();
        i6 = 5;
        i7 = api.com.google.android.material.R$dimen.m3_sys_elevation_level5;
        o8 = "SURFACE_5";
        ((api.com.google.android.material.elevation.SurfaceColors) o5).$init(o8, i6, i7);
        api.com.google.android.material.elevation.SurfaceColors.SURFACE_5 = o5;
        o0 = new api.com.google.android.material.elevation.SurfaceColors[] {(api.com.google.android.material.elevation.SurfaceColors) o0, (api.com.google.android.material.elevation.SurfaceColors) o1, (api.com.google.android.material.elevation.SurfaceColors) o2, (api.com.google.android.material.elevation.SurfaceColors) o3, (api.com.google.android.material.elevation.SurfaceColors) o4, (api.com.google.android.material.elevation.SurfaceColors) o5};
        api.com.google.android.material.elevation.SurfaceColors.$VALUES = o0;
        return;
    }

    /** <init>(Ljava/lang/String;II)V */
    public static void initialize(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        ((api.java.lang.Enum) self).$init(arg1, arg2);
        ((api.com.google.android.material.elevation.SurfaceColors) self).elevationResId = arg3;
        return;
    }

    /** getColorForElevation(Landroid/content/Context;F)I */
    public static int getColorForElevation(Object arg1, float arg2) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg2);
        Object o0 = null, o2 = null;
        int i1 = 0, i2 = 0, iA0 = 0;
        o0 = api.com.google.android.material.elevation.ElevationOverlayProvider.$allocate();
        ((api.com.google.android.material.elevation.ElevationOverlayProvider) o0).$init(arg1);
        i1 = api.com.google.android.material.R$attr.colorSurface;
        i2 = 0;
        o2 = null;
        iA0 = api.com.google.android.material.color.MaterialColors.getColor(arg1, i1, i2);
        iA0 = ((api.com.google.android.material.elevation.ElevationOverlayProvider) o0).compositeOverlay(iA0, Float.intBitsToFloat(bits1));
        return iA0;
    }

    /** valueOf(Ljava/lang/String;)Lcom/google/android/material/elevation/SurfaceColors; */
    public static Object valueOf(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.com.google.android.material.elevation.SurfaceColors.class;
        arg1 = api.java.lang.Enum.valueOf(o0, arg1);
        arg1 = bridge.Runtime.cast(arg1, api.com.google.android.material.elevation.SurfaceColors.class);
        return arg1;
    }

    /** values()[Lcom/google/android/material/elevation/SurfaceColors; */
    public static Object values() throws Throwable {
        Object o0 = null;
        o0 = api.com.google.android.material.elevation.SurfaceColors.$VALUES;
        o0 = ((api.arrays.api_com_google_android_material_elevation_SurfaceColors$1) o0).$clone();
        o0 = bridge.Runtime.cast(o0, api.com.google.android.material.elevation.SurfaceColors[].class);
        return o0;
    }

    /** getColor(Landroid/content/Context;)I */
    public static int getColor(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        o0 = ((api.android.content.Context) arg1).getResources();
        i1 = ((api.com.google.android.material.elevation.SurfaceColors) self).elevationResId;
        i0 = Float.floatToRawIntBits(((api.android.content.res.Resources) o0).getDimension(i1));
        iA1 = api.com.google.android.material.elevation.SurfaceColors.getColorForElevation(arg1, Float.intBitsToFloat(i0));
        return iA1;
    }
}
