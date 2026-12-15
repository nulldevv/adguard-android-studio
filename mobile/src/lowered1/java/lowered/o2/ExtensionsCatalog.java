package lowered.o2;

/** ExtensionsCatalog.kt (o2.r) */
public final class ExtensionsCatalog {
    /** LC/d; */
    public Object extensionsManager;
    /** LK0/a; */
    public Object plusManager;
    /** LF5/f; */
    public Object localization;

    /** <init>(LC/d;LK0/a;LF5/f;)V */
    public static void initialize(Object self, Object extensionsManager, Object plusManager, Object localization) throws Throwable {
        Object o0 = null;
        o0 = "extensionsManager";
        api.kotlin.jvm.internal.Intrinsics.g(extensionsManager, o0);
        o0 = "plusManager";
        api.kotlin.jvm.internal.Intrinsics.g(plusManager, o0);
        o0 = "localization";
        api.kotlin.jvm.internal.Intrinsics.g(localization, o0);
        ((api.java.lang.Object) self).$init();
        ((api.o2.ExtensionsCatalog) self).extensionsManager = extensionsManager;
        ((api.o2.ExtensionsCatalog) self).plusManager = plusManager;
        ((api.o2.ExtensionsCatalog) self).localization = localization;
        return;
    }

    /** c(Lo2/r;)LC/d; */
    public static Object c(Object arg1) throws Throwable {
        arg1 = ((api.o2.ExtensionsCatalog) arg1).extensionsManager;
        return arg1;
    }

    /** d(Lo2/r;)LF5/f; */
    public static Object d(Object arg1) throws Throwable {
        arg1 = ((api.o2.ExtensionsCatalog) arg1).localization;
        return arg1;
    }

    /** e(Lo2/r;)LK0/a; */
    public static Object e(Object arg1) throws Throwable {
        arg1 = ((api.o2.ExtensionsCatalog) arg1).plusManager;
        return arg1;
    }

    /** a()Ljava/util/List; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o17 = null, o18 = null, o19 = null, o20 = null, o22 = null, o23 = null;
        int i3 = 0, i5 = 0, i6 = 0, i7 = 0, i12 = 0, i14 = 0, i15 = 0, i16 = 0, i17 = 0, i18 = 0, i19 = 0, i20 = 0, i21 = 0, i22 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o1 = ((api.o2.ExtensionsCatalog) o0).extensionsManager;
                    o1 = ((api.C.d) o1).U8();
                    o2 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o2).$init();
                    o1 = ((api.java.lang.Iterable) o1).iterator();
                case 1:
                    i3 = ((api.java.util.Iterator) o1).hasNext();
                    if (i3 == 0) { block = 15; continue; }
                case 2:
                    o3 = ((api.java.util.Iterator) o1).next();
                    o3 = bridge.Runtime.cast(o3, api.C.Extension.class);
                    o4 = ((api.C.Extension) o3).d();
                    o4 = ((api.C.ExtensionMeta) o4).getName();
                    i5 = 0;
                    o5 = null;
                    if (o4 != null) { block = 4; continue; }
                case 3:
                    block = 13; continue;
                case 4:
                    o6 = ((api.C.Extension) o3).d();
                    o6 = ((api.C.ExtensionMeta) o6).isStyle();
                    o7 = api.java.lang.Boolean.TRUE;
                    i6 = api.kotlin.jvm.internal.Intrinsics.b(o6, o7);
                    if (i6 == 0) { block = 6; continue; }
                case 5:
                    i6 = api.e.l.k6;
                    block = 7; continue;
                case 6:
                    i6 = api.e.l.j6;
                case 7:
                    o9 = api.o2.SettingKey$a.$allocate();
                    ((api.o2.SettingKey$a) o9).$init(o4);
                    o8 = api.o2.SettingCategories.a;
                    o10 = ((api.o2.SettingCategories) o8).getExtensions();
                    o11 = api.o2.SettingText$f.$allocate();
                    o8 = ((api.C.Extension) o3).d();
                    o12 = ((api.o2.ExtensionsCatalog) o0).localization;
                    o8 = ((api.C.ExtensionMeta) o8).g(o12);
                    if (o8 != null) { block = 9; continue; }
                case 8:
                    o8 = o4;
                case 9:
                    ((api.o2.SettingText$f) o11).$init(o8, o4);
                    o23 = api.o2.RowDynamic.$allocate();
                    o13 = api.o2.ExtensionsCatalog$a.$allocate();
                    ((api.o2.ExtensionsCatalog$a) o13).$init(i6, o3, o0);
                    o15 = api.o2.ExtensionsCatalog$b.$allocate();
                    ((api.o2.ExtensionsCatalog$b) o15).$init(o0);
                    o6 = api.z1.StorageKey.ExtensionsEnabled;
                    o19 = api.f7.V.c(o6);
                    i21 = 186;
                    i22 = 0;
                    o22 = null;
                    i14 = 0;
                    o14 = null;
                    i16 = 0;
                    o16 = null;
                    i17 = 0;
                    o17 = null;
                    i18 = 0;
                    o18 = null;
                    i20 = 0;
                    o20 = null;
                    o12 = o23;
                    ((api.o2.RowDynamic) o12).$init(o13, o14, o15, o16, o17, o18, o19, o20, i21, o22);
                    o3 = ((api.C.Extension) o3).d();
                    o3 = ((api.C.ExtensionMeta) o3).getUnsafeCspRequired();
                    i3 = api.kotlin.jvm.internal.Intrinsics.b(o3, o7);
                    if (i3 == 0) { block = 11; continue; }
                case 10:
                    o3 = api.o2.SettingText$g.$allocate();
                    i6 = api.e.l.Bi;
                    i7 = 2;
                    ((api.o2.SettingText$g) o3).$init(i6, o5, i7, o5);
                    o13 = o3;
                    block = 12; continue;
                case 11:
                    o13 = o5;
                case 12:
                    o3 = api.o2.SettingBehavior$e.$allocate();
                    o5 = api.o2.SettingRoute.$allocate();
                    i6 = api.e.f.E4;
                    o7 = api.o2.ExtensionsCatalog$c.$allocate();
                    ((api.o2.ExtensionsCatalog$c) o7).$init(o4);
                    ((api.o2.SettingRoute) o5).$init(i6, o7);
                    o6 = api.o2.SettingBehavior$f.$allocate();
                    o7 = api.o2.ExtensionsCatalog$d.$allocate();
                    ((api.o2.ExtensionsCatalog$d) o7).$init(o0, o4);
                    o8 = api.o2.ExtensionsCatalog$e.$allocate();
                    ((api.o2.ExtensionsCatalog$e) o8).$init(o0, o4);
                    ((api.o2.SettingBehavior$f) o6).$init(o7, o8);
                    ((api.o2.SettingBehavior$e) o3).$init(o5, o6);
                    o5 = api.o2.SettingDescriptor.$allocate();
                    i19 = 616;
                    i20 = 0;
                    o20 = null;
                    i12 = 0;
                    o12 = null;
                    i14 = 0;
                    o14 = null;
                    i15 = 0;
                    o15 = null;
                    i18 = 0;
                    o18 = null;
                    o8 = o5;
                    o16 = o3;
                    o17 = o23;
                    ((api.o2.SettingDescriptor) o8).$init(o9, o10, o11, o12, o13, o14, o15, o16, o17, i18, i19, o20);
                case 13:
                    if (o5 == null) { block = 1; continue; }
                case 14:
                    ((api.java.util.Collection) o2).add(o5);
                    block = 1; continue;
                case 15:
                    return o2;
            }
        }
    }

    /** b(Lo2/l;)Ljava/util/List; */
    public static Object b(Object self, Object arg1) throws Throwable {
        arg1 = api.o2.SettingsCatalog$a.a(self, arg1);
        return arg1;
    }
}
