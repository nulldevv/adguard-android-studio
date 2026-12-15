package lowered.C6;

/** BallonOverlayAnimation.kt (C6.a) */
public final class BallonOverlayAnimation {
    /** [LC6/a; */
    public static Object[] $VALUES;
    /** LC6/a; */
    public static Object FADE;
    /** LC6/a; */
    public static Object NONE;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0, i3 = 0;
        o0 = api.C6.BallonOverlayAnimation.$allocate();
        o1 = "NONE";
        i2 = 0;
        o2 = null;
        ((api.C6.BallonOverlayAnimation) o0).$init(o1, i2);
        api.C6.BallonOverlayAnimation.NONE = o0;
        o1 = api.C6.BallonOverlayAnimation.$allocate();
        o2 = "FADE";
        i3 = 1;
        ((api.C6.BallonOverlayAnimation) o1).$init(o2, i3);
        api.C6.BallonOverlayAnimation.FADE = o1;
        o0 = new api.C6.BallonOverlayAnimation[] {(api.C6.BallonOverlayAnimation) o0, (api.C6.BallonOverlayAnimation) o1};
        api.C6.BallonOverlayAnimation.$VALUES = o0;
        return;
    }

    /** <init>(Ljava/lang/String;I)V */
    public static void initialize(Object self, Object arg1, int arg2) throws Throwable {
        ((api.java.lang.Enum) self).$init(arg1, arg2);
        return;
    }

    /** valueOf(Ljava/lang/String;)LC6/a; */
    public static Object valueOf(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.C6.BallonOverlayAnimation.class;
        arg1 = api.java.lang.Enum.valueOf(o0, arg1);
        arg1 = bridge.Runtime.cast(arg1, api.C6.BallonOverlayAnimation.class);
        return arg1;
    }

    /** values()[LC6/a; */
    public static Object values() throws Throwable {
        Object o0 = null;
        o0 = api.C6.BallonOverlayAnimation.$VALUES;
        o0 = ((api.arrays.api_C6_a$1) o0).$clone();
        o0 = bridge.Runtime.cast(o0, api.C6.BallonOverlayAnimation[].class);
        return o0;
    }
}
