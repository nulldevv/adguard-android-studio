package lowered.androidx.appcompat.app;

/** LocaleOverlayHelper.java (androidx.appcompat.app.LocaleOverlayHelper) */
public final class LocaleOverlayHelper {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** combineLocales(Landroidx/core/os/LocaleListCompat;Landroidx/core/os/LocaleListCompat;)Landroidx/core/os/LocaleListCompat; */
    public static Object combineLocales(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0, i3 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.LinkedHashSet.$allocate();
                    ((api.java.util.LinkedHashSet) o0).$init();
                    i1 = 0;
                    o1 = null;
                case 1:
                    i2 = ((api.androidx.core.os.LocaleListCompat) arg1).size();
                    i3 = ((api.androidx.core.os.LocaleListCompat) arg2).size();
                    i2 = i2 + i3;
                    if (i1 >= i2) { block = 8; continue; }
                case 2:
                    i2 = ((api.androidx.core.os.LocaleListCompat) arg1).size();
                    if (i1 >= i2) { block = 4; continue; }
                case 3:
                    o2 = ((api.androidx.core.os.LocaleListCompat) arg1).get(i1);
                    block = 5; continue;
                case 4:
                    i2 = ((api.androidx.core.os.LocaleListCompat) arg1).size();
                    i2 = i1 - i2;
                    o2 = ((api.androidx.core.os.LocaleListCompat) arg2).get(i2);
                case 5:
                    if (o2 == null) { block = 7; continue; }
                case 6:
                    ((api.java.util.Set) o0).add(o2);
                case 7:
                    i1 = i1 + 1;
                    block = 1; continue;
                case 8:
                    iA0 = ((api.java.util.Set) o0).size();
                    arg1 = new api.java.util.Locale[iA0];
                    arg1 = ((api.java.util.Set) o0).toArray(arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.java.util.Locale[].class);
                    arg1 = api.androidx.core.os.LocaleListCompat.create(arg1);
                    return arg1;
            }
        }
    }

    /** combineLocalesIfOverlayExists(Landroid/os/LocaleList;Landroid/os/LocaleList;)Landroidx/core/os/LocaleListCompat; */
    public static Object combineLocalesIfOverlayExists(Object arg1, Object arg2) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 4; continue; }
                case 1:
                    i0 = ((api.android.os.LocaleList) arg1).isEmpty();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    arg1 = api.androidx.core.os.LocaleListCompat.wrap(arg1);
                    arg2 = api.androidx.core.os.LocaleListCompat.wrap(arg2);
                    arg1 = api.androidx.appcompat.app.LocaleOverlayHelper.combineLocales(arg1, arg2);
                    return arg1;
                case 4:
                    arg1 = api.androidx.core.os.LocaleListCompat.getEmptyLocaleList();
                    return arg1;
            }
        }
    }

    /** combineLocalesIfOverlayExists(Landroidx/core/os/LocaleListCompat;Landroidx/core/os/LocaleListCompat;)Landroidx/core/os/LocaleListCompat; */
    public static Object combineLocalesIfOverlayExists$2(Object arg1, Object arg2) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 4; continue; }
                case 1:
                    i0 = ((api.androidx.core.os.LocaleListCompat) arg1).isEmpty();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    arg1 = api.androidx.appcompat.app.LocaleOverlayHelper.combineLocales(arg1, arg2);
                    return arg1;
                case 4:
                    arg1 = api.androidx.core.os.LocaleListCompat.getEmptyLocaleList();
                    return arg1;
            }
        }
    }
}
