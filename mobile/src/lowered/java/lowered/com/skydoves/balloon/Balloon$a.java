package lowered.com.skydoves.balloon;

/** Balloon.kt (com.skydoves.balloon.Balloon$a) */
public final class Balloon$a {
    /** [Lcom/skydoves/balloon/Balloon$a; */
    public static Object[] $VALUES;
    /** Lcom/skydoves/balloon/Balloon$a; */
    public static Object Dismissed;
    /** Lcom/skydoves/balloon/Balloon$a; */
    public static Object ReadyToShow;
    /** Lcom/skydoves/balloon/Balloon$a; */
    public static Object Shown;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i2 = 0, i3 = 0, i4 = 0;
        o0 = api.com.skydoves.balloon.Balloon$a.$allocate();
        o1 = "ReadyToShow";
        i2 = 0;
        o2 = null;
        ((api.com.skydoves.balloon.Balloon$a) o0).$init(o1, i2);
        api.com.skydoves.balloon.Balloon$a.ReadyToShow = o0;
        o1 = api.com.skydoves.balloon.Balloon$a.$allocate();
        o2 = "Shown";
        i3 = 1;
        ((api.com.skydoves.balloon.Balloon$a) o1).$init(o2, i3);
        api.com.skydoves.balloon.Balloon$a.Shown = o1;
        o2 = api.com.skydoves.balloon.Balloon$a.$allocate();
        o3 = "Dismissed";
        i4 = 2;
        ((api.com.skydoves.balloon.Balloon$a) o2).$init(o3, i4);
        api.com.skydoves.balloon.Balloon$a.Dismissed = o2;
        o0 = new api.com.skydoves.balloon.Balloon$a[] {(api.com.skydoves.balloon.Balloon$a) o0, (api.com.skydoves.balloon.Balloon$a) o1, (api.com.skydoves.balloon.Balloon$a) o2};
        api.com.skydoves.balloon.Balloon$a.$VALUES = o0;
        return;
    }

    /** <init>(Ljava/lang/String;I)V */
    public static void initialize(Object self, Object arg1, int arg2) throws Throwable {
        ((api.java.lang.Enum) self).$init(arg1, arg2);
        return;
    }

    /** valueOf(Ljava/lang/String;)Lcom/skydoves/balloon/Balloon$a; */
    public static Object valueOf(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.com.skydoves.balloon.Balloon$a.class;
        arg1 = api.java.lang.Enum.valueOf(o0, arg1);
        arg1 = bridge.Runtime.cast(arg1, api.com.skydoves.balloon.Balloon$a.class);
        return arg1;
    }

    /** values()[Lcom/skydoves/balloon/Balloon$a; */
    public static Object values() throws Throwable {
        Object o0 = null;
        o0 = api.com.skydoves.balloon.Balloon$a.$VALUES;
        o0 = ((api.arrays.api_com_skydoves_balloon_Balloon$a$1) o0).$clone();
        o0 = bridge.Runtime.cast(o0, api.com.skydoves.balloon.Balloon$a[].class);
        return o0;
    }
}
