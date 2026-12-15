package lowered.o2;

/** SupportSettingsCatalog.kt (o2.L0) */
public final class SupportSettingsCatalog {
    /** LD1/h; */
    public Object links;
    /** Lm0/b; */
    public Object impExSettingsByLinkManager;

    /** <init>(LD1/h;Lm0/b;)V */
    public static void initialize(Object self, Object links, Object impExSettingsByLinkManager) throws Throwable {
        Object o0 = null;
        o0 = "links";
        api.kotlin.jvm.internal.Intrinsics.g(links, o0);
        o0 = "impExSettingsByLinkManager";
        api.kotlin.jvm.internal.Intrinsics.g(impExSettingsByLinkManager, o0);
        ((api.java.lang.Object) self).$init();
        ((api.o2.SupportSettingsCatalog) self).links = links;
        ((api.o2.SupportSettingsCatalog) self).impExSettingsByLinkManager = impExSettingsByLinkManager;
        return;
    }

    /** c(Lo2/L0;)Lm0/b; */
    public static Object c(Object arg1) throws Throwable {
        arg1 = ((api.o2.SupportSettingsCatalog) arg1).impExSettingsByLinkManager;
        return arg1;
    }

    /** a()Ljava/util/List; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o17 = null, o18 = null, o19 = null, o20 = null, o21 = null, o22 = null, o23 = null, o24 = null, o25 = null, o26 = null, o27 = null, o28 = null, o29 = null, o30 = null, o31 = null, o33 = null, o34 = null, o35 = null, o36 = null, o37 = null, o38 = null, o39 = null, o40 = null, o41 = null, o42 = null, o43 = null, o44 = null, o46 = null;
        int i1 = 0, i4 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0, i15 = 0, i16 = 0, i18 = 0, i19 = 0, i26 = 0, i28 = 0, i30 = 0, i31 = 0, i32 = 0, i33 = 0, i39 = 0, i41 = 0, i43 = 0, i44 = 0, i45 = 0, i46 = 0;
        o0 = self;
        o1 = ((api.o2.SupportSettingsCatalog) o0).links;
        o1 = ((api.D1.Links) o1).g0();
        o2 = ((api.o2.SupportSettingsCatalog) o0).links;
        o2 = ((api.D1.Links) o2).u();
        o3 = ((api.o2.SupportSettingsCatalog) o0).links;
        o3 = ((api.D1.Links) o3).c0();
        o15 = api.o2.SettingDescriptor.$allocate();
        o5 = api.o2.SettingKey$d.$allocate();
        o4 = api.o2.StaticSettingId.SupportFaq;
        ((api.o2.SettingKey$d) o5).$init(o4);
        o17 = api.o2.SettingCategories.a;
        o6 = ((api.o2.SettingCategories) o17).getSupport();
        o7 = api.o2.SettingText$g.$allocate();
        i4 = api.e.l.qs;
        i14 = 0;
        o14 = null;
        i13 = 2;
        ((api.o2.SettingText$g) o7).$init(i4, o14, i13, o14);
        o8 = api.o2.SettingText$g.$allocate();
        i4 = api.e.l.ks;
        ((api.o2.SettingText$g) o8).$init(i4, o14, i13, o14);
        i4 = api.e.e.x1;
        o10 = api.java.lang.Integer.valueOf(i4);
        o12 = api.o2.SettingBehavior$a.$allocate();
        o4 = api.o2.SettingBehavior$c.$allocate();
        o9 = api.o2.SupportSettingsCatalog$a.$allocate();
        ((api.o2.SupportSettingsCatalog$a) o9).$init(o1);
        ((api.o2.SettingBehavior$c) o4).$init(o9);
        ((api.o2.SettingBehavior$a) o12).$init(o4);
        i1 = 848;
        i16 = 0;
        o16 = null;
        i9 = 0;
        o9 = null;
        i11 = 0;
        o11 = null;
        i18 = 0;
        o18 = null;
        i19 = 0;
        o19 = null;
        o4 = o15;
        o13 = o18;
        i14 = i19;
        o20 = o15;
        i15 = i1;
        ((api.o2.SettingDescriptor) o4).$init(o5, o6, o7, o8, o9, o10, o11, o12, o13, i14, i15, o16);
        o1 = api.o2.SettingDescriptor.$allocate();
        o4 = api.o2.SettingKey$d.$allocate();
        o5 = api.o2.StaticSettingId.SupportReportIncorrectBlocking;
        ((api.o2.SettingKey$d) o4).$init(o5);
        o23 = ((api.o2.SettingCategories) o17).getSupport();
        o5 = api.o2.SettingText$g.$allocate();
        i6 = api.e.l.ts;
        i7 = 0;
        o7 = null;
        i8 = 2;
        ((api.o2.SettingText$g) o5).$init(i6, o7, i8, o7);
        o6 = api.o2.SettingText$g.$allocate();
        i9 = api.e.l.ns;
        ((api.o2.SettingText$g) o6).$init(i9, o7, i8, o7);
        i9 = api.e.e.f;
        o27 = api.java.lang.Integer.valueOf(i9);
        o9 = api.o2.SettingBehavior$a.$allocate();
        o10 = api.o2.SettingBehavior$c.$allocate();
        o11 = api.o2.SupportSettingsCatalog$b.$allocate();
        ((api.o2.SupportSettingsCatalog$b) o11).$init(o0, o2);
        ((api.o2.SettingBehavior$c) o10).$init(o11);
        ((api.o2.SettingBehavior$a) o9).$init(o10);
        i32 = 848;
        i33 = 0;
        o33 = null;
        i26 = 0;
        o26 = null;
        i28 = 0;
        o28 = null;
        i30 = 0;
        o30 = null;
        i31 = 0;
        o31 = null;
        o21 = o1;
        o22 = o4;
        o24 = o5;
        o25 = o6;
        o29 = o9;
        ((api.o2.SettingDescriptor) o21).$init(o22, o23, o24, o25, o26, o27, o28, o29, o30, i31, i32, o33);
        o2 = api.o2.SettingDescriptor.$allocate();
        o4 = api.o2.SettingKey$d.$allocate();
        o5 = api.o2.StaticSettingId.SupportReportBugs;
        ((api.o2.SettingKey$d) o4).$init(o5);
        o36 = ((api.o2.SettingCategories) o17).getSupport();
        o5 = api.o2.SettingText$g.$allocate();
        i6 = api.e.l.us;
        ((api.o2.SettingText$g) o5).$init(i6, o7, i8, o7);
        o6 = api.o2.SettingText$g.$allocate();
        i9 = api.e.l.os;
        ((api.o2.SettingText$g) o6).$init(i9, o7, i8, o7);
        i9 = api.e.e.q0;
        o40 = api.java.lang.Integer.valueOf(i9);
        o9 = api.o2.SettingBehavior$d.$allocate();
        o10 = api.o2.SettingRoute.$allocate();
        i11 = api.e.f.r4;
        o12 = api.o2.SupportSettingsCatalog$c.e;
        ((api.o2.SettingRoute) o10).$init(i11, o12);
        ((api.o2.SettingBehavior$d) o9).$init(o10);
        i45 = 848;
        i46 = 0;
        o46 = null;
        i39 = 0;
        o39 = null;
        i41 = 0;
        o41 = null;
        i43 = 0;
        o43 = null;
        i44 = 0;
        o44 = null;
        o34 = o2;
        o35 = o4;
        o37 = o5;
        o38 = o6;
        o42 = o9;
        ((api.o2.SettingDescriptor) o34).$init(o35, o36, o37, o38, o39, o40, o41, o42, o43, i44, i45, o46);
        o4 = api.o2.SettingDescriptor.$allocate();
        o5 = api.o2.SettingKey$d.$allocate();
        o6 = api.o2.StaticSettingId.SupportFeatureRequest;
        ((api.o2.SettingKey$d) o5).$init(o6);
        o23 = ((api.o2.SettingCategories) o17).getSupport();
        o6 = api.o2.SettingText$g.$allocate();
        i9 = api.e.l.rs;
        ((api.o2.SettingText$g) o6).$init(i9, o7, i8, o7);
        o9 = api.o2.SettingText$g.$allocate();
        i10 = api.e.l.ls;
        ((api.o2.SettingText$g) o9).$init(i10, o7, i8, o7);
        i10 = api.e.e.q2;
        o27 = api.java.lang.Integer.valueOf(i10);
        o10 = api.o2.SettingBehavior$d.$allocate();
        o11 = api.o2.SettingRoute.$allocate();
        i12 = api.e.f.r4;
        o13 = api.o2.SupportSettingsCatalog$d.e;
        ((api.o2.SettingRoute) o11).$init(i12, o13);
        ((api.o2.SettingBehavior$d) o10).$init(o11);
        o21 = o4;
        o22 = o5;
        o24 = o6;
        o25 = o9;
        o29 = o10;
        ((api.o2.SettingDescriptor) o21).$init(o22, o23, o24, o25, o26, o27, o28, o29, o30, i31, i32, o33);
        o5 = api.o2.SettingDescriptor.$allocate();
        o6 = api.o2.SettingKey$d.$allocate();
        o9 = api.o2.StaticSettingId.SupportRateApp;
        ((api.o2.SettingKey$d) o6).$init(o9);
        o36 = ((api.o2.SettingCategories) o17).getSupport();
        o9 = api.o2.SettingText$g.$allocate();
        i10 = api.e.l.ss;
        ((api.o2.SettingText$g) o9).$init(i10, o7, i8, o7);
        o10 = api.o2.SettingText$g.$allocate();
        i11 = api.e.l.ms;
        ((api.o2.SettingText$g) o10).$init(i11, o7, i8, o7);
        i7 = api.e.e.W2;
        o40 = api.java.lang.Integer.valueOf(i7);
        o7 = api.o2.SettingBehavior$a.$allocate();
        o8 = api.o2.SettingBehavior$c.$allocate();
        o11 = api.o2.SupportSettingsCatalog$e.$allocate();
        ((api.o2.SupportSettingsCatalog$e) o11).$init(o3);
        ((api.o2.SettingBehavior$c) o8).$init(o11);
        ((api.o2.SettingBehavior$a) o7).$init(o8);
        o34 = o5;
        o35 = o6;
        o37 = o9;
        o38 = o10;
        o42 = o7;
        ((api.o2.SettingDescriptor) o34).$init(o35, o36, o37, o38, o39, o40, o41, o42, o43, i44, i45, o46);
        o3 = o20;
        o1 = new api.o2.SettingDescriptor[] {(api.o2.SettingDescriptor) o3, (api.o2.SettingDescriptor) o1, (api.o2.SettingDescriptor) o2, (api.o2.SettingDescriptor) o4, (api.o2.SettingDescriptor) o5};
        o1 = api.f7.q.p(o1);
        return o1;
    }

    /** b(Lo2/l;)Ljava/util/List; */
    public static Object b(Object self, Object arg1) throws Throwable {
        arg1 = api.o2.SettingsCatalog$a.a(self, arg1);
        return arg1;
    }
}
