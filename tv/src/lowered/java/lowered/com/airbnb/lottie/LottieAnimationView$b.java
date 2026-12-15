package lowered.com.airbnb.lottie;

/** LottieAnimationView.java (com.airbnb.lottie.LottieAnimationView$b) */
public final class LottieAnimationView$b {
    /** [Lcom/airbnb/lottie/LottieAnimationView$b; */
    public static Object[] $VALUES;
    /** Lcom/airbnb/lottie/LottieAnimationView$b; */
    public static Object PLAY_OPTION;
    /** Lcom/airbnb/lottie/LottieAnimationView$b; */
    public static Object SET_ANIMATION;
    /** Lcom/airbnb/lottie/LottieAnimationView$b; */
    public static Object SET_IMAGE_ASSETS;
    /** Lcom/airbnb/lottie/LottieAnimationView$b; */
    public static Object SET_PROGRESS;
    /** Lcom/airbnb/lottie/LottieAnimationView$b; */
    public static Object SET_REPEAT_COUNT;
    /** Lcom/airbnb/lottie/LottieAnimationView$b; */
    public static Object SET_REPEAT_MODE;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        o0 = api.com.airbnb.lottie.LottieAnimationView$b.$allocate();
        o1 = "SET_ANIMATION";
        i2 = 0;
        o2 = null;
        ((api.com.airbnb.lottie.LottieAnimationView$b) o0).$init(o1, i2);
        api.com.airbnb.lottie.LottieAnimationView$b.SET_ANIMATION = o0;
        o1 = api.com.airbnb.lottie.LottieAnimationView$b.$allocate();
        o2 = "SET_PROGRESS";
        i3 = 1;
        ((api.com.airbnb.lottie.LottieAnimationView$b) o1).$init(o2, i3);
        api.com.airbnb.lottie.LottieAnimationView$b.SET_PROGRESS = o1;
        o2 = api.com.airbnb.lottie.LottieAnimationView$b.$allocate();
        o3 = "SET_REPEAT_MODE";
        i4 = 2;
        ((api.com.airbnb.lottie.LottieAnimationView$b) o2).$init(o3, i4);
        api.com.airbnb.lottie.LottieAnimationView$b.SET_REPEAT_MODE = o2;
        o3 = api.com.airbnb.lottie.LottieAnimationView$b.$allocate();
        o4 = "SET_REPEAT_COUNT";
        i5 = 3;
        ((api.com.airbnb.lottie.LottieAnimationView$b) o3).$init(o4, i5);
        api.com.airbnb.lottie.LottieAnimationView$b.SET_REPEAT_COUNT = o3;
        o4 = api.com.airbnb.lottie.LottieAnimationView$b.$allocate();
        o5 = "SET_IMAGE_ASSETS";
        i6 = 4;
        ((api.com.airbnb.lottie.LottieAnimationView$b) o4).$init(o5, i6);
        api.com.airbnb.lottie.LottieAnimationView$b.SET_IMAGE_ASSETS = o4;
        o5 = api.com.airbnb.lottie.LottieAnimationView$b.$allocate();
        o6 = "PLAY_OPTION";
        i7 = 5;
        ((api.com.airbnb.lottie.LottieAnimationView$b) o5).$init(o6, i7);
        api.com.airbnb.lottie.LottieAnimationView$b.PLAY_OPTION = o5;
        o0 = new api.com.airbnb.lottie.LottieAnimationView$b[] {(api.com.airbnb.lottie.LottieAnimationView$b) o0, (api.com.airbnb.lottie.LottieAnimationView$b) o1, (api.com.airbnb.lottie.LottieAnimationView$b) o2, (api.com.airbnb.lottie.LottieAnimationView$b) o3, (api.com.airbnb.lottie.LottieAnimationView$b) o4, (api.com.airbnb.lottie.LottieAnimationView$b) o5};
        api.com.airbnb.lottie.LottieAnimationView$b.$VALUES = o0;
        return;
    }

    /** <init>(Ljava/lang/String;I)V */
    public static void initialize(Object self, Object arg1, int arg2) throws Throwable {
        ((api.java.lang.Enum) self).$init(arg1, arg2);
        return;
    }

    /** valueOf(Ljava/lang/String;)Lcom/airbnb/lottie/LottieAnimationView$b; */
    public static Object valueOf(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.com.airbnb.lottie.LottieAnimationView$b.class;
        arg1 = api.java.lang.Enum.valueOf(o0, arg1);
        arg1 = bridge.Runtime.cast(arg1, api.com.airbnb.lottie.LottieAnimationView$b.class);
        return arg1;
    }

    /** values()[Lcom/airbnb/lottie/LottieAnimationView$b; */
    public static Object values() throws Throwable {
        Object o0 = null;
        o0 = api.com.airbnb.lottie.LottieAnimationView$b.$VALUES;
        o0 = ((api.arrays.api_com_airbnb_lottie_LottieAnimationView$b$1) o0).$clone();
        o0 = bridge.Runtime.cast(o0, api.com.airbnb.lottie.LottieAnimationView$b[].class);
        return o0;
    }
}
