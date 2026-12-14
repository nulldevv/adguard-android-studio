package lowered.v5;

/** v5.d$a */
public final class d$a {
    /** [I */
    public static int[] a;
    /** [I */
    public static int[] b;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.v5.d$c$a.values();
                    i0 = java.lang.reflect.Array.getLength(o0);
                    o0 = new int[i0];
                    api.v5.d$a.b = o0;
                    i1 = 1;
                case 1:
                    try {
                        o2 = api.v5.d$c$a.A;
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
                        o2 = api.v5.d$a.b;
                        o3 = api.v5.d$c$a.B;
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
                        o3 = api.v5.d$a.b;
                        o4 = api.v5.d$c$a.C;
                        i4 = ((api.java.lang.Enum) o4).ordinal();
                        ((int[]) o3)[i4] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 6:
                    o3 = api.v5.d$c$b.values();
                    i3 = java.lang.reflect.Array.getLength(o3);
                    o3 = new int[i3];
                    api.v5.d$a.a = o3;
                case 7:
                    try {
                        o4 = api.v5.d$c$b.A;
                        i4 = ((api.java.lang.Enum) o4).ordinal();
                        ((int[]) o3)[i4] = i1;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 8:
                    try {
                        o1 = api.v5.d$a.a;
                        o3 = api.v5.d$c$b.B;
                        i3 = ((api.java.lang.Enum) o3).ordinal();
                        ((int[]) o1)[i3] = i0;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 9:
                    try {
                        o0 = api.v5.d$a.a;
                        o1 = api.v5.d$c$b.C;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 10:
                    try {
                        o0 = api.v5.d$a.a;
                        o1 = api.v5.d$c$b.SHIFT;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 4;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 11:
                    return;
            }
        }
    }
}
