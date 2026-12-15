package lowered.h8;

/** JvmMetadataVersion.kt (h8.e) */
public final class JvmMetadataVersion {
    /** Lh8/e$a; */
    public static Object h;
    /** Lh8/e; */
    public static Object i;
    /** Lh8/e; */
    public static Object j;
    /** Lh8/e; */
    public static Object k;
    public boolean g;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o3 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        o0 = api.h8.JvmMetadataVersion$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.h8.JvmMetadataVersion$a) o0).$init(o1);
        api.h8.JvmMetadataVersion.h = o0;
        o0 = api.h8.JvmMetadataVersion.$allocate();
        i1 = 1;
        i2 = 9;
        i3 = 0;
        o3 = null;
        o1 = new int[] {i1, i2, i3};
        ((api.h8.JvmMetadataVersion) o0).$init(o1);
        api.h8.JvmMetadataVersion.i = o0;
        o0 = ((api.h8.JvmMetadataVersion) o0).m();
        api.h8.JvmMetadataVersion.j = o0;
        o0 = api.h8.JvmMetadataVersion.$allocate();
        o1 = new int[i3];
        ((api.h8.JvmMetadataVersion) o0).$init(o1);
        api.h8.JvmMetadataVersion.k = o0;
        return;
    }

    /** <init>([I)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = "numbers";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        i0 = 0;
        o0 = null;
        ((api.h8.JvmMetadataVersion) self).$init(arg1, i0);
        return;
    }

    /** <init>([IZ)V */
    public static void initialize$2(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = "versionArray";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        i0 = java.lang.reflect.Array.getLength(arg1);
        arg1 = api.java.util.Arrays.copyOf$3(arg1, i0);
        ((api.f8.BinaryVersion) self).$init(arg1);
        ((api.h8.JvmMetadataVersion) self).g = arg2;
        return;
    }

    /** h(Lh8/e;)Z */
    public static int h(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "metadataVersionFromLanguageVersion";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    i0 = ((api.f8.BinaryVersion) self).a();
                    i1 = 2;
                    if (i0 != i1) { block = 5; continue; }
                case 1:
                    i0 = ((api.f8.BinaryVersion) self).b();
                    if (i0 != 0) { block = 5; continue; }
                case 2:
                    o0 = api.h8.JvmMetadataVersion.i;
                    i1 = ((api.f8.BinaryVersion) o0).a();
                    i2 = 1;
                    if (i1 != i2) { block = 5; continue; }
                case 3:
                    i0 = ((api.f8.BinaryVersion) o0).b();
                    i1 = 8;
                    if (i0 != i1) { block = 5; continue; }
                case 4:
                    return i2;
                case 5:
                    i0 = ((api.h8.JvmMetadataVersion) self).g;
                    arg1 = ((api.h8.JvmMetadataVersion) arg1).k(i0);
                    iA1 = ((api.h8.JvmMetadataVersion) self).i(arg1);
                    return iA1;
            }
        }
    }

    /** i(Lh8/e;)Z */
    public static int i(Object self, Object arg1) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.f8.BinaryVersion) self).a();
                    i1 = 0;
                    o1 = null;
                    i2 = 1;
                    if (i0 != i2) { block = 3; continue; }
                case 1:
                    i0 = ((api.f8.BinaryVersion) self).b();
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    return i1;
                case 3:
                    i0 = ((api.f8.BinaryVersion) self).a();
                    if (i0 != 0) { block = 5; continue; }
                case 4:
                    return i1;
                case 5:
                    iA1 = ((api.h8.JvmMetadataVersion) self).l(arg1);
                    iA1 = iA1 ^ i2;
                    return iA1;
            }
        }
    }

    /** j()Z */
    public static int j(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.h8.JvmMetadataVersion) self).g;
        return i0;
    }

    /** k(Z)Lh8/e; */
    public static Object k(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == 0) { block = 2; continue; }
                case 1:
                    oA1 = api.h8.JvmMetadataVersion.i;
                    block = 3; continue;
                case 2:
                    oA1 = api.h8.JvmMetadataVersion.j;
                case 3:
                    i0 = ((api.h8.JvmMetadataVersion) oA1).l(self);
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    oA1 = self;
                case 6:
                    return oA1;
            }
        }
    }

    /** l(Lh8/e;)Z */
    public static int l(Object self, Object arg1) throws Throwable {
        Object o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.f8.BinaryVersion) self).a();
                    i1 = ((api.f8.BinaryVersion) arg1).a();
                    i2 = 1;
                    if (i0 <= i1) { block = 2; continue; }
                case 1:
                    block = 5; continue;
                case 2:
                    i0 = ((api.f8.BinaryVersion) self).a();
                    i1 = ((api.f8.BinaryVersion) arg1).a();
                    i3 = 0;
                    o3 = null;
                    if (i0 >= i1) { block = 4; continue; }
                case 3:
                    i2 = i3;
                    block = 5; continue;
                case 4:
                    i0 = ((api.f8.BinaryVersion) self).b();
                    iA1 = ((api.f8.BinaryVersion) arg1).b();
                    if (i0 <= iA1) { block = 3; continue; }
                case 5:
                    return i2;
            }
        }
    }

    /** m()Lh8/e; */
    public static Object m(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.f8.BinaryVersion) self).a();
                    i1 = 0;
                    o1 = null;
                    i2 = 1;
                    if (i0 != i2) { block = 3; continue; }
                case 1:
                    i0 = ((api.f8.BinaryVersion) self).b();
                    i3 = 9;
                    if (i0 != i3) { block = 3; continue; }
                case 2:
                    o0 = api.h8.JvmMetadataVersion.$allocate();
                    i2 = 2;
                    o1 = new int[] {i2, i1, i1};
                    ((api.h8.JvmMetadataVersion) o0).$init(o1);
                    block = 4; continue;
                case 3:
                    o0 = api.h8.JvmMetadataVersion.$allocate();
                    i3 = ((api.f8.BinaryVersion) self).a();
                    i4 = ((api.f8.BinaryVersion) self).b();
                    i4 = i4 + i2;
                    o1 = new int[] {i3, i4, i1};
                    ((api.h8.JvmMetadataVersion) o0).$init(o1);
                case 4:
                    return o0;
            }
        }
    }
}
