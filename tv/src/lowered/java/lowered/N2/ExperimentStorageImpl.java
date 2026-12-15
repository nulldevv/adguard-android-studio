package lowered.N2;

/** ExperimentStorageImpl.kt (N2.f) */
public final class ExperimentStorageImpl {
    /** LN2/f$a; */
    public static Object b;
    /** Lh3/c; */
    public static Object c;
    /** Lr3/b; */
    public Object preferences;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.N2.ExperimentStorageImpl$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.N2.ExperimentStorageImpl$a) o0).$init(o1);
        api.N2.ExperimentStorageImpl.b = o0;
        o0 = api.h3.StorageKeyImpl.$allocate();
        o1 = "ab_slot_config_version";
        ((api.h3.StorageKeyImpl) o0).$init(o1);
        api.N2.ExperimentStorageImpl.c = o0;
        return;
    }

    /** <init>(Lr3/b;)V */
    public static void initialize(Object self, Object preferences) throws Throwable {
        Object o0 = null;
        o0 = "preferences";
        api.kotlin.jvm.internal.Intrinsics.f(preferences, o0);
        ((api.java.lang.Object) self).$init();
        ((api.N2.ExperimentStorageImpl) self).preferences = preferences;
        return;
    }

    /** a()I */
    public static int a(Object self) throws Throwable {
        Object o0 = null, o1 = null, o3 = null;
        int i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.N2.ExperimentStorageImpl) self).preferences;
                    o1 = api.N2.ExperimentStorageImpl.c;
                    i2 = -1;
                    o3 = api.java.lang.Integer.valueOf(i2);
                    o0 = ((api.r3.PreferencesAdapter) o0).p(o1, o3);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i2 = ((api.java.lang.Integer) o0).intValue();
                case 2:
                    return i2;
            }
        }
    }

    /** b(I)V */
    public static void b(Object self, int version) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        o0 = ((api.N2.ExperimentStorageImpl) self).preferences;
        o1 = api.N2.ExperimentStorageImpl.c;
        oA1 = api.java.lang.Integer.valueOf(version);
        ((api.r3.PreferencesAdapter) o0).n(o1, oA1);
        return;
    }

    /** c(LN2/a;)V */
    public static void c(Object self, Object assignment) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int iA1 = 0;
        o0 = "assignment";
        api.kotlin.jvm.internal.Intrinsics.f(assignment, o0);
        o0 = ((api.N2.ExperimentAssignment) assignment).a();
        o1 = ((api.N2.ExperimentAssignment) assignment).c();
        o2 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o2).$init();
        ((api.java.lang.StringBuilder) o2).append(o0);
        o0 = "|";
        ((api.java.lang.StringBuilder) o2).append(o0);
        ((api.java.lang.StringBuilder) o2).append(o1);
        o0 = ((api.java.lang.StringBuilder) o2).$toString();
        o1 = ((api.N2.ExperimentStorageImpl) self).preferences;
        o2 = api.N2.ExperimentStorageImpl.b;
        iA1 = ((api.N2.ExperimentAssignment) assignment).b();
        assignment = api.N2.ExperimentStorageImpl$a.a(o2, iA1);
        ((api.r3.PreferencesAdapter) o1).r(assignment, o0);
        return;
    }

    /** d(I)LN2/a; */
    public static Object d(Object self, int slot) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o8 = null;
        int i1 = 0, i2 = 0, i3 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.N2.ExperimentStorageImpl) self).preferences;
                    o1 = api.N2.ExperimentStorageImpl.b;
                    o1 = api.N2.ExperimentStorageImpl$a.a(o1, slot);
                    i2 = 0;
                    o2 = null;
                    o3 = ((api.r3.PreferencesAdapter) o0).c(o1, o2);
                    if (o3 != null) { block = 2; continue; }
                case 1:
                    return o2;
                case 2:
                    o0 = "|";
                    o4 = new api.java.lang.String[] {(api.java.lang.String) o0};
                    i7 = 2;
                    i8 = 0;
                    o8 = null;
                    i5 = 0;
                    o5 = null;
                    i6 = 2;
                    o0 = api.V7.o.D0(o3, o4, i5, i6, i7, o8);
                    i1 = ((api.java.util.List) o0).size();
                    i3 = 2;
                    if (i1 == i3) { block = 4; continue; }
                case 3:
                    return o2;
                case 4:
                    o1 = api.N2.ExperimentAssignment.$allocate();
                    i2 = 0;
                    o2 = null;
                    o2 = ((api.java.util.List) o0).get(i2);
                    o2 = bridge.Runtime.cast(o2, api.java.lang.String.class);
                    i3 = 1;
                    o0 = ((api.java.util.List) o0).get(i3);
                    o0 = bridge.Runtime.cast(o0, api.java.lang.String.class);
                    ((api.N2.ExperimentAssignment) o1).$init(o2, o0, slot);
                    return o1;
            }
        }
    }

    /** e()V */
    public static void e(Object self) throws Throwable {
        Object o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                case 1:
                    i1 = 4;
                    if (i0 >= i1) { block = 3; continue; }
                case 2:
                    o1 = ((api.N2.ExperimentStorageImpl) self).preferences;
                    o2 = api.N2.ExperimentStorageImpl.b;
                    o2 = api.N2.ExperimentStorageImpl$a.a(o2, i0);
                    i3 = 0;
                    o3 = null;
                    ((api.r3.PreferencesAdapter) o1).r(o2, o3);
                    i0 = i0 + 1;
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }
}
