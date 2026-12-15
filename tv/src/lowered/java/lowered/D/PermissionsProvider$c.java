package lowered.D;

/** PermissionsProvider.kt (D.b$c) */
public final class PermissionsProvider$c {
    /** Ljava/util/Map; */
    public Object problematicForDefaultAndroidBrowserHttpsFiltering;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        ((api.java.lang.Object) self).$init();
        o0 = "F-01L";
        o1 = "F-03K";
        o0 = new api.java.lang.String[] {(api.java.lang.String) o0, (api.java.lang.String) o1};
        o0 = api.n6.q.p(o0);
        o1 = "fujitsu";
        o0 = api.m6.Tuples$t.a(o1, o0);
        o1 = "KY-51B";
        o2 = "KY51B";
        o3 = "KYV43";
        o4 = "KYV47";
        o1 = new api.java.lang.String[] {(api.java.lang.String) o3, (api.java.lang.String) o4, (api.java.lang.String) o1, (api.java.lang.String) o2};
        o1 = api.n6.q.p(o1);
        o2 = "kyocera";
        o1 = api.m6.Tuples$t.a(o2, o1);
        o0 = new api.m6.Tuples$n[] {(api.m6.Tuples$n) o0, (api.m6.Tuples$n) o1};
        o0 = api.n6.L.k(o0);
        ((api.D.PermissionsProvider$c) self).problematicForDefaultAndroidBrowserHttpsFiltering = o0;
        return;
    }

    /** a(Ljava/util/Map;)Z */
    public static int a(Object self, Object problematicDevicesMap) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    problematicDevicesMap = ((api.java.util.Map) problematicDevicesMap).entrySet();
                    problematicDevicesMap = ((api.java.util.Set) problematicDevicesMap).iterator();
                case 1:
                    i0 = ((api.java.util.Iterator) problematicDevicesMap).hasNext();
                    if (i0 == 0) { block = 7; continue; }
                case 2:
                    o0 = ((api.java.util.Iterator) problematicDevicesMap).next();
                    o0 = bridge.Runtime.cast(o0, api.java.util.Map$Entry.class);
                    o1 = ((api.java.util.Map$Entry) o0).getKey();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.String.class);
                    o0 = ((api.java.util.Map$Entry) o0).getValue();
                    o0 = bridge.Runtime.cast(o0, api.java.util.List.class);
                    o2 = api.android.os.Build.MANUFACTURER;
                    i3 = 1;
                    i1 = api.V7.o.x(o2, o1, i3);
                    if (i1 == 0) { block = 1; continue; }
                case 3:
                    o0 = ((api.java.util.List) o0).iterator();
                case 4:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 1; continue; }
                case 5:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.String.class);
                    o2 = api.android.os.Build.MODEL;
                    i1 = api.V7.o.x(o2, o1, i3);
                    if (i1 == 0) { block = 4; continue; }
                case 6:
                    return i3;
                case 7:
                    iA1 = 0;
                    problematicDevicesMap = null;
                    return iA1;
            }
        }
    }

    /** b()LD/b$f; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.D.PermissionsProvider$c) self).problematicForDefaultAndroidBrowserHttpsFiltering;
                    i0 = ((api.D.PermissionsProvider$c) self).a(o0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = api.D.PermissionsProvider$f.Problematic;
                    block = 3; continue;
                case 2:
                    o0 = api.D.PermissionsProvider$f.Default;
                case 3:
                    return o0;
            }
        }
    }
}
