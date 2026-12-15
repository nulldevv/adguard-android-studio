package lowered.U;

/** HttpsFilteringSettingsImpExData.kt (U.a$a) */
public final class HttpsFilteringSettingsImpExData$a {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** <init>(Lkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        ((api.U.HttpsFilteringSettingsImpExData$a) self).$init();
        return;
    }

    /** a(Lf3/a;)Ljava/lang/Object; */
    public static Object a(Object self, Object arg1) throws Throwable {
        arg1 = ((api.U.HttpsFilteringSettingsImpExData$a) self).b(arg1);
        return arg1;
    }

    /** b(Lf3/a;)LU/a; */
    public static Object b(Object self, Object view) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o17 = null, o18 = null, o19 = null, o20 = null;
        int i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0, i15 = 0, i16 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = view;
                    o1 = "view";
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
                    o1 = api.J.DataKey.HttpsFilteringEnabled;
                    o1 = ((api.J.DataKey) o1).getIdentifier();
                    o3 = ((api.f3.DeserializedJsonView) o0).g(o1);
                    o1 = api.J.DataKey.HttpsFilterWithEvCertificate;
                    o1 = ((api.J.DataKey) o1).getIdentifier();
                    o4 = ((api.f3.DeserializedJsonView) o0).g(o1);
                    o1 = api.J.DataKey.HttpsMode;
                    o1 = ((api.J.DataKey) o1).getIdentifier();
                    o1 = ((api.f3.DeserializedJsonView) o0).o(o1);
                    if (o1 == null) { block = 8; continue; }
                case 1:
                    o5 = api.com.adguard.android.management.https.HttpsFilteringMode.values();
                    i6 = java.lang.reflect.Array.getLength(o5);
                    i7 = 0;
                    o7 = null;
                case 2:
                    if (i7 >= i6) { block = 6; continue; }
                case 3:
                    o8 = ((Object[]) o5)[i7];
                    o9 = ((api.java.lang.Enum) o8).name();
                    i9 = api.kotlin.jvm.internal.Intrinsics.a(o9, o1);
                    if (i9 == 0) { block = 5; continue; }
                case 4:
                    block = 7; continue;
                case 5:
                    i7 = i7 + 1;
                    block = 2; continue;
                case 6:
                    i8 = 0;
                    o8 = null;
                case 7:
                    o5 = o8;
                    block = 9; continue;
                case 8:
                    i5 = 0;
                    o5 = null;
                case 9:
                    o1 = api.J.DataKey.HttpsAllowListEnabled;
                    o1 = ((api.J.DataKey) o1).getIdentifier();
                    o6 = ((api.f3.DeserializedJsonView) o0).g(o1);
                    o1 = api.J.DataKey.HttpsBlocklistEnabled;
                    o1 = ((api.J.DataKey) o1).getIdentifier();
                    o7 = ((api.f3.DeserializedJsonView) o0).g(o1);
                    o1 = api.J.DataKey.HttpsAllowList;
                    o1 = ((api.J.DataKey) o1).getIdentifier();
                    o8 = api.U.HttpsFilteringSettingsImpExData$a$a.e;
                    o1 = ((api.f3.DeserializedJsonView) o0).m(o1, o8);
                    if (o1 == null) { block = 11; continue; }
                case 10:
                    o1 = api.n6.q.j0(o1);
                    o8 = o1;
                    block = 12; continue;
                case 11:
                    i8 = 0;
                    o8 = null;
                case 12:
                    o1 = api.J.DataKey.HttpsBlockList;
                    o1 = ((api.J.DataKey) o1).getIdentifier();
                    o9 = api.U.HttpsFilteringSettingsImpExData$a$b.e;
                    o1 = ((api.f3.DeserializedJsonView) o0).m(o1, o9);
                    if (o1 == null) { block = 14; continue; }
                case 13:
                    o1 = api.n6.q.j0(o1);
                    o9 = o1;
                    block = 15; continue;
                case 14:
                    i9 = 0;
                    o9 = null;
                case 15:
                    o1 = api.J.DataKey.DeletedHttpsAllowlistDefaultRules;
                    o1 = ((api.J.DataKey) o1).getIdentifier();
                    o10 = api.U.HttpsFilteringSettingsImpExData$a$c.e;
                    o1 = ((api.f3.DeserializedJsonView) o0).m(o1, o10);
                    if (o1 == null) { block = 17; continue; }
                case 16:
                    o1 = api.n6.q.j0(o1);
                    o10 = o1;
                    block = 18; continue;
                case 17:
                    i10 = 0;
                    o10 = null;
                case 18:
                    o1 = api.J.DataKey.DisabledHttpsAllowlistDefaultRules;
                    o1 = ((api.J.DataKey) o1).getIdentifier();
                    o11 = api.U.HttpsFilteringSettingsImpExData$a$d.e;
                    o1 = ((api.f3.DeserializedJsonView) o0).m(o1, o11);
                    if (o1 == null) { block = 20; continue; }
                case 19:
                    o1 = api.n6.q.j0(o1);
                    o11 = o1;
                    block = 21; continue;
                case 20:
                    i11 = 0;
                    o11 = null;
                case 21:
                    o1 = api.J.DataKey.HttpsAllowlistCustomRules;
                    o1 = ((api.J.DataKey) o1).getIdentifier();
                    o12 = api.U.HttpsFilteringSettingsImpExData$a$e.e;
                    o1 = ((api.f3.DeserializedJsonView) o0).m(o1, o12);
                    if (o1 == null) { block = 23; continue; }
                case 22:
                    o1 = api.n6.q.j0(o1);
                    o12 = o1;
                    block = 24; continue;
                case 23:
                    i12 = 0;
                    o12 = null;
                case 24:
                    o1 = api.J.DataKey.DisabledHttpsAllowlistCustomRules;
                    o1 = ((api.J.DataKey) o1).getIdentifier();
                    o13 = api.U.HttpsFilteringSettingsImpExData$a$f.e;
                    o1 = ((api.f3.DeserializedJsonView) o0).m(o1, o13);
                    if (o1 == null) { block = 26; continue; }
                case 25:
                    o1 = api.n6.q.j0(o1);
                    o13 = o1;
                    block = 27; continue;
                case 26:
                    i13 = 0;
                    o13 = null;
                case 27:
                    o1 = api.J.DataKey.DisabledHttpsBlocklistRules;
                    o1 = ((api.J.DataKey) o1).getIdentifier();
                    o14 = api.U.HttpsFilteringSettingsImpExData$a$g.e;
                    o1 = ((api.f3.DeserializedJsonView) o0).m(o1, o14);
                    if (o1 == null) { block = 29; continue; }
                case 28:
                    o1 = api.n6.q.j0(o1);
                    o14 = o1;
                    block = 30; continue;
                case 29:
                    i14 = 0;
                    o14 = null;
                case 30:
                    o1 = api.J.DataKey.ExcludedSubdomainsHttpsAllowlistRules;
                    o1 = ((api.J.DataKey) o1).getIdentifier();
                    o15 = api.U.HttpsFilteringSettingsImpExData$a$h.e;
                    o1 = ((api.f3.DeserializedJsonView) o0).m(o1, o15);
                    if (o1 == null) { block = 32; continue; }
                case 31:
                    o1 = api.n6.q.j0(o1);
                    o15 = o1;
                    block = 33; continue;
                case 32:
                    i15 = 0;
                    o15 = null;
                case 33:
                    o1 = api.J.DataKey.ExcludedSubdomainsHttpsBlocklistRules;
                    o1 = ((api.J.DataKey) o1).getIdentifier();
                    o2 = api.U.HttpsFilteringSettingsImpExData$a$i.e;
                    o1 = ((api.f3.DeserializedJsonView) o0).m(o1, o2);
                    if (o1 == null) { block = 35; continue; }
                case 34:
                    o1 = api.n6.q.j0(o1);
                    o16 = o1;
                    block = 36; continue;
                case 35:
                    i16 = 0;
                    o16 = null;
                case 36:
                    o1 = api.J.DataKey.EnableEch;
                    o1 = ((api.J.DataKey) o1).getIdentifier();
                    o17 = ((api.f3.DeserializedJsonView) o0).g(o1);
                    o1 = api.J.DataKey.Http3FilteringEnabled;
                    o1 = ((api.J.DataKey) o1).getIdentifier();
                    o18 = ((api.f3.DeserializedJsonView) o0).g(o1);
                    o1 = api.J.DataKey.OcspCheckEnabled;
                    o1 = ((api.J.DataKey) o1).getIdentifier();
                    o19 = ((api.f3.DeserializedJsonView) o0).g(o1);
                    o1 = api.J.DataKey.HttpsFilteringPermissionsList;
                    o1 = ((api.J.DataKey) o1).getIdentifier();
                    o2 = api.e3.PrimitiveValueMapDeserializer.j;
                    o2 = ((api.e3.PrimitiveValueMapDeserializer$a) o2).a();
                    o0 = ((api.f3.DeserializedJsonView) o0).p(o1, o2);
                    o20 = o0;
                    o20 = bridge.Runtime.cast(o20, api.java.util.Map.class);
                    o0 = api.U.HttpsFilteringSettingsImpExData.$allocate();
                    o2 = o0;
                    ((api.U.HttpsFilteringSettingsImpExData) o2).$init(o3, o4, o5, o6, o7, o8, o9, o10, o11, o12, o13, o14, o15, o16, o17, o18, o19, o20);
                    return o0;
            }
        }
    }

    /** c()LU/a; */
    public static Object c(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o17 = null, o18 = null, o19 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0, i15 = 0, i16 = 0, i17 = 0, i18 = 0;
        o19 = api.U.HttpsFilteringSettingsImpExData.$allocate();
        o0 = o19;
        i17 = 0;
        o17 = null;
        i18 = 0;
        o18 = null;
        i1 = 0;
        o1 = null;
        i2 = 0;
        o2 = null;
        i3 = 0;
        o3 = null;
        i4 = 0;
        o4 = null;
        i5 = 0;
        o5 = null;
        i6 = 0;
        o6 = null;
        i7 = 0;
        o7 = null;
        i8 = 0;
        o8 = null;
        i9 = 0;
        o9 = null;
        i10 = 0;
        o10 = null;
        i11 = 0;
        o11 = null;
        i12 = 0;
        o12 = null;
        i13 = 0;
        o13 = null;
        i14 = 0;
        o14 = null;
        i15 = 0;
        o15 = null;
        i16 = 0;
        o16 = null;
        ((api.U.HttpsFilteringSettingsImpExData) o0).$init(o1, o2, o3, o4, o5, o6, o7, o8, o9, o10, o11, o12, o13, o14, o15, o16, o17, o18);
        return o19;
    }
}
