package lowered.t1;

/** CompaniesJson.kt (t1.b) */
public final class CompaniesJson {
    /** Lt1/b$a; */
    public static Object l;
    public String timeUpdated;
    /** Ljava/util/Map; */
    public Object categories;
    /** Ljava/util/Map; */
    public Object trackers;
    /** Ljava/util/Map; */
    public Object trackerDomains;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.t1.CompaniesJson$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.t1.CompaniesJson$a) o0).$init(o1);
        api.t1.CompaniesJson.l = o0;
        return;
    }

    /** <init>(Ljava/lang/String;Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;)V */
    public static void initialize(Object self, Object timeUpdated, Object categories, Object trackers, Object trackerDomains) throws Throwable {
        Object o0 = null;
        o0 = "timeUpdated";
        api.kotlin.jvm.internal.Intrinsics.g(timeUpdated, o0);
        ((api.java.lang.Object) self).$init();
        ((api.t1.CompaniesJson) self).timeUpdated = timeUpdated;
        ((api.t1.CompaniesJson) self).categories = categories;
        ((api.t1.CompaniesJson) self).trackers = trackers;
        ((api.t1.CompaniesJson) self).trackerDomains = trackerDomains;
        return;
    }

    /** a()Ljava/util/Map; */
    public static Object getTrackerDomains(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.t1.CompaniesJson) self).trackerDomains;
        return o0;
    }

    /** b()Ljava/util/Map; */
    public static Object getTrackers(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.t1.CompaniesJson) self).trackers;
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
                    i1 = (other instanceof api.t1.CompaniesJson ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    return i2;
                case 4:
                    other = bridge.Runtime.cast(other, api.t1.CompaniesJson.class);
                    o1 = ((api.t1.CompaniesJson) self).timeUpdated;
                    o3 = ((api.t1.CompaniesJson) other).timeUpdated;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 6; continue; }
                case 5:
                    return i2;
                case 6:
                    o1 = ((api.t1.CompaniesJson) self).categories;
                    o3 = ((api.t1.CompaniesJson) other).categories;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 8; continue; }
                case 7:
                    return i2;
                case 8:
                    o1 = ((api.t1.CompaniesJson) self).trackers;
                    o3 = ((api.t1.CompaniesJson) other).trackers;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 10; continue; }
                case 9:
                    return i2;
                case 10:
                    o1 = ((api.t1.CompaniesJson) self).trackerDomains;
                    other = ((api.t1.CompaniesJson) other).trackerDomains;
                    iA1 = api.kotlin.jvm.internal.Intrinsics.b(o1, other);
                    if (iA1 != 0) { block = 12; continue; }
                case 11:
                    return i2;
                case 12:
                    return i0;
            }
        }
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.t1.CompaniesJson) self).timeUpdated;
                    i0 = ((api.java.lang.String) o0).$hashCode();
                    i0 = i0 * 31;
                    o1 = ((api.t1.CompaniesJson) self).categories;
                    i2 = 0;
                    o2 = null;
                    if (o1 != null) { block = 2; continue; }
                case 1:
                    i1 = i2;
                    block = 3; continue;
                case 2:
                    i1 = ((api.java.lang.Object) o1).$hashCode();
                case 3:
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    o1 = ((api.t1.CompaniesJson) self).trackers;
                    if (o1 != null) { block = 5; continue; }
                case 4:
                    i1 = i2;
                    block = 6; continue;
                case 5:
                    i1 = ((api.java.lang.Object) o1).$hashCode();
                case 6:
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    o1 = ((api.t1.CompaniesJson) self).trackerDomains;
                    if (o1 != null) { block = 8; continue; }
                case 7:
                    block = 9; continue;
                case 8:
                    i2 = ((api.java.lang.Object) o1).$hashCode();
                case 9:
                    i0 = i0 + i2;
                    return i0;
            }
        }
    }

    /** serialize(Lc4/b;)V */
    public static void serialize(Object self, Object view) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "view";
                    api.kotlin.jvm.internal.Intrinsics.g(view, o0);
                    o0 = "timeUpdated";
                    o1 = ((api.t1.CompaniesJson) self).timeUpdated;
                    ((api.c4.SerializedJsonView) view).e(o0, o1);
                    o0 = ((api.t1.CompaniesJson) self).categories;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o1 = api.b4.PrimitiveValueMapSerializer.$allocate();
                    ((api.b4.PrimitiveValueMapSerializer) o1).$init(o0);
                    o0 = "categories";
                    ((api.c4.SerializedJsonView) view).c(o0, o1);
                case 2:
                    o0 = ((api.t1.CompaniesJson) self).trackers;
                    if (o0 == null) { block = 7; continue; }
                case 3:
                    o1 = api.java.util.LinkedHashMap.$allocate();
                    i2 = ((api.java.util.Map) o0).size();
                    i2 = api.f7.L.d(i2);
                    ((api.java.util.LinkedHashMap) o1).$init(i2);
                    o0 = ((api.java.util.Map) o0).entrySet();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 4:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 6; continue; }
                case 5:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.java.util.Map$Entry.class);
                    o3 = ((api.java.util.Map$Entry) o2).getKey();
                    o2 = ((api.java.util.Map$Entry) o2).getValue();
                    o2 = bridge.Runtime.cast(o2, api.t1.CompaniesJson$b.class);
                    ((api.java.util.Map) o1).put(o3, o2);
                    block = 4; continue;
                case 6:
                    o0 = api.b4.PrimitiveValueMapSerializer.$allocate();
                    ((api.b4.PrimitiveValueMapSerializer) o0).$init(o1);
                    o1 = "trackers";
                    ((api.c4.SerializedJsonView) view).c(o1, o0);
                case 7:
                    o0 = ((api.t1.CompaniesJson) self).trackerDomains;
                    if (o0 == null) { block = 9; continue; }
                case 8:
                    o1 = api.b4.PrimitiveValueMapSerializer.$allocate();
                    ((api.b4.PrimitiveValueMapSerializer) o1).$init(o0);
                    o0 = "trackerDomains";
                    ((api.c4.SerializedJsonView) view).c(o0, o1);
                case 9:
                    return;
            }
        }
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        o0 = ((api.t1.CompaniesJson) self).timeUpdated;
        o1 = ((api.t1.CompaniesJson) self).categories;
        o2 = ((api.t1.CompaniesJson) self).trackers;
        o3 = ((api.t1.CompaniesJson) self).trackerDomains;
        o4 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o4).$init();
        o5 = "CompaniesJson(timeUpdated=";
        ((api.java.lang.StringBuilder) o4).append(o5);
        ((api.java.lang.StringBuilder) o4).append(o0);
        o0 = ", categories=";
        ((api.java.lang.StringBuilder) o4).append(o0);
        ((api.java.lang.StringBuilder) o4).append$2(o1);
        o0 = ", trackers=";
        ((api.java.lang.StringBuilder) o4).append(o0);
        ((api.java.lang.StringBuilder) o4).append$2(o2);
        o0 = ", trackerDomains=";
        ((api.java.lang.StringBuilder) o4).append(o0);
        ((api.java.lang.StringBuilder) o4).append$2(o3);
        o0 = ")";
        ((api.java.lang.StringBuilder) o4).append(o0);
        o0 = ((api.java.lang.StringBuilder) o4).$toString();
        return o0;
    }
}
