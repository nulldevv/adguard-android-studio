package com.adguard.android.management.filtering;

/** FilteringManager.kt */
public final class a$b {
    public static final com.adguard.android.management.filtering.a$b a;
    public static final java.util.List b;
    public static final java.util.List c;
    public static final java.util.List d;
    public static final java.util.List e;
    public static final java.util.List f;
    public static final java.util.List g;
    public static final java.util.List h;

    static {
        com.adguard.android.management.filtering.a$b item = new com.adguard.android.management.filtering.a$b();
        a = item;
        com.adguard.android.model.filter.FilterGroup filterGroup = com.adguard.android.model.filter.FilterGroup.Ads;
        com.adguard.android.model.filter.FilterGroup filterGroup2 = com.adguard.android.model.filter.FilterGroup.Language;
        com.adguard.android.model.filter.FilterGroup filterGroup3 = com.adguard.android.model.filter.FilterGroup.Other;
        com.adguard.android.model.filter.FilterGroup filterGroup4 = com.adguard.android.model.filter.FilterGroup.Custom;
        com.adguard.android.model.filter.FilterGroup[] array = new com.adguard.android.model.filter.FilterGroup[] {filterGroup, filterGroup2, filterGroup3, filterGroup4};
        java.util.List list = f7.q.p((Object[]) array);
        b = list;
        com.adguard.android.model.filter.FilterGroup filterGroup5 = com.adguard.android.model.filter.FilterGroup.Annoyances;
        com.adguard.android.model.filter.FilterGroup filterGroup6 = com.adguard.android.model.filter.FilterGroup.Social;
        com.adguard.android.model.filter.FilterGroup[] array2 = new com.adguard.android.model.filter.FilterGroup[] {filterGroup5, filterGroup6};
        java.util.List list2 = f7.q.p((Object[]) array2);
        c = list2;
        com.adguard.android.model.filter.FilterGroup filterGroup7 = com.adguard.android.model.filter.FilterGroup.Privacy;
        java.util.List list3 = f7.q.e((Object) filterGroup7);
        d = list3;
        com.adguard.android.model.filter.FilterGroup[] array3 = new com.adguard.android.model.filter.FilterGroup[] {filterGroup4, filterGroup7};
        java.util.List list4 = f7.q.p((Object[]) array3);
        e = list4;
        Integer integer = Integer.valueOf(4);
        java.util.List list5 = f7.q.e((Object) integer);
        f = list5;
        Integer integer2 = Integer.valueOf(2);
        Integer integer3 = Integer.valueOf(11);
        Integer[] array4 = new Integer[] {integer2, integer3};
        java.util.List list6 = f7.q.p((Object[]) array4);
        g = list6;
        Integer integer4 = Integer.valueOf(18);
        Integer integer5 = Integer.valueOf(19);
        Integer integer6 = Integer.valueOf(20);
        Integer integer7 = Integer.valueOf(21);
        Integer integer8 = Integer.valueOf(22);
        Integer[] array5 = new Integer[] {integer4, integer5, integer6, integer7, integer8};
        java.util.List list7 = f7.q.p((Object[]) array5);
        h = list7;
    }

    public a$b() {}

    public final java.util.List a() {
        return com.adguard.android.management.filtering.a$b.b;
    }

    public final java.util.List b() {
        return com.adguard.android.management.filtering.a$b.g;
    }

    public final java.util.List c() {
        return com.adguard.android.management.filtering.a$b.c;
    }

    public final java.util.List d() {
        return com.adguard.android.management.filtering.a$b.h;
    }

    public final java.util.List e() {
        return com.adguard.android.management.filtering.a$b.f;
    }

    public final java.util.List f() {
        return com.adguard.android.management.filtering.a$b.e;
    }

    public final java.util.List g() {
        return com.adguard.android.management.filtering.a$b.d;
    }
}
