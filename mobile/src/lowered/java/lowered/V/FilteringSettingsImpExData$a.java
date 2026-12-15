package lowered.V;

/** FilteringSettingsImpExData.kt (V.c$a) */
public final class FilteringSettingsImpExData$a {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** <init>(Lkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        ((api.V.FilteringSettingsImpExData$a) self).$init();
        return;
    }

    /** a(Lc4/a;)Ljava/lang/Object; */
    public static Object a(Object self, Object arg1) throws Throwable {
        arg1 = ((api.V.FilteringSettingsImpExData$a) self).b(arg1);
        return arg1;
    }

    /** b(Lc4/a;)LV/c; */
    public static Object b(Object self, Object view) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o17 = null, o18 = null, o19 = null, o20 = null, o21 = null, o22 = null, o23 = null, o24 = null, o25 = null, o26 = null, o27 = null, o28 = null, o29 = null, o30 = null, o31 = null, o32 = null, o33 = null, o34 = null, o35 = null, o36 = null, o37 = null, o38 = null, o39 = null, o40 = null, o41 = null, o42 = null, o43 = null, o44 = null, o45 = null, o46 = null;
        int i1 = 0, i27 = 0, i44 = 0, i45 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = view;
                    o1 = "view";
                    api.kotlin.jvm.internal.Intrinsics.g(o0, o1);
                    o1 = api.L.DataKey.AdBlockingEnabled;
                    o1 = ((api.L.DataKey) o1).getIdentifier();
                    o3 = ((api.c4.DeserializedJsonView) o0).g(o1);
                    o1 = api.L.DataKey.AnnoyancesBlockingEnabled;
                    o1 = ((api.L.DataKey) o1).getIdentifier();
                    o4 = ((api.c4.DeserializedJsonView) o0).g(o1);
                    o1 = api.L.DataKey.BrowsingSecurityEnabled;
                    o1 = ((api.L.DataKey) o1).getIdentifier();
                    o5 = ((api.c4.DeserializedJsonView) o0).g(o1);
                    o1 = api.L.DataKey.LanguageSpecificAdBlockingEnabled;
                    o1 = ((api.L.DataKey) o1).getIdentifier();
                    o6 = ((api.c4.DeserializedJsonView) o0).g(o1);
                    o1 = api.L.DataKey.StealthModeEnabled;
                    o1 = ((api.L.DataKey) o1).getIdentifier();
                    o7 = ((api.c4.DeserializedJsonView) o0).g(o1);
                    o1 = api.L.DataKey.SelfDestructingFirstPartyCookie;
                    o1 = ((api.L.DataKey) o1).getIdentifier();
                    o8 = ((api.c4.DeserializedJsonView) o0).g(o1);
                    o1 = api.L.DataKey.FirstPartyCookieValue;
                    o1 = ((api.L.DataKey) o1).getIdentifier();
                    o9 = ((api.c4.DeserializedJsonView) o0).b(o1);
                    o1 = api.L.DataKey.SelfDestructingThirdPartyCookie;
                    o1 = ((api.L.DataKey) o1).getIdentifier();
                    o10 = ((api.c4.DeserializedJsonView) o0).g(o1);
                    o1 = api.L.DataKey.ThirdPartyCookieValue;
                    o1 = ((api.L.DataKey) o1).getIdentifier();
                    o11 = ((api.c4.DeserializedJsonView) o0).b(o1);
                    o1 = api.L.DataKey.HideUserAgent;
                    o1 = ((api.L.DataKey) o1).getIdentifier();
                    o12 = ((api.c4.DeserializedJsonView) o0).g(o1);
                    o1 = api.L.DataKey.CustomUserAgent;
                    o1 = ((api.L.DataKey) o1).getIdentifier();
                    o13 = ((api.c4.DeserializedJsonView) o0).p(o1);
                    o1 = api.L.DataKey.HideIpAddress;
                    o1 = ((api.L.DataKey) o1).getIdentifier();
                    o14 = ((api.c4.DeserializedJsonView) o0).g(o1);
                    o1 = api.L.DataKey.CustomIpAddress;
                    o1 = ((api.L.DataKey) o1).getIdentifier();
                    o15 = ((api.c4.DeserializedJsonView) o0).p(o1);
                    o1 = api.L.DataKey.HideRefererFromThirdParties;
                    o1 = ((api.L.DataKey) o1).getIdentifier();
                    o16 = ((api.c4.DeserializedJsonView) o0).g(o1);
                    o1 = api.L.DataKey.CustomReferer;
                    o1 = ((api.L.DataKey) o1).getIdentifier();
                    o17 = ((api.c4.DeserializedJsonView) o0).p(o1);
                    o1 = api.L.DataKey.BlockLocation;
                    o1 = ((api.L.DataKey) o1).getIdentifier();
                    o18 = ((api.c4.DeserializedJsonView) o0).g(o1);
                    o1 = api.L.DataKey.BlockPushApi;
                    o1 = ((api.L.DataKey) o1).getIdentifier();
                    o19 = ((api.c4.DeserializedJsonView) o0).g(o1);
                    o1 = api.L.DataKey.BlockWebRtc;
                    o1 = ((api.L.DataKey) o1).getIdentifier();
                    o20 = ((api.c4.DeserializedJsonView) o0).g(o1);
                    o1 = api.L.DataKey.DisableThirdPartyRequestsAuthorization;
                    o1 = ((api.L.DataKey) o1).getIdentifier();
                    o21 = ((api.c4.DeserializedJsonView) o0).g(o1);
                    o1 = api.L.DataKey.DisableCacheForThirdPartyRequests;
                    o1 = ((api.L.DataKey) o1).getIdentifier();
                    o22 = ((api.c4.DeserializedJsonView) o0).g(o1);
                    o1 = api.L.DataKey.RemoveXClientDataHeader;
                    o1 = ((api.L.DataKey) o1).getIdentifier();
                    o23 = ((api.c4.DeserializedJsonView) o0).g(o1);
                    o1 = api.L.DataKey.ProtectFromDpi;
                    o1 = ((api.L.DataKey) o1).getIdentifier();
                    o24 = ((api.c4.DeserializedJsonView) o0).g(o1);
                    o1 = api.L.DataKey.ClientHelloSplitFragmentEnabled;
                    o1 = ((api.L.DataKey) o1).getIdentifier();
                    o25 = ((api.c4.DeserializedJsonView) o0).g(o1);
                    o1 = api.L.DataKey.ClientHelloSplitFragmentSize;
                    o1 = ((api.L.DataKey) o1).getIdentifier();
                    o26 = ((api.c4.DeserializedJsonView) o0).b(o1);
                    o1 = api.L.DataKey.ClientHelloSplitStrategy;
                    o1 = ((api.L.DataKey) o1).getIdentifier();
                    o1 = ((api.c4.DeserializedJsonView) o0).p(o1);
                    if (o1 == null) { block = 21; continue; }
                case 1:
                    i27 = ((api.java.lang.String) o1).$hashCode();
                    switch (i27) {
                        case -1813962579: block = 18; continue;
                        case -256157565: block = 15; continue;
                        case -120101967: block = 12; continue;
                        case 67893076: block = 9; continue;
                        case 551792564: block = 6; continue;
                        case 1310089267: block = 3; continue;
                    }
                case 2:
                    block = 19; continue;
                case 3:
                    o2 = "TcpFixed";
                    i1 = ((api.java.lang.String) o1).$equals(o2);
                    if (i1 != 0) { block = 5; continue; }
                case 4:
                    block = 19; continue;
                case 5:
                    o1 = api.com.adguard.android.management.filtering.ClientHelloSplitStrategy.TcpFixed;
                    block = 22; continue;
                case 6:
                    o2 = "SniStart";
                    i1 = ((api.java.lang.String) o1).$equals(o2);
                    if (i1 != 0) { block = 8; continue; }
                case 7:
                    block = 19; continue;
                case 8:
                    o1 = api.com.adguard.android.management.filtering.ClientHelloSplitStrategy.SniStart;
                    block = 22; continue;
                case 9:
                    o2 = "Fixed";
                    i1 = ((api.java.lang.String) o1).$equals(o2);
                    if (i1 != 0) { block = 11; continue; }
                case 10:
                    block = 19; continue;
                case 11:
                    o1 = api.com.adguard.android.management.filtering.ClientHelloSplitStrategy.Fixed;
                    block = 22; continue;
                case 12:
                    o2 = "SniRandom";
                    i1 = ((api.java.lang.String) o1).$equals(o2);
                    if (i1 != 0) { block = 14; continue; }
                case 13:
                    block = 19; continue;
                case 14:
                    o1 = api.com.adguard.android.management.filtering.ClientHelloSplitStrategy.SniRandom;
                    block = 22; continue;
                case 15:
                    o2 = "SniMiddle";
                    i1 = ((api.java.lang.String) o1).$equals(o2);
                    if (i1 != 0) { block = 17; continue; }
                case 16:
                    block = 19; continue;
                case 17:
                    o1 = api.com.adguard.android.management.filtering.ClientHelloSplitStrategy.SniMiddle;
                    block = 22; continue;
                case 18:
                    o2 = "SniEnd";
                    i1 = ((api.java.lang.String) o1).$equals(o2);
                    if (i1 != 0) { block = 20; continue; }
                case 19:
                    block = 21; continue;
                case 20:
                    o1 = api.com.adguard.android.management.filtering.ClientHelloSplitStrategy.SniEnd;
                    block = 22; continue;
                case 21:
                    i1 = 0;
                    o1 = null;
                case 22:
                    o2 = api.L.DataKey.HttpSplitFragmentEnabled;
                    o2 = ((api.L.DataKey) o2).getIdentifier();
                    o28 = ((api.c4.DeserializedJsonView) o0).g(o2);
                    o2 = api.L.DataKey.HttpSplitFragmentSize;
                    o2 = ((api.L.DataKey) o2).getIdentifier();
                    o29 = ((api.c4.DeserializedJsonView) o0).b(o2);
                    o2 = api.L.DataKey.SplitDelayMs;
                    o2 = ((api.L.DataKey) o2).getIdentifier();
                    o30 = ((api.c4.DeserializedJsonView) o0).b(o2);
                    o2 = api.L.DataKey.HttpSpaceJuggling;
                    o2 = ((api.L.DataKey) o2).getIdentifier();
                    o31 = ((api.c4.DeserializedJsonView) o0).g(o2);
                    o2 = api.L.DataKey.IncreaseFirstPacketSize;
                    o2 = ((api.L.DataKey) o2).getIdentifier();
                    o32 = ((api.c4.DeserializedJsonView) o0).g(o2);
                    o2 = api.L.DataKey.SendDoNotTrackSignals;
                    o2 = ((api.L.DataKey) o2).getIdentifier();
                    o33 = ((api.c4.DeserializedJsonView) o0).g(o2);
                    o2 = api.L.DataKey.HideSearchQuery;
                    o2 = ((api.L.DataKey) o2).getIdentifier();
                    o34 = ((api.c4.DeserializedJsonView) o0).g(o2);
                    o2 = api.L.DataKey.WriteHar;
                    o2 = ((api.L.DataKey) o2).getIdentifier();
                    o35 = ((api.c4.DeserializedJsonView) o0).g(o2);
                    o2 = api.L.DataKey.AdBlockingPermissionsList;
                    o2 = ((api.L.DataKey) o2).getIdentifier();
                    o36 = api.b4.PrimitiveValueMapDeserializer.j;
                    o37 = o1;
                    o1 = ((api.b4.PrimitiveValueMapDeserializer$a) o36).a();
                    o1 = ((api.c4.DeserializedJsonView) o0).q(o2, o1);
                    o1 = bridge.Runtime.cast(o1, api.java.util.Map.class);
                    o2 = api.L.DataKey.TrafficFilteringPermissionsList;
                    o2 = ((api.L.DataKey) o2).getIdentifier();
                    o38 = o1;
                    o1 = ((api.b4.PrimitiveValueMapDeserializer$a) o36).a();
                    o1 = ((api.c4.DeserializedJsonView) o0).q(o2, o1);
                    o1 = bridge.Runtime.cast(o1, api.java.util.Map.class);
                    o2 = api.L.DataKey.UserFiltersEnabled;
                    o2 = ((api.L.DataKey) o2).getIdentifier();
                    o39 = ((api.c4.DeserializedJsonView) o0).g(o2);
                    o2 = api.L.DataKey.AllUserRules;
                    o2 = ((api.L.DataKey) o2).getIdentifier();
                    o40 = o1;
                    o1 = api.V.FilteringSettingsImpExData$a$a.e;
                    o1 = ((api.c4.DeserializedJsonView) o0).m(o2, o1);
                    if (o1 == null) { block = 24; continue; }
                case 23:
                    o1 = api.f7.q.i0(o1);
                    block = 25; continue;
                case 24:
                    i1 = 0;
                    o1 = null;
                case 25:
                    o2 = api.L.DataKey.DisabledUserRules;
                    o2 = ((api.L.DataKey) o2).getIdentifier();
                    o46 = o1;
                    o1 = api.V.FilteringSettingsImpExData$a$b.e;
                    o1 = ((api.c4.DeserializedJsonView) o0).m(o2, o1);
                    if (o1 == null) { block = 27; continue; }
                case 26:
                    o1 = api.f7.q.i0(o1);
                    block = 28; continue;
                case 27:
                    i1 = 0;
                    o1 = null;
                case 28:
                    o2 = api.L.DataKey.AllowListEnabled;
                    o2 = ((api.L.DataKey) o2).getIdentifier();
                    o41 = ((api.c4.DeserializedJsonView) o0).g(o2);
                    o2 = api.L.DataKey.AllAllowListRules;
                    o2 = ((api.L.DataKey) o2).getIdentifier();
                    o42 = ((api.c4.DeserializedJsonView) o0).p(o2);
                    o2 = api.L.DataKey.DisabledAllowListRules;
                    o2 = ((api.L.DataKey) o2).getIdentifier();
                    o43 = ((api.c4.DeserializedJsonView) o0).p(o2);
                    o0 = api.V.FilteringSettingsImpExData.$allocate();
                    o2 = o0;
                    i44 = 0;
                    o44 = null;
                    i45 = 0;
                    o45 = null;
                    o27 = o37;
                    o36 = o38;
                    o37 = o40;
                    o38 = o39;
                    o39 = o46;
                    o40 = o1;
                    ((api.V.FilteringSettingsImpExData) o2).$init(o3, o4, o5, o6, o7, o8, o9, o10, o11, o12, o13, o14, o15, o16, o17, o18, o19, o20, o21, o22, o23, o24, o25, o26, o27, o28, o29, o30, o31, o32, o33, o34, o35, o36, o37, o38, o39, o40, o41, o42, o43, o44, o45);
                    return o0;
            }
        }
    }

    /** c()LV/c; */
    public static Object c(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o17 = null, o18 = null, o19 = null, o20 = null, o21 = null, o22 = null, o23 = null, o24 = null, o25 = null, o26 = null, o27 = null, o28 = null, o29 = null, o30 = null, o31 = null, o32 = null, o33 = null, o34 = null, o35 = null, o36 = null, o37 = null, o38 = null, o39 = null, o40 = null, o41 = null, o42 = null, o43 = null, o44 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0, i15 = 0, i16 = 0, i17 = 0, i18 = 0, i19 = 0, i20 = 0, i21 = 0, i22 = 0, i23 = 0, i24 = 0, i25 = 0, i26 = 0, i27 = 0, i28 = 0, i29 = 0, i30 = 0, i31 = 0, i32 = 0, i33 = 0, i34 = 0, i35 = 0, i36 = 0, i37 = 0, i38 = 0, i39 = 0, i40 = 0, i41 = 0, i42 = 0, i43 = 0;
        o44 = api.V.FilteringSettingsImpExData.$allocate();
        o0 = o44;
        i42 = 0;
        o42 = null;
        i43 = 0;
        o43 = null;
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
        i17 = 0;
        o17 = null;
        i18 = 0;
        o18 = null;
        i19 = 0;
        o19 = null;
        i20 = 0;
        o20 = null;
        i21 = 0;
        o21 = null;
        i22 = 0;
        o22 = null;
        i23 = 0;
        o23 = null;
        i24 = 0;
        o24 = null;
        i25 = 0;
        o25 = null;
        i26 = 0;
        o26 = null;
        i27 = 0;
        o27 = null;
        i28 = 0;
        o28 = null;
        i29 = 0;
        o29 = null;
        i30 = 0;
        o30 = null;
        i31 = 0;
        o31 = null;
        i32 = 0;
        o32 = null;
        i33 = 0;
        o33 = null;
        i34 = 0;
        o34 = null;
        i35 = 0;
        o35 = null;
        i36 = 0;
        o36 = null;
        i37 = 0;
        o37 = null;
        i38 = 0;
        o38 = null;
        i39 = 0;
        o39 = null;
        i40 = 0;
        o40 = null;
        i41 = 0;
        o41 = null;
        ((api.V.FilteringSettingsImpExData) o0).$init(o1, o2, o3, o4, o5, o6, o7, o8, o9, o10, o11, o12, o13, o14, o15, o16, o17, o18, o19, o20, o21, o22, o23, o24, o25, o26, o27, o28, o29, o30, o31, o32, o33, o34, o35, o36, o37, o38, o39, o40, o41, o42, o43);
        return o44;
    }
}
