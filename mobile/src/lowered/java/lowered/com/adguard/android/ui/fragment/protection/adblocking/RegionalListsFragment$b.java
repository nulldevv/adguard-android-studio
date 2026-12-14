package lowered.com.adguard.android.ui.fragment.protection.adblocking;

/** com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment$b */
public final class RegionalListsFragment$b {
    public String g;
    /** LX4/a; */
    public Object h;
    /** Ljava/util/List; */
    public Object i;
    /** LC5/a; */
    public Object j;
    /** Lkotlin/jvm/functions/Function1; */
    public Object k;

    /** <init>(Ljava/lang/String;LX4/a;Ljava/util/List;LC5/a;Lkotlin/jvm/functions/Function1;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null;
        int i2 = 0, i7 = 0, i8 = 0, i9 = 0;
        o0 = "name";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "colorStrategy";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = "filters";
        api.kotlin.jvm.internal.p.g(arg3, o0);
        o0 = "filtersGroupEnabled";
        api.kotlin.jvm.internal.p.g(arg4, o0);
        o0 = "onCheckedChangeListener";
        api.kotlin.jvm.internal.p.g(arg5, o0);
        i2 = api.e.g.b4;
        o3 = api.com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment$b$a.$allocate();
        ((api.com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment$b$a) o3).$init(arg1, arg4, arg2, arg5);
        o0 = api.com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment$b$b.$allocate();
        o4 = o0;
        o5 = arg1;
        o6 = arg2;
        o7 = arg3;
        o8 = arg4;
        o9 = arg5;
        ((api.com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment$b$b) o4).$init(o5, o6, o7, o8, o9);
        o5 = api.com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment$b$c.$allocate();
        ((api.com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment$b$c) o5).$init(arg1);
        o6 = api.com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment$b$d.$allocate();
        ((api.com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment$b$d) o6).$init(arg4, arg2);
        i8 = 32;
        i9 = 0;
        o9 = null;
        i7 = 0;
        o7 = null;
        o1 = self;
        ((api.N4.B) o1).$init(i2, o3, o4, o5, o6, i7, i8, o9);
        ((api.com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment$b) self).g = arg1;
        ((api.com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment$b) self).h = arg2;
        ((api.com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment$b) self).i = arg3;
        ((api.com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment$b) self).j = arg4;
        ((api.com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment$b) self).k = arg5;
        return;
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
                    i1 = (arg1 instanceof api.com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment$b ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    return i2;
                case 4:
                    arg1 = bridge.Runtime.cast(arg1, api.com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment$b.class);
                    o1 = ((api.com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment$b) self).g;
                    o3 = ((api.com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment$b) arg1).g;
                    i1 = api.kotlin.jvm.internal.p.b(o1, o3);
                    if (i1 != 0) { block = 6; continue; }
                case 5:
                    return i2;
                case 6:
                    o1 = ((api.com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment$b) self).h;
                    o3 = ((api.com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment$b) arg1).h;
                    if (o1 == o3) { block = 8; continue; }
                case 7:
                    return i2;
                case 8:
                    o1 = ((api.com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment$b) self).i;
                    o3 = ((api.com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment$b) arg1).i;
                    i1 = api.kotlin.jvm.internal.p.b(o1, o3);
                    if (i1 != 0) { block = 10; continue; }
                case 9:
                    return i2;
                case 10:
                    o1 = ((api.com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment$b) self).j;
                    o3 = ((api.com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment$b) arg1).j;
                    i1 = api.kotlin.jvm.internal.p.b(o1, o3);
                    if (i1 != 0) { block = 12; continue; }
                case 11:
                    return i2;
                case 12:
                    o1 = ((api.com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment$b) self).k;
                    arg1 = ((api.com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment$b) arg1).k;
                    iA1 = api.kotlin.jvm.internal.p.b(o1, arg1);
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
        o0 = ((api.com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment$b) self).g;
        i0 = ((api.java.lang.String) o0).$hashCode();
        i0 = i0 * 31;
        o1 = ((api.com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment$b) self).h;
        i1 = ((api.java.lang.Object) o1).$hashCode();
        i0 = i0 + i1;
        i0 = i0 * 31;
        o1 = ((api.com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment$b) self).i;
        i1 = ((api.java.lang.Object) o1).$hashCode();
        i0 = i0 + i1;
        i0 = i0 * 31;
        o1 = ((api.com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment$b) self).j;
        i1 = ((api.java.lang.Object) o1).$hashCode();
        i0 = i0 + i1;
        i0 = i0 * 31;
        o1 = ((api.com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment$b) self).k;
        i1 = ((api.java.lang.Object) o1).$hashCode();
        i0 = i0 + i1;
        return i0;
    }

    /** i()LX4/a; */
    public static Object i(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment$b) self).h;
        return o0;
    }

    /** j()LC5/a; */
    public static Object j(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment$b) self).j;
        return o0;
    }

    /** k()Ljava/lang/String; */
    public static Object k(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment$b) self).g;
        return o0;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        o0 = ((api.com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment$b) self).g;
        o1 = ((api.com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment$b) self).h;
        o2 = ((api.com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment$b) self).i;
        o3 = ((api.com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment$b) self).j;
        o4 = ((api.com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment$b) self).k;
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
