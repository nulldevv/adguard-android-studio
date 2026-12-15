package lowered.z6;

/** BalloonAnimation.kt (z6.f) */
public final class BalloonAnimation {
    /** [Lz6/f; */
    public static Object[] $VALUES;
    /** Lz6/f; */
    public static Object CIRCULAR;
    /** Lz6/f; */
    public static Object ELASTIC;
    /** Lz6/f; */
    public static Object FADE;
    /** Lz6/f; */
    public static Object NONE;
    /** Lz6/f; */
    public static Object OVERSHOOT;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        o0 = api.z6.BalloonAnimation.$allocate();
        o1 = "NONE";
        i2 = 0;
        o2 = null;
        ((api.z6.BalloonAnimation) o0).$init(o1, i2);
        api.z6.BalloonAnimation.NONE = o0;
        o1 = api.z6.BalloonAnimation.$allocate();
        o2 = "ELASTIC";
        i3 = 1;
        ((api.z6.BalloonAnimation) o1).$init(o2, i3);
        api.z6.BalloonAnimation.ELASTIC = o1;
        o2 = api.z6.BalloonAnimation.$allocate();
        o3 = "FADE";
        i4 = 2;
        ((api.z6.BalloonAnimation) o2).$init(o3, i4);
        api.z6.BalloonAnimation.FADE = o2;
        o3 = api.z6.BalloonAnimation.$allocate();
        o4 = "CIRCULAR";
        i5 = 3;
        ((api.z6.BalloonAnimation) o3).$init(o4, i5);
        api.z6.BalloonAnimation.CIRCULAR = o3;
        o4 = api.z6.BalloonAnimation.$allocate();
        o5 = "OVERSHOOT";
        i6 = 4;
        ((api.z6.BalloonAnimation) o4).$init(o5, i6);
        api.z6.BalloonAnimation.OVERSHOOT = o4;
        o0 = new api.z6.BalloonAnimation[] {(api.z6.BalloonAnimation) o0, (api.z6.BalloonAnimation) o1, (api.z6.BalloonAnimation) o2, (api.z6.BalloonAnimation) o3, (api.z6.BalloonAnimation) o4};
        api.z6.BalloonAnimation.$VALUES = o0;
        return;
    }

    /** <init>(Ljava/lang/String;I)V */
    public static void initialize(Object self, Object arg1, int arg2) throws Throwable {
        ((api.java.lang.Enum) self).$init(arg1, arg2);
        return;
    }

    /** valueOf(Ljava/lang/String;)Lz6/f; */
    public static Object valueOf(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.z6.BalloonAnimation.class;
        arg1 = api.java.lang.Enum.valueOf(o0, arg1);
        arg1 = bridge.Runtime.cast(arg1, api.z6.BalloonAnimation.class);
        return arg1;
    }

    /** values()[Lz6/f; */
    public static Object values() throws Throwable {
        Object o0 = null;
        o0 = api.z6.BalloonAnimation.$VALUES;
        o0 = ((api.arrays.api_z6_f$1) o0).$clone();
        o0 = bridge.Runtime.cast(o0, api.z6.BalloonAnimation[].class);
        return o0;
    }
}
