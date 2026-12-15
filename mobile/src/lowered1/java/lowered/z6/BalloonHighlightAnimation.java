package lowered.z6;

/** BalloonHighlightAnimation.kt (z6.g) */
public final class BalloonHighlightAnimation {
    /** [Lz6/g; */
    public static Object[] $VALUES;
    /** Lz6/g; */
    public static Object HEARTBEAT;
    /** Lz6/g; */
    public static Object NONE;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0, i3 = 0;
        o0 = api.z6.BalloonHighlightAnimation.$allocate();
        o1 = "NONE";
        i2 = 0;
        o2 = null;
        ((api.z6.BalloonHighlightAnimation) o0).$init(o1, i2);
        api.z6.BalloonHighlightAnimation.NONE = o0;
        o1 = api.z6.BalloonHighlightAnimation.$allocate();
        o2 = "HEARTBEAT";
        i3 = 1;
        ((api.z6.BalloonHighlightAnimation) o1).$init(o2, i3);
        api.z6.BalloonHighlightAnimation.HEARTBEAT = o1;
        o0 = new api.z6.BalloonHighlightAnimation[] {(api.z6.BalloonHighlightAnimation) o0, (api.z6.BalloonHighlightAnimation) o1};
        api.z6.BalloonHighlightAnimation.$VALUES = o0;
        return;
    }

    /** <init>(Ljava/lang/String;I)V */
    public static void initialize(Object self, Object arg1, int arg2) throws Throwable {
        ((api.java.lang.Enum) self).$init(arg1, arg2);
        return;
    }

    /** valueOf(Ljava/lang/String;)Lz6/g; */
    public static Object valueOf(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.z6.BalloonHighlightAnimation.class;
        arg1 = api.java.lang.Enum.valueOf(o0, arg1);
        arg1 = bridge.Runtime.cast(arg1, api.z6.BalloonHighlightAnimation.class);
        return arg1;
    }

    /** values()[Lz6/g; */
    public static Object values() throws Throwable {
        Object o0 = null;
        o0 = api.z6.BalloonHighlightAnimation.$VALUES;
        o0 = ((api.arrays.api_z6_g$1) o0).$clone();
        o0 = bridge.Runtime.cast(o0, api.z6.BalloonHighlightAnimation[].class);
        return o0;
    }
}
