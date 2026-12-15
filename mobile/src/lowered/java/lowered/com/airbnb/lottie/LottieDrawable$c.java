package lowered.com.airbnb.lottie;

/** LottieDrawable.java (com.airbnb.lottie.D$c) */
public final class LottieDrawable$c {
    /** [Lcom/airbnb/lottie/D$c; */
    public static Object[] $VALUES;
    /** Lcom/airbnb/lottie/D$c; */
    public static Object NONE;
    /** Lcom/airbnb/lottie/D$c; */
    public static Object PLAY;
    /** Lcom/airbnb/lottie/D$c; */
    public static Object RESUME;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i2 = 0, i3 = 0, i4 = 0;
        o0 = api.com.airbnb.lottie.LottieDrawable$c.$allocate();
        o1 = "NONE";
        i2 = 0;
        o2 = null;
        ((api.com.airbnb.lottie.LottieDrawable$c) o0).$init(o1, i2);
        api.com.airbnb.lottie.LottieDrawable$c.NONE = o0;
        o1 = api.com.airbnb.lottie.LottieDrawable$c.$allocate();
        o2 = "PLAY";
        i3 = 1;
        ((api.com.airbnb.lottie.LottieDrawable$c) o1).$init(o2, i3);
        api.com.airbnb.lottie.LottieDrawable$c.PLAY = o1;
        o2 = api.com.airbnb.lottie.LottieDrawable$c.$allocate();
        o3 = "RESUME";
        i4 = 2;
        ((api.com.airbnb.lottie.LottieDrawable$c) o2).$init(o3, i4);
        api.com.airbnb.lottie.LottieDrawable$c.RESUME = o2;
        o0 = new api.com.airbnb.lottie.LottieDrawable$c[] {(api.com.airbnb.lottie.LottieDrawable$c) o0, (api.com.airbnb.lottie.LottieDrawable$c) o1, (api.com.airbnb.lottie.LottieDrawable$c) o2};
        api.com.airbnb.lottie.LottieDrawable$c.$VALUES = o0;
        return;
    }

    /** <init>(Ljava/lang/String;I)V */
    public static void initialize(Object self, Object arg1, int arg2) throws Throwable {
        ((api.java.lang.Enum) self).$init(arg1, arg2);
        return;
    }

    /** valueOf(Ljava/lang/String;)Lcom/airbnb/lottie/D$c; */
    public static Object valueOf(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.com.airbnb.lottie.LottieDrawable$c.class;
        arg1 = api.java.lang.Enum.valueOf(o0, arg1);
        arg1 = bridge.Runtime.cast(arg1, api.com.airbnb.lottie.LottieDrawable$c.class);
        return arg1;
    }

    /** values()[Lcom/airbnb/lottie/D$c; */
    public static Object values() throws Throwable {
        Object o0 = null;
        o0 = api.com.airbnb.lottie.LottieDrawable$c.$VALUES;
        o0 = ((api.arrays.api_com_airbnb_lottie_D$c$1) o0).$clone();
        o0 = bridge.Runtime.cast(o0, api.com.airbnb.lottie.LottieDrawable$c[].class);
        return o0;
    }
}
