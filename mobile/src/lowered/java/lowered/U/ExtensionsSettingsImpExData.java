package lowered.U;

/** ExtensionsSettingsImpExData.kt (U.c) */
public final class ExtensionsSettingsImpExData {
    /** LU/c$a; */
    public static Object j;
    /** Ljava/lang/Boolean; */
    public Object extensionsEnabled;
    /** Ljava/util/List; */
    public Object extensions;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.U.ExtensionsSettingsImpExData$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.U.ExtensionsSettingsImpExData$a) o0).$init(o1);
        api.U.ExtensionsSettingsImpExData.j = o0;
        return;
    }

    /** <init>(Ljava/lang/Boolean;Ljava/util/List;)V */
    public static void initialize(Object self, Object extensionsEnabled, Object extensions) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.U.ExtensionsSettingsImpExData) self).extensionsEnabled = extensionsEnabled;
        ((api.U.ExtensionsSettingsImpExData) self).extensions = extensions;
        return;
    }

    /** a(Ljava/lang/Boolean;Ljava/util/List;)LU/c; */
    public static Object a(Object self, Object extensionsEnabled, Object extensions) throws Throwable {
        Object o0 = null;
        o0 = api.U.ExtensionsSettingsImpExData.$allocate();
        ((api.U.ExtensionsSettingsImpExData) o0).$init(extensionsEnabled, extensions);
        return o0;
    }

    /** b()Ljava/util/List; */
    public static Object getExtensions(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.U.ExtensionsSettingsImpExData) self).extensions;
        return o0;
    }

    /** c()Ljava/lang/Boolean; */
    public static Object getExtensionsEnabled(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.U.ExtensionsSettingsImpExData) self).extensionsEnabled;
        return o0;
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object other) throws Throwable {
        Object o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    if (self != other) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    i1 = (other instanceof api.U.ExtensionsSettingsImpExData ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    return i2;
                case 4:
                    other = bridge.Runtime.cast(other, api.U.ExtensionsSettingsImpExData.class);
                    o1 = ((api.U.ExtensionsSettingsImpExData) self).extensionsEnabled;
                    o3 = ((api.U.ExtensionsSettingsImpExData) other).extensionsEnabled;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 6; continue; }
                case 5:
                    return i2;
                case 6:
                    o1 = ((api.U.ExtensionsSettingsImpExData) self).extensions;
                    other = ((api.U.ExtensionsSettingsImpExData) other).extensions;
                    iA1 = api.kotlin.jvm.internal.Intrinsics.b(o1, other);
                    if (iA1 != 0) { block = 8; continue; }
                case 7:
                    return i2;
                case 8:
                    return i0;
            }
        }
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.U.ExtensionsSettingsImpExData) self).extensionsEnabled;
                    i1 = 0;
                    o1 = null;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i0 = i1;
                    block = 3; continue;
                case 2:
                    i0 = ((api.java.lang.Object) o0).$hashCode();
                case 3:
                    i0 = i0 * 31;
                    o2 = ((api.U.ExtensionsSettingsImpExData) self).extensions;
                    if (o2 != null) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    i1 = ((api.java.lang.Object) o2).$hashCode();
                case 6:
                    i0 = i0 + i1;
                    return i0;
            }
        }
    }

    /** serialize(Lc4/b;)V */
    public static void serialize(Object self, Object view) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "view";
                    api.kotlin.jvm.internal.Intrinsics.g(view, o0);
                    o0 = api.L.DataKey.ExtensionsEnabled;
                    o0 = ((api.L.DataKey) o0).getIdentifier();
                    o1 = ((api.U.ExtensionsSettingsImpExData) self).extensionsEnabled;
                    ((api.c4.SerializedJsonView) view).o(o0, o1);
                    o0 = ((api.U.ExtensionsSettingsImpExData) self).extensions;
                    if (o0 == null) { block = 5; continue; }
                case 1:
                    o1 = api.L.DataKey.Extensions;
                    o1 = ((api.L.DataKey) o1).getIdentifier();
                    o2 = api.java.util.ArrayList.$allocate();
                    i3 = 10;
                    i3 = api.f7.q.x(o0, i3);
                    ((api.java.util.ArrayList) o2).$init(i3);
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 2:
                    i3 = ((api.java.util.Iterator) o0).hasNext();
                    if (i3 == 0) { block = 4; continue; }
                case 3:
                    o3 = ((api.java.util.Iterator) o0).next();
                    o3 = bridge.Runtime.cast(o3, api.e7.Tuples$n.class);
                    o3 = ((api.e7.Tuples$n) o3).c();
                    o3 = bridge.Runtime.cast(o3, api.U.ExtensionImpExEntry.class);
                    ((api.java.util.Collection) o2).add(o3);
                    block = 2; continue;
                case 4:
                    ((api.c4.SerializedJsonView) view).p(o1, o2);
                case 5:
                    return;
            }
        }
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        o0 = ((api.U.ExtensionsSettingsImpExData) self).extensionsEnabled;
        o1 = ((api.U.ExtensionsSettingsImpExData) self).extensions;
        o2 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o2).$init();
        o3 = "ExtensionsSettingsImpExData(extensionsEnabled=";
        ((api.java.lang.StringBuilder) o2).append(o3);
        ((api.java.lang.StringBuilder) o2).append$2(o0);
        o0 = ", extensions=";
        ((api.java.lang.StringBuilder) o2).append(o0);
        ((api.java.lang.StringBuilder) o2).append$2(o1);
        o0 = ")";
        ((api.java.lang.StringBuilder) o2).append(o0);
        o0 = ((api.java.lang.StringBuilder) o2).$toString();
        return o0;
    }
}
