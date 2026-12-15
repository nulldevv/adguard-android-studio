package lowered.a0;

/** LocalizationSettingsImpExData.kt (a0.a) */
public final class LocalizationSettingsImpExData {
    /** La0/a$a; */
    public static Object j;
    /** Ljava/util/Map; */
    public Object filtersLocalizations;
    /** Ljava/util/Map; */
    public Object tagsLocalization;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.a0.LocalizationSettingsImpExData$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.a0.LocalizationSettingsImpExData$a) o0).$init(o1);
        api.a0.LocalizationSettingsImpExData.j = o0;
        return;
    }

    /** <init>(Ljava/util/Map;Ljava/util/Map;)V */
    public static void initialize(Object self, Object filtersLocalizations, Object tagsLocalization) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.a0.LocalizationSettingsImpExData) self).filtersLocalizations = filtersLocalizations;
        ((api.a0.LocalizationSettingsImpExData) self).tagsLocalization = tagsLocalization;
        return;
    }

    /** a(Ljava/util/Map;Ljava/util/Map;)La0/a; */
    public static Object a(Object self, Object filtersLocalizations, Object tagsLocalization) throws Throwable {
        Object o0 = null;
        o0 = api.a0.LocalizationSettingsImpExData.$allocate();
        ((api.a0.LocalizationSettingsImpExData) o0).$init(filtersLocalizations, tagsLocalization);
        return o0;
    }

    /** b()Ljava/util/Map; */
    public static Object getFiltersLocalizations(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.a0.LocalizationSettingsImpExData) self).filtersLocalizations;
        return o0;
    }

    /** c()Ljava/util/Map; */
    public static Object getTagsLocalization(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.a0.LocalizationSettingsImpExData) self).tagsLocalization;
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
                    i1 = (other instanceof api.a0.LocalizationSettingsImpExData ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    return i2;
                case 4:
                    other = bridge.Runtime.cast(other, api.a0.LocalizationSettingsImpExData.class);
                    o1 = ((api.a0.LocalizationSettingsImpExData) self).filtersLocalizations;
                    o3 = ((api.a0.LocalizationSettingsImpExData) other).filtersLocalizations;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 6; continue; }
                case 5:
                    return i2;
                case 6:
                    o1 = ((api.a0.LocalizationSettingsImpExData) self).tagsLocalization;
                    other = ((api.a0.LocalizationSettingsImpExData) other).tagsLocalization;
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
                    o0 = ((api.a0.LocalizationSettingsImpExData) self).filtersLocalizations;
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
                    o2 = ((api.a0.LocalizationSettingsImpExData) self).tagsLocalization;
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
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "view";
                    api.kotlin.jvm.internal.Intrinsics.g(view, o0);
                    o0 = ((api.a0.LocalizationSettingsImpExData) self).filtersLocalizations;
                    if (o0 == null) { block = 5; continue; }
                case 1:
                    o1 = api.L.DataKey.FiltersLocalizations;
                    o1 = ((api.L.DataKey) o1).getIdentifier();
                    o2 = api.java.util.LinkedHashMap.$allocate();
                    i3 = ((api.java.util.Map) o0).size();
                    i3 = api.f7.L.d(i3);
                    ((api.java.util.LinkedHashMap) o2).$init(i3);
                    o0 = ((api.java.util.Map) o0).entrySet();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 2:
                    i3 = ((api.java.util.Iterator) o0).hasNext();
                    if (i3 == 0) { block = 4; continue; }
                case 3:
                    o3 = ((api.java.util.Iterator) o0).next();
                    o3 = bridge.Runtime.cast(o3, api.java.util.Map$Entry.class);
                    o4 = ((api.java.util.Map$Entry) o3).getKey();
                    o3 = ((api.java.util.Map$Entry) o3).getValue();
                    o3 = bridge.Runtime.cast(o3, api.java.util.Map.class);
                    o5 = api.b4.ObjectValueMapSerializer.$allocate();
                    ((api.b4.ObjectValueMapSerializer) o5).$init(o3);
                    ((api.java.util.Map) o2).put(o4, o5);
                    block = 2; continue;
                case 4:
                    o0 = api.b4.ObjectValueMapSerializer.$allocate();
                    ((api.b4.ObjectValueMapSerializer) o0).$init(o2);
                    ((api.c4.SerializedJsonView) view).c(o1, o0);
                case 5:
                    o0 = ((api.a0.LocalizationSettingsImpExData) self).tagsLocalization;
                    if (o0 == null) { block = 10; continue; }
                case 6:
                    o1 = api.L.DataKey.TagsLocalizations;
                    o1 = ((api.L.DataKey) o1).getIdentifier();
                    o2 = api.java.util.LinkedHashMap.$allocate();
                    i3 = ((api.java.util.Map) o0).size();
                    i3 = api.f7.L.d(i3);
                    ((api.java.util.LinkedHashMap) o2).$init(i3);
                    o0 = ((api.java.util.Map) o0).entrySet();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 7:
                    i3 = ((api.java.util.Iterator) o0).hasNext();
                    if (i3 == 0) { block = 9; continue; }
                case 8:
                    o3 = ((api.java.util.Iterator) o0).next();
                    o3 = bridge.Runtime.cast(o3, api.java.util.Map$Entry.class);
                    o4 = ((api.java.util.Map$Entry) o3).getKey();
                    o3 = ((api.java.util.Map$Entry) o3).getValue();
                    o3 = bridge.Runtime.cast(o3, api.java.util.Map.class);
                    o5 = api.b4.ObjectValueMapSerializer.$allocate();
                    ((api.b4.ObjectValueMapSerializer) o5).$init(o3);
                    ((api.java.util.Map) o2).put(o4, o5);
                    block = 7; continue;
                case 9:
                    o0 = api.b4.ObjectValueMapSerializer.$allocate();
                    ((api.b4.ObjectValueMapSerializer) o0).$init(o2);
                    ((api.c4.SerializedJsonView) view).c(o1, o0);
                case 10:
                    return;
            }
        }
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        o0 = ((api.a0.LocalizationSettingsImpExData) self).filtersLocalizations;
        o1 = ((api.a0.LocalizationSettingsImpExData) self).tagsLocalization;
        o2 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o2).$init();
        o3 = "LocalizationSettingsImpExData(filtersLocalizations=";
        ((api.java.lang.StringBuilder) o2).append(o3);
        ((api.java.lang.StringBuilder) o2).append$2(o0);
        o0 = ", tagsLocalization=";
        ((api.java.lang.StringBuilder) o2).append(o0);
        ((api.java.lang.StringBuilder) o2).append$2(o1);
        o0 = ")";
        ((api.java.lang.StringBuilder) o2).append(o0);
        o0 = ((api.java.lang.StringBuilder) o2).$toString();
        return o0;
    }
}
