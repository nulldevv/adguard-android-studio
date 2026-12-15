package lowered.l5;

/** SwitchState.kt (l5.f$f) */
public final class SwitchState$f {
    /** Ll5/f$f; */
    public static Object a;
    public static boolean isChecked;
    /** Ll5/a; */
    public static Object compositionSlot;
    public static boolean isAnimated;
    public static boolean suppressesListener;
    /** Ll5/g; */
    public static Object talkbackSlot;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = api.l5.SwitchState$f.$allocate();
        ((api.l5.SwitchState$f) o0).$init();
        api.l5.SwitchState$f.a = o0;
        o0 = api.l5.CompositionSlot.Pause;
        api.l5.SwitchState$f.compositionSlot = o0;
        i0 = 1;
        api.l5.SwitchState$f.isAnimated = i0;
        api.l5.SwitchState$f.suppressesListener = i0;
        o0 = api.l5.TalkbackSlot.Paused;
        api.l5.SwitchState$f.talkbackSlot = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a()Ll5/g; */
    public static Object getTalkbackSlot(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.l5.SwitchState$f.talkbackSlot;
        return o0;
    }

    /** b()Ll5/a; */
    public static Object getCompositionSlot(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.l5.SwitchState$f.compositionSlot;
        return o0;
    }

    /** c()Ll5/f; */
    public static Object c(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.l5.SwitchState$a.a(self);
        return o0;
    }

    /** d()Z */
    public static int getSuppressesListener(Object self) throws Throwable {
        int i0 = 0;
        i0 = api.l5.SwitchState$f.suppressesListener;
        return i0;
    }

    /** e()Z */
    public static int isAnimated(Object self) throws Throwable {
        int i0 = 0;
        i0 = api.l5.SwitchState$f.isAnimated;
        return i0;
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object other) throws Throwable {
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    if (self != other) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    iA1 = (other instanceof api.l5.SwitchState$f ? 1 : 0);
                    if (iA1 != 0) { block = 4; continue; }
                case 3:
                    iA1 = 0;
                    other = null;
                    return iA1;
                case 4:
                    return i0;
            }
        }
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        int i0 = 0;
        i0 = 0x571ba900;
        return i0;
    }

    /** isChecked()Z */
    public static int isChecked(Object self) throws Throwable {
        int i0 = 0;
        i0 = api.l5.SwitchState$f.isChecked;
        return i0;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null;
        o0 = "PausedAnimated";
        return o0;
    }
}
