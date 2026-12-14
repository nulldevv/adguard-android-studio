package lowered.W;

/** W.a */
public final class a {
    /** LW/a$a; */
    public static Object j;
    /** Ljava/util/Map; */
    public Object e;
    /** Ljava/util/Map; */
    public Object i;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.W.a$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.W.a$a) o0).$init(o1);
        api.W.a.j = o0;
        return;
    }

    /** <init>(Ljava/util/Map;Ljava/util/Map;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.W.a) self).e = arg1;
        ((api.W.a) self).i = arg2;
        return;
    }

    /** a(Ljava/util/Map;Ljava/util/Map;)LW/a; */
    public static Object a(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = api.W.a.$allocate();
        ((api.W.a) o0).$init(arg1, arg2);
        return o0;
    }

    /** b()Ljava/util/Map; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.W.a) self).e;
        return o0;
    }

    /** c()Ljava/util/Map; */
    public static Object c(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.W.a) self).i;
        return o0;
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object arg1) throws Throwable {
        Object o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    if (self != arg1) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    i1 = (arg1 instanceof api.W.a ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    return i2;
                case 4:
                    arg1 = bridge.Runtime.cast(arg1, api.W.a.class);
                    o1 = ((api.W.a) self).e;
                    o3 = ((api.W.a) arg1).e;
                    i1 = api.kotlin.jvm.internal.p.a(o1, o3);
                    if (i1 != 0) { block = 6; continue; }
                case 5:
                    return i2;
                case 6:
                    o1 = ((api.W.a) self).i;
                    arg1 = ((api.W.a) arg1).i;
                    iA1 = api.kotlin.jvm.internal.p.a(o1, arg1);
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
                    o0 = ((api.W.a) self).e;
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
                    o2 = ((api.W.a) self).i;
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

    /** serialize(Lf3/b;)V */
    public static void serialize(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "view";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = ((api.W.a) self).e;
                    if (o0 == null) { block = 5; continue; }
                case 1:
                    o1 = api.J.b.FiltersLocalizations;
                    o1 = ((api.J.b) o1).getIdentifier();
                    o2 = api.java.util.LinkedHashMap.$allocate();
                    i3 = ((api.java.util.Map) o0).size();
                    i3 = api.n6.L.d(i3);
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
                    o5 = api.e3.c.$allocate();
                    ((api.e3.c) o5).$init(o3);
                    ((api.java.util.Map) o2).put(o4, o5);
                    block = 2; continue;
                case 4:
                    o0 = api.e3.c.$allocate();
                    ((api.e3.c) o0).$init(o2);
                    ((api.f3.b) arg1).n(o1, o0);
                case 5:
                    o0 = ((api.W.a) self).i;
                    if (o0 == null) { block = 10; continue; }
                case 6:
                    o1 = api.J.b.TagsLocalizations;
                    o1 = ((api.J.b) o1).getIdentifier();
                    o2 = api.java.util.LinkedHashMap.$allocate();
                    i3 = ((api.java.util.Map) o0).size();
                    i3 = api.n6.L.d(i3);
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
                    o5 = api.e3.c.$allocate();
                    ((api.e3.c) o5).$init(o3);
                    ((api.java.util.Map) o2).put(o4, o5);
                    block = 7; continue;
                case 9:
                    o0 = api.e3.c.$allocate();
                    ((api.e3.c) o0).$init(o2);
                    ((api.f3.b) arg1).n(o1, o0);
                case 10:
                    return;
            }
        }
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        o0 = ((api.W.a) self).e;
        o1 = ((api.W.a) self).i;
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
