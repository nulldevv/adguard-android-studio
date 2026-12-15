package lowered.com.airbnb.lottie;

/** RenderMode.java (com.airbnb.lottie.P) */
public final class RenderMode {
    /** [Lcom/airbnb/lottie/P; */
    public static Object[] $VALUES;
    /** Lcom/airbnb/lottie/P; */
    public static Object AUTOMATIC;
    /** Lcom/airbnb/lottie/P; */
    public static Object HARDWARE;
    /** Lcom/airbnb/lottie/P; */
    public static Object SOFTWARE;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i2 = 0, i3 = 0, i4 = 0;
        o0 = api.com.airbnb.lottie.RenderMode.$allocate();
        o1 = "AUTOMATIC";
        i2 = 0;
        o2 = null;
        ((api.com.airbnb.lottie.RenderMode) o0).$init(o1, i2);
        api.com.airbnb.lottie.RenderMode.AUTOMATIC = o0;
        o1 = api.com.airbnb.lottie.RenderMode.$allocate();
        o2 = "HARDWARE";
        i3 = 1;
        ((api.com.airbnb.lottie.RenderMode) o1).$init(o2, i3);
        api.com.airbnb.lottie.RenderMode.HARDWARE = o1;
        o2 = api.com.airbnb.lottie.RenderMode.$allocate();
        o3 = "SOFTWARE";
        i4 = 2;
        ((api.com.airbnb.lottie.RenderMode) o2).$init(o3, i4);
        api.com.airbnb.lottie.RenderMode.SOFTWARE = o2;
        o0 = new api.com.airbnb.lottie.RenderMode[] {(api.com.airbnb.lottie.RenderMode) o0, (api.com.airbnb.lottie.RenderMode) o1, (api.com.airbnb.lottie.RenderMode) o2};
        api.com.airbnb.lottie.RenderMode.$VALUES = o0;
        return;
    }

    /** <init>(Ljava/lang/String;I)V */
    public static void initialize(Object self, Object arg1, int arg2) throws Throwable {
        ((api.java.lang.Enum) self).$init(arg1, arg2);
        return;
    }

    /** valueOf(Ljava/lang/String;)Lcom/airbnb/lottie/P; */
    public static Object valueOf(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.com.airbnb.lottie.RenderMode.class;
        arg1 = api.java.lang.Enum.valueOf(o0, arg1);
        arg1 = bridge.Runtime.cast(arg1, api.com.airbnb.lottie.RenderMode.class);
        return arg1;
    }

    /** values()[Lcom/airbnb/lottie/P; */
    public static Object values() throws Throwable {
        Object o0 = null;
        o0 = api.com.airbnb.lottie.RenderMode.$VALUES;
        o0 = ((api.arrays.api_com_airbnb_lottie_P$1) o0).$clone();
        o0 = bridge.Runtime.cast(o0, api.com.airbnb.lottie.RenderMode[].class);
        return o0;
    }

    /** useSoftwareRendering(IZI)Z */
    public static int useSoftwareRendering(Object self, int arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.airbnb.lottie.RenderMode$a.a;
                    i1 = ((api.java.lang.Enum) self).ordinal();
                    i0 = ((int[]) o0)[i1];
                    i1 = 0;
                    o1 = null;
                    i2 = 1;
                    if (i0 == i2) { block = 11; continue; }
                case 1:
                    i3 = 2;
                    if (i0 == i3) { block = 10; continue; }
                case 2:
                    if (arg2 == 0) { block = 5; continue; }
                case 3:
                    arg2 = 28;
                    if (arg1 >= arg2) { block = 5; continue; }
                case 4:
                    return i2;
                case 5:
                    arg2 = 4;
                    if (arg3 <= arg2) { block = 7; continue; }
                case 6:
                    return i2;
                case 7:
                    arg2 = 25;
                    if (arg1 > arg2) { block = 9; continue; }
                case 8:
                    i1 = i2;
                case 9:
                    return i1;
                case 10:
                    return i2;
                case 11:
                    return i1;
            }
        }
    }
}
