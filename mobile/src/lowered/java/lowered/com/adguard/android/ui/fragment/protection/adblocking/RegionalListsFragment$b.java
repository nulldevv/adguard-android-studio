package lowered.com.adguard.android.ui.fragment.protection.adblocking;

/** RegionalListsFragment.kt (com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment$b) */
public final class RegionalListsFragment$b {
    public String name;
    /** LX4/a; */
    public Object colorStrategy;
    /** Ljava/util/List; */
    public Object filters;
    /** LC5/a; */
    public Object filtersGroupEnabled;
    /** Lkotlin/jvm/functions/Function1; */
    public Object onCheckedChangeListener;

    /** <init>(Ljava/lang/String;LX4/a;Ljava/util/List;LC5/a;Lkotlin/jvm/functions/Function1;)V */
    public static void initialize(Object self, Object name, Object colorStrategy, Object filters, Object filtersGroupEnabled, Object onCheckedChangeListener) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null;
        int i2 = 0, i7 = 0, i8 = 0, i9 = 0;
        o0 = "name";
        api.kotlin.jvm.internal.Intrinsics.g(name, o0);
        o0 = "colorStrategy";
        api.kotlin.jvm.internal.Intrinsics.g(colorStrategy, o0);
        o0 = "filters";
        api.kotlin.jvm.internal.Intrinsics.g(filters, o0);
        o0 = "filtersGroupEnabled";
        api.kotlin.jvm.internal.Intrinsics.g(filtersGroupEnabled, o0);
        o0 = "onCheckedChangeListener";
        api.kotlin.jvm.internal.Intrinsics.g(onCheckedChangeListener, o0);
        i2 = api.e.g.b4;
        o3 = api.com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment$b$a.$allocate();
        ((api.com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment$b$a) o3).$init(name, filtersGroupEnabled, colorStrategy, onCheckedChangeListener);
        o0 = api.com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment$b$b.$allocate();
        o4 = o0;
        o5 = name;
        o6 = colorStrategy;
        o7 = filters;
        o8 = filtersGroupEnabled;
        o9 = onCheckedChangeListener;
        ((api.com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment$b$b) o4).$init(o5, o6, o7, o8, o9);
        o5 = api.com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment$b$c.$allocate();
        ((api.com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment$b$c) o5).$init(name);
        o6 = api.com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment$b$d.$allocate();
        ((api.com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment$b$d) o6).$init(filtersGroupEnabled, colorStrategy);
        i8 = 32;
        i9 = 0;
        o9 = null;
        i7 = 0;
        o7 = null;
        o1 = self;
        ((api.N4.RecyclerEntities$B) o1).$init(i2, o3, o4, o5, o6, i7, i8, o9);
        ((api.com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment$b) self).name = name;
        ((api.com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment$b) self).colorStrategy = colorStrategy;
        ((api.com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment$b) self).filters = filters;
        ((api.com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment$b) self).filtersGroupEnabled = filtersGroupEnabled;
        ((api.com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment$b) self).onCheckedChangeListener = onCheckedChangeListener;
        return;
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
                    i1 = (other instanceof api.com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment$b ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    return i2;
                case 4:
                    other = bridge.Runtime.cast(other, api.com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment$b.class);
                    o1 = ((api.com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment$b) self).name;
                    o3 = ((api.com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment$b) other).name;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 6; continue; }
                case 5:
                    return i2;
                case 6:
                    o1 = ((api.com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment$b) self).colorStrategy;
                    o3 = ((api.com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment$b) other).colorStrategy;
                    if (o1 == o3) { block = 8; continue; }
                case 7:
                    return i2;
                case 8:
                    o1 = ((api.com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment$b) self).filters;
                    o3 = ((api.com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment$b) other).filters;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 10; continue; }
                case 9:
                    return i2;
                case 10:
                    o1 = ((api.com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment$b) self).filtersGroupEnabled;
                    o3 = ((api.com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment$b) other).filtersGroupEnabled;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 12; continue; }
                case 11:
                    return i2;
                case 12:
                    o1 = ((api.com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment$b) self).onCheckedChangeListener;
                    other = ((api.com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment$b) other).onCheckedChangeListener;
                    iA1 = api.kotlin.jvm.internal.Intrinsics.b(o1, other);
                    if (iA1 != 0) { block = 14; continue; }
                case 13:
                    return i2;
                case 14:
                    return i0;
            }
        }
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        o0 = ((api.com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment$b) self).name;
        i0 = ((api.java.lang.String) o0).$hashCode();
        i0 = i0 * 31;
        o1 = ((api.com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment$b) self).colorStrategy;
        i1 = ((api.java.lang.Object) o1).$hashCode();
        i0 = i0 + i1;
        i0 = i0 * 31;
        o1 = ((api.com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment$b) self).filters;
        i1 = ((api.java.lang.Object) o1).$hashCode();
        i0 = i0 + i1;
        i0 = i0 * 31;
        o1 = ((api.com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment$b) self).filtersGroupEnabled;
        i1 = ((api.java.lang.Object) o1).$hashCode();
        i0 = i0 + i1;
        i0 = i0 * 31;
        o1 = ((api.com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment$b) self).onCheckedChangeListener;
        i1 = ((api.java.lang.Object) o1).$hashCode();
        i0 = i0 + i1;
        return i0;
    }

    /** i()LX4/a; */
    public static Object getColorStrategy(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment$b) self).colorStrategy;
        return o0;
    }

    /** j()LC5/a; */
    public static Object getFiltersGroupEnabled(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment$b) self).filtersGroupEnabled;
        return o0;
    }

    /** k()Ljava/lang/String; */
    public static Object getName(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment$b) self).name;
        return o0;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        o0 = ((api.com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment$b) self).name;
        o1 = ((api.com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment$b) self).colorStrategy;
        o2 = ((api.com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment$b) self).filters;
        o3 = ((api.com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment$b) self).filtersGroupEnabled;
        o4 = ((api.com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment$b) self).onCheckedChangeListener;
        o5 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o5).$init();
        o6 = "FilterGroupEntity(name=";
        ((api.java.lang.StringBuilder) o5).append(o6);
        ((api.java.lang.StringBuilder) o5).append(o0);
        o0 = ", colorStrategy=";
        ((api.java.lang.StringBuilder) o5).append(o0);
        ((api.java.lang.StringBuilder) o5).append$2(o1);
        o0 = ", filters=";
        ((api.java.lang.StringBuilder) o5).append(o0);
        ((api.java.lang.StringBuilder) o5).append$2(o2);
        o0 = ", filtersGroupEnabled=";
        ((api.java.lang.StringBuilder) o5).append(o0);
        ((api.java.lang.StringBuilder) o5).append$2(o3);
        o0 = ", onCheckedChangeListener=";
        ((api.java.lang.StringBuilder) o5).append(o0);
        ((api.java.lang.StringBuilder) o5).append$2(o4);
        o0 = ")";
        ((api.java.lang.StringBuilder) o5).append(o0);
        o0 = ((api.java.lang.StringBuilder) o5).$toString();
        return o0;
    }
}
