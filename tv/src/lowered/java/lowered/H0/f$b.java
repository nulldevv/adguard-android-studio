package lowered.H0;

/** H0.f$b */
public final class f$b {
    /** [I */
    public static int[] a;
    /** [I */
    public static int[] b;
    /** [I */
    public static int[] c;
    /** [I */
    public static int[] d;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.F0.e.values();
                    i0 = java.lang.reflect.Array.getLength(o0);
                    o0 = new int[i0];
                    i1 = 1;
                case 1:
                    try {
                        o2 = api.F0.e.Expired;
                        i2 = ((api.java.lang.Enum) o2).ordinal();
                        ((int[]) o0)[i2] = i1;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 2:
                    i2 = 2;
                case 3:
                    try {
                        o3 = api.F0.e.Trial;
                        i3 = ((api.java.lang.Enum) o3).ordinal();
                        ((int[]) o0)[i3] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 4:
                    i3 = 3;
                case 5:
                    try {
                        o4 = api.F0.e.Premium;
                        i4 = ((api.java.lang.Enum) o4).ordinal();
                        ((int[]) o0)[i4] = i3;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 6:
                    i4 = 4;
                case 7:
                    try {
                        o5 = api.F0.e.Free;
                        i5 = ((api.java.lang.Enum) o5).ordinal();
                        ((int[]) o0)[i5] = i4;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 8:
                    i5 = 5;
                case 9:
                    try {
                        o6 = api.F0.e.Error;
                        i6 = ((api.java.lang.Enum) o6).ordinal();
                        ((int[]) o0)[i6] = i5;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 10:
                    api.H0.f$b.a = o0;
                    o0 = api.F0.c.values();
                    i0 = java.lang.reflect.Array.getLength(o0);
                    o0 = new int[i0];
                case 11:
                    try {
                        o6 = api.F0.c.Blocked;
                        i6 = ((api.java.lang.Enum) o6).ordinal();
                        ((int[]) o0)[i6] = i1;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 12:
                    try {
                        o6 = api.F0.c.NotExists;
                        i6 = ((api.java.lang.Enum) o6).ordinal();
                        ((int[]) o0)[i6] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 13:
                    try {
                        o6 = api.F0.c.Expired;
                        i6 = ((api.java.lang.Enum) o6).ordinal();
                        ((int[]) o0)[i6] = i3;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 14:
                    try {
                        o6 = api.F0.c.MaxComputersExceed;
                        i6 = ((api.java.lang.Enum) o6).ordinal();
                        ((int[]) o0)[i6] = i4;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 15; continue;
                    }
                case 15:
                    try {
                        o6 = api.F0.c.Valid;
                        i6 = ((api.java.lang.Enum) o6).ordinal();
                        ((int[]) o0)[i6] = i5;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 16; continue;
                    }
                case 16:
                    api.H0.f$b.b = o0;
                    o0 = api.F0.d.values();
                    i0 = java.lang.reflect.Array.getLength(o0);
                    o0 = new int[i0];
                case 17:
                    try {
                        o6 = api.F0.d.Personal;
                        i6 = ((api.java.lang.Enum) o6).ordinal();
                        ((int[]) o0)[i6] = i1;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 18; continue;
                    }
                case 18:
                    try {
                        o6 = api.F0.d.Family;
                        i6 = ((api.java.lang.Enum) o6).ordinal();
                        ((int[]) o0)[i6] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 19; continue;
                    }
                case 19:
                    try {
                        o6 = api.F0.d.Standard;
                        i6 = ((api.java.lang.Enum) o6).ordinal();
                        ((int[]) o0)[i6] = i3;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 20; continue;
                    }
                case 20:
                    try {
                        o3 = api.F0.d.Beta;
                        i3 = ((api.java.lang.Enum) o3).ordinal();
                        ((int[]) o0)[i3] = i4;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 21; continue;
                    }
                case 21:
                    try {
                        o3 = api.F0.d.Bonus;
                        i3 = ((api.java.lang.Enum) o3).ordinal();
                        ((int[]) o0)[i3] = i5;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 22; continue;
                    }
                case 22:
                    api.H0.f$b.c = o0;
                    o0 = api.F0.g$b.values();
                    i0 = java.lang.reflect.Array.getLength(o0);
                    o0 = new int[i0];
                case 23:
                    try {
                        o3 = api.F0.g$b.Monthly;
                        i3 = ((api.java.lang.Enum) o3).ordinal();
                        ((int[]) o0)[i3] = i1;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 24; continue;
                    }
                case 24:
                    try {
                        o1 = api.F0.g$b.Yearly;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 25; continue;
                    }
                case 25:
                    api.H0.f$b.d = o0;
                    return;
            }
        }
    }
}
