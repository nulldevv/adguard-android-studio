package lowered.u7;

/** u7.l$h */
public final class l$h {
    /** [I */
    public static int[] a;
    /** [I */
    public static int[] b;
    /** [I */
    public static int[] c;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.R6.E.values();
                    i0 = java.lang.reflect.Array.getLength(o0);
                    o0 = new int[i0];
                    api.u7.l$h.c = o0;
                    i1 = 1;
                case 1:
                    try {
                        o2 = api.R6.E.FINAL;
                        i2 = ((api.java.lang.Enum) o2).ordinal();
                        ((int[]) o0)[i2] = i1;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 2:
                    i0 = 2;
                case 3:
                    try {
                        o2 = api.u7.l$h.c;
                        o3 = api.R6.E.SEALED;
                        i3 = ((api.java.lang.Enum) o3).ordinal();
                        ((int[]) o2)[i3] = i0;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 4:
                    i2 = 3;
                case 5:
                    try {
                        o3 = api.u7.l$h.c;
                        o4 = api.R6.E.OPEN;
                        i4 = ((api.java.lang.Enum) o4).ordinal();
                        ((int[]) o3)[i4] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 6:
                    i3 = 4;
                case 7:
                    try {
                        o4 = api.u7.l$h.c;
                        o5 = api.R6.E.ABSTRACT;
                        i5 = ((api.java.lang.Enum) o5).ordinal();
                        ((int[]) o4)[i5] = i3;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 8:
                    o4 = api.u7.l$i$a.values();
                    i4 = java.lang.reflect.Array.getLength(o4);
                    o4 = new int[i4];
                    api.u7.l$h.b = o4;
                case 9:
                    try {
                        o5 = api.u7.l$i$a.OVERRIDABLE;
                        i5 = ((api.java.lang.Enum) o5).ordinal();
                        ((int[]) o4)[i5] = i1;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 10:
                    try {
                        o4 = api.u7.l$h.b;
                        o5 = api.u7.l$i$a.CONFLICT;
                        i5 = ((api.java.lang.Enum) o5).ordinal();
                        ((int[]) o4)[i5] = i0;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 11:
                    try {
                        o4 = api.u7.l$h.b;
                        o5 = api.u7.l$i$a.INCOMPATIBLE;
                        i5 = ((api.java.lang.Enum) o5).ordinal();
                        ((int[]) o4)[i5] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 12:
                    o4 = api.u7.g$b.values();
                    i4 = java.lang.reflect.Array.getLength(o4);
                    o4 = new int[i4];
                    api.u7.l$h.a = o4;
                case 13:
                    try {
                        o5 = api.u7.g$b.OVERRIDABLE;
                        i5 = ((api.java.lang.Enum) o5).ordinal();
                        ((int[]) o4)[i5] = i1;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 14:
                    try {
                        o1 = api.u7.l$h.a;
                        o4 = api.u7.g$b.CONFLICT;
                        i4 = ((api.java.lang.Enum) o4).ordinal();
                        ((int[]) o1)[i4] = i0;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 15; continue;
                    }
                case 15:
                    try {
                        o0 = api.u7.l$h.a;
                        o1 = api.u7.g$b.INCOMPATIBLE;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 16; continue;
                    }
                case 16:
                    try {
                        o0 = api.u7.l$h.a;
                        o1 = api.u7.g$b.UNKNOWN;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        ((int[]) o0)[i1] = i3;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 17; continue;
                    }
                case 17:
                    return;
            }
        }
    }
}
