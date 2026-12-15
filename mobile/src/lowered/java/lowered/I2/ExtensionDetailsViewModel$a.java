package lowered.I2;

/** ExtensionDetailsViewModel.kt (I2.u$a) */
public final class ExtensionDetailsViewModel$a {
    /** LC/a; */
    public Object extension;
    public boolean fullFunctionalityAvailable;
    public boolean extensionsEnabled;
    /** LX4/a; */
    public Object colorStrategy;

    /** <init>(LC/a;ZZLX4/a;)V */
    public static void initialize(Object self, Object extension, int fullFunctionalityAvailable, int extensionsEnabled, Object colorStrategy) throws Throwable {
        Object o0 = null;
        o0 = "extension";
        api.kotlin.jvm.internal.Intrinsics.g(extension, o0);
        o0 = "colorStrategy";
        api.kotlin.jvm.internal.Intrinsics.g(colorStrategy, o0);
        ((api.java.lang.Object) self).$init();
        ((api.I2.ExtensionDetailsViewModel$a) self).extension = extension;
        ((api.I2.ExtensionDetailsViewModel$a) self).fullFunctionalityAvailable = fullFunctionalityAvailable;
        ((api.I2.ExtensionDetailsViewModel$a) self).extensionsEnabled = extensionsEnabled;
        ((api.I2.ExtensionDetailsViewModel$a) self).colorStrategy = colorStrategy;
        return;
    }

    /** a()LX4/a; */
    public static Object getColorStrategy(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.I2.ExtensionDetailsViewModel$a) self).colorStrategy;
        return o0;
    }

    /** b()LC/a; */
    public static Object getExtension(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.I2.ExtensionDetailsViewModel$a) self).extension;
        return o0;
    }

    /** c()Z */
    public static int getExtensionsEnabled(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.I2.ExtensionDetailsViewModel$a) self).extensionsEnabled;
        return i0;
    }

    /** d()Z */
    public static int getFullFunctionalityAvailable(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.I2.ExtensionDetailsViewModel$a) self).fullFunctionalityAvailable;
        return i0;
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object other) throws Throwable {
        Object o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    if (self != other) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    i1 = (other instanceof api.I2.ExtensionDetailsViewModel$a ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    return i2;
                case 4:
                    other = bridge.Runtime.cast(other, api.I2.ExtensionDetailsViewModel$a.class);
                    o1 = ((api.I2.ExtensionDetailsViewModel$a) self).extension;
                    o3 = ((api.I2.ExtensionDetailsViewModel$a) other).extension;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 6; continue; }
                case 5:
                    return i2;
                case 6:
                    i1 = ((api.I2.ExtensionDetailsViewModel$a) self).fullFunctionalityAvailable;
                    i3 = ((api.I2.ExtensionDetailsViewModel$a) other).fullFunctionalityAvailable;
                    if (i1 == i3) { block = 8; continue; }
                case 7:
                    return i2;
                case 8:
                    i1 = ((api.I2.ExtensionDetailsViewModel$a) self).extensionsEnabled;
                    i3 = ((api.I2.ExtensionDetailsViewModel$a) other).extensionsEnabled;
                    if (i1 == i3) { block = 10; continue; }
                case 9:
                    return i2;
                case 10:
                    o1 = ((api.I2.ExtensionDetailsViewModel$a) self).colorStrategy;
                    other = ((api.I2.ExtensionDetailsViewModel$a) other).colorStrategy;
                    if (o1 == other) { block = 12; continue; }
                case 11:
                    return i2;
                case 12:
                    return i0;
            }
        }
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        o0 = ((api.I2.ExtensionDetailsViewModel$a) self).extension;
        i0 = ((api.C.Extension) o0).$hashCode();
        i0 = i0 * 31;
        i1 = ((api.I2.ExtensionDetailsViewModel$a) self).fullFunctionalityAvailable;
        i1 = api.java.lang.Boolean.$hashCode(i1);
        i0 = i0 + i1;
        i0 = i0 * 31;
        i1 = ((api.I2.ExtensionDetailsViewModel$a) self).extensionsEnabled;
        i1 = api.java.lang.Boolean.$hashCode(i1);
        i0 = i0 + i1;
        i0 = i0 * 31;
        o1 = ((api.I2.ExtensionDetailsViewModel$a) self).colorStrategy;
        i1 = ((api.java.lang.Object) o1).$hashCode();
        i0 = i0 + i1;
        return i0;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0, i2 = 0;
        o0 = ((api.I2.ExtensionDetailsViewModel$a) self).extension;
        i1 = ((api.I2.ExtensionDetailsViewModel$a) self).fullFunctionalityAvailable;
        i2 = ((api.I2.ExtensionDetailsViewModel$a) self).extensionsEnabled;
        o3 = ((api.I2.ExtensionDetailsViewModel$a) self).colorStrategy;
        o4 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o4).$init();
        o5 = "Configuration(extension=";
        ((api.java.lang.StringBuilder) o4).append(o5);
        ((api.java.lang.StringBuilder) o4).append$2(o0);
        o0 = ", fullFunctionalityAvailable=";
        ((api.java.lang.StringBuilder) o4).append(o0);
        ((api.java.lang.StringBuilder) o4).append$2(i1);
        o0 = ", extensionsEnabled=";
        ((api.java.lang.StringBuilder) o4).append(o0);
        ((api.java.lang.StringBuilder) o4).append$2(i2);
        o0 = ", colorStrategy=";
        ((api.java.lang.StringBuilder) o4).append(o0);
        ((api.java.lang.StringBuilder) o4).append$2(o3);
        o0 = ")";
        ((api.java.lang.StringBuilder) o4).append(o0);
        o0 = ((api.java.lang.StringBuilder) o4).$toString();
        return o0;
    }
}
