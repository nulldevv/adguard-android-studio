package lowered.o2;

/** SettingDescriptor.kt (o2.y0) */
public final class SettingDescriptor {
    /** Lo2/A0; */
    public Object key;
    /** Lo2/v0; */
    public Object category;
    /** Lo2/F0; */
    public Object title;
    /** Lo2/F0; */
    public Object summary;
    /** Lo2/F0; */
    public Object note;
    /** Ljava/lang/Integer; */
    public Object icon;
    /** Ljava/lang/Integer; */
    public Object nonActiveIcon;
    /** Lo2/t0; */
    public Object behavior;
    /** Lo2/p0; */
    public Object dynamic;
    public boolean searchable;

    /** <init>(Lo2/A0;Lo2/v0;Lo2/F0;Lo2/F0;Lo2/F0;Ljava/lang/Integer;Ljava/lang/Integer;Lo2/t0;Lo2/p0;Z)V */
    public static void initialize(Object self, Object key, Object category, Object title, Object summary, Object note, Object icon, Object nonActiveIcon, Object behavior, Object dynamic, int searchable) throws Throwable {
        Object o0 = null;
        o0 = "key";
        api.kotlin.jvm.internal.Intrinsics.g(key, o0);
        o0 = "category";
        api.kotlin.jvm.internal.Intrinsics.g(category, o0);
        o0 = "title";
        api.kotlin.jvm.internal.Intrinsics.g(title, o0);
        o0 = "behavior";
        api.kotlin.jvm.internal.Intrinsics.g(behavior, o0);
        ((api.java.lang.Object) self).$init();
        ((api.o2.SettingDescriptor) self).key = key;
        ((api.o2.SettingDescriptor) self).category = category;
        ((api.o2.SettingDescriptor) self).title = title;
        ((api.o2.SettingDescriptor) self).summary = summary;
        ((api.o2.SettingDescriptor) self).note = note;
        ((api.o2.SettingDescriptor) self).icon = icon;
        ((api.o2.SettingDescriptor) self).nonActiveIcon = nonActiveIcon;
        ((api.o2.SettingDescriptor) self).behavior = behavior;
        ((api.o2.SettingDescriptor) self).dynamic = dynamic;
        ((api.o2.SettingDescriptor) self).searchable = searchable;
        return;
    }

    /** <init>(Lo2/A0;Lo2/v0;Lo2/F0;Lo2/F0;Lo2/F0;Ljava/lang/Integer;Ljava/lang/Integer;Lo2/t0;Lo2/p0;ZILkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, Object arg7, Object arg8, Object arg9, int arg10, int arg11, Object arg12) throws Throwable {
        Object o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null;
        int i0 = 0, i1 = 0, i2 = 0, i13 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = arg11;
                    i1 = i0 & 8;
                    i2 = 0;
                    o2 = null;
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o7 = o2;
                    block = 3; continue;
                case 2:
                    o7 = arg4;
                case 3:
                    i1 = i0 & 16;
                    if (i1 == 0) { block = 5; continue; }
                case 4:
                    o8 = o2;
                    block = 6; continue;
                case 5:
                    o8 = arg5;
                case 6:
                    i1 = i0 & 32;
                    if (i1 == 0) { block = 8; continue; }
                case 7:
                    o9 = o2;
                    block = 9; continue;
                case 8:
                    o9 = arg6;
                case 9:
                    i1 = i0 & 64;
                    if (i1 == 0) { block = 11; continue; }
                case 10:
                    o10 = o2;
                    block = 12; continue;
                case 11:
                    o10 = arg7;
                case 12:
                    i1 = i0 & 256;
                    if (i1 == 0) { block = 14; continue; }
                case 13:
                    o12 = o2;
                    block = 15; continue;
                case 14:
                    o12 = arg9;
                case 15:
                    i0 = i0 & 512;
                    if (i0 == 0) { block = 17; continue; }
                case 16:
                    i0 = 1;
                    i13 = i0;
                    block = 18; continue;
                case 17:
                    i13 = arg10;
                case 18:
                    o3 = self;
                    o4 = arg1;
                    o5 = arg2;
                    o6 = arg3;
                    o11 = arg8;
                    ((api.o2.SettingDescriptor) o3).$init(o4, o5, o6, o7, o8, o9, o10, o11, o12, i13);
                    return;
            }
        }
    }

    /** a()Lo2/t0; */
    public static Object getBehavior(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.o2.SettingDescriptor) self).behavior;
        return o0;
    }

    /** b()Lo2/v0; */
    public static Object getCategory(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.o2.SettingDescriptor) self).category;
        return o0;
    }

    /** c()Lo2/p0; */
    public static Object getDynamic(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.o2.SettingDescriptor) self).dynamic;
        return o0;
    }

    /** d()Ljava/lang/Integer; */
    public static Object getIcon(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.o2.SettingDescriptor) self).icon;
        return o0;
    }

    /** e()Lo2/A0; */
    public static Object getKey(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.o2.SettingDescriptor) self).key;
        return o0;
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
                    i1 = (other instanceof api.o2.SettingDescriptor ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    return i2;
                case 4:
                    other = bridge.Runtime.cast(other, api.o2.SettingDescriptor.class);
                    o1 = ((api.o2.SettingDescriptor) self).key;
                    o3 = ((api.o2.SettingDescriptor) other).key;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 6; continue; }
                case 5:
                    return i2;
                case 6:
                    o1 = ((api.o2.SettingDescriptor) self).category;
                    o3 = ((api.o2.SettingDescriptor) other).category;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 8; continue; }
                case 7:
                    return i2;
                case 8:
                    o1 = ((api.o2.SettingDescriptor) self).title;
                    o3 = ((api.o2.SettingDescriptor) other).title;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 10; continue; }
                case 9:
                    return i2;
                case 10:
                    o1 = ((api.o2.SettingDescriptor) self).summary;
                    o3 = ((api.o2.SettingDescriptor) other).summary;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 12; continue; }
                case 11:
                    return i2;
                case 12:
                    o1 = ((api.o2.SettingDescriptor) self).note;
                    o3 = ((api.o2.SettingDescriptor) other).note;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 14; continue; }
                case 13:
                    return i2;
                case 14:
                    o1 = ((api.o2.SettingDescriptor) self).icon;
                    o3 = ((api.o2.SettingDescriptor) other).icon;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 16; continue; }
                case 15:
                    return i2;
                case 16:
                    o1 = ((api.o2.SettingDescriptor) self).nonActiveIcon;
                    o3 = ((api.o2.SettingDescriptor) other).nonActiveIcon;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 18; continue; }
                case 17:
                    return i2;
                case 18:
                    o1 = ((api.o2.SettingDescriptor) self).behavior;
                    o3 = ((api.o2.SettingDescriptor) other).behavior;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 20; continue; }
                case 19:
                    return i2;
                case 20:
                    o1 = ((api.o2.SettingDescriptor) self).dynamic;
                    o3 = ((api.o2.SettingDescriptor) other).dynamic;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 22; continue; }
                case 21:
                    return i2;
                case 22:
                    i1 = ((api.o2.SettingDescriptor) self).searchable;
                    iA1 = ((api.o2.SettingDescriptor) other).searchable;
                    if (i1 == iA1) { block = 24; continue; }
                case 23:
                    return i2;
                case 24:
                    return i0;
            }
        }
    }

    /** f()Ljava/lang/Integer; */
    public static Object getNonActiveIcon(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.o2.SettingDescriptor) self).nonActiveIcon;
        return o0;
    }

    /** g()Lo2/F0; */
    public static Object getNote(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.o2.SettingDescriptor) self).note;
        return o0;
    }

    /** h()Z */
    public static int getSearchable(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.o2.SettingDescriptor) self).searchable;
        return i0;
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.o2.SettingDescriptor) self).key;
                    i0 = ((api.java.lang.Object) o0).$hashCode();
                    i0 = i0 * 31;
                    o1 = ((api.o2.SettingDescriptor) self).category;
                    i1 = ((api.o2.SettingCategory) o1).$hashCode();
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    o1 = ((api.o2.SettingDescriptor) self).title;
                    i1 = ((api.java.lang.Object) o1).$hashCode();
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    o1 = ((api.o2.SettingDescriptor) self).summary;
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
                    o1 = ((api.o2.SettingDescriptor) self).note;
                    if (o1 != null) { block = 5; continue; }
                case 4:
                    i1 = i2;
                    block = 6; continue;
                case 5:
                    i1 = ((api.java.lang.Object) o1).$hashCode();
                case 6:
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    o1 = ((api.o2.SettingDescriptor) self).icon;
                    if (o1 != null) { block = 8; continue; }
                case 7:
                    i1 = i2;
                    block = 9; continue;
                case 8:
                    i1 = ((api.java.lang.Object) o1).$hashCode();
                case 9:
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    o1 = ((api.o2.SettingDescriptor) self).nonActiveIcon;
                    if (o1 != null) { block = 11; continue; }
                case 10:
                    i1 = i2;
                    block = 12; continue;
                case 11:
                    i1 = ((api.java.lang.Object) o1).$hashCode();
                case 12:
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    o1 = ((api.o2.SettingDescriptor) self).behavior;
                    i1 = ((api.java.lang.Object) o1).$hashCode();
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    o1 = ((api.o2.SettingDescriptor) self).dynamic;
                    if (o1 != null) { block = 14; continue; }
                case 13:
                    block = 15; continue;
                case 14:
                    i2 = ((api.java.lang.Object) o1).$hashCode();
                case 15:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    i1 = ((api.o2.SettingDescriptor) self).searchable;
                    i1 = api.java.lang.Boolean.$hashCode(i1);
                    i0 = i0 + i1;
                    return i0;
            }
        }
    }

    /** i()Lo2/F0; */
    public static Object getSummary(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.o2.SettingDescriptor) self).summary;
        return o0;
    }

    /** j()Lo2/F0; */
    public static Object getTitle(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.o2.SettingDescriptor) self).title;
        return o0;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o10 = null, o11 = null;
        int i9 = 0;
        o0 = ((api.o2.SettingDescriptor) self).key;
        o1 = ((api.o2.SettingDescriptor) self).category;
        o2 = ((api.o2.SettingDescriptor) self).title;
        o3 = ((api.o2.SettingDescriptor) self).summary;
        o4 = ((api.o2.SettingDescriptor) self).note;
        o5 = ((api.o2.SettingDescriptor) self).icon;
        o6 = ((api.o2.SettingDescriptor) self).nonActiveIcon;
        o7 = ((api.o2.SettingDescriptor) self).behavior;
        o8 = ((api.o2.SettingDescriptor) self).dynamic;
        i9 = ((api.o2.SettingDescriptor) self).searchable;
        o10 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o10).$init();
        o11 = "SettingDescriptor(key=";
        ((api.java.lang.StringBuilder) o10).append(o11);
        ((api.java.lang.StringBuilder) o10).append$2(o0);
        o0 = ", category=";
        ((api.java.lang.StringBuilder) o10).append(o0);
        ((api.java.lang.StringBuilder) o10).append$2(o1);
        o0 = ", title=";
        ((api.java.lang.StringBuilder) o10).append(o0);
        ((api.java.lang.StringBuilder) o10).append$2(o2);
        o0 = ", summary=";
        ((api.java.lang.StringBuilder) o10).append(o0);
        ((api.java.lang.StringBuilder) o10).append$2(o3);
        o0 = ", note=";
        ((api.java.lang.StringBuilder) o10).append(o0);
        ((api.java.lang.StringBuilder) o10).append$2(o4);
        o0 = ", icon=";
        ((api.java.lang.StringBuilder) o10).append(o0);
        ((api.java.lang.StringBuilder) o10).append$2(o5);
        o0 = ", nonActiveIcon=";
        ((api.java.lang.StringBuilder) o10).append(o0);
        ((api.java.lang.StringBuilder) o10).append$2(o6);
        o0 = ", behavior=";
        ((api.java.lang.StringBuilder) o10).append(o0);
        ((api.java.lang.StringBuilder) o10).append$2(o7);
        o0 = ", dynamic=";
        ((api.java.lang.StringBuilder) o10).append(o0);
        ((api.java.lang.StringBuilder) o10).append$2(o8);
        o0 = ", searchable=";
        ((api.java.lang.StringBuilder) o10).append(o0);
        ((api.java.lang.StringBuilder) o10).append$2(i9);
        o0 = ")";
        ((api.java.lang.StringBuilder) o10).append(o0);
        o0 = ((api.java.lang.StringBuilder) o10).$toString();
        return o0;
    }
}
