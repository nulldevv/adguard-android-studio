package lowered.w;

/** DeviceManager.kt (w.a) */
public final class DeviceManager {
    /** Lw/a$b; */
    public Object deviceBrand;
    /** Lw/a$a; */
    public Object androidVersion;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.java.lang.Object) self).$init();
                    o0 = api.android.os.Build.BRAND;
                    o1 = "BRAND";
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
                    o1 = api.java.util.Locale.ROOT;
                    o0 = ((api.java.lang.String) o0).toLowerCase(o1);
                    o1 = "toLowerCase(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
                    i1 = ((api.java.lang.String) o0).$hashCode();
                    switch (i1) {
                        case -1320380160: block = 36; continue;
                        case -1240244679: block = 33; continue;
                        case -1206476313: block = 30; continue;
                        case -934971466: block = 27; continue;
                        case -759499589: block = 24; continue;
                        case -151542385: block = 21; continue;
                        case 3418016: block = 18; continue;
                        case 3446443: block = 16; continue;
                        case 3536167: block = 13; continue;
                        case 3620012: block = 10; continue;
                        case 99462250: block = 7; continue;
                        case 108389869: block = 5; continue;
                        case 1864941562: block = 2; continue;
                    }
                case 1:
                    block = 37; continue;
                case 2:
                    o1 = "samsung";
                    i0 = ((api.java.lang.String) o0).$equals(o1);
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    block = 37; continue;
                case 4:
                    o0 = api.w.DeviceManager$b.Samsung;
                    block = 39; continue;
                case 5:
                    o1 = "redmi";
                    i0 = ((api.java.lang.String) o0).$equals(o1);
                    if (i0 != 0) { block = 26; continue; }
                case 6:
                    block = 37; continue;
                case 7:
                    o1 = "honor";
                    i0 = ((api.java.lang.String) o0).$equals(o1);
                    if (i0 != 0) { block = 9; continue; }
                case 8:
                    block = 37; continue;
                case 9:
                    o0 = api.w.DeviceManager$b.Honor;
                    block = 39; continue;
                case 10:
                    o1 = "vivo";
                    i0 = ((api.java.lang.String) o0).$equals(o1);
                    if (i0 != 0) { block = 12; continue; }
                case 11:
                    block = 37; continue;
                case 12:
                    o0 = api.w.DeviceManager$b.Vivo;
                    block = 39; continue;
                case 13:
                    o1 = "sony";
                    i0 = ((api.java.lang.String) o0).$equals(o1);
                    if (i0 != 0) { block = 15; continue; }
                case 14:
                    block = 37; continue;
                case 15:
                    o0 = api.w.DeviceManager$b.Sony;
                    block = 39; continue;
                case 16:
                    o1 = "poco";
                    i0 = ((api.java.lang.String) o0).$equals(o1);
                    if (i0 != 0) { block = 26; continue; }
                case 17:
                    block = 37; continue;
                case 18:
                    o1 = "oppo";
                    i0 = ((api.java.lang.String) o0).$equals(o1);
                    if (i0 != 0) { block = 20; continue; }
                case 19:
                    block = 37; continue;
                case 20:
                    o0 = api.w.DeviceManager$b.Oppo;
                    block = 39; continue;
                case 21:
                    o1 = "motorola";
                    i0 = ((api.java.lang.String) o0).$equals(o1);
                    if (i0 != 0) { block = 23; continue; }
                case 22:
                    block = 37; continue;
                case 23:
                    o0 = api.w.DeviceManager$b.Motorola;
                    block = 39; continue;
                case 24:
                    o1 = "xiaomi";
                    i0 = ((api.java.lang.String) o0).$equals(o1);
                    if (i0 != 0) { block = 26; continue; }
                case 25:
                    block = 37; continue;
                case 26:
                    o0 = api.w.DeviceManager$b.Xiaomi;
                    block = 39; continue;
                case 27:
                    o1 = "realme";
                    i0 = ((api.java.lang.String) o0).$equals(o1);
                    if (i0 != 0) { block = 29; continue; }
                case 28:
                    block = 37; continue;
                case 29:
                    o0 = api.w.DeviceManager$b.Realme;
                    block = 39; continue;
                case 30:
                    o1 = "huawei";
                    i0 = ((api.java.lang.String) o0).$equals(o1);
                    if (i0 != 0) { block = 32; continue; }
                case 31:
                    block = 37; continue;
                case 32:
                    o0 = api.w.DeviceManager$b.Huawei;
                    block = 39; continue;
                case 33:
                    o1 = "google";
                    i0 = ((api.java.lang.String) o0).$equals(o1);
                    if (i0 != 0) { block = 35; continue; }
                case 34:
                    block = 37; continue;
                case 35:
                    o0 = api.w.DeviceManager$b.Google;
                    block = 39; continue;
                case 36:
                    o1 = "oneplus";
                    i0 = ((api.java.lang.String) o0).$equals(o1);
                    if (i0 != 0) { block = 38; continue; }
                case 37:
                    o0 = api.w.DeviceManager$b.Other;
                    block = 39; continue;
                case 38:
                    o0 = api.w.DeviceManager$b.OnePlus;
                case 39:
                    ((api.w.DeviceManager) self).deviceBrand = o0;
                    i0 = api.android.os.Build$VERSION.SDK_INT;
                    switch (i0) {
                        case 28: block = 47; continue;
                        case 29: block = 46; continue;
                        case 30: block = 45; continue;
                        case 31: block = 44; continue;
                        case 32: block = 44; continue;
                        case 33: block = 43; continue;
                        case 34: block = 42; continue;
                        case 35: block = 41; continue;
                    }
                case 40:
                    o0 = api.w.DeviceManager$a.Other;
                    block = 48; continue;
                case 41:
                    o0 = api.w.DeviceManager$a.Android_15;
                    block = 48; continue;
                case 42:
                    o0 = api.w.DeviceManager$a.Android_14;
                    block = 48; continue;
                case 43:
                    o0 = api.w.DeviceManager$a.Android_13;
                    block = 48; continue;
                case 44:
                    o0 = api.w.DeviceManager$a.Android_12;
                    block = 48; continue;
                case 45:
                    o0 = api.w.DeviceManager$a.Android_11;
                    block = 48; continue;
                case 46:
                    o0 = api.w.DeviceManager$a.Android_10;
                    block = 48; continue;
                case 47:
                    o0 = api.w.DeviceManager$a.Android_9;
                case 48:
                    ((api.w.DeviceManager) self).androidVersion = o0;
                    return;
            }
        }
    }

    /** a()Lw/a$a; */
    public static Object getAndroidVersion(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.w.DeviceManager) self).androidVersion;
        return o0;
    }

    /** b()Lw/a$b; */
    public static Object getDeviceBrand(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.w.DeviceManager) self).deviceBrand;
        return o0;
    }
}
