package lowered.A;

/** ExtensionMeta.kt (A.c) */
public final class ExtensionMeta {
    /** LA/c$a; */
    public static Object u;
    public String name;
    public String description;
    public String version;
    /** Ljava/util/List; */
    public Object match;
    /** Ljava/util/List; */
    public Object include;
    /** Ljava/util/List; */
    public Object exclude;
    public String downloadUrl;
    public String updateUrl;
    public String homepageUrl;
    /** Ljava/lang/Boolean; */
    public Object isStyle;
    /** Ljava/lang/Boolean; */
    public Object unsafeCspRequired;
    /** Ljava/util/Map; */
    public Object nameTranslations;
    /** Ljava/util/Map; */
    public Object descriptionTranslations;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.A.ExtensionMeta$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.A.ExtensionMeta$a) o0).$init(o1);
        api.A.ExtensionMeta.u = o0;
        return;
    }

    /** <init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;)V */
    public static void initialize(Object self, Object name, Object description, Object version, Object match, Object include, Object exclude, Object downloadUrl, Object updateUrl, Object homepageUrl, Object isStyle, Object unsafeCspRequired) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.A.ExtensionMeta) self).name = name;
        ((api.A.ExtensionMeta) self).description = description;
        ((api.A.ExtensionMeta) self).version = version;
        ((api.A.ExtensionMeta) self).match = match;
        ((api.A.ExtensionMeta) self).include = include;
        ((api.A.ExtensionMeta) self).exclude = exclude;
        ((api.A.ExtensionMeta) self).downloadUrl = downloadUrl;
        ((api.A.ExtensionMeta) self).updateUrl = updateUrl;
        ((api.A.ExtensionMeta) self).homepageUrl = homepageUrl;
        ((api.A.ExtensionMeta) self).isStyle2 = isStyle;
        ((api.A.ExtensionMeta) self).unsafeCspRequired = unsafeCspRequired;
        name = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) name).$init();
        ((api.A.ExtensionMeta) self).nameTranslations = name;
        name = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) name).$init();
        ((api.A.ExtensionMeta) self).descriptionTranslations = name;
        return;
    }

    /** a(LA/c;)Ljava/util/Map; */
    public static Object a(Object arg1) throws Throwable {
        arg1 = ((api.A.ExtensionMeta) arg1).descriptionTranslations;
        return arg1;
    }

    /** b(LA/c;)Ljava/util/Map; */
    public static Object b(Object arg1) throws Throwable {
        arg1 = ((api.A.ExtensionMeta) arg1).nameTranslations;
        return arg1;
    }

    /** c()Ljava/lang/String; */
    public static Object getDownloadUrl(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.A.ExtensionMeta) self).downloadUrl;
        return o0;
    }

    /** d()Ljava/lang/String; */
    public static Object getName(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.A.ExtensionMeta) self).name;
        return o0;
    }

    /** e()Ljava/lang/String; */
    public static Object getUrlForUpdate(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.A.ExtensionMeta) self).updateUrl;
                    i0 = ((api.A.ExtensionMeta) self).h(o0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.A.ExtensionMeta) self).updateUrl;
                    return o0;
                case 2:
                    o0 = ((api.A.ExtensionMeta) self).downloadUrl;
                    i0 = ((api.A.ExtensionMeta) self).h(o0);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    o0 = ((api.A.ExtensionMeta) self).downloadUrl;
                    return o0;
                case 4:
                    i0 = 0;
                    o0 = null;
                    return o0;
            }
        }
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
                    i1 = (other instanceof api.A.ExtensionMeta ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    return i2;
                case 4:
                    other = bridge.Runtime.cast(other, api.A.ExtensionMeta.class);
                    o1 = ((api.A.ExtensionMeta) self).name;
                    o3 = ((api.A.ExtensionMeta) other).name;
                    i1 = api.kotlin.jvm.internal.Intrinsics.a(o1, o3);
                    if (i1 != 0) { block = 6; continue; }
                case 5:
                    return i2;
                case 6:
                    o1 = ((api.A.ExtensionMeta) self).description;
                    o3 = ((api.A.ExtensionMeta) other).description;
                    i1 = api.kotlin.jvm.internal.Intrinsics.a(o1, o3);
                    if (i1 != 0) { block = 8; continue; }
                case 7:
                    return i2;
                case 8:
                    o1 = ((api.A.ExtensionMeta) self).version;
                    o3 = ((api.A.ExtensionMeta) other).version;
                    i1 = api.kotlin.jvm.internal.Intrinsics.a(o1, o3);
                    if (i1 != 0) { block = 10; continue; }
                case 9:
                    return i2;
                case 10:
                    o1 = ((api.A.ExtensionMeta) self).match;
                    o3 = ((api.A.ExtensionMeta) other).match;
                    i1 = api.kotlin.jvm.internal.Intrinsics.a(o1, o3);
                    if (i1 != 0) { block = 12; continue; }
                case 11:
                    return i2;
                case 12:
                    o1 = ((api.A.ExtensionMeta) self).include;
                    o3 = ((api.A.ExtensionMeta) other).include;
                    i1 = api.kotlin.jvm.internal.Intrinsics.a(o1, o3);
                    if (i1 != 0) { block = 14; continue; }
                case 13:
                    return i2;
                case 14:
                    o1 = ((api.A.ExtensionMeta) self).exclude;
                    o3 = ((api.A.ExtensionMeta) other).exclude;
                    i1 = api.kotlin.jvm.internal.Intrinsics.a(o1, o3);
                    if (i1 != 0) { block = 16; continue; }
                case 15:
                    return i2;
                case 16:
                    o1 = ((api.A.ExtensionMeta) self).downloadUrl;
                    o3 = ((api.A.ExtensionMeta) other).downloadUrl;
                    i1 = api.kotlin.jvm.internal.Intrinsics.a(o1, o3);
                    if (i1 != 0) { block = 18; continue; }
                case 17:
                    return i2;
                case 18:
                    o1 = ((api.A.ExtensionMeta) self).updateUrl;
                    o3 = ((api.A.ExtensionMeta) other).updateUrl;
                    i1 = api.kotlin.jvm.internal.Intrinsics.a(o1, o3);
                    if (i1 != 0) { block = 20; continue; }
                case 19:
                    return i2;
                case 20:
                    o1 = ((api.A.ExtensionMeta) self).homepageUrl;
                    o3 = ((api.A.ExtensionMeta) other).homepageUrl;
                    i1 = api.kotlin.jvm.internal.Intrinsics.a(o1, o3);
                    if (i1 != 0) { block = 22; continue; }
                case 21:
                    return i2;
                case 22:
                    o1 = ((api.A.ExtensionMeta) self).isStyle2;
                    o3 = ((api.A.ExtensionMeta) other).isStyle2;
                    i1 = api.kotlin.jvm.internal.Intrinsics.a(o1, o3);
                    if (i1 != 0) { block = 24; continue; }
                case 23:
                    return i2;
                case 24:
                    o1 = ((api.A.ExtensionMeta) self).unsafeCspRequired;
                    other = ((api.A.ExtensionMeta) other).unsafeCspRequired;
                    iA1 = api.kotlin.jvm.internal.Intrinsics.a(o1, other);
                    if (iA1 != 0) { block = 26; continue; }
                case 25:
                    return i2;
                case 26:
                    return i0;
            }
        }
    }

    /** f()Ljava/lang/String; */
    public static Object getVersion(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.A.ExtensionMeta) self).version;
        return o0;
    }

    /** g()Ljava/lang/Boolean; */
    public static Object isStyle(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.A.ExtensionMeta) self).isStyle2;
        return o0;
    }

    /** h(Ljava/lang/String;)Z */
    public static int h(Object self, Object url) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (url == null) { block = 5; continue; }
                case 1:
                    i0 = api.V7.o.y(url);
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    block = 5; continue;
                case 3:
                    o0 = api.t4.Urlizer.a;
                    iA1 = ((api.t4.Urlizer) o0).h(url);
                    if (iA1 != 0) { block = 5; continue; }
                case 4:
                    iA1 = 1;
                    block = 6; continue;
                case 5:
                    iA1 = 0;
                    url = null;
                case 6:
                    return iA1;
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
                    o0 = ((api.A.ExtensionMeta) self).name;
                    i1 = 0;
                    o1 = null;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i0 = i1;
                    block = 3; continue;
                case 2:
                    i0 = ((api.java.lang.String) o0).$hashCode();
                case 3:
                    i0 = i0 * 31;
                    o2 = ((api.A.ExtensionMeta) self).description;
                    if (o2 != null) { block = 5; continue; }
                case 4:
                    i2 = i1;
                    block = 6; continue;
                case 5:
                    i2 = ((api.java.lang.String) o2).$hashCode();
                case 6:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.A.ExtensionMeta) self).version;
                    if (o2 != null) { block = 8; continue; }
                case 7:
                    i2 = i1;
                    block = 9; continue;
                case 8:
                    i2 = ((api.java.lang.String) o2).$hashCode();
                case 9:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.A.ExtensionMeta) self).match;
                    if (o2 != null) { block = 11; continue; }
                case 10:
                    i2 = i1;
                    block = 12; continue;
                case 11:
                    i2 = ((api.java.lang.Object) o2).$hashCode();
                case 12:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.A.ExtensionMeta) self).include;
                    if (o2 != null) { block = 14; continue; }
                case 13:
                    i2 = i1;
                    block = 15; continue;
                case 14:
                    i2 = ((api.java.lang.Object) o2).$hashCode();
                case 15:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.A.ExtensionMeta) self).exclude;
                    if (o2 != null) { block = 17; continue; }
                case 16:
                    i2 = i1;
                    block = 18; continue;
                case 17:
                    i2 = ((api.java.lang.Object) o2).$hashCode();
                case 18:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.A.ExtensionMeta) self).downloadUrl;
                    if (o2 != null) { block = 20; continue; }
                case 19:
                    i2 = i1;
                    block = 21; continue;
                case 20:
                    i2 = ((api.java.lang.String) o2).$hashCode();
                case 21:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.A.ExtensionMeta) self).updateUrl;
                    if (o2 != null) { block = 23; continue; }
                case 22:
                    i2 = i1;
                    block = 24; continue;
                case 23:
                    i2 = ((api.java.lang.String) o2).$hashCode();
                case 24:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.A.ExtensionMeta) self).homepageUrl;
                    if (o2 != null) { block = 26; continue; }
                case 25:
                    i2 = i1;
                    block = 27; continue;
                case 26:
                    i2 = ((api.java.lang.String) o2).$hashCode();
                case 27:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.A.ExtensionMeta) self).isStyle2;
                    if (o2 != null) { block = 29; continue; }
                case 28:
                    i2 = i1;
                    block = 30; continue;
                case 29:
                    i2 = ((api.java.lang.Object) o2).$hashCode();
                case 30:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.A.ExtensionMeta) self).unsafeCspRequired;
                    if (o2 != null) { block = 32; continue; }
                case 31:
                    block = 33; continue;
                case 32:
                    i1 = ((api.java.lang.Object) o2).$hashCode();
                case 33:
                    i0 = i0 + i1;
                    return i0;
            }
        }
    }

    /** i(Ljava/lang/Boolean;)V */
    public static void setIsStyle(Object self, Object arg1) throws Throwable {
        ((api.A.ExtensionMeta) self).isStyle2 = arg1;
        return;
    }

    /** serialize(Lf3/b;)V */
    public static void serialize(Object self, Object view) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "view";
                    api.kotlin.jvm.internal.Intrinsics.f(view, o0);
                    o0 = "name";
                    o1 = ((api.A.ExtensionMeta) self).name;
                    ((api.f3.SerializedJsonView) view).b(o0, o1);
                    o0 = "description";
                    o1 = ((api.A.ExtensionMeta) self).description;
                    ((api.f3.SerializedJsonView) view).b(o0, o1);
                    o0 = "version";
                    o1 = ((api.A.ExtensionMeta) self).version;
                    ((api.f3.SerializedJsonView) view).b(o0, o1);
                    o0 = ((api.A.ExtensionMeta) self).downloadUrl;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o1 = "downloadURL";
                    ((api.f3.SerializedJsonView) view).b(o1, o0);
                case 2:
                    o0 = ((api.A.ExtensionMeta) self).updateUrl;
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    o1 = "updateURL";
                    ((api.f3.SerializedJsonView) view).b(o1, o0);
                case 4:
                    o0 = ((api.A.ExtensionMeta) self).homepageUrl;
                    if (o0 == null) { block = 6; continue; }
                case 5:
                    o1 = "homepageURL";
                    ((api.f3.SerializedJsonView) view).b(o1, o0);
                case 6:
                    o0 = ((api.A.ExtensionMeta) self).isStyle2;
                    if (o0 == null) { block = 8; continue; }
                case 7:
                    o1 = "is_style";
                    ((api.f3.SerializedJsonView) view).l(o1, o0);
                case 8:
                    o0 = ((api.A.ExtensionMeta) self).unsafeCspRequired;
                    if (o0 == null) { block = 10; continue; }
                case 9:
                    o1 = "unsafe_csp_required";
                    ((api.f3.SerializedJsonView) view).l(o1, o0);
                case 10:
                    o0 = ((api.A.ExtensionMeta) self).match;
                    if (o0 == null) { block = 12; continue; }
                case 11:
                    o1 = "match";
                    o2 = api.A.ExtensionMeta$b.e;
                    ((api.f3.SerializedJsonView) view).e(o1, o0, o2);
                case 12:
                    o0 = ((api.A.ExtensionMeta) self).include;
                    if (o0 == null) { block = 14; continue; }
                case 13:
                    o1 = "include";
                    o2 = api.A.ExtensionMeta$c.e;
                    ((api.f3.SerializedJsonView) view).e(o1, o0, o2);
                case 14:
                    o0 = ((api.A.ExtensionMeta) self).exclude;
                    if (o0 == null) { block = 16; continue; }
                case 15:
                    o1 = "exclude";
                    o2 = api.A.ExtensionMeta$d.e;
                    ((api.f3.SerializedJsonView) view).e(o1, o0, o2);
                case 16:
                    o0 = ((api.A.ExtensionMeta) self).nameTranslations;
                    o0 = ((api.java.util.Map) o0).entrySet();
                    o0 = ((api.java.util.Set) o0).iterator();
                case 17:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 19; continue; }
                case 18:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.java.util.Map$Entry.class);
                    o2 = ((api.java.util.Map$Entry) o1).getKey();
                    o2 = bridge.Runtime.cast(o2, api.java.lang.String.class);
                    o1 = ((api.java.util.Map$Entry) o1).getValue();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.String.class);
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    o4 = "name:";
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    ((api.java.lang.StringBuilder) o3).append(o2);
                    o2 = ((api.java.lang.StringBuilder) o3).$toString();
                    ((api.f3.SerializedJsonView) view).b(o2, o1);
                    block = 17; continue;
                case 19:
                    o0 = ((api.A.ExtensionMeta) self).descriptionTranslations;
                    o0 = ((api.java.util.Map) o0).entrySet();
                    o0 = ((api.java.util.Set) o0).iterator();
                case 20:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 22; continue; }
                case 21:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.java.util.Map$Entry.class);
                    o2 = ((api.java.util.Map$Entry) o1).getKey();
                    o2 = bridge.Runtime.cast(o2, api.java.lang.String.class);
                    o1 = ((api.java.util.Map$Entry) o1).getValue();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.String.class);
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    o4 = "description:";
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    ((api.java.lang.StringBuilder) o3).append(o2);
                    o2 = ((api.java.lang.StringBuilder) o3).$toString();
                    ((api.f3.SerializedJsonView) view).b(o2, o1);
                    block = 20; continue;
                case 22:
                    return;
            }
        }
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null;
        o0 = ((api.A.ExtensionMeta) self).name;
        o1 = ((api.A.ExtensionMeta) self).description;
        o2 = ((api.A.ExtensionMeta) self).version;
        o3 = ((api.A.ExtensionMeta) self).match;
        o4 = ((api.A.ExtensionMeta) self).include;
        o5 = ((api.A.ExtensionMeta) self).exclude;
        o6 = ((api.A.ExtensionMeta) self).downloadUrl;
        o7 = ((api.A.ExtensionMeta) self).updateUrl;
        o8 = ((api.A.ExtensionMeta) self).homepageUrl;
        o9 = ((api.A.ExtensionMeta) self).isStyle2;
        o10 = ((api.A.ExtensionMeta) self).unsafeCspRequired;
        o11 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o11).$init();
        o12 = "ExtensionMeta(name=";
        ((api.java.lang.StringBuilder) o11).append(o12);
        ((api.java.lang.StringBuilder) o11).append(o0);
        o0 = ", description=";
        ((api.java.lang.StringBuilder) o11).append(o0);
        ((api.java.lang.StringBuilder) o11).append(o1);
        o0 = ", version=";
        ((api.java.lang.StringBuilder) o11).append(o0);
        ((api.java.lang.StringBuilder) o11).append(o2);
        o0 = ", match=";
        ((api.java.lang.StringBuilder) o11).append(o0);
        ((api.java.lang.StringBuilder) o11).append$2(o3);
        o0 = ", include=";
        ((api.java.lang.StringBuilder) o11).append(o0);
        ((api.java.lang.StringBuilder) o11).append$2(o4);
        o0 = ", exclude=";
        ((api.java.lang.StringBuilder) o11).append(o0);
        ((api.java.lang.StringBuilder) o11).append$2(o5);
        o0 = ", downloadUrl=";
        ((api.java.lang.StringBuilder) o11).append(o0);
        ((api.java.lang.StringBuilder) o11).append(o6);
        o0 = ", updateUrl=";
        ((api.java.lang.StringBuilder) o11).append(o0);
        ((api.java.lang.StringBuilder) o11).append(o7);
        o0 = ", homepageUrl=";
        ((api.java.lang.StringBuilder) o11).append(o0);
        ((api.java.lang.StringBuilder) o11).append(o8);
        o0 = ", isStyle=";
        ((api.java.lang.StringBuilder) o11).append(o0);
        ((api.java.lang.StringBuilder) o11).append$2(o9);
        o0 = ", unsafeCspRequired=";
        ((api.java.lang.StringBuilder) o11).append(o0);
        ((api.java.lang.StringBuilder) o11).append$2(o10);
        o0 = ")";
        ((api.java.lang.StringBuilder) o11).append(o0);
        o0 = ((api.java.lang.StringBuilder) o11).$toString();
        return o0;
    }
}
