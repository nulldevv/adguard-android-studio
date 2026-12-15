package lowered.r1;

/** FilterLocalizationsJson.kt (r1.a) */
public final class FilterLocalizationsJson {
    /** Lr1/a$c; */
    public static Object j;
    /** LX3/a; */
    public static Object k;
    /** LX3/a; */
    public static Object l;
    /** Ljava/util/Map; */
    public Object filters;
    /** Ljava/util/Map; */
    public Object tags;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.r1.FilterLocalizationsJson$c.$allocate();
        i1 = 0;
        o1 = null;
        ((api.r1.FilterLocalizationsJson$c) o0).$init(o1);
        api.r1.FilterLocalizationsJson.j = o0;
        o0 = api.b4.ObjectValueMapDeserializers$b.$allocate();
        o1 = api.r1.FilterLocalizationsJson$b.e;
        ((api.b4.ObjectValueMapDeserializers$b) o0).$init(o1);
        api.r1.FilterLocalizationsJson.k = o0;
        o0 = api.b4.ObjectValueMapDeserializers$a.$allocate();
        o1 = api.r1.FilterLocalizationsJson$a.e;
        ((api.b4.ObjectValueMapDeserializers$a) o0).$init(o1);
        api.r1.FilterLocalizationsJson.l = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        i0 = 0;
        o0 = null;
        i1 = 3;
        ((api.r1.FilterLocalizationsJson) self).$init(o0, o0, i1, o0);
        return;
    }

    /** <init>(Ljava/util/Map;Ljava/util/Map;)V */
    public static void initialize$2(Object self, Object filters, Object tags) throws Throwable {
        Object o0 = null;
        o0 = "filters";
        api.kotlin.jvm.internal.Intrinsics.g(filters, o0);
        o0 = "tags";
        api.kotlin.jvm.internal.Intrinsics.g(tags, o0);
        ((api.java.lang.Object) self).$init();
        ((api.r1.FilterLocalizationsJson) self).filters = filters;
        ((api.r1.FilterLocalizationsJson) self).tags = tags;
        return;
    }

    /** <init>(Ljava/util/Map;Ljava/util/Map;ILkotlin/jvm/internal/h;)V */
    public static void initialize$3(Object self, Object arg1, Object arg2, int arg3, Object arg4) throws Throwable {
        int iA4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA4 = arg3 & 1;
                    if (iA4 == 0) { block = 2; continue; }
                case 1:
                    arg1 = api.f7.L.h();
                case 2:
                    arg3 = arg3 & 2;
                    if (arg3 == 0) { block = 4; continue; }
                case 3:
                    arg2 = api.f7.L.h();
                case 4:
                    ((api.r1.FilterLocalizationsJson) self).$init(arg1, arg2);
                    return;
            }
        }
    }

    /** a()LX3/a; */
    public static Object a() throws Throwable {
        Object o0 = null;
        o0 = api.r1.FilterLocalizationsJson.l;
        return o0;
    }

    /** b()LX3/a; */
    public static Object b() throws Throwable {
        Object o0 = null;
        o0 = api.r1.FilterLocalizationsJson.k;
        return o0;
    }

    /** c()Ljava/util/Map; */
    public static Object getFilters(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.r1.FilterLocalizationsJson) self).filters;
        return o0;
    }

    /** d()Ljava/util/Map; */
    public static Object getTags(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.r1.FilterLocalizationsJson) self).tags;
        return o0;
    }

    /** serialize(Lc4/b;)V */
    public static void serialize(Object self, Object view) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "view";
        api.kotlin.jvm.internal.Intrinsics.g(view, o0);
        o0 = api.r1.FilterLocalizationsJson$d.$allocate();
        ((api.r1.FilterLocalizationsJson$d) o0).$init(self);
        o1 = "filters";
        ((api.c4.SerializedJsonView) view).b(o1, o0);
        o0 = api.r1.FilterLocalizationsJson$e.$allocate();
        ((api.r1.FilterLocalizationsJson$e) o0).$init(self);
        o1 = "tags";
        ((api.c4.SerializedJsonView) view).b(o1, o0);
        return;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        o0 = ((api.r1.FilterLocalizationsJson) self).filters;
        o1 = ((api.r1.FilterLocalizationsJson) self).tags;
        o2 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o2).$init();
        o3 = "FilterLocalizationsJson(filters=";
        ((api.java.lang.StringBuilder) o2).append(o3);
        ((api.java.lang.StringBuilder) o2).append$2(o0);
        o0 = ", tags=";
        ((api.java.lang.StringBuilder) o2).append(o0);
        ((api.java.lang.StringBuilder) o2).append$2(o1);
        o0 = ")";
        ((api.java.lang.StringBuilder) o2).append(o0);
        o0 = ((api.java.lang.StringBuilder) o2).$toString();
        return o0;
    }
}
