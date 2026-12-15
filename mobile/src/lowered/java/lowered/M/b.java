package lowered.M;

/** CategorizationAssistant.kt (M.b) */
public final class b {
    /** LM/b$a; */
    public static Object a;
    /** LC3/n; */
    public static Object b;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.M.CategorizationAssistant$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.M.CategorizationAssistant$a) o0).$init(o1);
        api.M.b.a = o0;
        o0 = api.C3.LoggerFactory.a;
        o1 = api.M.b.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(o1);
        o0 = ((api.C3.LoggerFactory) o0).b(o1);
        api.M.b.b = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** A(LL/d;LL/d;)V */
    public static void A(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o17 = null, o18 = null, o19 = null, o20 = null, o21 = null, o22 = null, o24 = null;
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0, i15 = 0, i16 = 0, i17 = 0, i18 = 0, i19 = 0, i20 = 0, i21 = 0, i22 = 0, i23 = 0, i24 = 0;
        o0 = arg2;
        o1 = ((api.L.DataToImpEx) arg2).p();
        o2 = ((api.L.DataToImpEx) arg1).p();
        o9 = ((api.g0.SettingsImpExData) o2).getUserEmail();
        i23 = 0x1fff7f;
        i24 = 0;
        o24 = null;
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
        o1 = api.g0.SettingsImpExData.b(o1, o2, o3, o4, o5, o6, o7, o8, o9, o10, o11, o12, o13, o14, o15, o16, o17, o18, o19, o20, o21, o22, i23, o24);
        ((api.L.DataToImpEx) o0).H(o1);
        o1 = ((api.L.DataToImpEx) arg2).l();
        o2 = ((api.L.DataToImpEx) arg1).l();
        o2 = ((api.c0.PlusSettingsImpExData) o2).b();
        o1 = ((api.c0.PlusSettingsImpExData) o1).a(o2);
        ((api.L.DataToImpEx) o0).D(o1);
        return;
    }

    /** B(LL/d;LL/d;)V */
    public static void B(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o17 = null, o18 = null, o19 = null, o20 = null, o21 = null, o22 = null;
        int i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0, i15 = 0, i16 = 0, i17 = 0, i18 = 0, i19 = 0, i20 = 0, i21 = 0, i22 = 0;
        o0 = arg2;
        o1 = ((api.L.DataToImpEx) arg2).h();
        o2 = ((api.L.DataToImpEx) arg1).h();
        o2 = ((api.Y.HttpsFilteringSettingsImpExData) o2).getHttpsFilteringEnabled();
        o3 = ((api.L.DataToImpEx) arg1).h();
        o3 = ((api.Y.HttpsFilteringSettingsImpExData) o3).getFilterWithEvCertificate();
        o4 = ((api.L.DataToImpEx) arg1).h();
        o4 = ((api.Y.HttpsFilteringSettingsImpExData) o4).getMode();
        o5 = ((api.L.DataToImpEx) arg1).h();
        o5 = ((api.Y.HttpsFilteringSettingsImpExData) o5).getAllowlistEnabled();
        o6 = ((api.L.DataToImpEx) arg1).h();
        o6 = ((api.Y.HttpsFilteringSettingsImpExData) o6).getBlocklistEnabled();
        o7 = ((api.L.DataToImpEx) arg1).h();
        o7 = ((api.Y.HttpsFilteringSettingsImpExData) o7).getAllowList();
        o8 = ((api.L.DataToImpEx) arg1).h();
        o8 = ((api.Y.HttpsFilteringSettingsImpExData) o8).getBlockList();
        o9 = ((api.L.DataToImpEx) arg1).h();
        o9 = ((api.Y.HttpsFilteringSettingsImpExData) o9).getDeletedAllowlistDefaultRules();
        o10 = ((api.L.DataToImpEx) arg1).h();
        o10 = ((api.Y.HttpsFilteringSettingsImpExData) o10).getDisabledAllowlistDefaultRules();
        o11 = ((api.L.DataToImpEx) arg1).h();
        o11 = ((api.Y.HttpsFilteringSettingsImpExData) o11).getAllowlistCustomRules();
        o12 = ((api.L.DataToImpEx) arg1).h();
        o12 = ((api.Y.HttpsFilteringSettingsImpExData) o12).getDisabledAllowlistCustomRules();
        o13 = ((api.L.DataToImpEx) arg1).h();
        o13 = ((api.Y.HttpsFilteringSettingsImpExData) o13).getDisabledBlocklistRules();
        o14 = ((api.L.DataToImpEx) arg1).h();
        o14 = ((api.Y.HttpsFilteringSettingsImpExData) o14).getExcludedSubdomainsAllowlistRules();
        o15 = ((api.L.DataToImpEx) arg1).h();
        o15 = ((api.Y.HttpsFilteringSettingsImpExData) o15).getExcludedSubdomainsBlocklistRules();
        i20 = 0x3c000;
        i21 = 0;
        o21 = null;
        i16 = 0;
        o16 = null;
        i17 = 0;
        o17 = null;
        i18 = 0;
        o18 = null;
        i19 = 0;
        o19 = null;
        o1 = api.Y.HttpsFilteringSettingsImpExData.b(o1, o2, o3, o4, o5, o6, o7, o8, o9, o10, o11, o12, o13, o14, o15, o16, o17, o18, o19, i20, o21);
        ((api.L.DataToImpEx) o0).z(o1);
        o2 = ((api.L.DataToImpEx) arg2).k();
        o1 = ((api.L.DataToImpEx) arg1).k();
        o3 = ((api.b0.OutboundProxySettingsImpExData) o1).getOutboundProxyEnabled();
        o1 = ((api.L.DataToImpEx) arg1).k();
        o4 = ((api.b0.OutboundProxySettingsImpExData) o1).getProxies();
        o1 = ((api.L.DataToImpEx) arg1).k();
        o5 = ((api.b0.OutboundProxySettingsImpExData) o1).getSelectedProxyId();
        o1 = ((api.L.DataToImpEx) arg1).k();
        o7 = ((api.b0.OutboundProxySettingsImpExData) o1).getPermissionsList();
        i8 = 8;
        i9 = 0;
        o9 = null;
        i6 = 0;
        o6 = null;
        o1 = api.b0.OutboundProxySettingsImpExData.b(o2, o3, o4, o5, o6, o7, i8, o9);
        ((api.L.DataToImpEx) o0).C(o1);
        o2 = ((api.L.DataToImpEx) arg2).n();
        o1 = ((api.L.DataToImpEx) arg1).n();
        o11 = ((api.e0.ProtectionSettingsImpExData) o1).getProxyPort();
        o1 = ((api.L.DataToImpEx) arg1).n();
        o12 = ((api.e0.ProtectionSettingsImpExData) o1).getRoutingMode();
        i19 = 64767;
        i20 = 0;
        o20 = null;
        i3 = 0;
        o3 = null;
        i4 = 0;
        o4 = null;
        i5 = 0;
        o5 = null;
        i7 = 0;
        o7 = null;
        i8 = 0;
        o8 = null;
        i10 = 0;
        o10 = null;
        i13 = 0;
        o13 = null;
        i14 = 0;
        o14 = null;
        i15 = 0;
        o15 = null;
        o1 = api.e0.ProtectionSettingsImpExData.b(o2, o3, o4, o5, o6, o7, o8, o9, o10, o11, o12, o13, o14, o15, o16, o17, o18, i19, o20);
        ((api.L.DataToImpEx) o0).F(o1);
        o2 = ((api.L.DataToImpEx) arg2).q();
        o1 = ((api.L.DataToImpEx) arg1).q();
        o14 = ((api.h0.UiSettingsImpExData) o1).getForeverDismissedHttpsFilteringSnackbar();
        i21 = 0x3f7ff;
        i22 = 0;
        o22 = null;
        i11 = 0;
        o11 = null;
        i12 = 0;
        o12 = null;
        i19 = 0;
        o19 = null;
        o1 = api.h0.UiSettingsImpExData.b(o2, o3, o4, o5, o6, o7, o8, o9, o10, o11, o12, o13, o14, o15, o16, o17, o18, o19, o20, i21, o22);
        ((api.L.DataToImpEx) o0).I(o1);
        o2 = ((api.L.DataToImpEx) arg2).h();
        o1 = ((api.L.DataToImpEx) arg1).h();
        o20 = ((api.Y.HttpsFilteringSettingsImpExData) o1).getFilteringPermissions();
        i21 = 0x1ffff;
        i14 = 0;
        o14 = null;
        o1 = api.Y.HttpsFilteringSettingsImpExData.b(o2, o3, o4, o5, o6, o7, o8, o9, o10, o11, o12, o13, o14, o15, o16, o17, o18, o19, o20, i21, o22);
        ((api.L.DataToImpEx) o0).z(o1);
        return;
    }

    /** C(LL/d;LL/d;)V */
    public static void C(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.L.DataToImpEx) arg1).m();
        ((api.L.DataToImpEx) arg2).E(arg1);
        return;
    }

    /** D(LL/d;LL/d;)V */
    public static void D(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o17 = null, o18 = null, o19 = null, o20 = null, o21 = null, o22 = null, o23 = null, o24 = null, o25 = null, o26 = null, o27 = null, o28 = null, o29 = null, o30 = null, o31 = null, o32 = null, o33 = null, o34 = null, o35 = null, o36 = null, o37 = null, o38 = null, o39 = null, o40 = null, o41 = null, o42 = null, o43 = null, o46 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i33 = 0, i34 = 0, i35 = 0, i36 = 0, i37 = 0, i38 = 0, i39 = 0, i40 = 0, i41 = 0, i42 = 0, i43 = 0, i44 = 0, i45 = 0, i46 = 0;
        o0 = ((api.L.DataToImpEx) arg2).f();
        o1 = ((api.L.DataToImpEx) arg1).f();
        o5 = ((api.V.FilteringSettingsImpExData) o1).getStealthModeEnabled();
        o1 = ((api.L.DataToImpEx) arg1).f();
        o6 = ((api.V.FilteringSettingsImpExData) o1).getSelfDestructingFirstPartyCookie();
        o1 = ((api.L.DataToImpEx) arg1).f();
        o7 = ((api.V.FilteringSettingsImpExData) o1).getFirstPartyCookieValue();
        o1 = ((api.L.DataToImpEx) arg1).f();
        o8 = ((api.V.FilteringSettingsImpExData) o1).getSelfDestructingThirdPartyCookie();
        o1 = ((api.L.DataToImpEx) arg1).f();
        o9 = ((api.V.FilteringSettingsImpExData) o1).getThirdPartyCookieValue();
        o1 = ((api.L.DataToImpEx) arg1).f();
        o10 = ((api.V.FilteringSettingsImpExData) o1).getHideUserAgent();
        o1 = ((api.L.DataToImpEx) arg1).f();
        o11 = ((api.V.FilteringSettingsImpExData) o1).getCustomUserAgent();
        o1 = ((api.L.DataToImpEx) arg1).f();
        o12 = ((api.V.FilteringSettingsImpExData) o1).getHideIpAddress();
        o1 = ((api.L.DataToImpEx) arg1).f();
        o13 = ((api.V.FilteringSettingsImpExData) o1).getCustomIpAddress();
        o1 = ((api.L.DataToImpEx) arg1).f();
        o14 = ((api.V.FilteringSettingsImpExData) o1).getHideRefererFromThirdParties();
        o1 = ((api.L.DataToImpEx) arg1).f();
        o15 = ((api.V.FilteringSettingsImpExData) o1).getCustomReferer();
        o1 = ((api.L.DataToImpEx) arg1).f();
        o16 = ((api.V.FilteringSettingsImpExData) o1).getBlockLocation();
        o1 = ((api.L.DataToImpEx) arg1).f();
        o17 = ((api.V.FilteringSettingsImpExData) o1).getBlockPushApi();
        o1 = ((api.L.DataToImpEx) arg1).f();
        o18 = ((api.V.FilteringSettingsImpExData) o1).getBlockWebRtc();
        o1 = ((api.L.DataToImpEx) arg1).f();
        o19 = ((api.V.FilteringSettingsImpExData) o1).getDisableThirdPartyRequestsAuthorization();
        o1 = ((api.L.DataToImpEx) arg1).f();
        o20 = ((api.V.FilteringSettingsImpExData) o1).getDisableCacheForThirdPartyRequests();
        o1 = ((api.L.DataToImpEx) arg1).f();
        o21 = ((api.V.FilteringSettingsImpExData) o1).getRemoveXClientDataHeader();
        o1 = ((api.L.DataToImpEx) arg1).f();
        o22 = ((api.V.FilteringSettingsImpExData) o1).getProtectFromDpi();
        o1 = ((api.L.DataToImpEx) arg1).f();
        o23 = ((api.V.FilteringSettingsImpExData) o1).getClientHelloSplitFragmentEnabled();
        o1 = ((api.L.DataToImpEx) arg1).f();
        o24 = ((api.V.FilteringSettingsImpExData) o1).getClientHelloSplitFragmentSize();
        o1 = ((api.L.DataToImpEx) arg1).f();
        o25 = ((api.V.FilteringSettingsImpExData) o1).getClientHelloSplitStrategy();
        o1 = ((api.L.DataToImpEx) arg1).f();
        o28 = ((api.V.FilteringSettingsImpExData) o1).getSplitDelayMs();
        o1 = ((api.L.DataToImpEx) arg1).f();
        o26 = ((api.V.FilteringSettingsImpExData) o1).getHttpSplitFragmentEnabled();
        o1 = ((api.L.DataToImpEx) arg1).f();
        o27 = ((api.V.FilteringSettingsImpExData) o1).getHttpSplitFragmentSize();
        o1 = ((api.L.DataToImpEx) arg1).f();
        o29 = ((api.V.FilteringSettingsImpExData) o1).getHttpSpaceJuggling();
        o1 = ((api.L.DataToImpEx) arg1).f();
        o30 = ((api.V.FilteringSettingsImpExData) o1).getIncreaseFirstPacketSize();
        o1 = ((api.L.DataToImpEx) arg1).f();
        o31 = ((api.V.FilteringSettingsImpExData) o1).getSendDoNotTrackSignals();
        o1 = ((api.L.DataToImpEx) arg1).f();
        o32 = ((api.V.FilteringSettingsImpExData) o1).getHideSearchQuery();
        i45 = 2047;
        i46 = 0;
        o46 = null;
        i1 = 0;
        o1 = null;
        i2 = 0;
        o2 = null;
        i3 = 0;
        o3 = null;
        i4 = 0;
        o4 = null;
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
        i42 = 0;
        o42 = null;
        i43 = 0;
        o43 = null;
        i44 = 15;
        o0 = api.V.FilteringSettingsImpExData.b(o0, o1, o2, o3, o4, o5, o6, o7, o8, o9, o10, o11, o12, o13, o14, o15, o16, o17, o18, o19, o20, o21, o22, o23, o24, o25, o26, o27, o28, o29, o30, o31, o32, o33, o34, o35, o36, o37, o38, o39, o40, o41, o42, o43, i44, i45, o46);
        o1 = arg2;
        ((api.L.DataToImpEx) o1).x(o0);
        return;
    }

    /** E(LL/d;LL/d;)V */
    public static void E(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o17 = null, o18 = null, o19 = null, o20 = null, o21 = null, o22 = null, o23 = null, o24 = null, o25 = null, o26 = null, o27 = null, o28 = null, o29 = null, o30 = null, o31 = null, o32 = null, o33 = null, o34 = null, o35 = null, o36 = null, o37 = null, o38 = null, o39 = null, o40 = null, o41 = null, o42 = null, o43 = null, o46 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0, i15 = 0, i16 = 0, i17 = 0, i18 = 0, i19 = 0, i20 = 0, i21 = 0, i22 = 0, i23 = 0, i24 = 0, i25 = 0, i26 = 0, i27 = 0, i28 = 0, i29 = 0, i30 = 0, i31 = 0, i32 = 0, i33 = 0, i34 = 0, i36 = 0, i37 = 0, i38 = 0, i39 = 0, i40 = 0, i41 = 0, i42 = 0, i43 = 0, i44 = 0, i45 = 0, i46 = 0;
        o0 = ((api.L.DataToImpEx) arg2).f();
        o1 = ((api.L.DataToImpEx) arg1).f();
        o35 = ((api.V.FilteringSettingsImpExData) o1).getTrafficFilteringPermissions();
        i45 = 2043;
        i46 = 0;
        o46 = null;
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
        i42 = 0;
        o42 = null;
        i43 = 0;
        o43 = null;
        i44 = -1;
        o0 = api.V.FilteringSettingsImpExData.b(o0, o1, o2, o3, o4, o5, o6, o7, o8, o9, o10, o11, o12, o13, o14, o15, o16, o17, o18, o19, o20, o21, o22, o23, o24, o25, o26, o27, o28, o29, o30, o31, o32, o33, o34, o35, o36, o37, o38, o39, o40, o41, o42, o43, i44, i45, o46);
        o1 = arg2;
        ((api.L.DataToImpEx) o1).x(o0);
        return;
    }

    /** F(LL/d;LL/d;)V */
    public static void F(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o17 = null, o18 = null, o19 = null, o21 = null;
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i15 = 0, i16 = 0, i17 = 0, i18 = 0, i19 = 0, i20 = 0, i21 = 0;
        o0 = arg2;
        o1 = ((api.L.DataToImpEx) arg2).q();
        o2 = ((api.L.DataToImpEx) arg1).q();
        o14 = ((api.h0.UiSettingsImpExData) o2).getIntegrationDialogWasShown();
        i20 = 0x3efff;
        i21 = 0;
        o21 = null;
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
        o1 = api.h0.UiSettingsImpExData.b(o1, o2, o3, o4, o5, o6, o7, o8, o9, o10, o11, o12, o13, o14, o15, o16, o17, o18, o19, i20, o21);
        ((api.L.DataToImpEx) o0).I(o1);
        o1 = ((api.L.DataToImpEx) arg2).i();
        o2 = ((api.L.DataToImpEx) arg1).i();
        o2 = ((api.Z.IntegrationSettingsImpExData) o2).b();
        o1 = ((api.Z.IntegrationSettingsImpExData) o1).a(o2);
        ((api.L.DataToImpEx) o0).A(o1);
        return;
    }

    /** a(LL/d;Ljava/util/List;)LL/d; */
    public static Object a(Object self, Object oldData, Object enabledCategories) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "oldData";
                    api.kotlin.jvm.internal.Intrinsics.g(oldData, o0);
                    o0 = "enabledCategories";
                    api.kotlin.jvm.internal.Intrinsics.g(enabledCategories, o0);
                    o0 = api.L.DataToImpEx.$allocate();
                    ((api.L.DataToImpEx) o0).$init();
                    enabledCategories = ((api.java.lang.Iterable) enabledCategories).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) enabledCategories).hasNext();
                    if (i1 == 0) { block = 19; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) enabledCategories).next();
                    o1 = bridge.Runtime.cast(o1, api.L.Category.class);
                    o2 = api.M.CategorizationAssistant$b.a;
                    i1 = ((api.java.lang.Enum) o1).ordinal();
                    i1 = ((int[]) o2)[i1];
                    switch (i1) {
                        case 1: block = 18; continue;
                        case 2: block = 17; continue;
                        case 3: block = 16; continue;
                        case 4: block = 15; continue;
                        case 5: block = 14; continue;
                        case 6: block = 13; continue;
                        case 7: block = 12; continue;
                        case 8: block = 11; continue;
                        case 9: block = 10; continue;
                        case 10: block = 9; continue;
                        case 11: block = 8; continue;
                        case 12: block = 7; continue;
                        case 13: block = 6; continue;
                        case 14: block = 5; continue;
                        case 15: block = 4; continue;
                    }
                case 3:
                    block = 1; continue;
                case 4:
                    ((api.M.b) self).C(oldData, o0);
                    block = 1; continue;
                case 5:
                    ((api.M.b) self).E(oldData, o0);
                    block = 1; continue;
                case 6:
                    ((api.M.b) self).B(oldData, o0);
                    block = 1; continue;
                case 7:
                    ((api.M.b) self).F(oldData, o0);
                    block = 1; continue;
                case 8:
                    ((api.M.b) self).D(oldData, o0);
                    block = 1; continue;
                case 9:
                    ((api.M.b) self).y(oldData, o0);
                    block = 1; continue;
                case 10:
                    ((api.M.b) self).x(oldData, o0);
                    block = 1; continue;
                case 11:
                    ((api.M.b) self).u(oldData, o0);
                    block = 1; continue;
                case 12:
                    ((api.M.b) self).s(oldData, o0);
                    block = 1; continue;
                case 13:
                    ((api.M.b) self).t(oldData, o0);
                    block = 1; continue;
                case 14:
                    ((api.M.b) self).w(oldData, o0);
                    block = 1; continue;
                case 15:
                    ((api.M.b) self).r(oldData, o0);
                    block = 1; continue;
                case 16:
                    ((api.M.b) self).v(oldData, o0);
                    block = 1; continue;
                case 17:
                    ((api.M.b) self).A(oldData, o0);
                    block = 1; continue;
                case 18:
                    ((api.M.b) self).z(oldData, o0);
                    block = 1; continue;
                case 19:
                    return o0;
            }
        }
    }

    /** b(LL/d;)Ljava/util/List; */
    public static Object b(Object self, Object data) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "data";
                    api.kotlin.jvm.internal.Intrinsics.g(data, o0);
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    i1 = ((api.M.b) self).k(data);
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o1 = api.L.Category.GeneralSettings;
                    ((api.java.util.ArrayList) o0).add(o1);
                case 2:
                    i1 = ((api.M.b) self).l(data);
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    o1 = api.L.Category.LicenseInfo;
                    ((api.java.util.ArrayList) o0).add(o1);
                case 4:
                    i1 = ((api.M.b) self).g(data);
                    if (i1 == 0) { block = 6; continue; }
                case 5:
                    o1 = api.L.Category.Dns;
                    ((api.java.util.ArrayList) o0).add(o1);
                case 6:
                    i1 = ((api.M.b) self).c(data);
                    if (i1 == 0) { block = 8; continue; }
                case 7:
                    o1 = api.L.Category.AdBlocking;
                    ((api.java.util.ArrayList) o0).add(o1);
                case 8:
                    i1 = ((api.M.b) self).h(data);
                    if (i1 == 0) { block = 10; continue; }
                case 9:
                    o1 = api.L.Category.Extensions;
                    ((api.java.util.ArrayList) o0).add(o1);
                case 10:
                    i1 = ((api.M.b) self).e(data);
                    if (i1 == 0) { block = 12; continue; }
                case 11:
                    o1 = api.L.Category.Annoyances;
                    ((api.java.util.ArrayList) o0).add(o1);
                case 12:
                    i1 = ((api.M.b) self).d(data);
                    if (i1 == 0) { block = 14; continue; }
                case 13:
                    o1 = api.L.Category.AdvancedSettings;
                    ((api.java.util.ArrayList) o0).add(o1);
                case 14:
                    i1 = ((api.M.b) self).f(data);
                    if (i1 == 0) { block = 16; continue; }
                case 15:
                    o1 = api.L.Category.BrowsingSecurity;
                    ((api.java.util.ArrayList) o0).add(o1);
                case 16:
                    i1 = ((api.M.b) self).i(data);
                    if (i1 == 0) { block = 18; continue; }
                case 17:
                    o1 = api.L.Category.Filters;
                    ((api.java.util.ArrayList) o0).add(o1);
                case 18:
                    i1 = ((api.M.b) self).j(data);
                    if (i1 == 0) { block = 20; continue; }
                case 19:
                    o1 = api.L.Category.Firewall;
                    ((api.java.util.ArrayList) o0).add(o1);
                case 20:
                    i1 = ((api.M.b) self).o(data);
                    if (i1 == 0) { block = 22; continue; }
                case 21:
                    o1 = api.L.Category.Tracking;
                    ((api.java.util.ArrayList) o0).add(o1);
                case 22:
                    i1 = ((api.M.b) self).q(data);
                    if (i1 == 0) { block = 24; continue; }
                case 23:
                    o1 = api.L.Category.VpnIntegration;
                    ((api.java.util.ArrayList) o0).add(o1);
                case 24:
                    i1 = ((api.M.b) self).m(data);
                    if (i1 == 0) { block = 26; continue; }
                case 25:
                    o1 = api.L.Category.NetworkSettings;
                    ((api.java.util.ArrayList) o0).add(o1);
                case 26:
                    i1 = ((api.M.b) self).p(data);
                    if (i1 == 0) { block = 28; continue; }
                case 27:
                    o1 = api.L.Category.TrafficFiltering;
                    ((api.java.util.ArrayList) o0).add(o1);
                case 28:
                    iA1 = ((api.M.b) self).n(data);
                    if (iA1 == 0) { block = 30; continue; }
                case 29:
                    data = api.L.Category.PrivateBrowser;
                    ((api.java.util.ArrayList) o0).add(data);
                case 30:
                    return o0;
            }
        }
    }

    /** c(LL/d;)Z */
    public static int c(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.L.DataToImpEx) arg1).f();
                    o0 = ((api.V.FilteringSettingsImpExData) o0).getAdBlockingEnabled();
                    i1 = 1;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    o0 = ((api.L.DataToImpEx) arg1).f();
                    o0 = ((api.V.FilteringSettingsImpExData) o0).getUserFiltersEnabled();
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    return i1;
                case 4:
                    o0 = ((api.L.DataToImpEx) arg1).f();
                    o0 = ((api.V.FilteringSettingsImpExData) o0).getAllUserRules();
                    if (o0 == null) { block = 6; continue; }
                case 5:
                    return i1;
                case 6:
                    o0 = ((api.L.DataToImpEx) arg1).f();
                    o0 = ((api.V.FilteringSettingsImpExData) o0).getDisabledUserRules();
                    if (o0 == null) { block = 8; continue; }
                case 7:
                    return i1;
                case 8:
                    o0 = ((api.L.DataToImpEx) arg1).f();
                    o0 = ((api.V.FilteringSettingsImpExData) o0).getAllowListEnabled();
                    if (o0 == null) { block = 10; continue; }
                case 9:
                    return i1;
                case 10:
                    o0 = ((api.L.DataToImpEx) arg1).f();
                    o0 = ((api.V.FilteringSettingsImpExData) o0).getAllAllowListRules();
                    if (o0 == null) { block = 12; continue; }
                case 11:
                    return i1;
                case 12:
                    o0 = ((api.L.DataToImpEx) arg1).f();
                    o0 = ((api.V.FilteringSettingsImpExData) o0).getDisabledAllowListRules();
                    if (o0 == null) { block = 14; continue; }
                case 13:
                    return i1;
                case 14:
                    o0 = ((api.L.DataToImpEx) arg1).f();
                    o0 = ((api.V.FilteringSettingsImpExData) o0).getBlockAdsPermissions();
                    if (o0 == null) { block = 16; continue; }
                case 15:
                    return i1;
                case 16:
                    arg1 = ((api.L.DataToImpEx) arg1).f();
                    arg1 = ((api.V.FilteringSettingsImpExData) arg1).getLanguageSpecificAdBlockingEnabled();
                    if (arg1 == null) { block = 18; continue; }
                case 17:
                    return i1;
                case 18:
                    arg1 = api.M.b.b;
                    o0 = "DataToImpex doesn\'t contain adBlocking category data";
                    ((api.C3.Logger) arg1).debug(o0);
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
            }
        }
    }

    /** d(LL/d;)Z */
    public static int d(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.L.DataToImpEx) arg1).f();
                    o0 = ((api.V.FilteringSettingsImpExData) o0).getWriteHar();
                    i1 = 1;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    o0 = ((api.L.DataToImpEx) arg1).c();
                    o0 = ((api.T.DnsSettingsImpExData) o0).getFallbackUpstreamsType();
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    return i1;
                case 4:
                    o0 = ((api.L.DataToImpEx) arg1).c();
                    o0 = ((api.T.DnsSettingsImpExData) o0).getFallbackUpstreams();
                    if (o0 == null) { block = 6; continue; }
                case 5:
                    return i1;
                case 6:
                    o0 = ((api.L.DataToImpEx) arg1).c();
                    o0 = ((api.T.DnsSettingsImpExData) o0).getBootstrapUpstreams();
                    if (o0 == null) { block = 8; continue; }
                case 7:
                    return i1;
                case 8:
                    o0 = ((api.L.DataToImpEx) arg1).c();
                    o0 = ((api.T.DnsSettingsImpExData) o0).getDnsBootstrapUpstreamsType();
                    if (o0 == null) { block = 10; continue; }
                case 9:
                    return i1;
                case 10:
                    o0 = ((api.L.DataToImpEx) arg1).c();
                    o0 = ((api.T.DnsSettingsImpExData) o0).getFallbackDomains();
                    if (o0 == null) { block = 12; continue; }
                case 11:
                    return i1;
                case 12:
                    o0 = ((api.L.DataToImpEx) arg1).c();
                    o0 = ((api.T.DnsSettingsImpExData) o0).getDetectSearchDomains();
                    if (o0 == null) { block = 14; continue; }
                case 13:
                    return i1;
                case 14:
                    o0 = ((api.L.DataToImpEx) arg1).c();
                    o0 = ((api.T.DnsSettingsImpExData) o0).getBlockEch();
                    if (o0 == null) { block = 16; continue; }
                case 15:
                    return i1;
                case 16:
                    o0 = ((api.L.DataToImpEx) arg1).c();
                    o0 = ((api.T.DnsSettingsImpExData) o0).getTryHttp3ForDoH();
                    if (o0 == null) { block = 18; continue; }
                case 17:
                    return i1;
                case 18:
                    o0 = ((api.L.DataToImpEx) arg1).c();
                    o0 = ((api.T.DnsSettingsImpExData) o0).getEnableServfailOnUpstreamsFailure();
                    if (o0 == null) { block = 20; continue; }
                case 19:
                    return i1;
                case 20:
                    o0 = ((api.L.DataToImpEx) arg1).c();
                    o0 = ((api.T.DnsSettingsImpExData) o0).getEnableFallbackForNonFallbackDomains();
                    if (o0 == null) { block = 22; continue; }
                case 21:
                    return i1;
                case 22:
                    o0 = ((api.L.DataToImpEx) arg1).c();
                    o0 = ((api.T.DnsSettingsImpExData) o0).getEnableUpstreamsValidation();
                    if (o0 == null) { block = 24; continue; }
                case 23:
                    return i1;
                case 24:
                    o0 = ((api.L.DataToImpEx) arg1).c();
                    o0 = ((api.T.DnsSettingsImpExData) o0).getAdBlockRulesBlockingMode();
                    if (o0 == null) { block = 26; continue; }
                case 25:
                    return i1;
                case 26:
                    o0 = ((api.L.DataToImpEx) arg1).c();
                    o0 = ((api.T.DnsSettingsImpExData) o0).getHostsRulesBlockingMode();
                    if (o0 == null) { block = 28; continue; }
                case 27:
                    return i1;
                case 28:
                    o0 = ((api.L.DataToImpEx) arg1).c();
                    o0 = ((api.T.DnsSettingsImpExData) o0).getRequestTimeout();
                    if (o0 == null) { block = 30; continue; }
                case 29:
                    return i1;
                case 30:
                    o0 = ((api.L.DataToImpEx) arg1).c();
                    o0 = ((api.T.DnsSettingsImpExData) o0).getBlockedResponseTtlSecs();
                    if (o0 == null) { block = 32; continue; }
                case 31:
                    return i1;
                case 32:
                    o0 = ((api.L.DataToImpEx) arg1).c();
                    o0 = ((api.T.DnsSettingsImpExData) o0).getCustomBlockingIpv4();
                    if (o0 == null) { block = 34; continue; }
                case 33:
                    return i1;
                case 34:
                    o0 = ((api.L.DataToImpEx) arg1).c();
                    o0 = ((api.T.DnsSettingsImpExData) o0).getCustomBlockingIpv6();
                    if (o0 == null) { block = 36; continue; }
                case 35:
                    return i1;
                case 36:
                    o0 = ((api.L.DataToImpEx) arg1).c();
                    o0 = ((api.T.DnsSettingsImpExData) o0).getDnsCacheSize();
                    if (o0 == null) { block = 38; continue; }
                case 37:
                    return i1;
                case 38:
                    o0 = ((api.L.DataToImpEx) arg1).c();
                    o0 = ((api.T.DnsSettingsImpExData) o0).getFilterSecureDnsEnabled();
                    if (o0 == null) { block = 40; continue; }
                case 39:
                    return i1;
                case 40:
                    o0 = ((api.L.DataToImpEx) arg1).c();
                    o0 = ((api.T.DnsSettingsImpExData) o0).getFilterSecureDnsType();
                    if (o0 == null) { block = 42; continue; }
                case 41:
                    return i1;
                case 42:
                    o0 = ((api.L.DataToImpEx) arg1).c();
                    o0 = ((api.T.DnsSettingsImpExData) o0).getPostQuantumCryptographyEnabled();
                    if (o0 == null) { block = 44; continue; }
                case 43:
                    return i1;
                case 44:
                    o0 = ((api.L.DataToImpEx) arg1).c();
                    o0 = ((api.T.DnsSettingsImpExData) o0).getUseSystemDnsResolverForAutomaticDns();
                    if (o0 == null) { block = 46; continue; }
                case 45:
                    return i1;
                case 46:
                    o0 = ((api.L.DataToImpEx) arg1).p();
                    o0 = ((api.g0.SettingsImpExData) o0).getWatchdogPeriod();
                    if (o0 == null) { block = 48; continue; }
                case 47:
                    return i1;
                case 48:
                    o0 = ((api.L.DataToImpEx) arg1).p();
                    o0 = ((api.g0.SettingsImpExData) o0).getWatchdogEnabled();
                    if (o0 == null) { block = 50; continue; }
                case 49:
                    return i1;
                case 50:
                    o0 = ((api.L.DataToImpEx) arg1).p();
                    o0 = ((api.g0.SettingsImpExData) o0).getUseSimplifiedUiMode();
                    if (o0 == null) { block = 52; continue; }
                case 51:
                    return i1;
                case 52:
                    o0 = ((api.L.DataToImpEx) arg1).k();
                    o0 = ((api.b0.OutboundProxySettingsImpExData) o0).getAllowToFilterDnsRequests();
                    if (o0 == null) { block = 54; continue; }
                case 53:
                    return i1;
                case 54:
                    o0 = ((api.L.DataToImpEx) arg1).n();
                    o0 = ((api.e0.ProtectionSettingsImpExData) o0).getPortRanges();
                    if (o0 == null) { block = 56; continue; }
                case 55:
                    return i1;
                case 56:
                    o0 = ((api.L.DataToImpEx) arg1).n();
                    o0 = ((api.e0.ProtectionSettingsImpExData) o0).getRemovedHtmlLogEnabled();
                    if (o0 == null) { block = 58; continue; }
                case 57:
                    return i1;
                case 58:
                    o0 = ((api.L.DataToImpEx) arg1).n();
                    o0 = ((api.e0.ProtectionSettingsImpExData) o0).getScriptletsDebuggingEnabled();
                    if (o0 == null) { block = 60; continue; }
                case 59:
                    return i1;
                case 60:
                    o0 = ((api.L.DataToImpEx) arg1).n();
                    o0 = ((api.e0.ProtectionSettingsImpExData) o0).getExcludedPackagesAndUids();
                    if (o0 == null) { block = 62; continue; }
                case 61:
                    return i1;
                case 62:
                    o0 = ((api.L.DataToImpEx) arg1).n();
                    o0 = ((api.e0.ProtectionSettingsImpExData) o0).getVpnRevocationRecoveryDelay();
                    if (o0 == null) { block = 64; continue; }
                case 63:
                    return i1;
                case 64:
                    o0 = ((api.L.DataToImpEx) arg1).n();
                    o0 = ((api.e0.ProtectionSettingsImpExData) o0).getVpnRevocationRecoveryRescheduleDelay();
                    if (o0 == null) { block = 66; continue; }
                case 65:
                    return i1;
                case 66:
                    o0 = ((api.L.DataToImpEx) arg1).n();
                    o0 = ((api.e0.ProtectionSettingsImpExData) o0).getQuicBypassPackages();
                    if (o0 == null) { block = 68; continue; }
                case 67:
                    return i1;
                case 68:
                    o0 = ((api.L.DataToImpEx) arg1).n();
                    o0 = ((api.e0.ProtectionSettingsImpExData) o0).getTcpKeepAliveProbes();
                    if (o0 == null) { block = 70; continue; }
                case 69:
                    return i1;
                case 70:
                    o0 = ((api.L.DataToImpEx) arg1).n();
                    o0 = ((api.e0.ProtectionSettingsImpExData) o0).getTcpKeepAliveIdleTimeSeconds();
                    if (o0 == null) { block = 72; continue; }
                case 71:
                    return i1;
                case 72:
                    o0 = ((api.L.DataToImpEx) arg1).n();
                    o0 = ((api.e0.ProtectionSettingsImpExData) o0).getTcpKeepAliveTimeoutSeconds();
                    if (o0 == null) { block = 74; continue; }
                case 73:
                    return i1;
                case 74:
                    o0 = ((api.L.DataToImpEx) arg1).n();
                    o0 = ((api.e0.ProtectionSettingsImpExData) o0).getExcludedIPv4Routes();
                    if (o0 == null) { block = 76; continue; }
                case 75:
                    return i1;
                case 76:
                    o0 = ((api.L.DataToImpEx) arg1).n();
                    o0 = ((api.e0.ProtectionSettingsImpExData) o0).getExcludedIPv6Routes();
                    if (o0 == null) { block = 78; continue; }
                case 77:
                    return i1;
                case 78:
                    o0 = ((api.L.DataToImpEx) arg1).n();
                    o0 = ((api.e0.ProtectionSettingsImpExData) o0).getIpv6FilteringEnabled();
                    if (o0 == null) { block = 80; continue; }
                case 79:
                    return i1;
                case 80:
                    o0 = ((api.L.DataToImpEx) arg1).n();
                    o0 = ((api.e0.ProtectionSettingsImpExData) o0).getReconfigureAutoProxyOnNetworkChange();
                    if (o0 == null) { block = 82; continue; }
                case 81:
                    return i1;
                case 82:
                    o0 = ((api.L.DataToImpEx) arg1).r();
                    o0 = ((api.i0.VpnSettingsImpExData) o0).getMtu();
                    if (o0 == null) { block = 84; continue; }
                case 83:
                    return i1;
                case 84:
                    o0 = ((api.L.DataToImpEx) arg1).r();
                    o0 = ((api.i0.VpnSettingsImpExData) o0).getIpv4Address();
                    if (o0 == null) { block = 86; continue; }
                case 85:
                    return i1;
                case 86:
                    o0 = ((api.L.DataToImpEx) arg1).r();
                    o0 = ((api.i0.VpnSettingsImpExData) o0).getIncludeGateway();
                    if (o0 == null) { block = 88; continue; }
                case 87:
                    return i1;
                case 88:
                    o0 = ((api.L.DataToImpEx) arg1).r();
                    o0 = ((api.i0.VpnSettingsImpExData) o0).getForceIPv4DefaultRoute();
                    if (o0 == null) { block = 90; continue; }
                case 89:
                    return i1;
                case 90:
                    o0 = ((api.L.DataToImpEx) arg1).r();
                    o0 = ((api.i0.VpnSettingsImpExData) o0).getForceIPv4ComplexRoute();
                    if (o0 == null) { block = 92; continue; }
                case 91:
                    return i1;
                case 92:
                    o0 = ((api.L.DataToImpEx) arg1).r();
                    o0 = ((api.i0.VpnSettingsImpExData) o0).getIpv6Address();
                    if (o0 == null) { block = 94; continue; }
                case 93:
                    return i1;
                case 94:
                    o0 = ((api.L.DataToImpEx) arg1).r();
                    o0 = ((api.i0.VpnSettingsImpExData) o0).getWritePcap();
                    if (o0 == null) { block = 96; continue; }
                case 95:
                    return i1;
                case 96:
                    o0 = ((api.L.DataToImpEx) arg1).o();
                    o0 = ((api.f0.SamsungPaySettingsImpExData) o0).b();
                    if (o0 == null) { block = 98; continue; }
                case 97:
                    return i1;
                case 98:
                    o0 = ((api.L.DataToImpEx) arg1).a();
                    o0 = ((api.R.AutomationSettingsImpExData) o0).b();
                    if (o0 == null) { block = 100; continue; }
                case 99:
                    return i1;
                case 100:
                    o0 = ((api.L.DataToImpEx) arg1).a();
                    o0 = ((api.R.AutomationSettingsImpExData) o0).c();
                    if (o0 == null) { block = 102; continue; }
                case 101:
                    return i1;
                case 102:
                    o0 = ((api.L.DataToImpEx) arg1).h();
                    o0 = ((api.Y.HttpsFilteringSettingsImpExData) o0).getEnableEch();
                    if (o0 == null) { block = 104; continue; }
                case 103:
                    return i1;
                case 104:
                    o0 = ((api.L.DataToImpEx) arg1).h();
                    o0 = ((api.Y.HttpsFilteringSettingsImpExData) o0).getHttp3FilteringEnabled();
                    if (o0 == null) { block = 106; continue; }
                case 105:
                    return i1;
                case 106:
                    arg1 = ((api.L.DataToImpEx) arg1).h();
                    arg1 = ((api.Y.HttpsFilteringSettingsImpExData) arg1).getOcspCheckEnabled();
                    if (arg1 == null) { block = 108; continue; }
                case 107:
                    return i1;
                case 108:
                    arg1 = api.M.b.b;
                    o0 = "DataToImpex doesn\'t contain advanced settings category data";
                    ((api.C3.Logger) arg1).debug(o0);
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
            }
        }
    }

    /** e(LL/d;)Z */
    public static int e(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.L.DataToImpEx) arg1).f();
                    o0 = ((api.V.FilteringSettingsImpExData) o0).getAnnoyancesBlockingEnabled();
                    i1 = 1;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    arg1 = ((api.L.DataToImpEx) arg1).f();
                    arg1 = ((api.V.FilteringSettingsImpExData) arg1).getAnnoyancesAndSocialFilters();
                    if (arg1 == null) { block = 4; continue; }
                case 3:
                    return i1;
                case 4:
                    arg1 = api.M.b.b;
                    o0 = "DataToImpex doesn\'t contain annoyances category data";
                    ((api.C3.Logger) arg1).debug(o0);
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
            }
        }
    }

    /** f(LL/d;)Z */
    public static int f(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.L.DataToImpEx) arg1).f();
                    arg1 = ((api.V.FilteringSettingsImpExData) arg1).getBrowsingSecurityEnabled();
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    iA1 = 1;
                    return iA1;
                case 2:
                    arg1 = api.M.b.b;
                    o0 = "DataToImpex doesn\'t contain browsing security category data";
                    ((api.C3.Logger) arg1).debug(o0);
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
            }
        }
    }

    /** g(LL/d;)Z */
    public static int g(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.L.DataToImpEx) arg1).c();
                    o0 = ((api.T.DnsSettingsImpExData) o0).getDnsModuleEnabled();
                    i1 = 1;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    o0 = ((api.L.DataToImpEx) arg1).c();
                    o0 = ((api.T.DnsSettingsImpExData) o0).getDnsFilteringEnabled();
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    return i1;
                case 4:
                    o0 = ((api.L.DataToImpEx) arg1).c();
                    o0 = ((api.T.DnsSettingsImpExData) o0).getSelectedServer();
                    if (o0 == null) { block = 6; continue; }
                case 5:
                    return i1;
                case 6:
                    o0 = ((api.L.DataToImpEx) arg1).c();
                    o0 = ((api.T.DnsSettingsImpExData) o0).getSelectedServerId();
                    if (o0 == null) { block = 8; continue; }
                case 7:
                    return i1;
                case 8:
                    o0 = ((api.L.DataToImpEx) arg1).c();
                    o0 = ((api.T.DnsSettingsImpExData) o0).getCustomServers();
                    if (o0 == null) { block = 10; continue; }
                case 9:
                    return i1;
                case 10:
                    o0 = ((api.L.DataToImpEx) arg1).c();
                    o0 = ((api.T.DnsSettingsImpExData) o0).getUserFiltersEnabled();
                    if (o0 == null) { block = 12; continue; }
                case 11:
                    return i1;
                case 12:
                    o0 = ((api.L.DataToImpEx) arg1).c();
                    o0 = ((api.T.DnsSettingsImpExData) o0).getAllUserRules();
                    if (o0 == null) { block = 14; continue; }
                case 13:
                    return i1;
                case 14:
                    o0 = ((api.L.DataToImpEx) arg1).c();
                    o0 = ((api.T.DnsSettingsImpExData) o0).getDisabledUserRules();
                    if (o0 == null) { block = 16; continue; }
                case 15:
                    return i1;
                case 16:
                    arg1 = ((api.L.DataToImpEx) arg1).c();
                    arg1 = ((api.T.DnsSettingsImpExData) arg1).getOutboundProxyUpstreams();
                    if (arg1 == null) { block = 18; continue; }
                case 17:
                    return i1;
                case 18:
                    arg1 = api.M.b.b;
                    o0 = "DataToImpex doesn\'t contain DNS category data";
                    ((api.C3.Logger) arg1).debug(o0);
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
            }
        }
    }

    /** h(LL/d;)Z */
    public static int h(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.L.DataToImpEx) arg1).d();
                    o0 = ((api.U.ExtensionsSettingsImpExData) o0).getExtensionsEnabled();
                    i1 = 1;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    arg1 = ((api.L.DataToImpEx) arg1).d();
                    arg1 = ((api.U.ExtensionsSettingsImpExData) arg1).getExtensions();
                    if (arg1 == null) { block = 4; continue; }
                case 3:
                    return i1;
                case 4:
                    arg1 = api.M.b.b;
                    o0 = "DataToImpex doesn\'t contain extensions category data";
                    ((api.C3.Logger) arg1).debug(o0);
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
            }
        }
    }

    /** i(LL/d;)Z */
    public static int i(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.L.DataToImpEx) arg1).c();
                    o0 = ((api.T.DnsSettingsImpExData) o0).getFiltersWithPaths();
                    i1 = 1;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    o0 = ((api.L.DataToImpEx) arg1).f();
                    o0 = ((api.V.FilteringSettingsImpExData) o0).getFiltersWithPaths();
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    return i1;
                case 4:
                    o0 = ((api.L.DataToImpEx) arg1).j();
                    o0 = ((api.a0.LocalizationSettingsImpExData) o0).getFiltersLocalizations();
                    if (o0 == null) { block = 6; continue; }
                case 5:
                    return i1;
                case 6:
                    arg1 = ((api.L.DataToImpEx) arg1).j();
                    arg1 = ((api.a0.LocalizationSettingsImpExData) arg1).getTagsLocalization();
                    if (arg1 == null) { block = 8; continue; }
                case 7:
                    return i1;
                case 8:
                    arg1 = api.M.b.b;
                    o0 = "DataToImpex doesn\'t contain filters category data";
                    ((api.C3.Logger) arg1).debug(o0);
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
            }
        }
    }

    /** j(LL/d;)Z */
    public static int j(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.L.DataToImpEx) arg1).g();
                    o0 = ((api.X.FirewallSettingsImpExData) o0).getEnabled();
                    i1 = 1;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    o0 = ((api.L.DataToImpEx) arg1).g();
                    o0 = ((api.X.FirewallSettingsImpExData) o0).getGlobalRuleEnabled();
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    return i1;
                case 4:
                    o0 = ((api.L.DataToImpEx) arg1).g();
                    o0 = ((api.X.FirewallSettingsImpExData) o0).getCustomRulesEnabled();
                    if (o0 == null) { block = 6; continue; }
                case 5:
                    return i1;
                case 6:
                    o0 = ((api.L.DataToImpEx) arg1).g();
                    o0 = ((api.X.FirewallSettingsImpExData) o0).getGlobalRule();
                    if (o0 == null) { block = 8; continue; }
                case 7:
                    return i1;
                case 8:
                    o0 = ((api.L.DataToImpEx) arg1).g();
                    o0 = ((api.X.FirewallSettingsImpExData) o0).getCustomRules();
                    if (o0 == null) { block = 10; continue; }
                case 9:
                    return i1;
                case 10:
                    o0 = ((api.L.DataToImpEx) arg1).g();
                    o0 = ((api.X.FirewallSettingsImpExData) o0).getNotificationsEnabled();
                    if (o0 == null) { block = 12; continue; }
                case 11:
                    return i1;
                case 12:
                    arg1 = ((api.L.DataToImpEx) arg1).g();
                    arg1 = ((api.X.FirewallSettingsImpExData) arg1).getFirewallNotificationRules();
                    if (arg1 == null) { block = 14; continue; }
                case 13:
                    return i1;
                case 14:
                    arg1 = api.M.b.b;
                    o0 = "DataToImpex doesn\'t contain firewall category data";
                    ((api.C3.Logger) arg1).debug(o0);
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
            }
        }
    }

    /** k(LL/d;)Z */
    public static int k(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.L.DataToImpEx) arg1).p();
                    o0 = ((api.g0.SettingsImpExData) o0).getLogLevel();
                    i1 = 1;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    o0 = ((api.L.DataToImpEx) arg1).p();
                    o0 = ((api.g0.SettingsImpExData) o0).getAutoStart();
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    return i1;
                case 4:
                    o0 = ((api.L.DataToImpEx) arg1).p();
                    o0 = ((api.g0.SettingsImpExData) o0).getHighContrastTheme();
                    if (o0 == null) { block = 6; continue; }
                case 5:
                    return i1;
                case 6:
                    o0 = ((api.L.DataToImpEx) arg1).p();
                    o0 = ((api.g0.SettingsImpExData) o0).getPrivacyPolicy();
                    if (o0 == null) { block = 8; continue; }
                case 7:
                    return i1;
                case 8:
                    o0 = ((api.L.DataToImpEx) arg1).p();
                    o0 = ((api.g0.SettingsImpExData) o0).getAutomaticCrashReporting();
                    if (o0 == null) { block = 10; continue; }
                case 9:
                    return i1;
                case 10:
                    o0 = ((api.L.DataToImpEx) arg1).p();
                    o0 = ((api.g0.SettingsImpExData) o0).getTechnicalAndInteractionData();
                    if (o0 == null) { block = 12; continue; }
                case 11:
                    return i1;
                case 12:
                    o0 = ((api.L.DataToImpEx) arg1).p();
                    o0 = ((api.g0.SettingsImpExData) o0).getOnboardingFirstShown();
                    if (o0 == null) { block = 14; continue; }
                case 13:
                    return i1;
                case 14:
                    o0 = ((api.L.DataToImpEx) arg1).p();
                    o0 = ((api.g0.SettingsImpExData) o0).getOnboardingSecondShown();
                    if (o0 == null) { block = 16; continue; }
                case 15:
                    return i1;
                case 16:
                    o0 = ((api.L.DataToImpEx) arg1).p();
                    o0 = ((api.g0.SettingsImpExData) o0).getProtectionHasBeenStartedOnce();
                    if (o0 == null) { block = 18; continue; }
                case 17:
                    return i1;
                case 18:
                    o0 = ((api.L.DataToImpEx) arg1).p();
                    o0 = ((api.g0.SettingsImpExData) o0).getTheme();
                    if (o0 == null) { block = 20; continue; }
                case 19:
                    return i1;
                case 20:
                    o0 = ((api.L.DataToImpEx) arg1).p();
                    o0 = ((api.g0.SettingsImpExData) o0).getLanguageCode();
                    if (o0 == null) { block = 22; continue; }
                case 21:
                    return i1;
                case 22:
                    o0 = ((api.L.DataToImpEx) arg1).p();
                    o0 = ((api.g0.SettingsImpExData) o0).getAutoUpdatePeriod();
                    if (o0 == null) { block = 24; continue; }
                case 23:
                    return i1;
                case 24:
                    o0 = ((api.L.DataToImpEx) arg1).p();
                    o0 = ((api.g0.SettingsImpExData) o0).getUpdateChannel();
                    if (o0 == null) { block = 26; continue; }
                case 25:
                    return i1;
                case 26:
                    o0 = ((api.L.DataToImpEx) arg1).p();
                    o0 = ((api.g0.SettingsImpExData) o0).getAutoUpdateEnabled();
                    if (o0 == null) { block = 28; continue; }
                case 27:
                    return i1;
                case 28:
                    o0 = ((api.L.DataToImpEx) arg1).p();
                    o0 = ((api.g0.SettingsImpExData) o0).getUpdateNotificationShowsCount();
                    if (o0 == null) { block = 30; continue; }
                case 29:
                    return i1;
                case 30:
                    o0 = ((api.L.DataToImpEx) arg1).p();
                    o0 = ((api.g0.SettingsImpExData) o0).getUpdateOnlyViaWiFi();
                    if (o0 == null) { block = 32; continue; }
                case 31:
                    return i1;
                case 32:
                    o0 = ((api.L.DataToImpEx) arg1).p();
                    o0 = ((api.g0.SettingsImpExData) o0).getPauseProtectionDuration();
                    if (o0 == null) { block = 34; continue; }
                case 33:
                    return i1;
                case 34:
                    o0 = ((api.L.DataToImpEx) arg1).e();
                    o0 = ((api.W.FilteringLogImpExData) o0).getFilterRequestTypes();
                    if (o0 == null) { block = 36; continue; }
                case 35:
                    return i1;
                case 36:
                    o0 = ((api.L.DataToImpEx) arg1).e();
                    o0 = ((api.W.FilteringLogImpExData) o0).getFilterRequestOrigins();
                    if (o0 == null) { block = 38; continue; }
                case 37:
                    return i1;
                case 38:
                    o0 = ((api.L.DataToImpEx) arg1).e();
                    o0 = ((api.W.FilteringLogImpExData) o0).getFilterEventTypes();
                    if (o0 == null) { block = 40; continue; }
                case 39:
                    return i1;
                case 40:
                    o0 = ((api.L.DataToImpEx) arg1).e();
                    o0 = ((api.W.FilteringLogImpExData) o0).getFilterResourceTypes();
                    if (o0 == null) { block = 42; continue; }
                case 41:
                    return i1;
                case 42:
                    o0 = ((api.L.DataToImpEx) arg1).e();
                    o0 = ((api.W.FilteringLogImpExData) o0).getFilterApps();
                    if (o0 == null) { block = 44; continue; }
                case 43:
                    return i1;
                case 44:
                    o0 = ((api.L.DataToImpEx) arg1).e();
                    o0 = ((api.W.FilteringLogImpExData) o0).getFilterCompanies();
                    if (o0 == null) { block = 46; continue; }
                case 45:
                    return i1;
                case 46:
                    o0 = ((api.L.DataToImpEx) arg1).e();
                    o0 = ((api.W.FilteringLogImpExData) o0).getShowUniqueUrlsOnly();
                    if (o0 == null) { block = 48; continue; }
                case 47:
                    return i1;
                case 48:
                    o0 = ((api.L.DataToImpEx) arg1).q();
                    o0 = ((api.h0.UiSettingsImpExData) o0).getSelectedStatisticsDatePeriod();
                    if (o0 == null) { block = 50; continue; }
                case 49:
                    return i1;
                case 50:
                    o0 = ((api.L.DataToImpEx) arg1).q();
                    o0 = ((api.h0.UiSettingsImpExData) o0).getSelectedNetworkTypeForRequestsOnStatisticsScreen();
                    if (o0 == null) { block = 52; continue; }
                case 51:
                    return i1;
                case 52:
                    o0 = ((api.L.DataToImpEx) arg1).q();
                    o0 = ((api.h0.UiSettingsImpExData) o0).getSelectedNetworkTypeForDataUsageOnStatisticsScreen();
                    if (o0 == null) { block = 54; continue; }
                case 53:
                    return i1;
                case 54:
                    o0 = ((api.L.DataToImpEx) arg1).q();
                    o0 = ((api.h0.UiSettingsImpExData) o0).getSelectedStatisticsSortedByForApplications();
                    if (o0 == null) { block = 56; continue; }
                case 55:
                    return i1;
                case 56:
                    o0 = ((api.L.DataToImpEx) arg1).q();
                    o0 = ((api.h0.UiSettingsImpExData) o0).getSelectedStatisticsSortedByForCompanies();
                    if (o0 == null) { block = 58; continue; }
                case 57:
                    return i1;
                case 58:
                    o0 = ((api.L.DataToImpEx) arg1).q();
                    o0 = ((api.h0.UiSettingsImpExData) o0).getSelectedNetworkTypeForDnsOnStatisticsScreen();
                    if (o0 == null) { block = 60; continue; }
                case 59:
                    return i1;
                case 60:
                    o0 = ((api.L.DataToImpEx) arg1).q();
                    o0 = ((api.h0.UiSettingsImpExData) o0).getSelectedSortedByOnAllDomainsStatisticsScreen();
                    if (o0 == null) { block = 62; continue; }
                case 61:
                    return i1;
                case 62:
                    o0 = ((api.L.DataToImpEx) arg1).q();
                    o0 = ((api.h0.UiSettingsImpExData) o0).getSelectedSortedByOnAllSubdomainsStatisticsScreen();
                    if (o0 == null) { block = 64; continue; }
                case 63:
                    return i1;
                case 64:
                    o0 = ((api.L.DataToImpEx) arg1).q();
                    o0 = ((api.h0.UiSettingsImpExData) o0).getSelectedSortedByForDomainsOnCompanyStatisticsScreen();
                    if (o0 == null) { block = 66; continue; }
                case 65:
                    return i1;
                case 66:
                    o0 = ((api.L.DataToImpEx) arg1).q();
                    o0 = ((api.h0.UiSettingsImpExData) o0).getSelectedSortedByForApplicationsOnCompanyStatisticsScreen();
                    if (o0 == null) { block = 68; continue; }
                case 67:
                    return i1;
                case 68:
                    o0 = ((api.L.DataToImpEx) arg1).q();
                    o0 = ((api.h0.UiSettingsImpExData) o0).getSelectedNetworkTypeForDataUsageOnCompanyStatisticsScreen();
                    if (o0 == null) { block = 70; continue; }
                case 69:
                    return i1;
                case 70:
                    o0 = ((api.L.DataToImpEx) arg1).q();
                    o0 = ((api.h0.UiSettingsImpExData) o0).getExitDialogShouldBeShown();
                    if (o0 == null) { block = 72; continue; }
                case 71:
                    return i1;
                case 72:
                    o0 = ((api.L.DataToImpEx) arg1).q();
                    o0 = ((api.h0.UiSettingsImpExData) o0).getWhatsNewDialogShownLastVersion();
                    if (o0 == null) { block = 74; continue; }
                case 73:
                    return i1;
                case 74:
                    o0 = ((api.L.DataToImpEx) arg1).q();
                    o0 = ((api.h0.UiSettingsImpExData) o0).getHiddenHomeCards();
                    if (o0 == null) { block = 76; continue; }
                case 75:
                    return i1;
                case 76:
                    o0 = ((api.L.DataToImpEx) arg1).q();
                    o0 = ((api.h0.UiSettingsImpExData) o0).getPrivateBrowserOnboardingShouldBeShown();
                    if (o0 == null) { block = 78; continue; }
                case 77:
                    return i1;
                case 78:
                    o0 = ((api.L.DataToImpEx) arg1).q();
                    o0 = ((api.h0.UiSettingsImpExData) o0).getShowDeveloperToolsOnHomeScreen();
                    if (o0 == null) { block = 80; continue; }
                case 79:
                    return i1;
                case 80:
                    arg1 = ((api.L.DataToImpEx) arg1).b();
                    arg1 = ((api.S.ConflictCaseSettingsImpExData) arg1).b();
                    if (arg1 == null) { block = 82; continue; }
                case 81:
                    return i1;
                case 82:
                    arg1 = api.M.b.b;
                    o0 = "DataToImpex doesn\'t contain general settings category data";
                    ((api.C3.Logger) arg1).debug(o0);
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
            }
        }
    }

    /** l(LL/d;)Z */
    public static int l(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.L.DataToImpEx) arg1).p();
                    o0 = ((api.g0.SettingsImpExData) o0).getUserEmail();
                    i1 = 1;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    arg1 = ((api.L.DataToImpEx) arg1).l();
                    arg1 = ((api.c0.PlusSettingsImpExData) arg1).b();
                    if (arg1 == null) { block = 4; continue; }
                case 3:
                    return i1;
                case 4:
                    arg1 = api.M.b.b;
                    o0 = "DataToImpex doesn\'t contain license info category data";
                    ((api.C3.Logger) arg1).debug(o0);
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
            }
        }
    }

    /** m(LL/d;)Z */
    public static int m(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.L.DataToImpEx) arg1).h();
                    o0 = ((api.Y.HttpsFilteringSettingsImpExData) o0).getHttpsFilteringEnabled();
                    i1 = 1;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    o0 = ((api.L.DataToImpEx) arg1).h();
                    o0 = ((api.Y.HttpsFilteringSettingsImpExData) o0).getFilterWithEvCertificate();
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    return i1;
                case 4:
                    o0 = ((api.L.DataToImpEx) arg1).h();
                    o0 = ((api.Y.HttpsFilteringSettingsImpExData) o0).getMode();
                    if (o0 == null) { block = 6; continue; }
                case 5:
                    return i1;
                case 6:
                    o0 = ((api.L.DataToImpEx) arg1).h();
                    o0 = ((api.Y.HttpsFilteringSettingsImpExData) o0).getAllowlistEnabled();
                    if (o0 == null) { block = 8; continue; }
                case 7:
                    return i1;
                case 8:
                    o0 = ((api.L.DataToImpEx) arg1).h();
                    o0 = ((api.Y.HttpsFilteringSettingsImpExData) o0).getBlocklistEnabled();
                    if (o0 == null) { block = 10; continue; }
                case 9:
                    return i1;
                case 10:
                    o0 = ((api.L.DataToImpEx) arg1).h();
                    o0 = ((api.Y.HttpsFilteringSettingsImpExData) o0).getAllowList();
                    if (o0 == null) { block = 12; continue; }
                case 11:
                    return i1;
                case 12:
                    o0 = ((api.L.DataToImpEx) arg1).h();
                    o0 = ((api.Y.HttpsFilteringSettingsImpExData) o0).getBlockList();
                    if (o0 == null) { block = 14; continue; }
                case 13:
                    return i1;
                case 14:
                    o0 = ((api.L.DataToImpEx) arg1).h();
                    o0 = ((api.Y.HttpsFilteringSettingsImpExData) o0).getDeletedAllowlistDefaultRules();
                    if (o0 == null) { block = 16; continue; }
                case 15:
                    return i1;
                case 16:
                    o0 = ((api.L.DataToImpEx) arg1).h();
                    o0 = ((api.Y.HttpsFilteringSettingsImpExData) o0).getDisabledAllowlistDefaultRules();
                    if (o0 == null) { block = 18; continue; }
                case 17:
                    return i1;
                case 18:
                    o0 = ((api.L.DataToImpEx) arg1).h();
                    o0 = ((api.Y.HttpsFilteringSettingsImpExData) o0).getAllowlistCustomRules();
                    if (o0 == null) { block = 20; continue; }
                case 19:
                    return i1;
                case 20:
                    o0 = ((api.L.DataToImpEx) arg1).h();
                    o0 = ((api.Y.HttpsFilteringSettingsImpExData) o0).getDisabledAllowlistCustomRules();
                    if (o0 == null) { block = 22; continue; }
                case 21:
                    return i1;
                case 22:
                    o0 = ((api.L.DataToImpEx) arg1).h();
                    o0 = ((api.Y.HttpsFilteringSettingsImpExData) o0).getDisabledBlocklistRules();
                    if (o0 == null) { block = 24; continue; }
                case 23:
                    return i1;
                case 24:
                    o0 = ((api.L.DataToImpEx) arg1).h();
                    o0 = ((api.Y.HttpsFilteringSettingsImpExData) o0).getExcludedSubdomainsAllowlistRules();
                    if (o0 == null) { block = 26; continue; }
                case 25:
                    return i1;
                case 26:
                    o0 = ((api.L.DataToImpEx) arg1).h();
                    o0 = ((api.Y.HttpsFilteringSettingsImpExData) o0).getExcludedSubdomainsBlocklistRules();
                    if (o0 == null) { block = 28; continue; }
                case 27:
                    return i1;
                case 28:
                    o0 = ((api.L.DataToImpEx) arg1).h();
                    o0 = ((api.Y.HttpsFilteringSettingsImpExData) o0).getFilteringPermissions();
                    if (o0 == null) { block = 30; continue; }
                case 29:
                    return i1;
                case 30:
                    o0 = ((api.L.DataToImpEx) arg1).k();
                    o0 = ((api.b0.OutboundProxySettingsImpExData) o0).getOutboundProxyEnabled();
                    if (o0 == null) { block = 32; continue; }
                case 31:
                    return i1;
                case 32:
                    o0 = ((api.L.DataToImpEx) arg1).k();
                    o0 = ((api.b0.OutboundProxySettingsImpExData) o0).getProxies();
                    if (o0 == null) { block = 34; continue; }
                case 33:
                    return i1;
                case 34:
                    o0 = ((api.L.DataToImpEx) arg1).k();
                    o0 = ((api.b0.OutboundProxySettingsImpExData) o0).getSelectedProxyId();
                    if (o0 == null) { block = 36; continue; }
                case 35:
                    return i1;
                case 36:
                    o0 = ((api.L.DataToImpEx) arg1).k();
                    o0 = ((api.b0.OutboundProxySettingsImpExData) o0).getPermissionsList();
                    if (o0 == null) { block = 38; continue; }
                case 37:
                    return i1;
                case 38:
                    o0 = ((api.L.DataToImpEx) arg1).n();
                    o0 = ((api.e0.ProtectionSettingsImpExData) o0).getProxyPort();
                    if (o0 == null) { block = 40; continue; }
                case 39:
                    return i1;
                case 40:
                    o0 = ((api.L.DataToImpEx) arg1).n();
                    o0 = ((api.e0.ProtectionSettingsImpExData) o0).getRoutingMode();
                    if (o0 == null) { block = 42; continue; }
                case 41:
                    return i1;
                case 42:
                    arg1 = ((api.L.DataToImpEx) arg1).q();
                    arg1 = ((api.h0.UiSettingsImpExData) arg1).getForeverDismissedHttpsFilteringSnackbar();
                    if (arg1 == null) { block = 44; continue; }
                case 43:
                    return i1;
                case 44:
                    arg1 = api.M.b.b;
                    o0 = "DataToImpex doesn\'t contain network settings category data";
                    ((api.C3.Logger) arg1).debug(o0);
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
            }
        }
    }

    /** n(LL/d;)Z */
    public static int n(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.L.DataToImpEx) arg1).m();
                    o0 = ((api.d0.PrivateBrowserSettingsImpExData) o0).getSearchSuggestionsEnabled();
                    i1 = 1;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    o0 = ((api.L.DataToImpEx) arg1).m();
                    o0 = ((api.d0.PrivateBrowserSettingsImpExData) o0).getEnabledSearchSuggestionsDialogWasShown();
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    return i1;
                case 4:
                    o0 = ((api.L.DataToImpEx) arg1).m();
                    o0 = ((api.d0.PrivateBrowserSettingsImpExData) o0).getCreateShortcutDialogWasShown();
                    if (o0 == null) { block = 6; continue; }
                case 5:
                    return i1;
                case 6:
                    o0 = ((api.L.DataToImpEx) arg1).m();
                    o0 = ((api.d0.PrivateBrowserSettingsImpExData) o0).getCountOfOpeningPrivateBrowser();
                    if (o0 == null) { block = 8; continue; }
                case 7:
                    return i1;
                case 8:
                    o0 = ((api.L.DataToImpEx) arg1).m();
                    o0 = ((api.d0.PrivateBrowserSettingsImpExData) o0).getCanShowCreateShortcutXiaomiDialog();
                    if (o0 == null) { block = 10; continue; }
                case 9:
                    return i1;
                case 10:
                    o0 = ((api.L.DataToImpEx) arg1).m();
                    o0 = ((api.d0.PrivateBrowserSettingsImpExData) o0).getBrowserDefaultDialogWasShown();
                    if (o0 == null) { block = 12; continue; }
                case 11:
                    return i1;
                case 12:
                    arg1 = ((api.L.DataToImpEx) arg1).m();
                    arg1 = ((api.d0.PrivateBrowserSettingsImpExData) arg1).getSearchEngine();
                    if (arg1 == null) { block = 14; continue; }
                case 13:
                    return i1;
                case 14:
                    arg1 = api.M.b.b;
                    o0 = "DataToImpex doesn\'t contain private browser category data";
                    ((api.C3.Logger) arg1).debug(o0);
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
            }
        }
    }

    /** o(LL/d;)Z */
    public static int o(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.L.DataToImpEx) arg1).f();
                    o0 = ((api.V.FilteringSettingsImpExData) o0).getStealthModeEnabled();
                    i1 = 1;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    o0 = ((api.L.DataToImpEx) arg1).f();
                    o0 = ((api.V.FilteringSettingsImpExData) o0).getSelfDestructingFirstPartyCookie();
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    return i1;
                case 4:
                    o0 = ((api.L.DataToImpEx) arg1).f();
                    o0 = ((api.V.FilteringSettingsImpExData) o0).getFirstPartyCookieValue();
                    if (o0 == null) { block = 6; continue; }
                case 5:
                    return i1;
                case 6:
                    o0 = ((api.L.DataToImpEx) arg1).f();
                    o0 = ((api.V.FilteringSettingsImpExData) o0).getSelfDestructingThirdPartyCookie();
                    if (o0 == null) { block = 8; continue; }
                case 7:
                    return i1;
                case 8:
                    o0 = ((api.L.DataToImpEx) arg1).f();
                    o0 = ((api.V.FilteringSettingsImpExData) o0).getThirdPartyCookieValue();
                    if (o0 == null) { block = 10; continue; }
                case 9:
                    return i1;
                case 10:
                    o0 = ((api.L.DataToImpEx) arg1).f();
                    o0 = ((api.V.FilteringSettingsImpExData) o0).getHideUserAgent();
                    if (o0 == null) { block = 12; continue; }
                case 11:
                    return i1;
                case 12:
                    o0 = ((api.L.DataToImpEx) arg1).f();
                    o0 = ((api.V.FilteringSettingsImpExData) o0).getCustomUserAgent();
                    if (o0 == null) { block = 14; continue; }
                case 13:
                    return i1;
                case 14:
                    o0 = ((api.L.DataToImpEx) arg1).f();
                    o0 = ((api.V.FilteringSettingsImpExData) o0).getHideIpAddress();
                    if (o0 == null) { block = 16; continue; }
                case 15:
                    return i1;
                case 16:
                    o0 = ((api.L.DataToImpEx) arg1).f();
                    o0 = ((api.V.FilteringSettingsImpExData) o0).getCustomIpAddress();
                    if (o0 == null) { block = 18; continue; }
                case 17:
                    return i1;
                case 18:
                    o0 = ((api.L.DataToImpEx) arg1).f();
                    o0 = ((api.V.FilteringSettingsImpExData) o0).getHideRefererFromThirdParties();
                    if (o0 == null) { block = 20; continue; }
                case 19:
                    return i1;
                case 20:
                    o0 = ((api.L.DataToImpEx) arg1).f();
                    o0 = ((api.V.FilteringSettingsImpExData) o0).getCustomReferer();
                    if (o0 == null) { block = 22; continue; }
                case 21:
                    return i1;
                case 22:
                    o0 = ((api.L.DataToImpEx) arg1).f();
                    o0 = ((api.V.FilteringSettingsImpExData) o0).getBlockLocation();
                    if (o0 == null) { block = 24; continue; }
                case 23:
                    return i1;
                case 24:
                    o0 = ((api.L.DataToImpEx) arg1).f();
                    o0 = ((api.V.FilteringSettingsImpExData) o0).getBlockPushApi();
                    if (o0 == null) { block = 26; continue; }
                case 25:
                    return i1;
                case 26:
                    o0 = ((api.L.DataToImpEx) arg1).f();
                    o0 = ((api.V.FilteringSettingsImpExData) o0).getBlockWebRtc();
                    if (o0 == null) { block = 28; continue; }
                case 27:
                    return i1;
                case 28:
                    o0 = ((api.L.DataToImpEx) arg1).f();
                    o0 = ((api.V.FilteringSettingsImpExData) o0).getDisableThirdPartyRequestsAuthorization();
                    if (o0 == null) { block = 30; continue; }
                case 29:
                    return i1;
                case 30:
                    o0 = ((api.L.DataToImpEx) arg1).f();
                    o0 = ((api.V.FilteringSettingsImpExData) o0).getDisableCacheForThirdPartyRequests();
                    if (o0 == null) { block = 32; continue; }
                case 31:
                    return i1;
                case 32:
                    o0 = ((api.L.DataToImpEx) arg1).f();
                    o0 = ((api.V.FilteringSettingsImpExData) o0).getRemoveXClientDataHeader();
                    if (o0 == null) { block = 34; continue; }
                case 33:
                    return i1;
                case 34:
                    o0 = ((api.L.DataToImpEx) arg1).f();
                    o0 = ((api.V.FilteringSettingsImpExData) o0).getProtectFromDpi();
                    if (o0 == null) { block = 36; continue; }
                case 35:
                    return i1;
                case 36:
                    o0 = ((api.L.DataToImpEx) arg1).f();
                    o0 = ((api.V.FilteringSettingsImpExData) o0).getClientHelloSplitFragmentEnabled();
                    if (o0 == null) { block = 38; continue; }
                case 37:
                    return i1;
                case 38:
                    o0 = ((api.L.DataToImpEx) arg1).f();
                    o0 = ((api.V.FilteringSettingsImpExData) o0).getClientHelloSplitFragmentSize();
                    if (o0 == null) { block = 40; continue; }
                case 39:
                    return i1;
                case 40:
                    o0 = ((api.L.DataToImpEx) arg1).f();
                    o0 = ((api.V.FilteringSettingsImpExData) o0).getClientHelloSplitStrategy();
                    if (o0 == null) { block = 42; continue; }
                case 41:
                    return i1;
                case 42:
                    o0 = ((api.L.DataToImpEx) arg1).f();
                    o0 = ((api.V.FilteringSettingsImpExData) o0).getSplitDelayMs();
                    if (o0 == null) { block = 44; continue; }
                case 43:
                    return i1;
                case 44:
                    o0 = ((api.L.DataToImpEx) arg1).f();
                    o0 = ((api.V.FilteringSettingsImpExData) o0).getHttpSplitFragmentEnabled();
                    if (o0 == null) { block = 46; continue; }
                case 45:
                    return i1;
                case 46:
                    o0 = ((api.L.DataToImpEx) arg1).f();
                    o0 = ((api.V.FilteringSettingsImpExData) o0).getHttpSplitFragmentSize();
                    if (o0 == null) { block = 48; continue; }
                case 47:
                    return i1;
                case 48:
                    o0 = ((api.L.DataToImpEx) arg1).f();
                    o0 = ((api.V.FilteringSettingsImpExData) o0).getHttpSpaceJuggling();
                    if (o0 == null) { block = 50; continue; }
                case 49:
                    return i1;
                case 50:
                    o0 = ((api.L.DataToImpEx) arg1).f();
                    o0 = ((api.V.FilteringSettingsImpExData) o0).getIncreaseFirstPacketSize();
                    if (o0 == null) { block = 52; continue; }
                case 51:
                    return i1;
                case 52:
                    o0 = ((api.L.DataToImpEx) arg1).f();
                    o0 = ((api.V.FilteringSettingsImpExData) o0).getSendDoNotTrackSignals();
                    if (o0 == null) { block = 54; continue; }
                case 53:
                    return i1;
                case 54:
                    arg1 = ((api.L.DataToImpEx) arg1).f();
                    arg1 = ((api.V.FilteringSettingsImpExData) arg1).getHideSearchQuery();
                    if (arg1 == null) { block = 56; continue; }
                case 55:
                    return i1;
                case 56:
                    arg1 = api.M.b.b;
                    o0 = "DataToImpex doesn\'t contain tracking category data";
                    ((api.C3.Logger) arg1).debug(o0);
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
            }
        }
    }

    /** p(LL/d;)Z */
    public static int p(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.L.DataToImpEx) arg1).f();
                    arg1 = ((api.V.FilteringSettingsImpExData) arg1).getTrafficFilteringPermissions();
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    iA1 = 1;
                    return iA1;
                case 2:
                    arg1 = api.M.b.b;
                    o0 = "DataToImpex doesn\'t contain traffic filtering category data";
                    ((api.C3.Logger) arg1).debug(o0);
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
            }
        }
    }

    /** q(LL/d;)Z */
    public static int q(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.L.DataToImpEx) arg1).q();
                    o0 = ((api.h0.UiSettingsImpExData) o0).getIntegrationDialogWasShown();
                    i1 = 1;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    arg1 = ((api.L.DataToImpEx) arg1).i();
                    arg1 = ((api.Z.IntegrationSettingsImpExData) arg1).b();
                    if (arg1 == null) { block = 4; continue; }
                case 3:
                    return i1;
                case 4:
                    arg1 = api.M.b.b;
                    o0 = "DataToImpex doesn\'t contain VPN integration category data";
                    ((api.C3.Logger) arg1).debug(o0);
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
            }
        }
    }

    /** r(LL/d;LL/d;)V */
    public static void r(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o17 = null, o18 = null, o19 = null, o20 = null, o21 = null, o22 = null, o23 = null, o24 = null, o25 = null, o26 = null, o27 = null, o28 = null, o29 = null, o30 = null, o31 = null, o32 = null, o33 = null, o34 = null, o35 = null, o36 = null, o37 = null, o38 = null, o39 = null, o40 = null, o41 = null, o42 = null, o43 = null, o46 = null;
        int i2 = 0, i3 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0, i15 = 0, i16 = 0, i17 = 0, i18 = 0, i19 = 0, i20 = 0, i21 = 0, i22 = 0, i23 = 0, i24 = 0, i25 = 0, i26 = 0, i27 = 0, i28 = 0, i29 = 0, i30 = 0, i31 = 0, i32 = 0, i33 = 0, i35 = 0, i42 = 0, i43 = 0, i44 = 0, i45 = 0, i46 = 0;
        o0 = ((api.L.DataToImpEx) arg2).f();
        o1 = ((api.L.DataToImpEx) arg1).f();
        o1 = ((api.V.FilteringSettingsImpExData) o1).getAdBlockingEnabled();
        o2 = ((api.L.DataToImpEx) arg1).f();
        o36 = ((api.V.FilteringSettingsImpExData) o2).getUserFiltersEnabled();
        o2 = ((api.L.DataToImpEx) arg1).f();
        o37 = ((api.V.FilteringSettingsImpExData) o2).getAllUserRules();
        o2 = ((api.L.DataToImpEx) arg1).f();
        o38 = ((api.V.FilteringSettingsImpExData) o2).getDisabledUserRules();
        o2 = ((api.L.DataToImpEx) arg1).f();
        o39 = ((api.V.FilteringSettingsImpExData) o2).getAllowListEnabled();
        o2 = ((api.L.DataToImpEx) arg1).f();
        o40 = ((api.V.FilteringSettingsImpExData) o2).getAllAllowListRules();
        o2 = ((api.L.DataToImpEx) arg1).f();
        o41 = ((api.V.FilteringSettingsImpExData) o2).getDisabledAllowListRules();
        o2 = ((api.L.DataToImpEx) arg1).f();
        o34 = ((api.V.FilteringSettingsImpExData) o2).getBlockAdsPermissions();
        o2 = ((api.L.DataToImpEx) arg1).f();
        o4 = ((api.V.FilteringSettingsImpExData) o2).getLanguageSpecificAdBlockingEnabled();
        i45 = 1541;
        i46 = 0;
        o46 = null;
        i2 = 0;
        o2 = null;
        i3 = 0;
        o3 = null;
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
        i35 = 0;
        o35 = null;
        i42 = 0;
        o42 = null;
        i43 = 0;
        o43 = null;
        i44 = -10;
        o0 = api.V.FilteringSettingsImpExData.b(o0, o1, o2, o3, o4, o5, o6, o7, o8, o9, o10, o11, o12, o13, o14, o15, o16, o17, o18, o19, o20, o21, o22, o23, o24, o25, o26, o27, o28, o29, o30, o31, o32, o33, o34, o35, o36, o37, o38, o39, o40, o41, o42, o43, i44, i45, o46);
        o1 = arg2;
        ((api.L.DataToImpEx) o1).x(o0);
        return;
    }

    /** s(LL/d;LL/d;)V */
    public static void s(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o17 = null, o18 = null, o19 = null, o20 = null, o21 = null, o22 = null, o23 = null, o24 = null, o25 = null, o26 = null, o27 = null, o28 = null, o29 = null, o30 = null, o31 = null, o32 = null, o33 = null, o34 = null, o35 = null, o36 = null, o37 = null, o38 = null, o39 = null, o40 = null, o41 = null, o42 = null, o43 = null, o44 = null, o47 = null;
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0, i15 = 0, i16 = 0, i17 = 0, i18 = 0, i19 = 0, i20 = 0, i21 = 0, i22 = 0, i23 = 0, i24 = 0, i25 = 0, i26 = 0, i27 = 0, i28 = 0, i29 = 0, i30 = 0, i31 = 0, i32 = 0, i33 = 0, i35 = 0, i36 = 0, i37 = 0, i38 = 0, i39 = 0, i40 = 0, i41 = 0, i42 = 0, i43 = 0, i44 = 0, i45 = 0, i46 = 0, i47 = 0;
        o0 = arg2;
        o1 = ((api.L.DataToImpEx) arg2).f();
        o2 = ((api.L.DataToImpEx) arg1).f();
        o34 = ((api.V.FilteringSettingsImpExData) o2).getWriteHar();
        i46 = 2046;
        i47 = 0;
        o47 = null;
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
        i42 = 0;
        o42 = null;
        i43 = 0;
        o43 = null;
        i44 = 0;
        o44 = null;
        i45 = -1;
        o1 = api.V.FilteringSettingsImpExData.b(o1, o2, o3, o4, o5, o6, o7, o8, o9, o10, o11, o12, o13, o14, o15, o16, o17, o18, o19, o20, o21, o22, o23, o24, o25, o26, o27, o28, o29, o30, o31, o32, o33, o34, o35, o36, o37, o38, o39, o40, o41, o42, o43, o44, i45, i46, o47);
        ((api.L.DataToImpEx) o0).x(o1);
        o2 = ((api.L.DataToImpEx) arg2).c();
        o1 = ((api.L.DataToImpEx) arg1).c();
        o9 = ((api.T.DnsSettingsImpExData) o1).getFallbackUpstreamsType();
        o1 = ((api.L.DataToImpEx) arg1).c();
        o10 = ((api.T.DnsSettingsImpExData) o1).getFallbackUpstreams();
        o1 = ((api.L.DataToImpEx) arg1).c();
        o11 = ((api.T.DnsSettingsImpExData) o1).getBootstrapUpstreams();
        o1 = ((api.L.DataToImpEx) arg1).c();
        o24 = ((api.T.DnsSettingsImpExData) o1).getDnsBootstrapUpstreamsType();
        o1 = ((api.L.DataToImpEx) arg1).c();
        o12 = ((api.T.DnsSettingsImpExData) o1).getFallbackDomains();
        o1 = ((api.L.DataToImpEx) arg1).c();
        o13 = ((api.T.DnsSettingsImpExData) o1).getDetectSearchDomains();
        o1 = ((api.L.DataToImpEx) arg1).c();
        o26 = ((api.T.DnsSettingsImpExData) o1).getBlockEch();
        o1 = ((api.L.DataToImpEx) arg1).c();
        o27 = ((api.T.DnsSettingsImpExData) o1).getTryHttp3ForDoH();
        o1 = ((api.L.DataToImpEx) arg1).c();
        o28 = ((api.T.DnsSettingsImpExData) o1).getEnableServfailOnUpstreamsFailure();
        o1 = ((api.L.DataToImpEx) arg1).c();
        o29 = ((api.T.DnsSettingsImpExData) o1).getEnableFallbackForNonFallbackDomains();
        o1 = ((api.L.DataToImpEx) arg1).c();
        o30 = ((api.T.DnsSettingsImpExData) o1).getEnableUpstreamsValidation();
        o1 = ((api.L.DataToImpEx) arg1).c();
        o14 = ((api.T.DnsSettingsImpExData) o1).getAdBlockRulesBlockingMode();
        o1 = ((api.L.DataToImpEx) arg1).c();
        o15 = ((api.T.DnsSettingsImpExData) o1).getHostsRulesBlockingMode();
        o1 = ((api.L.DataToImpEx) arg1).c();
        o16 = ((api.T.DnsSettingsImpExData) o1).getRequestTimeout();
        o1 = ((api.L.DataToImpEx) arg1).c();
        o17 = ((api.T.DnsSettingsImpExData) o1).getBlockedResponseTtlSecs();
        o1 = ((api.L.DataToImpEx) arg1).c();
        o18 = ((api.T.DnsSettingsImpExData) o1).getCustomBlockingIpv4();
        o1 = ((api.L.DataToImpEx) arg1).c();
        o19 = ((api.T.DnsSettingsImpExData) o1).getCustomBlockingIpv6();
        o1 = ((api.L.DataToImpEx) arg1).c();
        o20 = ((api.T.DnsSettingsImpExData) o1).getDnsCacheSize();
        o1 = ((api.L.DataToImpEx) arg1).c();
        o32 = ((api.T.DnsSettingsImpExData) o1).getFilterSecureDnsEnabled();
        o1 = ((api.L.DataToImpEx) arg1).c();
        o33 = ((api.T.DnsSettingsImpExData) o1).getFilterSecureDnsType();
        o1 = ((api.L.DataToImpEx) arg1).c();
        o34 = ((api.T.DnsSettingsImpExData) o1).getPostQuantumCryptographyEnabled();
        o1 = ((api.L.DataToImpEx) arg1).c();
        o35 = ((api.T.DnsSettingsImpExData) o1).getUseSystemDnsResolverForAutomaticDns();
        i37 = 0;
        o37 = null;
        i36 = 0x105c003f;
        o1 = api.T.DnsSettingsImpExData.b(o2, o3, o4, o5, o6, o7, o8, o9, o10, o11, o12, o13, o14, o15, o16, o17, o18, o19, o20, o21, o22, o23, o24, o25, o26, o27, o28, o29, o30, o31, o32, o33, o34, o35, i36, i37, o38);
        ((api.L.DataToImpEx) o0).u(o1);
        o2 = ((api.L.DataToImpEx) arg2).p();
        o1 = ((api.L.DataToImpEx) arg1).p();
        o14 = ((api.g0.SettingsImpExData) o1).getWatchdogPeriod();
        o1 = ((api.L.DataToImpEx) arg1).p();
        o15 = ((api.g0.SettingsImpExData) o1).getWatchdogEnabled();
        o1 = ((api.L.DataToImpEx) arg1).p();
        o22 = ((api.g0.SettingsImpExData) o1).getUseSimplifiedUiMode();
        i24 = 0x17e7ff;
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
        o1 = api.g0.SettingsImpExData.b(o2, o3, o4, o5, o6, o7, o8, o9, o10, o11, o12, o13, o14, o15, o16, o17, o18, o19, o20, o21, o22, o23, i24, o25);
        ((api.L.DataToImpEx) o0).H(o1);
        o2 = ((api.L.DataToImpEx) arg2).k();
        o1 = ((api.L.DataToImpEx) arg1).k();
        o6 = ((api.b0.OutboundProxySettingsImpExData) o1).getAllowToFilterDnsRequests();
        i8 = 23;
        o1 = api.b0.OutboundProxySettingsImpExData.b(o2, o3, o4, o5, o6, o7, i8, o9);
        ((api.L.DataToImpEx) o0).C(o1);
        o2 = ((api.L.DataToImpEx) arg2).n();
        o1 = ((api.L.DataToImpEx) arg1).n();
        o3 = ((api.e0.ProtectionSettingsImpExData) o1).getPortRanges();
        o1 = ((api.L.DataToImpEx) arg1).n();
        o4 = ((api.e0.ProtectionSettingsImpExData) o1).getRemovedHtmlLogEnabled();
        o1 = ((api.L.DataToImpEx) arg1).n();
        o5 = ((api.e0.ProtectionSettingsImpExData) o1).getScriptletsDebuggingEnabled();
        o1 = ((api.L.DataToImpEx) arg1).n();
        o6 = ((api.e0.ProtectionSettingsImpExData) o1).getExcludedPackagesAndUids();
        o1 = ((api.L.DataToImpEx) arg1).n();
        o13 = ((api.e0.ProtectionSettingsImpExData) o1).getVpnRevocationRecoveryDelay();
        o1 = ((api.L.DataToImpEx) arg1).n();
        o14 = ((api.e0.ProtectionSettingsImpExData) o1).getVpnRevocationRecoveryRescheduleDelay();
        o1 = ((api.L.DataToImpEx) arg1).n();
        o15 = ((api.e0.ProtectionSettingsImpExData) o1).getQuicBypassPackages();
        o1 = ((api.L.DataToImpEx) arg1).n();
        o16 = ((api.e0.ProtectionSettingsImpExData) o1).getTcpKeepAliveProbes();
        o1 = ((api.L.DataToImpEx) arg1).n();
        o17 = ((api.e0.ProtectionSettingsImpExData) o1).getTcpKeepAliveIdleTimeSeconds();
        o1 = ((api.L.DataToImpEx) arg1).n();
        o18 = ((api.e0.ProtectionSettingsImpExData) o1).getTcpKeepAliveTimeoutSeconds();
        i19 = 1008;
        i8 = 0;
        o8 = null;
        o1 = api.e0.ProtectionSettingsImpExData.b(o2, o3, o4, o5, o6, o7, o8, o9, o10, o11, o12, o13, o14, o15, o16, o17, o18, i19, o20);
        ((api.L.DataToImpEx) o0).F(o1);
        o2 = ((api.L.DataToImpEx) arg2).r();
        o1 = ((api.L.DataToImpEx) arg1).r();
        o3 = ((api.i0.VpnSettingsImpExData) o1).getMtu();
        o1 = ((api.L.DataToImpEx) arg1).r();
        o4 = ((api.i0.VpnSettingsImpExData) o1).getIpv4Address();
        o1 = ((api.L.DataToImpEx) arg1).r();
        o5 = ((api.i0.VpnSettingsImpExData) o1).getIncludeGateway();
        o1 = ((api.L.DataToImpEx) arg1).r();
        o6 = ((api.i0.VpnSettingsImpExData) o1).getForceIPv4DefaultRoute();
        o1 = ((api.L.DataToImpEx) arg1).r();
        o7 = ((api.i0.VpnSettingsImpExData) o1).getForceIPv4ComplexRoute();
        o1 = ((api.L.DataToImpEx) arg1).r();
        o8 = ((api.i0.VpnSettingsImpExData) o1).getIpv6Address();
        o1 = ((api.L.DataToImpEx) arg1).r();
        o9 = ((api.i0.VpnSettingsImpExData) o1).getWritePcap();
        o1 = ((api.i0.VpnSettingsImpExData) o2).a(o3, o4, o5, o6, o7, o8, o9);
        ((api.L.DataToImpEx) o0).J(o1);
        o1 = ((api.L.DataToImpEx) arg2).o();
        o2 = ((api.L.DataToImpEx) arg1).o();
        o2 = ((api.f0.SamsungPaySettingsImpExData) o2).b();
        o1 = ((api.f0.SamsungPaySettingsImpExData) o1).a(o2);
        ((api.L.DataToImpEx) o0).G(o1);
        o1 = ((api.L.DataToImpEx) arg2).a();
        o2 = ((api.L.DataToImpEx) arg1).a();
        o2 = ((api.R.AutomationSettingsImpExData) o2).b();
        o3 = ((api.L.DataToImpEx) arg1).a();
        o3 = ((api.R.AutomationSettingsImpExData) o3).c();
        o1 = ((api.R.AutomationSettingsImpExData) o1).a(o2, o3);
        ((api.L.DataToImpEx) o0).s(o1);
        o2 = ((api.L.DataToImpEx) arg2).h();
        o1 = ((api.L.DataToImpEx) arg1).h();
        o17 = ((api.Y.HttpsFilteringSettingsImpExData) o1).getEnableEch();
        o1 = ((api.L.DataToImpEx) arg1).h();
        o18 = ((api.Y.HttpsFilteringSettingsImpExData) o1).getHttp3FilteringEnabled();
        o1 = ((api.L.DataToImpEx) arg1).h();
        o19 = ((api.Y.HttpsFilteringSettingsImpExData) o1).getOcspCheckEnabled();
        i21 = 0x23fff;
        i22 = 0;
        o22 = null;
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
        i13 = 0;
        o13 = null;
        i14 = 0;
        o14 = null;
        i15 = 0;
        o15 = null;
        i16 = 0;
        o16 = null;
        o1 = api.Y.HttpsFilteringSettingsImpExData.b(o2, o3, o4, o5, o6, o7, o8, o9, o10, o11, o12, o13, o14, o15, o16, o17, o18, o19, o20, i21, o22);
        ((api.L.DataToImpEx) o0).z(o1);
        o2 = ((api.L.DataToImpEx) arg2).n();
        o1 = ((api.L.DataToImpEx) arg1).n();
        o7 = ((api.e0.ProtectionSettingsImpExData) o1).getExcludedIPv4Routes();
        o1 = ((api.L.DataToImpEx) arg1).n();
        o8 = ((api.e0.ProtectionSettingsImpExData) o1).getExcludedIPv6Routes();
        o1 = ((api.L.DataToImpEx) arg1).n();
        o9 = ((api.e0.ProtectionSettingsImpExData) o1).getIpv6FilteringEnabled();
        o1 = ((api.L.DataToImpEx) arg1).n();
        o10 = ((api.e0.ProtectionSettingsImpExData) o1).getReconfigureAutoProxyOnNetworkChange();
        i19 = 65295;
        i17 = 0;
        o17 = null;
        i18 = 0;
        o18 = null;
        o1 = api.e0.ProtectionSettingsImpExData.b(o2, o3, o4, o5, o6, o7, o8, o9, o10, o11, o12, o13, o14, o15, o16, o17, o18, i19, o20);
        ((api.L.DataToImpEx) o0).F(o1);
        return;
    }

    /** t(LL/d;LL/d;)V */
    public static void t(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o17 = null, o18 = null, o19 = null, o20 = null, o21 = null, o22 = null, o23 = null, o24 = null, o25 = null, o26 = null, o27 = null, o28 = null, o29 = null, o30 = null, o31 = null, o32 = null, o33 = null, o34 = null, o35 = null, o36 = null, o37 = null, o38 = null, o39 = null, o40 = null, o41 = null, o42 = null, o43 = null, o46 = null;
        int i1 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0, i15 = 0, i16 = 0, i17 = 0, i18 = 0, i19 = 0, i20 = 0, i21 = 0, i22 = 0, i23 = 0, i24 = 0, i25 = 0, i26 = 0, i27 = 0, i28 = 0, i29 = 0, i30 = 0, i31 = 0, i32 = 0, i33 = 0, i34 = 0, i35 = 0, i36 = 0, i37 = 0, i38 = 0, i39 = 0, i40 = 0, i41 = 0, i42 = 0, i44 = 0, i45 = 0, i46 = 0;
        o0 = ((api.L.DataToImpEx) arg2).f();
        o1 = ((api.L.DataToImpEx) arg1).f();
        o2 = ((api.V.FilteringSettingsImpExData) o1).getAnnoyancesBlockingEnabled();
        o1 = ((api.L.DataToImpEx) arg1).f();
        o43 = ((api.V.FilteringSettingsImpExData) o1).getAnnoyancesAndSocialFilters();
        i45 = 1023;
        i46 = 0;
        o46 = null;
        i1 = 0;
        o1 = null;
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
        i42 = 0;
        o42 = null;
        i44 = -3;
        o0 = api.V.FilteringSettingsImpExData.b(o0, o1, o2, o3, o4, o5, o6, o7, o8, o9, o10, o11, o12, o13, o14, o15, o16, o17, o18, o19, o20, o21, o22, o23, o24, o25, o26, o27, o28, o29, o30, o31, o32, o33, o34, o35, o36, o37, o38, o39, o40, o41, o42, o43, i44, i45, o46);
        o1 = arg2;
        ((api.L.DataToImpEx) o1).x(o0);
        return;
    }

    /** u(LL/d;LL/d;)V */
    public static void u(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o17 = null, o18 = null, o19 = null, o20 = null, o21 = null, o22 = null, o23 = null, o24 = null, o25 = null, o26 = null, o27 = null, o28 = null, o29 = null, o30 = null, o31 = null, o32 = null, o33 = null, o34 = null, o35 = null, o36 = null, o37 = null, o38 = null, o39 = null, o40 = null, o41 = null, o42 = null, o43 = null, o46 = null;
        int i1 = 0, i2 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0, i15 = 0, i16 = 0, i17 = 0, i18 = 0, i19 = 0, i20 = 0, i21 = 0, i22 = 0, i23 = 0, i24 = 0, i25 = 0, i26 = 0, i27 = 0, i28 = 0, i29 = 0, i30 = 0, i31 = 0, i32 = 0, i33 = 0, i34 = 0, i35 = 0, i36 = 0, i37 = 0, i38 = 0, i39 = 0, i40 = 0, i41 = 0, i42 = 0, i43 = 0, i44 = 0, i45 = 0, i46 = 0;
        o0 = ((api.L.DataToImpEx) arg2).f();
        o1 = ((api.L.DataToImpEx) arg1).f();
        o3 = ((api.V.FilteringSettingsImpExData) o1).getBrowsingSecurityEnabled();
        i45 = 2047;
        i46 = 0;
        o46 = null;
        i1 = 0;
        o1 = null;
        i2 = 0;
        o2 = null;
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
        i42 = 0;
        o42 = null;
        i43 = 0;
        o43 = null;
        i44 = -5;
        o0 = api.V.FilteringSettingsImpExData.b(o0, o1, o2, o3, o4, o5, o6, o7, o8, o9, o10, o11, o12, o13, o14, o15, o16, o17, o18, o19, o20, o21, o22, o23, o24, o25, o26, o27, o28, o29, o30, o31, o32, o33, o34, o35, o36, o37, o38, o39, o40, o41, o42, o43, i44, i45, o46);
        o1 = arg2;
        ((api.L.DataToImpEx) o1).x(o0);
        return;
    }

    /** v(LL/d;LL/d;)V */
    public static void v(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o17 = null, o18 = null, o19 = null, o20 = null, o21 = null, o22 = null, o23 = null, o24 = null, o25 = null, o26 = null, o27 = null, o28 = null, o29 = null, o30 = null, o31 = null, o32 = null, o33 = null, o36 = null;
        int i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0, i15 = 0, i16 = 0, i17 = 0, i18 = 0, i22 = 0, i23 = 0, i24 = 0, i25 = 0, i26 = 0, i27 = 0, i28 = 0, i30 = 0, i31 = 0, i32 = 0, i33 = 0, i34 = 0, i35 = 0, i36 = 0;
        o0 = ((api.L.DataToImpEx) arg2).c();
        o1 = ((api.L.DataToImpEx) arg1).c();
        o1 = ((api.T.DnsSettingsImpExData) o1).getDnsModuleEnabled();
        o2 = ((api.L.DataToImpEx) arg1).c();
        o2 = ((api.T.DnsSettingsImpExData) o2).getDnsFilteringEnabled();
        o3 = ((api.L.DataToImpEx) arg1).c();
        o4 = ((api.T.DnsSettingsImpExData) o3).getSelectedServer();
        o3 = ((api.L.DataToImpEx) arg1).c();
        o3 = ((api.T.DnsSettingsImpExData) o3).getSelectedServerId();
        o5 = ((api.L.DataToImpEx) arg1).c();
        o5 = ((api.T.DnsSettingsImpExData) o5).getCustomServers();
        o6 = ((api.L.DataToImpEx) arg1).c();
        o6 = ((api.T.DnsSettingsImpExData) o6).getPreferredServersByUser();
        o7 = ((api.L.DataToImpEx) arg1).c();
        o19 = ((api.T.DnsSettingsImpExData) o7).getUserFiltersEnabled();
        o7 = ((api.L.DataToImpEx) arg1).c();
        o20 = ((api.T.DnsSettingsImpExData) o7).getAllUserRules();
        o7 = ((api.L.DataToImpEx) arg1).c();
        o21 = ((api.T.DnsSettingsImpExData) o7).getDisabledUserRules();
        o7 = ((api.L.DataToImpEx) arg1).c();
        o29 = ((api.T.DnsSettingsImpExData) o7).getOutboundProxyUpstreams();
        i35 = 1;
        i36 = 0;
        o36 = null;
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
        i30 = 0;
        o30 = null;
        i31 = 0;
        o31 = null;
        i32 = 0;
        o32 = null;
        i33 = 0;
        o33 = null;
        i34 = -270270528;
        o0 = api.T.DnsSettingsImpExData.b(o0, o1, o2, o3, o4, o5, o6, o7, o8, o9, o10, o11, o12, o13, o14, o15, o16, o17, o18, o19, o20, o21, o22, o23, o24, o25, o26, o27, o28, o29, o30, o31, o32, o33, i34, i35, o36);
        o1 = arg2;
        ((api.L.DataToImpEx) o1).u(o0);
        return;
    }

    /** w(LL/d;LL/d;)V */
    public static void w(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.L.DataToImpEx) arg2).d();
        o1 = ((api.L.DataToImpEx) arg1).d();
        o1 = ((api.U.ExtensionsSettingsImpExData) o1).getExtensionsEnabled();
        arg1 = ((api.L.DataToImpEx) arg1).d();
        arg1 = ((api.U.ExtensionsSettingsImpExData) arg1).getExtensions();
        arg1 = ((api.U.ExtensionsSettingsImpExData) o0).a(o1, arg1);
        ((api.L.DataToImpEx) arg2).v(arg1);
        return;
    }

    /** x(LL/d;LL/d;)V */
    public static void x(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o17 = null, o18 = null, o19 = null, o20 = null, o21 = null, o22 = null, o23 = null, o24 = null, o25 = null, o26 = null, o27 = null, o28 = null, o29 = null, o30 = null, o31 = null, o32 = null, o33 = null, o34 = null, o35 = null, o36 = null, o37 = null, o38 = null, o39 = null, o40 = null, o41 = null, o42 = null, o43 = null, o44 = null, o45 = null, o48 = null;
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0, i15 = 0, i16 = 0, i17 = 0, i18 = 0, i19 = 0, i20 = 0, i21 = 0, i22 = 0, i23 = 0, i24 = 0, i25 = 0, i26 = 0, i27 = 0, i28 = 0, i29 = 0, i30 = 0, i31 = 0, i32 = 0, i33 = 0, i34 = 0, i35 = 0, i36 = 0, i37 = 0, i38 = 0, i39 = 0, i40 = 0, i41 = 0, i42 = 0, i43 = 0, i45 = 0, i46 = 0, i47 = 0, i48 = 0;
        o0 = arg2;
        o1 = ((api.L.DataToImpEx) arg2).c();
        o2 = ((api.L.DataToImpEx) arg1).c();
        o24 = ((api.T.DnsSettingsImpExData) o2).getFiltersWithPaths();
        i36 = 1;
        i37 = 0;
        o37 = null;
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
        i35 = -4194305;
        o1 = api.T.DnsSettingsImpExData.b(o1, o2, o3, o4, o5, o6, o7, o8, o9, o10, o11, o12, o13, o14, o15, o16, o17, o18, o19, o20, o21, o22, o23, o24, o25, o26, o27, o28, o29, o30, o31, o32, o33, o34, i35, i36, o37);
        ((api.L.DataToImpEx) o0).u(o1);
        o2 = ((api.L.DataToImpEx) arg2).f();
        o1 = ((api.L.DataToImpEx) arg1).f();
        o44 = ((api.V.FilteringSettingsImpExData) o1).getFiltersWithPaths();
        i47 = 1535;
        i48 = 0;
        o48 = null;
        i24 = 0;
        o24 = null;
        i35 = 0;
        o35 = null;
        i36 = 0;
        o36 = null;
        i38 = 0;
        o38 = null;
        i39 = 0;
        o39 = null;
        i40 = 0;
        o40 = null;
        i41 = 0;
        o41 = null;
        i42 = 0;
        o42 = null;
        i43 = 0;
        o43 = null;
        i45 = 0;
        o45 = null;
        i46 = -1;
        o1 = api.V.FilteringSettingsImpExData.b(o2, o3, o4, o5, o6, o7, o8, o9, o10, o11, o12, o13, o14, o15, o16, o17, o18, o19, o20, o21, o22, o23, o24, o25, o26, o27, o28, o29, o30, o31, o32, o33, o34, o35, o36, o37, o38, o39, o40, o41, o42, o43, o44, o45, i46, i47, o48);
        ((api.L.DataToImpEx) o0).x(o1);
        o1 = ((api.L.DataToImpEx) arg2).j();
        o2 = ((api.L.DataToImpEx) arg1).j();
        o2 = ((api.a0.LocalizationSettingsImpExData) o2).getFiltersLocalizations();
        o3 = ((api.L.DataToImpEx) arg1).j();
        o3 = ((api.a0.LocalizationSettingsImpExData) o3).getTagsLocalization();
        o1 = ((api.a0.LocalizationSettingsImpExData) o1).a(o2, o3);
        ((api.L.DataToImpEx) o0).B(o1);
        return;
    }

    /** y(LL/d;LL/d;)V */
    public static void y(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        o0 = ((api.L.DataToImpEx) arg2).g();
        o1 = ((api.L.DataToImpEx) arg1).g();
        o1 = ((api.X.FirewallSettingsImpExData) o1).getEnabled();
        o2 = ((api.L.DataToImpEx) arg1).g();
        o2 = ((api.X.FirewallSettingsImpExData) o2).getGlobalRuleEnabled();
        o3 = ((api.L.DataToImpEx) arg1).g();
        o3 = ((api.X.FirewallSettingsImpExData) o3).getCustomRulesEnabled();
        o4 = ((api.L.DataToImpEx) arg1).g();
        o4 = ((api.X.FirewallSettingsImpExData) o4).getGlobalRule();
        o5 = ((api.L.DataToImpEx) arg1).g();
        o5 = ((api.X.FirewallSettingsImpExData) o5).getCustomRules();
        o6 = ((api.L.DataToImpEx) arg1).g();
        o6 = ((api.X.FirewallSettingsImpExData) o6).getNotificationsEnabled();
        arg1 = ((api.L.DataToImpEx) arg1).g();
        o7 = ((api.X.FirewallSettingsImpExData) arg1).getFirewallNotificationRules();
        arg1 = ((api.X.FirewallSettingsImpExData) o0).a(o1, o2, o3, o4, o5, o6, o7);
        ((api.L.DataToImpEx) arg2).y(arg1);
        return;
    }

    /** z(LL/d;LL/d;)V */
    public static void z(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o17 = null, o18 = null, o19 = null, o20 = null, o21 = null, o22 = null, o23 = null, o24 = null;
        int i9 = 0, i13 = 0, i14 = 0, i15 = 0, i16 = 0, i21 = 0, i22 = 0, i23 = 0, i24 = 0;
        o0 = arg2;
        o1 = ((api.L.DataToImpEx) arg2).p();
        o2 = ((api.L.DataToImpEx) arg1).p();
        o2 = ((api.g0.SettingsImpExData) o2).getLogLevel();
        o3 = ((api.L.DataToImpEx) arg1).p();
        o10 = ((api.g0.SettingsImpExData) o3).getAutoStart();
        o3 = ((api.L.DataToImpEx) arg1).p();
        o4 = ((api.g0.SettingsImpExData) o3).getAutomaticCrashReporting();
        o3 = ((api.L.DataToImpEx) arg1).p();
        o5 = ((api.g0.SettingsImpExData) o3).getTechnicalAndInteractionData();
        o3 = ((api.L.DataToImpEx) arg1).p();
        o11 = ((api.g0.SettingsImpExData) o3).getHighContrastTheme();
        o3 = ((api.L.DataToImpEx) arg1).p();
        o3 = ((api.g0.SettingsImpExData) o3).getPrivacyPolicy();
        o6 = ((api.L.DataToImpEx) arg1).p();
        o6 = ((api.g0.SettingsImpExData) o6).getOnboardingFirstShown();
        o7 = ((api.L.DataToImpEx) arg1).p();
        o7 = ((api.g0.SettingsImpExData) o7).getOnboardingSecondShown();
        o8 = ((api.L.DataToImpEx) arg1).p();
        o8 = ((api.g0.SettingsImpExData) o8).getProtectionHasBeenStartedOnce();
        o9 = ((api.L.DataToImpEx) arg1).p();
        o12 = ((api.g0.SettingsImpExData) o9).getTheme();
        o9 = ((api.L.DataToImpEx) arg1).p();
        o15 = ((api.g0.SettingsImpExData) o9).getLanguageCode();
        o9 = ((api.L.DataToImpEx) arg1).p();
        o16 = ((api.g0.SettingsImpExData) o9).getAutoUpdatePeriod();
        o9 = ((api.L.DataToImpEx) arg1).p();
        o17 = ((api.g0.SettingsImpExData) o9).getUpdateChannel();
        o9 = ((api.L.DataToImpEx) arg1).p();
        o18 = ((api.g0.SettingsImpExData) o9).getAutoUpdateEnabled();
        o9 = ((api.L.DataToImpEx) arg1).p();
        o19 = ((api.g0.SettingsImpExData) o9).getUpdateNotificationShowsCount();
        o9 = ((api.L.DataToImpEx) arg1).p();
        o20 = ((api.g0.SettingsImpExData) o9).getUpdateOnlyViaWiFi();
        o9 = ((api.L.DataToImpEx) arg1).p();
        o22 = ((api.g0.SettingsImpExData) o9).getPauseProtectionDuration();
        i23 = 0x81880;
        i24 = 0;
        o24 = null;
        i9 = 0;
        o9 = null;
        i13 = 0;
        o13 = null;
        i14 = 0;
        o14 = null;
        i21 = 0;
        o21 = null;
        o1 = api.g0.SettingsImpExData.b(o1, o2, o3, o4, o5, o6, o7, o8, o9, o10, o11, o12, o13, o14, o15, o16, o17, o18, o19, o20, o21, o22, i23, o24);
        ((api.L.DataToImpEx) o0).H(o1);
        o1 = ((api.L.DataToImpEx) arg2).e();
        o2 = ((api.L.DataToImpEx) arg1).e();
        o2 = ((api.W.FilteringLogImpExData) o2).getFilterRequestTypes();
        ((api.W.FilteringLogImpExData) o1).setFilterRequestTypes(o2);
        o1 = ((api.L.DataToImpEx) arg2).e();
        o2 = ((api.L.DataToImpEx) arg1).e();
        o2 = ((api.W.FilteringLogImpExData) o2).getFilterRequestOrigins();
        ((api.W.FilteringLogImpExData) o1).setFilterRequestOrigins(o2);
        o1 = ((api.L.DataToImpEx) arg2).e();
        o2 = ((api.L.DataToImpEx) arg1).e();
        o2 = ((api.W.FilteringLogImpExData) o2).getFilterEventTypes();
        ((api.W.FilteringLogImpExData) o1).setFilterEventTypes(o2);
        o1 = ((api.L.DataToImpEx) arg2).e();
        o2 = ((api.L.DataToImpEx) arg1).e();
        o2 = ((api.W.FilteringLogImpExData) o2).getFilterResourceTypes();
        ((api.W.FilteringLogImpExData) o1).setFilterResourceTypes(o2);
        o1 = ((api.L.DataToImpEx) arg2).e();
        o2 = ((api.L.DataToImpEx) arg1).e();
        o2 = ((api.W.FilteringLogImpExData) o2).getFilterApps();
        ((api.W.FilteringLogImpExData) o1).setFilterApps(o2);
        o1 = ((api.L.DataToImpEx) arg2).e();
        o2 = ((api.L.DataToImpEx) arg1).e();
        o2 = ((api.W.FilteringLogImpExData) o2).getFilterCompanies();
        ((api.W.FilteringLogImpExData) o1).setFilterCompanies(o2);
        o1 = ((api.L.DataToImpEx) arg2).e();
        o2 = ((api.L.DataToImpEx) arg1).e();
        o2 = ((api.W.FilteringLogImpExData) o2).getShowUniqueUrlsOnly();
        ((api.W.FilteringLogImpExData) o1).setShowUniqueUrlsOnly(o2);
        o3 = ((api.L.DataToImpEx) arg2).q();
        o1 = ((api.L.DataToImpEx) arg1).q();
        o4 = ((api.h0.UiSettingsImpExData) o1).getSelectedStatisticsDatePeriod();
        o1 = ((api.L.DataToImpEx) arg1).q();
        o5 = ((api.h0.UiSettingsImpExData) o1).getSelectedNetworkTypeForRequestsOnStatisticsScreen();
        o1 = ((api.L.DataToImpEx) arg1).q();
        o6 = ((api.h0.UiSettingsImpExData) o1).getSelectedNetworkTypeForDataUsageOnStatisticsScreen();
        o1 = ((api.L.DataToImpEx) arg1).q();
        o7 = ((api.h0.UiSettingsImpExData) o1).getSelectedStatisticsSortedByForApplications();
        o1 = ((api.L.DataToImpEx) arg1).q();
        o8 = ((api.h0.UiSettingsImpExData) o1).getSelectedStatisticsSortedByForCompanies();
        o1 = ((api.L.DataToImpEx) arg1).q();
        o9 = ((api.h0.UiSettingsImpExData) o1).getSelectedNetworkTypeForDnsOnStatisticsScreen();
        o1 = ((api.L.DataToImpEx) arg1).q();
        o10 = ((api.h0.UiSettingsImpExData) o1).getSelectedSortedByOnAllDomainsStatisticsScreen();
        o1 = ((api.L.DataToImpEx) arg1).q();
        o11 = ((api.h0.UiSettingsImpExData) o1).getSelectedSortedByOnAllSubdomainsStatisticsScreen();
        o1 = ((api.L.DataToImpEx) arg1).q();
        o12 = ((api.h0.UiSettingsImpExData) o1).getSelectedSortedByForDomainsOnCompanyStatisticsScreen();
        o1 = ((api.L.DataToImpEx) arg1).q();
        o13 = ((api.h0.UiSettingsImpExData) o1).getSelectedSortedByForApplicationsOnCompanyStatisticsScreen();
        o1 = ((api.L.DataToImpEx) arg1).q();
        o14 = ((api.h0.UiSettingsImpExData) o1).getSelectedNetworkTypeForDataUsageOnCompanyStatisticsScreen();
        o1 = ((api.L.DataToImpEx) arg1).q();
        o17 = ((api.h0.UiSettingsImpExData) o1).getExitDialogShouldBeShown();
        o1 = ((api.L.DataToImpEx) arg1).q();
        o18 = ((api.h0.UiSettingsImpExData) o1).getWhatsNewDialogShownLastVersion();
        o1 = ((api.L.DataToImpEx) arg1).q();
        o19 = ((api.h0.UiSettingsImpExData) o1).getPrivateBrowserOnboardingShouldBeShown();
        o1 = ((api.L.DataToImpEx) arg1).q();
        o20 = ((api.h0.UiSettingsImpExData) o1).getHiddenHomeCards();
        o1 = ((api.L.DataToImpEx) arg1).q();
        o21 = ((api.h0.UiSettingsImpExData) o1).getShowDeveloperToolsOnHomeScreen();
        i22 = 6144;
        i23 = 0;
        o23 = null;
        i15 = 0;
        o15 = null;
        i16 = 0;
        o16 = null;
        o1 = api.h0.UiSettingsImpExData.b(o3, o4, o5, o6, o7, o8, o9, o10, o11, o12, o13, o14, o15, o16, o17, o18, o19, o20, o21, i22, o23);
        ((api.L.DataToImpEx) o0).I(o1);
        o1 = ((api.L.DataToImpEx) arg2).b();
        o2 = ((api.L.DataToImpEx) arg1).b();
        o2 = ((api.S.ConflictCaseSettingsImpExData) o2).b();
        o1 = ((api.S.ConflictCaseSettingsImpExData) o1).a(o2);
        ((api.L.DataToImpEx) o0).t(o1);
        return;
    }
}
