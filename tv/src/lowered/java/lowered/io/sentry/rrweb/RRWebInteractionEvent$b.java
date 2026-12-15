package lowered.io.sentry.rrweb;

/** RRWebInteractionEvent.java (io.sentry.rrweb.e$b) */
public final class RRWebInteractionEvent$b {
    /** [Lio/sentry/rrweb/e$b; */
    public static Object[] $VALUES;
    /** Lio/sentry/rrweb/e$b; */
    public static Object Blur;
    /** Lio/sentry/rrweb/e$b; */
    public static Object Click;
    /** Lio/sentry/rrweb/e$b; */
    public static Object ContextMenu;
    /** Lio/sentry/rrweb/e$b; */
    public static Object DblClick;
    /** Lio/sentry/rrweb/e$b; */
    public static Object Focus;
    /** Lio/sentry/rrweb/e$b; */
    public static Object MouseDown;
    /** Lio/sentry/rrweb/e$b; */
    public static Object MouseUp;
    /** Lio/sentry/rrweb/e$b; */
    public static Object TouchCancel;
    /** Lio/sentry/rrweb/e$b; */
    public static Object TouchEnd;
    /** Lio/sentry/rrweb/e$b; */
    public static Object TouchMove_Departed;
    /** Lio/sentry/rrweb/e$b; */
    public static Object TouchStart;

    /** $values()[Lio/sentry/rrweb/e$b; */
    public static Object $values() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null;
        o0 = api.io.sentry.rrweb.RRWebInteractionEvent$b.MouseUp;
        o1 = api.io.sentry.rrweb.RRWebInteractionEvent$b.MouseDown;
        o2 = api.io.sentry.rrweb.RRWebInteractionEvent$b.Click;
        o3 = api.io.sentry.rrweb.RRWebInteractionEvent$b.ContextMenu;
        o4 = api.io.sentry.rrweb.RRWebInteractionEvent$b.DblClick;
        o5 = api.io.sentry.rrweb.RRWebInteractionEvent$b.Focus;
        o6 = api.io.sentry.rrweb.RRWebInteractionEvent$b.Blur;
        o7 = api.io.sentry.rrweb.RRWebInteractionEvent$b.TouchStart;
        o8 = api.io.sentry.rrweb.RRWebInteractionEvent$b.TouchMove_Departed;
        o9 = api.io.sentry.rrweb.RRWebInteractionEvent$b.TouchEnd;
        o10 = api.io.sentry.rrweb.RRWebInteractionEvent$b.TouchCancel;
        o0 = new api.io.sentry.rrweb.RRWebInteractionEvent$b[] {(api.io.sentry.rrweb.RRWebInteractionEvent$b) o0, (api.io.sentry.rrweb.RRWebInteractionEvent$b) o1, (api.io.sentry.rrweb.RRWebInteractionEvent$b) o2, (api.io.sentry.rrweb.RRWebInteractionEvent$b) o3, (api.io.sentry.rrweb.RRWebInteractionEvent$b) o4, (api.io.sentry.rrweb.RRWebInteractionEvent$b) o5, (api.io.sentry.rrweb.RRWebInteractionEvent$b) o6, (api.io.sentry.rrweb.RRWebInteractionEvent$b) o7, (api.io.sentry.rrweb.RRWebInteractionEvent$b) o8, (api.io.sentry.rrweb.RRWebInteractionEvent$b) o9, (api.io.sentry.rrweb.RRWebInteractionEvent$b) o10};
        return o0;
    }

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0;
        o0 = api.io.sentry.rrweb.RRWebInteractionEvent$b.$allocate();
        o1 = "MouseUp";
        i2 = 0;
        o2 = null;
        ((api.io.sentry.rrweb.RRWebInteractionEvent$b) o0).$init(o1, i2);
        api.io.sentry.rrweb.RRWebInteractionEvent$b.MouseUp = o0;
        o0 = api.io.sentry.rrweb.RRWebInteractionEvent$b.$allocate();
        o1 = "MouseDown";
        i2 = 1;
        ((api.io.sentry.rrweb.RRWebInteractionEvent$b) o0).$init(o1, i2);
        api.io.sentry.rrweb.RRWebInteractionEvent$b.MouseDown = o0;
        o0 = api.io.sentry.rrweb.RRWebInteractionEvent$b.$allocate();
        o1 = "Click";
        i2 = 2;
        ((api.io.sentry.rrweb.RRWebInteractionEvent$b) o0).$init(o1, i2);
        api.io.sentry.rrweb.RRWebInteractionEvent$b.Click = o0;
        o0 = api.io.sentry.rrweb.RRWebInteractionEvent$b.$allocate();
        o1 = "ContextMenu";
        i2 = 3;
        ((api.io.sentry.rrweb.RRWebInteractionEvent$b) o0).$init(o1, i2);
        api.io.sentry.rrweb.RRWebInteractionEvent$b.ContextMenu = o0;
        o0 = api.io.sentry.rrweb.RRWebInteractionEvent$b.$allocate();
        o1 = "DblClick";
        i2 = 4;
        ((api.io.sentry.rrweb.RRWebInteractionEvent$b) o0).$init(o1, i2);
        api.io.sentry.rrweb.RRWebInteractionEvent$b.DblClick = o0;
        o0 = api.io.sentry.rrweb.RRWebInteractionEvent$b.$allocate();
        o1 = "Focus";
        i2 = 5;
        ((api.io.sentry.rrweb.RRWebInteractionEvent$b) o0).$init(o1, i2);
        api.io.sentry.rrweb.RRWebInteractionEvent$b.Focus = o0;
        o0 = api.io.sentry.rrweb.RRWebInteractionEvent$b.$allocate();
        o1 = "Blur";
        i2 = 6;
        ((api.io.sentry.rrweb.RRWebInteractionEvent$b) o0).$init(o1, i2);
        api.io.sentry.rrweb.RRWebInteractionEvent$b.Blur = o0;
        o0 = api.io.sentry.rrweb.RRWebInteractionEvent$b.$allocate();
        o1 = "TouchStart";
        i2 = 7;
        ((api.io.sentry.rrweb.RRWebInteractionEvent$b) o0).$init(o1, i2);
        api.io.sentry.rrweb.RRWebInteractionEvent$b.TouchStart = o0;
        o0 = api.io.sentry.rrweb.RRWebInteractionEvent$b.$allocate();
        o1 = "TouchMove_Departed";
        i2 = 8;
        ((api.io.sentry.rrweb.RRWebInteractionEvent$b) o0).$init(o1, i2);
        api.io.sentry.rrweb.RRWebInteractionEvent$b.TouchMove_Departed = o0;
        o0 = api.io.sentry.rrweb.RRWebInteractionEvent$b.$allocate();
        o1 = "TouchEnd";
        i2 = 9;
        ((api.io.sentry.rrweb.RRWebInteractionEvent$b) o0).$init(o1, i2);
        api.io.sentry.rrweb.RRWebInteractionEvent$b.TouchEnd = o0;
        o0 = api.io.sentry.rrweb.RRWebInteractionEvent$b.$allocate();
        o1 = "TouchCancel";
        i2 = 10;
        ((api.io.sentry.rrweb.RRWebInteractionEvent$b) o0).$init(o1, i2);
        api.io.sentry.rrweb.RRWebInteractionEvent$b.TouchCancel = o0;
        o0 = api.io.sentry.rrweb.RRWebInteractionEvent$b.$values();
        api.io.sentry.rrweb.RRWebInteractionEvent$b.$VALUES = o0;
        return;
    }

    /** <init>(Ljava/lang/String;I)V */
    public static void initialize(Object self, Object arg1, int arg2) throws Throwable {
        ((api.java.lang.Enum) self).$init(arg1, arg2);
        return;
    }

    /** valueOf(Ljava/lang/String;)Lio/sentry/rrweb/e$b; */
    public static Object valueOf(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.io.sentry.rrweb.RRWebInteractionEvent$b.class;
        arg1 = api.java.lang.Enum.valueOf(o0, arg1);
        arg1 = bridge.Runtime.cast(arg1, api.io.sentry.rrweb.RRWebInteractionEvent$b.class);
        return arg1;
    }

    /** values()[Lio/sentry/rrweb/e$b; */
    public static Object values() throws Throwable {
        Object o0 = null;
        o0 = api.io.sentry.rrweb.RRWebInteractionEvent$b.$VALUES;
        o0 = ((api.arrays.api_io_sentry_rrweb_e$b$1) o0).$clone();
        o0 = bridge.Runtime.cast(o0, api.io.sentry.rrweb.RRWebInteractionEvent$b[].class);
        return o0;
    }

    /** serialize(Lio/sentry/N0;Lio/sentry/ILogger;)V */
    public static void serialize(Object self, Object arg1, Object arg2) throws Throwable {
        int iA2 = 0;
        long l0 = 0L;
        iA2 = ((api.java.lang.Enum) self).ordinal();
        l0 = (long) iA2;
        ((api.io.sentry.ObjectWriter) arg1).a(l0);
        return;
    }
}
