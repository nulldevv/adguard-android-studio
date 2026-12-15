package lowered.androidx.core.os;

/** BuildCompat.kt (androidx.core.os.BuildCompat) */
public final class BuildCompat {
    public static int AD_SERVICES_EXTENSION_INT;
    /** Landroidx/core/os/BuildCompat; */
    public static Object INSTANCE;
    public static int R_EXTENSION_INT;
    public static int S_EXTENSION_INT;
    public static int T_EXTENSION_INT;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.core.os.BuildCompat.$allocate();
                    ((api.androidx.core.os.BuildCompat) o0).$init();
                    api.androidx.core.os.BuildCompat.INSTANCE = o0;
                    i0 = api.android.os.Build$VERSION.SDK_INT;
                    i1 = 0;
                    o1 = null;
                    i2 = 30;
                    if (i0 < i2) { block = 2; continue; }
                case 1:
                    o3 = api.androidx.core.os.BuildCompat$Api30Impl.INSTANCE;
                    i3 = ((api.androidx.core.os.BuildCompat$Api30Impl) o3).getExtensionVersion(i2);
                    block = 3; continue;
                case 2:
                    i3 = i1;
                case 3:
                    api.androidx.core.os.BuildCompat.R_EXTENSION_INT = i3;
                    if (i0 < i2) { block = 5; continue; }
                case 4:
                    o3 = api.androidx.core.os.BuildCompat$Api30Impl.INSTANCE;
                    i4 = 31;
                    i3 = ((api.androidx.core.os.BuildCompat$Api30Impl) o3).getExtensionVersion(i4);
                    block = 6; continue;
                case 5:
                    i3 = i1;
                case 6:
                    api.androidx.core.os.BuildCompat.S_EXTENSION_INT = i3;
                    if (i0 < i2) { block = 8; continue; }
                case 7:
                    o3 = api.androidx.core.os.BuildCompat$Api30Impl.INSTANCE;
                    i4 = 33;
                    i3 = ((api.androidx.core.os.BuildCompat$Api30Impl) o3).getExtensionVersion(i4);
                    block = 9; continue;
                case 8:
                    i3 = i1;
                case 9:
                    api.androidx.core.os.BuildCompat.T_EXTENSION_INT = i3;
                    if (i0 < i2) { block = 11; continue; }
                case 10:
                    o0 = api.androidx.core.os.BuildCompat$Api30Impl.INSTANCE;
                    i1 = 0xf4240;
                    i1 = ((api.androidx.core.os.BuildCompat$Api30Impl) o0).getExtensionVersion(i1);
                case 11:
                    api.androidx.core.os.BuildCompat.AD_SERVICES_EXTENSION_INT = i1;
                    return;
            }
        }
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** isAtLeastN()Z */
    public static int isAtLeastN() throws Throwable {
        int i0 = 0;
        i0 = 1;
        return i0;
    }

    /** isAtLeastNMR1()Z */
    public static int isAtLeastNMR1() throws Throwable {
        int i0 = 0;
        i0 = 1;
        return i0;
    }

    /** isAtLeastO()Z */
    public static int isAtLeastO() throws Throwable {
        int i0 = 0;
        i0 = 1;
        return i0;
    }

    /** isAtLeastOMR1()Z */
    public static int isAtLeastOMR1() throws Throwable {
        int i0 = 0;
        i0 = 1;
        return i0;
    }

    /** isAtLeastP()Z */
    public static int isAtLeastP() throws Throwable {
        int i0 = 0;
        i0 = 1;
        return i0;
    }

    /** isAtLeastPreReleaseCodename(Ljava/lang/String;Ljava/lang/String;)Z */
    public static int isAtLeastPreReleaseCodename(Object codename, Object buildCodename) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "codename";
                    api.kotlin.jvm.internal.Intrinsics.g(codename, o0);
                    o0 = "buildCodename";
                    api.kotlin.jvm.internal.Intrinsics.g(buildCodename, o0);
                    o0 = "REL";
                    i0 = api.kotlin.jvm.internal.Intrinsics.b(o0, buildCodename);
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    o0 = api.java.util.Locale.ROOT;
                    buildCodename = ((api.java.lang.String) buildCodename).toUpperCase(o0);
                    o2 = "this as java.lang.String).toUpperCase(Locale.ROOT)";
                    api.kotlin.jvm.internal.Intrinsics.f(buildCodename, o2);
                    codename = ((api.java.lang.String) codename).toUpperCase(o0);
                    api.kotlin.jvm.internal.Intrinsics.f(codename, o2);
                    iA0 = ((api.java.lang.String) buildCodename).compareTo(codename);
                    if (iA0 < 0) { block = 4; continue; }
                case 3:
                    i1 = 1;
                case 4:
                    return i1;
            }
        }
    }

    /** isAtLeastQ()Z */
    public static int isAtLeastQ() throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.android.os.Build$VERSION.SDK_INT;
                    i1 = 29;
                    if (i0 < i1) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return i0;
            }
        }
    }

    /** isAtLeastR()Z */
    public static int isAtLeastR() throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.android.os.Build$VERSION.SDK_INT;
                    i1 = 30;
                    if (i0 < i1) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return i0;
            }
        }
    }

    /** isAtLeastS()Z */
    public static int isAtLeastS() throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.android.os.Build$VERSION.SDK_INT;
                    i1 = 31;
                    if (i0 >= i1) { block = 5; continue; }
                case 1:
                    i1 = 30;
                    if (i0 < i1) { block = 4; continue; }
                case 2:
                    o0 = api.android.os.Build$VERSION.CODENAME;
                    o1 = "CODENAME";
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
                    o1 = "S";
                    i0 = api.androidx.core.os.BuildCompat.isAtLeastPreReleaseCodename(o1, o0);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    i0 = 0;
                    o0 = null;
                    block = 6; continue;
                case 5:
                    i0 = 1;
                case 6:
                    return i0;
            }
        }
    }

    /** isAtLeastSv2()Z */
    public static int isAtLeastSv2() throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.android.os.Build$VERSION.SDK_INT;
                    i1 = 32;
                    if (i0 >= i1) { block = 5; continue; }
                case 1:
                    i1 = 31;
                    if (i0 < i1) { block = 4; continue; }
                case 2:
                    o0 = api.android.os.Build$VERSION.CODENAME;
                    o1 = "CODENAME";
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
                    o1 = "Sv2";
                    i0 = api.androidx.core.os.BuildCompat.isAtLeastPreReleaseCodename(o1, o0);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    i0 = 0;
                    o0 = null;
                    block = 6; continue;
                case 5:
                    i0 = 1;
                case 6:
                    return i0;
            }
        }
    }

    /** isAtLeastT()Z */
    public static int isAtLeastT() throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.android.os.Build$VERSION.SDK_INT;
                    i1 = 33;
                    if (i0 >= i1) { block = 5; continue; }
                case 1:
                    i1 = 32;
                    if (i0 < i1) { block = 4; continue; }
                case 2:
                    o0 = api.android.os.Build$VERSION.CODENAME;
                    o1 = "CODENAME";
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
                    o1 = "Tiramisu";
                    i0 = api.androidx.core.os.BuildCompat.isAtLeastPreReleaseCodename(o1, o0);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    i0 = 0;
                    o0 = null;
                    block = 6; continue;
                case 5:
                    i0 = 1;
                case 6:
                    return i0;
            }
        }
    }

    /** isAtLeastU()Z */
    public static int isAtLeastU() throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.android.os.Build$VERSION.SDK_INT;
                    i1 = 34;
                    if (i0 >= i1) { block = 5; continue; }
                case 1:
                    i1 = 33;
                    if (i0 < i1) { block = 4; continue; }
                case 2:
                    o0 = api.android.os.Build$VERSION.CODENAME;
                    o1 = "CODENAME";
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
                    o1 = "UpsideDownCake";
                    i0 = api.androidx.core.os.BuildCompat.isAtLeastPreReleaseCodename(o1, o0);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    i0 = 0;
                    o0 = null;
                    block = 6; continue;
                case 5:
                    i0 = 1;
                case 6:
                    return i0;
            }
        }
    }

    /** isAtLeastV()Z */
    public static int isAtLeastV() throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.android.os.Build$VERSION.SDK_INT;
                    i1 = 34;
                    if (i0 < i1) { block = 3; continue; }
                case 1:
                    o0 = api.android.os.Build$VERSION.CODENAME;
                    o1 = "CODENAME";
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
                    o1 = "VanillaIceCream";
                    i0 = api.androidx.core.os.BuildCompat.isAtLeastPreReleaseCodename(o1, o0);
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    i0 = 1;
                    block = 4; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                case 4:
                    return i0;
            }
        }
    }
}
