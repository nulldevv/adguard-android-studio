package lowered.f2;

/** TabFragment.kt (f2.L$h) */
public final class TabFragment$h {
    /** [I */
    public static int[] a;
    /** [I */
    public static int[] b;
    /** [I */
    public static int[] c;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.f2.TabFragment$g.values();
                    i0 = java.lang.reflect.Array.getLength(o0);
                    o0 = new int[i0];
                    i1 = 1;
                case 1:
                    try {
                        o2 = api.f2.TabFragment$g.InProgress;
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
                        o3 = api.f2.TabFragment$g.Normal;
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
                        o4 = api.f2.TabFragment$g.SearchWithoutSuggestions;
                        i4 = ((api.java.lang.Enum) o4).ordinal();
                        ((int[]) o0)[i4] = i3;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 6:
                    try {
                        o4 = api.f2.TabFragment$g.SearchWithSuggestions;
                        i4 = ((api.java.lang.Enum) o4).ordinal();
                        i5 = 4;
                        ((int[]) o0)[i4] = i5;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 7:
                    api.f2.TabFragment$h.a = o0;
                    o0 = api.f2.BrowserSearchClearableFragment$a.values();
                    i0 = java.lang.reflect.Array.getLength(o0);
                    o0 = new int[i0];
                case 8:
                    try {
                        o4 = api.f2.BrowserSearchClearableFragment$a.Immediately;
                        i4 = ((api.java.lang.Enum) o4).ordinal();
                        ((int[]) o0)[i4] = i1;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 9:
                    try {
                        o4 = api.f2.BrowserSearchClearableFragment$a.EmptySearch;
                        i4 = ((api.java.lang.Enum) o4).ordinal();
                        ((int[]) o0)[i4] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 10:
                    api.f2.TabFragment$h.b = o0;
                    o0 = api.f2.TabFragment$f.values();
                    i0 = java.lang.reflect.Array.getLength(o0);
                    o0 = new int[i0];
                case 11:
                    try {
                        o4 = api.f2.TabFragment$f.Secure;
                        i4 = ((api.java.lang.Enum) o4).ordinal();
                        ((int[]) o0)[i4] = i1;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 12:
                    try {
                        o1 = api.f2.TabFragment$f.NotSecure;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 13:
                    try {
                        o1 = api.f2.TabFragment$f.NotAvailable;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        ((int[]) o0)[i1] = i3;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 14:
                    api.f2.TabFragment$h.c = o0;
                    return;
            }
        }
    }
}
