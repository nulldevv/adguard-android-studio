package lowered.io.sentry.android.replay.util;

/** Nodes.kt (io.sentry.android.replay.util.n) */
public final class Nodes$n {
    /** Landroidx/compose/ui/graphics/Color; */
    public Object color;
    public boolean hasFillModifier;

    /** <init>(Landroidx/compose/ui/graphics/Color;Z)V */
    public static void initialize(Object self, Object arg1, int arg2) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.io.sentry.android.replay.util.Nodes$n) self).color = arg1;
        ((api.io.sentry.android.replay.util.Nodes$n) self).hasFillModifier = arg2;
        return;
    }

    /** <init>(Landroidx/compose/ui/graphics/Color;ZLkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1, int arg2, Object arg3) throws Throwable {
        ((api.io.sentry.android.replay.util.Nodes$n) self).$init(arg1, arg2);
        return;
    }

    /** a()Landroidx/compose/ui/graphics/Color; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.android.replay.util.Nodes$n) self).color;
        return o0;
    }

    /** b()Z */
    public static int b(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.io.sentry.android.replay.util.Nodes$n) self).hasFillModifier;
        return i0;
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object other) throws Throwable {
        Object o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    if (self != other) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    i1 = (other instanceof api.io.sentry.android.replay.util.Nodes$n ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    return i2;
                case 4:
                    other = bridge.Runtime.cast(other, api.io.sentry.android.replay.util.Nodes$n.class);
                    o1 = ((api.io.sentry.android.replay.util.Nodes$n) self).color;
                    o3 = ((api.io.sentry.android.replay.util.Nodes$n) other).color;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 6; continue; }
                case 5:
                    return i2;
                case 6:
                    i1 = ((api.io.sentry.android.replay.util.Nodes$n) self).hasFillModifier;
                    iA1 = ((api.io.sentry.android.replay.util.Nodes$n) other).hasFillModifier;
                    if (i1 == iA1) { block = 8; continue; }
                case 7:
                    return i2;
                case 8:
                    return i0;
            }
        }
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.android.replay.util.Nodes$n) self).color;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    block = 3; continue;
                case 2:
                    l0 = ((api.androidx.compose.ui.graphics.Color) o0).unbox$u002dimpl();
                    i0 = api.androidx.compose.ui.graphics.Color.hashCode$u002dimpl(l0);
                case 3:
                    i0 = i0 * 31;
                    i1 = ((api.io.sentry.android.replay.util.Nodes$n) self).hasFillModifier;
                    if (i1 == 0) { block = 5; continue; }
                case 4:
                    i1 = 1;
                case 5:
                    i0 = i0 + i1;
                    return i0;
            }
        }
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = "TextAttributes(color=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ((api.io.sentry.android.replay.util.Nodes$n) self).color;
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        o1 = ", hasFillModifier=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        i1 = ((api.io.sentry.android.replay.util.Nodes$n) self).hasFillModifier;
        ((api.java.lang.StringBuilder) o0).append$2(i1);
        i1 = 41;
        ((api.java.lang.StringBuilder) o0).append$3(i1);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        return o0;
    }
}
