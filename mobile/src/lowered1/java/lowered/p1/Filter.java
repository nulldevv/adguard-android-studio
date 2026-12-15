package lowered.p1;

/** Filter.kt (p1.a) */
public final class Filter {
    /** Lp1/a$a; */
    public static Object r;
    public int e;
    public int displayOrder;
    public String name;
    public String description;
    public String version;
    /** Lcom/adguard/android/model/filter/FilterGroup; */
    public Object group;
    public String subscriptionUrl;
    public String homepage;
    /** Ljava/util/List; */
    public Object tags;
    /** Ljava/util/Date; */
    public Object lastTimeDownloaded;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.p1.Filter$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.p1.Filter$a) o0).$init(o1);
        api.p1.Filter.r = o0;
        return;
    }

    /** <init>(IILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/adguard/android/model/filter/FilterGroup;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/Date;)V */
    public static void initialize(Object self, int id, int displayOrder, Object name, Object description, Object version, Object group, Object subscriptionUrl, Object homepage, Object tags, Object lastTimeDownloaded) throws Throwable {
        Object o0 = null;
        o0 = "name";
        api.kotlin.jvm.internal.Intrinsics.g(name, o0);
        o0 = "version";
        api.kotlin.jvm.internal.Intrinsics.g(version, o0);
        o0 = "homepage";
        api.kotlin.jvm.internal.Intrinsics.g(homepage, o0);
        o0 = "tags";
        api.kotlin.jvm.internal.Intrinsics.g(tags, o0);
        ((api.java.lang.Object) self).$init();
        ((api.p1.Filter) self).e = id;
        ((api.p1.Filter) self).displayOrder = displayOrder;
        ((api.p1.Filter) self).name = name;
        ((api.p1.Filter) self).description = description;
        ((api.p1.Filter) self).version = version;
        ((api.p1.Filter) self).group = group;
        ((api.p1.Filter) self).subscriptionUrl = subscriptionUrl;
        ((api.p1.Filter) self).homepage = homepage;
        ((api.p1.Filter) self).tags = tags;
        ((api.p1.Filter) self).lastTimeDownloaded = lastTimeDownloaded;
        return;
    }

    /** a()Ljava/lang/String; */
    public static Object getDescription(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.p1.Filter) self).description;
        return o0;
    }

    /** b()I */
    public static int getDisplayOrder(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.p1.Filter) self).displayOrder;
        return i0;
    }

    /** c()Lcom/adguard/android/model/filter/FilterGroup; */
    public static Object getGroup(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.p1.Filter) self).group;
        return o0;
    }

    /** d()Ljava/lang/String; */
    public static Object getHomepage(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.p1.Filter) self).homepage;
        return o0;
    }

    /** e()I */
    public static int getId(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.p1.Filter) self).e;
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
                    i1 = (other instanceof api.p1.Filter ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    return i2;
                case 4:
                    i1 = ((api.p1.Filter) self).e;
                    other = bridge.Runtime.cast(other, api.p1.Filter.class);
                    i3 = ((api.p1.Filter) other).e;
                    if (i1 == i3) { block = 6; continue; }
                case 5:
                    return i2;
                case 6:
                    i1 = ((api.p1.Filter) self).displayOrder;
                    i3 = ((api.p1.Filter) other).displayOrder;
                    if (i1 == i3) { block = 8; continue; }
                case 7:
                    return i2;
                case 8:
                    o1 = ((api.p1.Filter) self).name;
                    o3 = ((api.p1.Filter) other).name;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 10; continue; }
                case 9:
                    return i2;
                case 10:
                    o1 = ((api.p1.Filter) self).description;
                    o3 = ((api.p1.Filter) other).description;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 12; continue; }
                case 11:
                    return i2;
                case 12:
                    o1 = ((api.p1.Filter) self).version;
                    o3 = ((api.p1.Filter) other).version;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 14; continue; }
                case 13:
                    return i2;
                case 14:
                    o1 = ((api.p1.Filter) self).group;
                    o3 = ((api.p1.Filter) other).group;
                    if (o1 == o3) { block = 16; continue; }
                case 15:
                    return i2;
                case 16:
                    o1 = ((api.p1.Filter) self).subscriptionUrl;
                    o3 = ((api.p1.Filter) other).subscriptionUrl;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 18; continue; }
                case 17:
                    return i2;
                case 18:
                    o1 = ((api.p1.Filter) self).homepage;
                    o3 = ((api.p1.Filter) other).homepage;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 20; continue; }
                case 19:
                    return i2;
                case 20:
                    o1 = ((api.p1.Filter) self).tags;
                    o3 = ((api.p1.Filter) other).tags;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 22; continue; }
                case 21:
                    return i2;
                case 22:
                    o1 = ((api.p1.Filter) self).lastTimeDownloaded;
                    other = ((api.p1.Filter) other).lastTimeDownloaded;
                    iA1 = api.kotlin.jvm.internal.Intrinsics.b(o1, other);
                    if (iA1 != 0) { block = 24; continue; }
                case 23:
                    return i2;
                case 24:
                    return i0;
            }
        }
    }

    /** f()Ljava/util/List; */
    public static Object getLanguageTags(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.p1.Filter) self).tags;
                    o1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o1).$init();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 4; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o3 = o2;
                    o3 = bridge.Runtime.cast(o3, api.p1.FilterTag.class);
                    i3 = ((api.p1.FilterTag) o3).c();
                    if (i3 == 0) { block = 1; continue; }
                case 3:
                    ((api.java.util.Collection) o1).add(o2);
                    block = 1; continue;
                case 4:
                    return o1;
            }
        }
    }

    /** g()Ljava/util/Date; */
    public static Object getLastTimeDownloaded(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.p1.Filter) self).lastTimeDownloaded;
        return o0;
    }

    /** h()Ljava/lang/String; */
    public static Object getName(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.p1.Filter) self).name;
        return o0;
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.p1.Filter) self).e;
                    i0 = i0 * 31;
                    i1 = ((api.p1.Filter) self).displayOrder;
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    o1 = ((api.p1.Filter) self).name;
                    i1 = ((api.java.lang.String) o1).$hashCode();
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    o1 = ((api.p1.Filter) self).description;
                    i2 = 0;
                    o2 = null;
                    if (o1 == null) { block = 2; continue; }
                case 1:
                    i1 = ((api.java.lang.String) o1).$hashCode();
                    block = 3; continue;
                case 2:
                    i1 = i2;
                case 3:
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    o1 = ((api.p1.Filter) self).version;
                    i1 = ((api.java.lang.String) o1).$hashCode();
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    o1 = ((api.p1.Filter) self).group;
                    if (o1 == null) { block = 5; continue; }
                case 4:
                    i1 = ((api.java.lang.Object) o1).$hashCode();
                    block = 6; continue;
                case 5:
                    i1 = i2;
                case 6:
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    o1 = ((api.p1.Filter) self).subscriptionUrl;
                    if (o1 == null) { block = 8; continue; }
                case 7:
                    i1 = ((api.java.lang.String) o1).$hashCode();
                    block = 9; continue;
                case 8:
                    i1 = i2;
                case 9:
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    o1 = ((api.p1.Filter) self).homepage;
                    i1 = ((api.java.lang.String) o1).$hashCode();
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    o1 = ((api.p1.Filter) self).tags;
                    i1 = ((api.java.lang.Object) o1).$hashCode();
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    o1 = ((api.p1.Filter) self).lastTimeDownloaded;
                    if (o1 == null) { block = 11; continue; }
                case 10:
                    i2 = ((api.java.util.Date) o1).$hashCode();
                case 11:
                    i0 = i0 + i2;
                    return i0;
            }
        }
    }

    /** i()Z */
    public static int getObsolete(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.p1.Filter) self).tags;
                    i1 = (o0 instanceof api.java.util.Collection ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 == 0) { block = 3; continue; }
                case 1:
                    i1 = ((api.java.util.Collection) o0).isEmpty();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    block = 7; continue;
                case 3:
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 4:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 7; continue; }
                case 5:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.p1.FilterTag.class);
                    i1 = ((api.p1.FilterTag) o1).d();
                    if (i1 == 0) { block = 4; continue; }
                case 6:
                    i2 = 1;
                case 7:
                    return i2;
            }
        }
    }

    /** j()Z */
    public static int getRecommended(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.p1.Filter) self).tags;
                    i1 = (o0 instanceof api.java.util.Collection ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 == 0) { block = 3; continue; }
                case 1:
                    i1 = ((api.java.util.Collection) o0).isEmpty();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    block = 7; continue;
                case 3:
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 4:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 7; continue; }
                case 5:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.p1.FilterTag.class);
                    i1 = ((api.p1.FilterTag) o1).f();
                    if (i1 == 0) { block = 4; continue; }
                case 6:
                    i2 = 1;
                case 7:
                    return i2;
            }
        }
    }

    /** k()Ljava/lang/String; */
    public static Object getSubscriptionUrl(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.p1.Filter) self).subscriptionUrl;
        return o0;
    }

    /** l()Ljava/util/List; */
    public static Object getTags(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.p1.Filter) self).tags;
        return o0;
    }

    /** m()Ljava/lang/String; */
    public static Object getVersion(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.p1.Filter) self).version;
        return o0;
    }

    /** n(Ljava/util/Collection;)Z */
    public static int n(Object self, Object languages) throws Throwable {
        Object o0 = null, o1 = null, o3 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "languages";
                    api.kotlin.jvm.internal.Intrinsics.g(languages, o0);
                    o0 = ((api.p1.Filter) self).getLanguageTags();
                    i1 = ((api.java.util.List) o0).isEmpty();
                    i2 = 1;
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    return i2;
                case 2:
                    i1 = ((api.java.util.Collection) o0).isEmpty();
                    i3 = 0;
                    o3 = null;
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    i2 = i3;
                    block = 8; continue;
                case 4:
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 5:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 3; continue; }
                case 6:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.p1.FilterTag.class);
                    o1 = ((api.p1.FilterTag) o1).b();
                    i4 = api.N8.o.y(o1);
                    i4 = i4 ^ i2;
                    if (i4 == 0) { block = 5; continue; }
                case 7:
                    i1 = ((api.java.util.Collection) languages).contains(o1);
                    if (i1 == 0) { block = 5; continue; }
                case 8:
                    return i2;
            }
        }
    }

    /** o(Lcom/adguard/android/model/filter/FilterGroup;)V */
    public static void setGroup(Object self, Object arg1) throws Throwable {
        ((api.p1.Filter) self).group = arg1;
        return;
    }

    /** serialize(Lc4/b;)V */
    public static void serialize(Object self, Object view) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "view";
                    api.kotlin.jvm.internal.Intrinsics.g(view, o0);
                    i0 = ((api.p1.Filter) self).e;
                    o0 = api.java.lang.Integer.valueOf(i0);
                    o1 = "id";
                    ((api.c4.SerializedJsonView) view).j(o1, o0);
                    i0 = ((api.p1.Filter) self).displayOrder;
                    o0 = api.java.lang.Integer.valueOf(i0);
                    o1 = "displayOrder";
                    ((api.c4.SerializedJsonView) view).j(o1, o0);
                    o0 = "name";
                    o1 = ((api.p1.Filter) self).name;
                    ((api.c4.SerializedJsonView) view).e(o0, o1);
                    o0 = "description";
                    o1 = ((api.p1.Filter) self).description;
                    ((api.c4.SerializedJsonView) view).e(o0, o1);
                    o0 = "version";
                    o1 = ((api.p1.Filter) self).version;
                    ((api.c4.SerializedJsonView) view).e(o0, o1);
                    o0 = "subscriptionUrl";
                    o1 = ((api.p1.Filter) self).subscriptionUrl;
                    ((api.c4.SerializedJsonView) view).e(o0, o1);
                    o0 = "homepage";
                    o1 = ((api.p1.Filter) self).homepage;
                    ((api.c4.SerializedJsonView) view).e(o0, o1);
                    o0 = "tags";
                    o1 = ((api.p1.Filter) self).tags;
                    ((api.c4.SerializedJsonView) view).p(o0, o1);
                    o0 = ((api.p1.Filter) self).group;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o1 = "group";
                    o0 = ((api.java.lang.Enum) o0).name();
                    ((api.c4.SerializedJsonView) view).e(o1, o0);
                case 2:
                    o0 = ((api.p1.Filter) self).lastTimeDownloaded;
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    l0 = ((api.java.util.Date) o0).getTime();
                    o0 = api.java.lang.Long.valueOf(l0);
                    o1 = "lastTimeDownloaded";
                    ((api.c4.SerializedJsonView) view).f(o1, o0);
                case 4:
                    return;
            }
        }
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0;
        i0 = ((api.p1.Filter) self).e;
        o1 = ((api.p1.Filter) self).name;
        o2 = ((api.p1.Filter) self).version;
        o3 = ((api.p1.Filter) self).group;
        o4 = ((api.p1.Filter) self).subscriptionUrl;
        o5 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o5).$init();
        o6 = "[id=";
        ((api.java.lang.StringBuilder) o5).append(o6);
        ((api.java.lang.StringBuilder) o5).append(i0);
        o0 = " name=\'";
        ((api.java.lang.StringBuilder) o5).append(o0);
        ((api.java.lang.StringBuilder) o5).append(o1);
        o0 = "\' version=\'";
        ((api.java.lang.StringBuilder) o5).append(o0);
        ((api.java.lang.StringBuilder) o5).append(o2);
        o0 = "\' group=";
        ((api.java.lang.StringBuilder) o5).append(o0);
        ((api.java.lang.StringBuilder) o5).append$2(o3);
        o0 = " subscriptionUrl=\'";
        ((api.java.lang.StringBuilder) o5).append(o0);
        ((api.java.lang.StringBuilder) o5).append(o4);
        o0 = "\']";
        ((api.java.lang.StringBuilder) o5).append(o0);
        o0 = ((api.java.lang.StringBuilder) o5).$toString();
        return o0;
    }
}
