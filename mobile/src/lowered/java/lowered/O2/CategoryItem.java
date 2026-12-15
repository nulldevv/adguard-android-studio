package lowered.O2;

/** CategoryItem.kt (O2.a) */
public final class CategoryItem {
    /** LL/a; */
    public Object category;
    public boolean checked;
    public boolean enabled;
    /** Ljava/lang/Integer; */
    public Object extensionsCount;
    /** Ljava/lang/Integer; */
    public Object firewallRulesCount;
    public boolean dependsOnFiltersCategory;

    /** <init>(LL/a;ZZLjava/lang/Integer;Ljava/lang/Integer;Z)V */
    public static void initialize(Object self, Object category, int checked, int enabled, Object extensionsCount, Object firewallRulesCount, int dependsOnFiltersCategory) throws Throwable {
        Object o0 = null;
        o0 = "category";
        api.kotlin.jvm.internal.Intrinsics.g(category, o0);
        ((api.java.lang.Object) self).$init();
        ((api.O2.CategoryItem) self).category = category;
        ((api.O2.CategoryItem) self).checked = checked;
        ((api.O2.CategoryItem) self).enabled = enabled;
        ((api.O2.CategoryItem) self).extensionsCount = extensionsCount;
        ((api.O2.CategoryItem) self).firewallRulesCount = firewallRulesCount;
        ((api.O2.CategoryItem) self).dependsOnFiltersCategory = dependsOnFiltersCategory;
        return;
    }

    /** b(LO2/a;LL/a;ZZLjava/lang/Integer;Ljava/lang/Integer;ZILjava/lang/Object;)LO2/a; */
    public static Object b(Object arg1, Object arg2, int arg3, int arg4, Object arg5, Object arg6, int arg7, int arg8, Object arg9) throws Throwable {
        Object o1 = null, o2 = null, oA2 = null, oA3 = null, oA6 = null, oA7 = null;
        int i0 = 0, i3 = 0, iA4 = 0, iA5 = 0, iA8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA8 = arg8 & 1;
                    if (iA8 == 0) { block = 2; continue; }
                case 1:
                    arg2 = ((api.O2.CategoryItem) arg1).category;
                case 2:
                    iA8 = arg8 & 2;
                    if (iA8 == 0) { block = 4; continue; }
                case 3:
                    arg3 = ((api.O2.CategoryItem) arg1).checked;
                case 4:
                    iA8 = arg3;
                    arg3 = arg8 & 4;
                    if (arg3 == 0) { block = 6; continue; }
                case 5:
                    arg4 = ((api.O2.CategoryItem) arg1).enabled;
                case 6:
                    i0 = arg4;
                    arg3 = arg8 & 8;
                    if (arg3 == 0) { block = 8; continue; }
                case 7:
                    arg5 = ((api.O2.CategoryItem) arg1).extensionsCount;
                case 8:
                    o1 = arg5;
                    arg3 = arg8 & 16;
                    if (arg3 == 0) { block = 10; continue; }
                case 9:
                    arg6 = ((api.O2.CategoryItem) arg1).firewallRulesCount;
                case 10:
                    o2 = arg6;
                    arg3 = arg8 & 32;
                    if (arg3 == 0) { block = 12; continue; }
                case 11:
                    arg7 = ((api.O2.CategoryItem) arg1).dependsOnFiltersCategory;
                case 12:
                    i3 = arg7;
                    oA2 = arg1;
                    oA3 = arg2;
                    iA4 = iA8;
                    iA5 = i0;
                    oA6 = o1;
                    oA7 = o2;
                    iA8 = i3;
                    arg1 = ((api.O2.CategoryItem) oA2).a(oA3, iA4, iA5, oA6, oA7, iA8);
                    return arg1;
            }
        }
    }

    /** a(LL/a;ZZLjava/lang/Integer;Ljava/lang/Integer;Z)LO2/a; */
    public static Object a(Object self, Object category, int checked, int enabled, Object extensionsCount, Object firewallRulesCount, int dependsOnFiltersCategory) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o5 = null, o6 = null;
        int i3 = 0, i4 = 0, i7 = 0;
        o0 = "category";
        api.kotlin.jvm.internal.Intrinsics.g(category, o0);
        o0 = api.O2.CategoryItem.$allocate();
        o1 = o0;
        o2 = category;
        i3 = checked;
        i4 = enabled;
        o5 = extensionsCount;
        o6 = firewallRulesCount;
        i7 = dependsOnFiltersCategory;
        ((api.O2.CategoryItem) o1).$init(o2, i3, i4, o5, o6, i7);
        return o0;
    }

    /** c()LL/a; */
    public static Object getCategory(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.O2.CategoryItem) self).category;
        return o0;
    }

    /** d()Z */
    public static int getChecked(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.O2.CategoryItem) self).checked;
        return i0;
    }

    /** e()Z */
    public static int getDependsOnFiltersCategory(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.O2.CategoryItem) self).dependsOnFiltersCategory;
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
                    i1 = (other instanceof api.O2.CategoryItem ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    return i2;
                case 4:
                    other = bridge.Runtime.cast(other, api.O2.CategoryItem.class);
                    o1 = ((api.O2.CategoryItem) self).category;
                    o3 = ((api.O2.CategoryItem) other).category;
                    if (o1 == o3) { block = 6; continue; }
                case 5:
                    return i2;
                case 6:
                    i1 = ((api.O2.CategoryItem) self).checked;
                    i3 = ((api.O2.CategoryItem) other).checked;
                    if (i1 == i3) { block = 8; continue; }
                case 7:
                    return i2;
                case 8:
                    i1 = ((api.O2.CategoryItem) self).enabled;
                    i3 = ((api.O2.CategoryItem) other).enabled;
                    if (i1 == i3) { block = 10; continue; }
                case 9:
                    return i2;
                case 10:
                    o1 = ((api.O2.CategoryItem) self).extensionsCount;
                    o3 = ((api.O2.CategoryItem) other).extensionsCount;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 12; continue; }
                case 11:
                    return i2;
                case 12:
                    o1 = ((api.O2.CategoryItem) self).firewallRulesCount;
                    o3 = ((api.O2.CategoryItem) other).firewallRulesCount;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 14; continue; }
                case 13:
                    return i2;
                case 14:
                    i1 = ((api.O2.CategoryItem) self).dependsOnFiltersCategory;
                    iA1 = ((api.O2.CategoryItem) other).dependsOnFiltersCategory;
                    if (i1 == iA1) { block = 16; continue; }
                case 15:
                    return i2;
                case 16:
                    return i0;
            }
        }
    }

    /** f()Z */
    public static int getEnabled(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.O2.CategoryItem) self).enabled;
        return i0;
    }

    /** g()Ljava/lang/Integer; */
    public static Object getExtensionsCount(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.O2.CategoryItem) self).extensionsCount;
        return o0;
    }

    /** h()Ljava/lang/Integer; */
    public static Object getFirewallRulesCount(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.O2.CategoryItem) self).firewallRulesCount;
        return o0;
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.O2.CategoryItem) self).category;
                    i0 = ((api.java.lang.Object) o0).$hashCode();
                    i0 = i0 * 31;
                    i1 = ((api.O2.CategoryItem) self).checked;
                    i1 = api.java.lang.Boolean.$hashCode(i1);
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    i1 = ((api.O2.CategoryItem) self).enabled;
                    i1 = api.java.lang.Boolean.$hashCode(i1);
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    o1 = ((api.O2.CategoryItem) self).extensionsCount;
                    i2 = 0;
                    o2 = null;
                    if (o1 != null) { block = 2; continue; }
                case 1:
                    i1 = i2;
                    block = 3; continue;
                case 2:
                    i1 = ((api.java.lang.Object) o1).$hashCode();
                case 3:
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    o1 = ((api.O2.CategoryItem) self).firewallRulesCount;
                    if (o1 != null) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    i2 = ((api.java.lang.Object) o1).$hashCode();
                case 6:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    i1 = ((api.O2.CategoryItem) self).dependsOnFiltersCategory;
                    i1 = api.java.lang.Boolean.$hashCode(i1);
                    i0 = i0 + i1;
                    return i0;
            }
        }
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o3 = null, o4 = null, o6 = null, o7 = null;
        int i1 = 0, i2 = 0, i5 = 0;
        o0 = ((api.O2.CategoryItem) self).category;
        i1 = ((api.O2.CategoryItem) self).checked;
        i2 = ((api.O2.CategoryItem) self).enabled;
        o3 = ((api.O2.CategoryItem) self).extensionsCount;
        o4 = ((api.O2.CategoryItem) self).firewallRulesCount;
        i5 = ((api.O2.CategoryItem) self).dependsOnFiltersCategory;
        o6 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o6).$init();
        o7 = "CategoryItem(category=";
        ((api.java.lang.StringBuilder) o6).append(o7);
        ((api.java.lang.StringBuilder) o6).append$2(o0);
        o0 = ", checked=";
        ((api.java.lang.StringBuilder) o6).append(o0);
        ((api.java.lang.StringBuilder) o6).append$2(i1);
        o0 = ", enabled=";
        ((api.java.lang.StringBuilder) o6).append(o0);
        ((api.java.lang.StringBuilder) o6).append$2(i2);
        o0 = ", extensionsCount=";
        ((api.java.lang.StringBuilder) o6).append(o0);
        ((api.java.lang.StringBuilder) o6).append$2(o3);
        o0 = ", firewallRulesCount=";
        ((api.java.lang.StringBuilder) o6).append(o0);
        ((api.java.lang.StringBuilder) o6).append$2(o4);
        o0 = ", dependsOnFiltersCategory=";
        ((api.java.lang.StringBuilder) o6).append(o0);
        ((api.java.lang.StringBuilder) o6).append$2(i5);
        o0 = ")";
        ((api.java.lang.StringBuilder) o6).append(o0);
        o0 = ((api.java.lang.StringBuilder) o6).$toString();
        return o0;
    }
}
