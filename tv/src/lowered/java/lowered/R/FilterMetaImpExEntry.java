package lowered.R;

/** FilterMetaImpExEntry.kt (R.b) */
public final class FilterMetaImpExEntry {
    /** LR/b$a; */
    public static Object t;
    public int e;
    public int displayOrder;
    public String name;
    public String description;
    public String version;
    public String group;
    public String subscriptionUrl;
    public String homepage;
    /** Ljava/util/List; */
    public Object tags;
    /** Ljava/util/Date; */
    public Object lastTimeDownloaded;
    /** Ljava/lang/Boolean; */
    public Object enabled;
    /** Ljava/lang/Boolean; */
    public Object trusted;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.R.FilterMetaImpExEntry$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.R.FilterMetaImpExEntry$a) o0).$init(o1);
        api.R.FilterMetaImpExEntry.t = o0;
        return;
    }

    /** <init>(IILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/Date;Ljava/lang/Boolean;Ljava/lang/Boolean;)V */
    public static void initialize(Object self, int id, int displayOrder, Object name, Object description, Object version, Object group, Object subscriptionUrl, Object homepage, Object tags, Object lastTimeDownloaded, Object enabled, Object trusted) throws Throwable {
        Object o0 = null;
        o0 = "version";
        api.kotlin.jvm.internal.Intrinsics.f(version, o0);
        o0 = "homepage";
        api.kotlin.jvm.internal.Intrinsics.f(homepage, o0);
        o0 = "tags";
        api.kotlin.jvm.internal.Intrinsics.f(tags, o0);
        ((api.java.lang.Object) self).$init();
        ((api.R.FilterMetaImpExEntry) self).e = id;
        ((api.R.FilterMetaImpExEntry) self).displayOrder = displayOrder;
        ((api.R.FilterMetaImpExEntry) self).name = name;
        ((api.R.FilterMetaImpExEntry) self).description = description;
        ((api.R.FilterMetaImpExEntry) self).version = version;
        ((api.R.FilterMetaImpExEntry) self).group = group;
        ((api.R.FilterMetaImpExEntry) self).subscriptionUrl = subscriptionUrl;
        ((api.R.FilterMetaImpExEntry) self).homepage = homepage;
        ((api.R.FilterMetaImpExEntry) self).tags = tags;
        ((api.R.FilterMetaImpExEntry) self).lastTimeDownloaded = lastTimeDownloaded;
        ((api.R.FilterMetaImpExEntry) self).enabled = enabled;
        ((api.R.FilterMetaImpExEntry) self).trusted = trusted;
        return;
    }

    /** a()I */
    public static int getId(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.R.FilterMetaImpExEntry) self).e;
        return i0;
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object other) throws Throwable {
        Object o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    if (self != other) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    i1 = (other instanceof api.R.FilterMetaImpExEntry ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    return i2;
                case 4:
                    other = bridge.Runtime.cast(other, api.R.FilterMetaImpExEntry.class);
                    i1 = ((api.R.FilterMetaImpExEntry) self).e;
                    i3 = ((api.R.FilterMetaImpExEntry) other).e;
                    if (i1 == i3) { block = 6; continue; }
                case 5:
                    return i2;
                case 6:
                    i1 = ((api.R.FilterMetaImpExEntry) self).displayOrder;
                    i3 = ((api.R.FilterMetaImpExEntry) other).displayOrder;
                    if (i1 == i3) { block = 8; continue; }
                case 7:
                    return i2;
                case 8:
                    o1 = ((api.R.FilterMetaImpExEntry) self).name;
                    o3 = ((api.R.FilterMetaImpExEntry) other).name;
                    i1 = api.kotlin.jvm.internal.Intrinsics.a(o1, o3);
                    if (i1 != 0) { block = 10; continue; }
                case 9:
                    return i2;
                case 10:
                    o1 = ((api.R.FilterMetaImpExEntry) self).description;
                    o3 = ((api.R.FilterMetaImpExEntry) other).description;
                    i1 = api.kotlin.jvm.internal.Intrinsics.a(o1, o3);
                    if (i1 != 0) { block = 12; continue; }
                case 11:
                    return i2;
                case 12:
                    o1 = ((api.R.FilterMetaImpExEntry) self).version;
                    o3 = ((api.R.FilterMetaImpExEntry) other).version;
                    i1 = api.kotlin.jvm.internal.Intrinsics.a(o1, o3);
                    if (i1 != 0) { block = 14; continue; }
                case 13:
                    return i2;
                case 14:
                    o1 = ((api.R.FilterMetaImpExEntry) self).group;
                    o3 = ((api.R.FilterMetaImpExEntry) other).group;
                    i1 = api.kotlin.jvm.internal.Intrinsics.a(o1, o3);
                    if (i1 != 0) { block = 16; continue; }
                case 15:
                    return i2;
                case 16:
                    o1 = ((api.R.FilterMetaImpExEntry) self).subscriptionUrl;
                    o3 = ((api.R.FilterMetaImpExEntry) other).subscriptionUrl;
                    i1 = api.kotlin.jvm.internal.Intrinsics.a(o1, o3);
                    if (i1 != 0) { block = 18; continue; }
                case 17:
                    return i2;
                case 18:
                    o1 = ((api.R.FilterMetaImpExEntry) self).homepage;
                    o3 = ((api.R.FilterMetaImpExEntry) other).homepage;
                    i1 = api.kotlin.jvm.internal.Intrinsics.a(o1, o3);
                    if (i1 != 0) { block = 20; continue; }
                case 19:
                    return i2;
                case 20:
                    o1 = ((api.R.FilterMetaImpExEntry) self).tags;
                    o3 = ((api.R.FilterMetaImpExEntry) other).tags;
                    i1 = api.kotlin.jvm.internal.Intrinsics.a(o1, o3);
                    if (i1 != 0) { block = 22; continue; }
                case 21:
                    return i2;
                case 22:
                    o1 = ((api.R.FilterMetaImpExEntry) self).lastTimeDownloaded;
                    o3 = ((api.R.FilterMetaImpExEntry) other).lastTimeDownloaded;
                    i1 = api.kotlin.jvm.internal.Intrinsics.a(o1, o3);
                    if (i1 != 0) { block = 24; continue; }
                case 23:
                    return i2;
                case 24:
                    o1 = ((api.R.FilterMetaImpExEntry) self).enabled;
                    o3 = ((api.R.FilterMetaImpExEntry) other).enabled;
                    i1 = api.kotlin.jvm.internal.Intrinsics.a(o1, o3);
                    if (i1 != 0) { block = 26; continue; }
                case 25:
                    return i2;
                case 26:
                    o1 = ((api.R.FilterMetaImpExEntry) self).trusted;
                    other = ((api.R.FilterMetaImpExEntry) other).trusted;
                    iA1 = api.kotlin.jvm.internal.Intrinsics.a(o1, other);
                    if (iA1 != 0) { block = 28; continue; }
                case 27:
                    return i2;
                case 28:
                    return i0;
            }
        }
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.R.FilterMetaImpExEntry) self).e;
                    i0 = api.java.lang.Integer.$hashCode(i0);
                    i0 = i0 * 31;
                    i1 = ((api.R.FilterMetaImpExEntry) self).displayOrder;
                    i1 = api.java.lang.Integer.$hashCode(i1);
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    o1 = ((api.R.FilterMetaImpExEntry) self).name;
                    i2 = 0;
                    o2 = null;
                    if (o1 != null) { block = 2; continue; }
                case 1:
                    i1 = i2;
                    block = 3; continue;
                case 2:
                    i1 = ((api.java.lang.String) o1).$hashCode();
                case 3:
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    o1 = ((api.R.FilterMetaImpExEntry) self).description;
                    if (o1 != null) { block = 5; continue; }
                case 4:
                    i1 = i2;
                    block = 6; continue;
                case 5:
                    i1 = ((api.java.lang.String) o1).$hashCode();
                case 6:
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    o1 = ((api.R.FilterMetaImpExEntry) self).version;
                    i1 = ((api.java.lang.String) o1).$hashCode();
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    o1 = ((api.R.FilterMetaImpExEntry) self).group;
                    if (o1 != null) { block = 8; continue; }
                case 7:
                    i1 = i2;
                    block = 9; continue;
                case 8:
                    i1 = ((api.java.lang.String) o1).$hashCode();
                case 9:
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    o1 = ((api.R.FilterMetaImpExEntry) self).subscriptionUrl;
                    if (o1 != null) { block = 11; continue; }
                case 10:
                    i1 = i2;
                    block = 12; continue;
                case 11:
                    i1 = ((api.java.lang.String) o1).$hashCode();
                case 12:
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    o1 = ((api.R.FilterMetaImpExEntry) self).homepage;
                    i1 = ((api.java.lang.String) o1).$hashCode();
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    o1 = ((api.R.FilterMetaImpExEntry) self).tags;
                    i1 = ((api.java.lang.Object) o1).$hashCode();
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    o1 = ((api.R.FilterMetaImpExEntry) self).lastTimeDownloaded;
                    if (o1 != null) { block = 14; continue; }
                case 13:
                    i1 = i2;
                    block = 15; continue;
                case 14:
                    i1 = ((api.java.util.Date) o1).$hashCode();
                case 15:
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    o1 = ((api.R.FilterMetaImpExEntry) self).enabled;
                    if (o1 != null) { block = 17; continue; }
                case 16:
                    i1 = i2;
                    block = 18; continue;
                case 17:
                    i1 = ((api.java.lang.Object) o1).$hashCode();
                case 18:
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    o1 = ((api.R.FilterMetaImpExEntry) self).trusted;
                    if (o1 != null) { block = 20; continue; }
                case 19:
                    block = 21; continue;
                case 20:
                    i2 = ((api.java.lang.Object) o1).$hashCode();
                case 21:
                    i0 = i0 + i2;
                    return i0;
            }
        }
    }

    /** serialize(Lf3/b;)V */
    public static void serialize(Object self, Object view) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "view";
                    api.kotlin.jvm.internal.Intrinsics.f(view, o0);
                    i0 = ((api.R.FilterMetaImpExEntry) self).e;
                    o0 = api.java.lang.Integer.valueOf(i0);
                    o1 = "id";
                    ((api.f3.SerializedJsonView) view).g(o1, o0);
                    i0 = ((api.R.FilterMetaImpExEntry) self).displayOrder;
                    o0 = api.java.lang.Integer.valueOf(i0);
                    o1 = "displayOrder";
                    ((api.f3.SerializedJsonView) view).g(o1, o0);
                    o0 = "name";
                    o1 = ((api.R.FilterMetaImpExEntry) self).name;
                    ((api.f3.SerializedJsonView) view).b(o0, o1);
                    o0 = "description";
                    o1 = ((api.R.FilterMetaImpExEntry) self).description;
                    ((api.f3.SerializedJsonView) view).b(o0, o1);
                    o0 = "version";
                    o1 = ((api.R.FilterMetaImpExEntry) self).version;
                    ((api.f3.SerializedJsonView) view).b(o0, o1);
                    o0 = "group";
                    o1 = ((api.R.FilterMetaImpExEntry) self).group;
                    ((api.f3.SerializedJsonView) view).b(o0, o1);
                    o0 = "subscriptionUrl";
                    o1 = ((api.R.FilterMetaImpExEntry) self).subscriptionUrl;
                    ((api.f3.SerializedJsonView) view).b(o0, o1);
                    o0 = "homepage";
                    o1 = ((api.R.FilterMetaImpExEntry) self).homepage;
                    ((api.f3.SerializedJsonView) view).b(o0, o1);
                    o0 = "enabled";
                    o1 = ((api.R.FilterMetaImpExEntry) self).enabled;
                    ((api.f3.SerializedJsonView) view).l(o0, o1);
                    o0 = "trusted";
                    o1 = ((api.R.FilterMetaImpExEntry) self).trusted;
                    ((api.f3.SerializedJsonView) view).l(o0, o1);
                    o0 = "tags";
                    o1 = ((api.R.FilterMetaImpExEntry) self).tags;
                    ((api.f3.SerializedJsonView) view).m(o0, o1);
                    o0 = ((api.R.FilterMetaImpExEntry) self).lastTimeDownloaded;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    l0 = ((api.java.util.Date) o0).getTime();
                    o0 = api.java.lang.Long.valueOf(l0);
                    o1 = "lastTimeDownloaded";
                    ((api.f3.SerializedJsonView) view).c(o1, o0);
                case 2:
                    return;
            }
        }
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null;
        int i0 = 0, i1 = 0;
        i0 = ((api.R.FilterMetaImpExEntry) self).e;
        i1 = ((api.R.FilterMetaImpExEntry) self).displayOrder;
        o2 = ((api.R.FilterMetaImpExEntry) self).name;
        o3 = ((api.R.FilterMetaImpExEntry) self).description;
        o4 = ((api.R.FilterMetaImpExEntry) self).version;
        o5 = ((api.R.FilterMetaImpExEntry) self).group;
        o6 = ((api.R.FilterMetaImpExEntry) self).subscriptionUrl;
        o7 = ((api.R.FilterMetaImpExEntry) self).homepage;
        o8 = ((api.R.FilterMetaImpExEntry) self).tags;
        o9 = ((api.R.FilterMetaImpExEntry) self).lastTimeDownloaded;
        o10 = ((api.R.FilterMetaImpExEntry) self).enabled;
        o11 = ((api.R.FilterMetaImpExEntry) self).trusted;
        o12 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o12).$init();
        o13 = "FilterMetaImpExEntry(id=";
        ((api.java.lang.StringBuilder) o12).append(o13);
        ((api.java.lang.StringBuilder) o12).append(i0);
        o0 = ", displayOrder=";
        ((api.java.lang.StringBuilder) o12).append(o0);
        ((api.java.lang.StringBuilder) o12).append(i1);
        o0 = ", name=";
        ((api.java.lang.StringBuilder) o12).append(o0);
        ((api.java.lang.StringBuilder) o12).append(o2);
        o0 = ", description=";
        ((api.java.lang.StringBuilder) o12).append(o0);
        ((api.java.lang.StringBuilder) o12).append(o3);
        o0 = ", version=";
        ((api.java.lang.StringBuilder) o12).append(o0);
        ((api.java.lang.StringBuilder) o12).append(o4);
        o0 = ", group=";
        ((api.java.lang.StringBuilder) o12).append(o0);
        ((api.java.lang.StringBuilder) o12).append(o5);
        o0 = ", subscriptionUrl=";
        ((api.java.lang.StringBuilder) o12).append(o0);
        ((api.java.lang.StringBuilder) o12).append(o6);
        o0 = ", homepage=";
        ((api.java.lang.StringBuilder) o12).append(o0);
        ((api.java.lang.StringBuilder) o12).append(o7);
        o0 = ", tags=";
        ((api.java.lang.StringBuilder) o12).append(o0);
        ((api.java.lang.StringBuilder) o12).append$2(o8);
        o0 = ", lastTimeDownloaded=";
        ((api.java.lang.StringBuilder) o12).append(o0);
        ((api.java.lang.StringBuilder) o12).append$2(o9);
        o0 = ", enabled=";
        ((api.java.lang.StringBuilder) o12).append(o0);
        ((api.java.lang.StringBuilder) o12).append$2(o10);
        o0 = ", trusted=";
        ((api.java.lang.StringBuilder) o12).append(o0);
        ((api.java.lang.StringBuilder) o12).append$2(o11);
        o0 = ")";
        ((api.java.lang.StringBuilder) o12).append(o0);
        o0 = ((api.java.lang.StringBuilder) o12).$toString();
        return o0;
    }
}
