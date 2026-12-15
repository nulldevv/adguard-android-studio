package lowered.X1;

/** FiltersScreenSearch.kt (X1.t) */
public final class FiltersScreenSearch {
    /** LX1/t; */
    public static Object a;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.X1.FiltersScreenSearch.$allocate();
        ((api.X1.FiltersScreenSearch) o0).$init();
        api.X1.FiltersScreenSearch.a = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a(Ljava/util/List;)Ljava/lang/String; */
    public static Object a(Object self, Object filterIds) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "filterIds";
                    api.kotlin.jvm.internal.Intrinsics.g(filterIds, o0);
                    o0 = api.java.util.ArrayList.$allocate();
                    i1 = 10;
                    i1 = api.f7.q.x(filterIds, i1);
                    ((api.java.util.ArrayList) o0).$init(i1);
                    filterIds = ((api.java.lang.Iterable) filterIds).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) filterIds).hasNext();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) filterIds).next();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.Number.class);
                    i1 = ((api.java.lang.Number) o1).intValue();
                    o1 = api.java.lang.String.valueOf(i1);
                    ((api.java.util.Collection) o0).add(o1);
                    block = 1; continue;
                case 3:
                    filterIds = "ids";
                    filterIds = ((api.X1.FiltersScreenSearch) self).b(filterIds, o0);
                    return filterIds;
            }
        }
    }

    /** b(Ljava/lang/String;Ljava/util/List;)Ljava/lang/String; */
    public static Object b(Object self, Object tag, Object values) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o8 = null;
        int i0 = 0, i1 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.util.List) values).size();
                    i1 = 1;
                    if (i0 != i1) { block = 2; continue; }
                case 1:
                    values = api.f7.q.M0(values);
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    ((api.java.lang.StringBuilder) o0).append(tag);
                    tag = ":\"";
                    ((api.java.lang.StringBuilder) o0).append(tag);
                    ((api.java.lang.StringBuilder) o0).append$2(values);
                    tag = "\"";
                    ((api.java.lang.StringBuilder) o0).append(tag);
                    tag = ((api.java.lang.StringBuilder) o0).$toString();
                    block = 3; continue;
                case 2:
                    i7 = 56;
                    i8 = 0;
                    o8 = null;
                    o1 = "\",\"";
                    o2 = "[\"";
                    o3 = "\"]";
                    i4 = 0;
                    o4 = null;
                    i5 = 0;
                    o5 = null;
                    i6 = 0;
                    o6 = null;
                    o0 = values;
                    values = api.f7.q.u0(o0, o1, o2, o3, i4, o5, o6, i7, o8);
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    ((api.java.lang.StringBuilder) o0).append(tag);
                    tag = ":";
                    ((api.java.lang.StringBuilder) o0).append(tag);
                    ((api.java.lang.StringBuilder) o0).append(values);
                    tag = ((api.java.lang.StringBuilder) o0).$toString();
                case 3:
                    return tag;
            }
        }
    }

    /** c(Lo2/D0;Ljava/lang/String;)Z */
    public static int c(Object self, Object row, Object query) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "row";
                    api.kotlin.jvm.internal.Intrinsics.g(row, o0);
                    o0 = "query";
                    api.kotlin.jvm.internal.Intrinsics.g(query, o0);
                    o0 = ((api.X1.FiltersScreenSearch) self).d(query);
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    o1 = ((api.X1.FiltersScreenSearch$b) o0).a();
                    if (o1 == null) { block = 3; continue; }
                case 2:
                    o2 = api.java.util.Locale.ROOT;
                    o1 = ((api.java.lang.String) o1).toLowerCase(o2);
                    o2 = "toLowerCase(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o1, o2);
                    block = 4; continue;
                case 3:
                    i1 = 0;
                    o1 = null;
                case 4:
                    o2 = "group";
                    i2 = api.kotlin.jvm.internal.Intrinsics.b(o1, o2);
                    if (i2 == 0) { block = 6; continue; }
                case 5:
                    o1 = api.X1.FiltersScreenSearch$a$a.a;
                    block = 9; continue;
                case 6:
                    o2 = "ids";
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o2);
                    if (i1 == 0) { block = 8; continue; }
                case 7:
                    o1 = api.X1.FiltersScreenSearch$a$b.a;
                    block = 9; continue;
                case 8:
                    o1 = api.X1.FiltersScreenSearch$a$c.a;
                case 9:
                    iA1 = ((api.X1.FiltersScreenSearch$a) o1).a(row, query, o0);
                    return iA1;
            }
        }
    }

    /** d(Ljava/lang/String;)LX1/t$b; */
    public static Object d(Object self, Object query) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o10 = null;
        int i0 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    o1 = api.N8.Regex$k.$allocate();
                    o2 = "(\\w+):\\s*(\\[.*?\\]|\".*?\")";
                    ((api.N8.Regex$k) o1).$init(o2);
                    i2 = 0;
                    o2 = null;
                    i3 = 2;
                    i4 = 0;
                    o4 = null;
                    query = api.N8.Regex$k.c(o1, query, i2, i3, o4);
                    if (query != null) { block = 2; continue; }
                case 1:
                    return o4;
                case 2:
                    o1 = ((api.N8.MatchResult$i) query).b();
                    o1 = ((api.java.util.List) o1).get(i0);
                    o1 = bridge.Runtime.cast(o1, api.java.lang.String.class);
                    query = ((api.N8.MatchResult$i) query).b();
                    query = ((api.java.util.List) query).get(i3);
                    query = bridge.Runtime.cast(query, api.java.lang.String.class);
                    o5 = "[";
                    i3 = api.N8.o.K(query, o5, i2, i3, o4);
                    i4 = 34;
                    if (i3 == 0) { block = 6; continue; }
                case 3:
                    query = api.N8.o.h1(query, i0);
                    o5 = api.N8.o.i1(query, i0);
                    query = "\",\"";
                    o6 = new api.java.lang.String[] {(api.java.lang.String) query};
                    i9 = 6;
                    i10 = 0;
                    o10 = null;
                    i7 = 0;
                    o7 = null;
                    i8 = 0;
                    o8 = null;
                    query = api.N8.o.D0(o5, o6, i7, i8, i9, o10);
                    o3 = api.java.util.ArrayList.$allocate();
                    i5 = 10;
                    i5 = api.f7.q.x(query, i5);
                    ((api.java.util.ArrayList) o3).$init(i5);
                    query = ((api.java.lang.Iterable) query).iterator();
                case 4:
                    i5 = ((api.java.util.Iterator) query).hasNext();
                    if (i5 == 0) { block = 7; continue; }
                case 5:
                    o5 = ((api.java.util.Iterator) query).next();
                    o5 = bridge.Runtime.cast(o5, api.java.lang.String.class);
                    o6 = new char[i0];
                    ((char[]) o6)[i2] = (char) i4;
                    o5 = api.N8.o.d1(o5, o6);
                    ((api.java.util.Collection) o3).add(o5);
                    block = 4; continue;
                case 6:
                    o0 = new char[i0];
                    ((char[]) o0)[i2] = (char) i4;
                    query = api.N8.o.d1(query, o0);
                    o3 = api.f7.q.e(query);
                case 7:
                    query = api.X1.FiltersScreenSearch$b.$allocate();
                    ((api.X1.FiltersScreenSearch$b) query).$init(o1, o3);
                    return query;
            }
        }
    }
}
