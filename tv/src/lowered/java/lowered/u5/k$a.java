package lowered.u5;

/** u5.k$a */
public final class k$a {
    /** [I */
    public static int[] a;
    /** [I */
    public static int[] b;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.u5.m.values();
                    i0 = java.lang.reflect.Array.getLength(o0);
                    o0 = new int[i0];
                    api.u5.k$a.b = o0;
                    i1 = 1;
                case 1:
                    try {
                        o2 = api.u5.m.FORCE_SQUARE;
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
                        o2 = api.u5.k$a.b;
                        o3 = api.u5.m.FORCE_RECTANGLE;
                        i3 = ((api.java.lang.Enum) o3).ordinal();
                        ((int[]) o2)[i3] = i0;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 4:
                    o2 = api.u5.k$d.values();
                    i2 = java.lang.reflect.Array.getLength(o2);
                    o2 = new int[i2];
                    api.u5.k$a.a = o2;
                case 5:
                    try {
                        o3 = api.u5.k$d.ASCII;
                        i3 = ((api.java.lang.Enum) o3).ordinal();
                        ((int[]) o2)[i3] = i1;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 6:
                    try {
                        o1 = api.u5.k$a.a;
                        o2 = api.u5.k$d.B256;
                        i2 = ((api.java.lang.Enum) o2).ordinal();
                        ((int[]) o1)[i2] = i0;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 7:
                    try {
                        o0 = api.u5.k$a.a;
                        o1 = api.u5.k$d.C40;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 3;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 8:
                    try {
                        o0 = api.u5.k$a.a;
                        o1 = api.u5.k$d.TEXT;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 4;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 9:
                    try {
                        o0 = api.u5.k$a.a;
                        o1 = api.u5.k$d.X12;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 5;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 10:
                    try {
                        o0 = api.u5.k$a.a;
                        o1 = api.u5.k$d.EDF;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 6;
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
