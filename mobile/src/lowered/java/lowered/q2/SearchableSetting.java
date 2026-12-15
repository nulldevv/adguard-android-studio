package lowered.q2;

/** SearchableSetting.kt (q2.c) */
public final class SearchableSetting {
    /** Lo2/k; */
    public Object row;
    public String categoryTitle;
    public String categorySummary;
    /** Ljava/util/List; */
    public Object searchableTexts;

    /** <init>(Lo2/k;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V */
    public static void initialize(Object self, Object row, Object categoryTitle, Object categorySummary, Object searchableTexts) throws Throwable {
        Object o0 = null;
        o0 = "row";
        api.kotlin.jvm.internal.Intrinsics.g(row, o0);
        o0 = "categoryTitle";
        api.kotlin.jvm.internal.Intrinsics.g(categoryTitle, o0);
        o0 = "searchableTexts";
        api.kotlin.jvm.internal.Intrinsics.g(searchableTexts, o0);
        ((api.java.lang.Object) self).$init();
        ((api.q2.SearchableSetting) self).row = row;
        ((api.q2.SearchableSetting) self).categoryTitle = categoryTitle;
        ((api.q2.SearchableSetting) self).categorySummary = categorySummary;
        ((api.q2.SearchableSetting) self).searchableTexts = searchableTexts;
        return;
    }

    /** a()Ljava/lang/String; */
    public static Object getCategorySummary(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.q2.SearchableSetting) self).categorySummary;
        return o0;
    }

    /** b()Ljava/lang/String; */
    public static Object getCategoryTitle(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.q2.SearchableSetting) self).categoryTitle;
        return o0;
    }

    /** c()Lo2/k; */
    public static Object getRow(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.q2.SearchableSetting) self).row;
        return o0;
    }

    /** d(Ljava/lang/String;)Z */
    public static int d(Object self, Object query) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "query";
                    api.kotlin.jvm.internal.Intrinsics.g(query, o0);
                    query = api.r2.SearchQueryNormalization.b(query);
                    i0 = api.N8.o.y(query);
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    o0 = ((api.q2.SearchableSetting) self).searchableTexts;
                    i2 = (o0 instanceof api.java.util.Collection ? 1 : 0);
                    if (i2 == 0) { block = 5; continue; }
                case 3:
                    i2 = ((api.java.util.Collection) o0).isEmpty();
                    if (i2 == 0) { block = 5; continue; }
                case 4:
                    block = 9; continue;
                case 5:
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 6:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 9; continue; }
                case 7:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.java.lang.String.class);
                    i3 = 1;
                    i2 = api.N8.o.N(o2, query, i3);
                    if (i2 == 0) { block = 6; continue; }
                case 8:
                    i1 = i3;
                case 9:
                    return i1;
            }
        }
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object other) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (other instanceof api.q2.SearchableSetting ? 1 : 0);
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    o0 = ((api.q2.SearchableSetting) self).row;
                    o0 = ((api.o2.CatalogRow) o0).a();
                    o0 = ((api.o2.SettingDescriptor) o0).getKey();
                    other = bridge.Runtime.cast(other, api.q2.SearchableSetting.class);
                    o1 = ((api.q2.SearchableSetting) other).row;
                    o1 = ((api.o2.CatalogRow) o1).a();
                    o1 = ((api.o2.SettingDescriptor) o1).getKey();
                    i0 = api.kotlin.jvm.internal.Intrinsics.b(o0, o1);
                    if (i0 == 0) { block = 4; continue; }
                case 2:
                    o0 = ((api.q2.SearchableSetting) self).row;
                    o0 = ((api.o2.CatalogRow) o0).b();
                    other = ((api.q2.SearchableSetting) other).row;
                    other = ((api.o2.CatalogRow) other).b();
                    iA1 = api.kotlin.jvm.internal.Intrinsics.b(o0, other);
                    if (iA1 == 0) { block = 4; continue; }
                case 3:
                    iA1 = 1;
                    block = 5; continue;
                case 4:
                    iA1 = 0;
                    other = null;
                case 5:
                    return iA1;
            }
        }
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        o0 = ((api.q2.SearchableSetting) self).row;
        o0 = ((api.o2.CatalogRow) o0).a();
        o0 = ((api.o2.SettingDescriptor) o0).getKey();
        i0 = ((api.java.lang.Object) o0).$hashCode();
        i0 = i0 * 31;
        o1 = ((api.q2.SearchableSetting) self).row;
        o1 = ((api.o2.CatalogRow) o1).b();
        i1 = ((api.o2.RowSnapshot) o1).$hashCode();
        i0 = i0 + i1;
        return i0;
    }
}
