package lowered.com.adguard.android.management.filtering;

/** FilteringManager.kt (com.adguard.android.management.filtering.a) */
public abstract class FilteringManager {
    /** Lcom/adguard/android/management/filtering/a$b; */
    public static Object b;

    /** A()Z */
    public abstract boolean getBlockWebRtc();

    /** A3()Z */
    public abstract boolean getHideRefererFromThirdParties();

    /** A4(Z)V */
    public abstract void setSelfDestructingThirdPartyCookie(boolean arg1);

    /** A6(Lp1/d;Z)V */
    public abstract void A6(Object filterWithMeta, boolean trusted);

    /** B2()Z */
    public abstract boolean getRemoveXClientDataHeader();

    /** B5()V */
    public abstract void B5();

    /** B7(Z)V */
    public abstract void setBlockLocation(boolean arg1);

    /** C()Z */
    public abstract boolean getSelfDestructingThirdPartyCookie();

    /** C0()Z */
    public abstract boolean C0();

    /** C1()Ljava/util/Map; */
    public abstract Object C1();

    /** D0()Z */
    public abstract boolean D0();

    /** D8()Ljava/lang/String; */
    public abstract String getAllowListRules();

    /** Da(Lcom/adguard/android/management/filtering/ClientHelloSplitStrategy;)V */
    public abstract void Da(Object value);

    /** E1(Ljava/lang/String;)V */
    public abstract void E1(String rule);

    /** E6(Z)V */
    public abstract void setSelfDestructingFirstPartyCookie(boolean arg1);

    /** F5(Z)V */
    public abstract void setUsefulAdsEnabled(boolean arg1);

    /** Fa(LD/h;)V */
    public abstract void Fa(Object filteringSettings);

    /** G0()Lcom/adguard/android/storage/FilteringQuality; */
    public abstract Object getFilteringQuality();

    /** G3()Z */
    public abstract boolean getDisableCacheForThirdPartyRequests();

    /** G5(Z)V */
    public abstract void setAllowListEnabled(boolean arg1);

    /** G6()Ljava/util/List; */
    public abstract Object G6();

    /** H()I */
    public abstract int getThirdPartyCookieValue();

    /** H1()Z */
    public abstract boolean getSendDoNotTrackSignals();

    /** H2()Z */
    public abstract boolean getIncreaseFirstPacketSize();

    /** H7(Z)V */
    public abstract void setAnnoyancesBlockingEnabled(boolean arg1);

    /** I2()Z */
    public abstract boolean getStealthModeEnabled();

    /** I8(Lcom/adguard/android/model/filter/FilterGroup;)Le7/n; */
    public abstract Object I8(Object group);

    /** J5()Lcom/adguard/android/management/filtering/StealthModeLevel; */
    public abstract Object getStealthModeLevel();

    /** L3(I)Lp1/d; */
    public abstract Object L3(int id);

    /** L8(Ljava/lang/String;)LD1/g; */
    public abstract Object L8(String packageName);

    /** L9(Ljava/util/List;)V */
    public abstract void L9(Object filterIds);

    /** N8(Z)V */
    public abstract void setRemoveXClientDataHeader(boolean arg1);

    /** O0()Z */
    public abstract boolean getSelfDestructingFirstPartyCookie();

    /** O5(IZ)Lm3/s; */
    public abstract Object O5(int uid, boolean filterTraffic);

    /** O8()V */
    public abstract void O8();

    /** P8(Z)V */
    public abstract void setWriteHar(boolean arg1);

    /** Q0()I */
    public abstract int getHttpSplitFragmentSize();

    /** Q3(Z)V */
    public abstract void setBlockWebRtc(boolean arg1);

    /** Q4(Lcom/adguard/android/model/filter/FilterGroup;)V */
    public abstract void Q4(Object group);

    /** Q5(Z)V */
    public abstract void setHttpSplitFragmentEnabled(boolean arg1);

    /** Q6(I)Lm3/s; */
    public abstract Object Q6(int uid);

    /** Qa(Ljava/lang/Integer;)V */
    public abstract void Qa(Object value);

    /** R1(Ljava/lang/String;)V */
    public abstract void setDisabledAllowListRules(String arg1);

    /** R9()V */
    public abstract void R9();

    /** S0()Z */
    public abstract boolean getHttpSplitFragmentEnabled();

    /** Sa(Ljava/lang/String;)LD1/g; */
    public abstract Object Sa(String packageName);

    /** T0()Z */
    public abstract boolean getLanguageSpecificAdBlockingEnabled();

    /** V2()Z */
    public abstract boolean getHideUserAgent();

    /** V3()V */
    public abstract void V3();

    /** W5(Z)V */
    public abstract void setBlockPushApi(boolean arg1);

    /** X0()I */
    public abstract int getFirstPartyCookieValue();

    /** X4()Lm3/s; */
    public abstract Object X4();

    /** X5(Lcom/adguard/android/model/filter/FilterGroup;)Ljava/util/List; */
    public abstract Object X5(Object group);

    /** Y9(Lp1/d;Z)V */
    public abstract void Y9(Object filterWithMeta, boolean enabled);

    /** Z2()J */
    public abstract long getBrowsingSecurityRecommendedUpdateTime();

    /** a()Ljava/util/List; */
    public abstract Object getAllUserRules();

    /** a3(Ljava/lang/String;)V */
    public abstract void setCustomReferer(String arg1);

    /** a9(Z)Lcom/adguard/android/management/filtering/a$c; */
    public abstract Object a9(boolean fullFunctionalityAvailable);

    /** b(Z)Lcom/adguard/android/management/filtering/a$c; */
    public abstract Object b(boolean fullFunctionalityAvailable);

    /** b0()Z */
    public abstract boolean getClientHelloSplitFragmentEnabled();

    /** b1(Ljava/util/List;Ljava/util/List;)V */
    public abstract void b1(Object rules, Object disabledRules);

    /** b4(Ljava/lang/String;)V */
    public abstract void b4(String value);

    /** b7(Ljava/lang/Integer;)V */
    public abstract void b7(Object value);

    /** ba(Z)V */
    public abstract void setHideUserAgent(boolean arg1);

    /** bb()Ljava/util/List; */
    public abstract Object getFilterTrafficDefaultExclusions();

    /** c()Ljava/util/List; */
    public abstract Object getDisabledUserRules();

    /** c4(Lp1/d;ILjava/lang/String;)Lp1/d; */
    public abstract Object c4(Object filterWithMeta, int position, String filterBody);

    /** c5(Ljava/lang/Integer;)V */
    public abstract void c5(Object value);

    /** c6(Z)V */
    public abstract void setAdBlockingEnabled(boolean arg1);

    /** c9(Z)V */
    public abstract void setProtectFromDpi(boolean arg1);

    /** d()Z */
    public abstract boolean getUserFiltersEnabled();

    /** d7(I)Lm3/s; */
    public abstract Object d7(int uid);

    /** e9(Z)V */
    public abstract void setLanguageSpecificAdBlockingEnabled(boolean arg1);

    /** f5()V */
    public abstract void f5();

    /** f8()Z */
    public abstract boolean f8();

    /** f9(Z)V */
    public abstract void setIncreaseFirstPacketSize(boolean arg1);

    /** g1()Z */
    public abstract boolean getProtectFromDpi();

    /** g3(Ljava/lang/String;)V */
    public abstract void g3(String rule);

    /** g7(Ljava/lang/String;)LD/a; */
    public abstract Object g7(String url);

    /** g9()Ljava/util/List; */
    public abstract Object getBlockAdsDefaultExclusions();

    /** h()Z */
    public abstract boolean getHideIpAddress();

    /** h0(Ljava/lang/String;)V */
    public abstract void h0(String rule);

    /** h6(Z)V */
    public abstract void setHttpSpaceJuggling(boolean arg1);

    /** i0()Z */
    public abstract boolean getDisableThirdPartyRequestsAuthorization();

    /** i5(Z)V */
    public abstract void setBrowsingSecurityEnabled(boolean arg1);

    /** i8(Ljava/lang/Integer;)V */
    public abstract void i8(Object value);

    /** j()Z */
    public abstract boolean getAllowListEnabled();

    /** j1(Ljava/lang/String;)V */
    public abstract void j1(String rule);

    /** j2(Z)V */
    public abstract void setUserFiltersEnabled(boolean arg1);

    /** j3()Z */
    public abstract boolean getBrowsingSecurityEnabled();

    /** j6(LD/g;)V */
    public abstract void j6(Object filteringSettings);

    /** j7(Z)V */
    public abstract void setHideRefererFromThirdParties(boolean arg1);

    /** ja(Lcom/adguard/android/model/filter/FilterGroup;)V */
    public abstract void ja(Object group);

    /** k0()Ljava/lang/String; */
    public abstract String getCustomReferer();

    /** k1()Z */
    public abstract boolean getWriteHar();

    /** k4(Ljava/util/List;Z)V */
    public abstract void k4(Object filterWithMeta, boolean enabled);

    /** l6(Z)V */
    public abstract void setDisableCacheForThirdPartyRequests(boolean arg1);

    /** l9(Z)V */
    public abstract void setSendDoNotTrackSignals(boolean arg1);

    /** m()Z */
    public abstract boolean m();

    /** m1()Lcom/adguard/android/management/filtering/ClientHelloSplitStrategy; */
    public abstract Object getClientHelloSplitStrategy();

    /** m2()Z */
    public abstract boolean getBlockPushApi();

    /** m6(Lcom/adguard/android/management/filtering/StealthModeLevel;)V */
    public abstract void setStealthModeLevel(Object arg1);

    /** n1()I */
    public abstract int getSplitDelayMs();

    /** o()Z */
    public abstract boolean getHideSearchQuery();

    /** o3(Ljava/lang/String;)V */
    public abstract void o3(String url);

    /** p0()Z */
    public abstract boolean getAdBlockingEnabled();

    /** p1()I */
    public abstract int getClientHelloSplitFragmentSize();

    /** p5(Ljava/util/List;Z)Lm3/s; */
    public abstract Object p5(Object uids, boolean blockAds);

    /** p7()Ljava/util/Set; */
    public abstract Object getAnnoyanceFilterIdsWithConsentReceived();

    /** pb()V */
    public abstract void pb();

    /** q5()V */
    public abstract void q5();

    /** qa(Ljava/lang/Integer;)V */
    public abstract void qa(Object value);

    /** qb(Lp1/d;)LD/c; */
    public abstract Object qb(Object filterWithMeta);

    /** r4(Z)V */
    public abstract void setHideSearchQuery(boolean arg1);

    /** r5(LD/a;Z)Lp1/d; */
    public abstract Object r5(Object filterInfo, boolean trusted);

    /** rb()V */
    public abstract void rb();

    /** s5(Z)V */
    public abstract void setDisableThirdPartyRequestsAuthorization(boolean arg1);

    /** s9()Lm3/s; */
    public abstract Object s9();

    /** sa(Z)V */
    public abstract void setClientHelloSplitFragmentEnabled(boolean arg1);

    /** t0(I)Ljava/lang/Integer; */
    public abstract Object t0(int id);

    /** t2()Ljava/lang/String; */
    public abstract String getCustomIpAddress();

    /** t3()Ljava/lang/String; */
    public abstract String getCustomUserAgent();

    /** t6(IZ)Lm3/s; */
    public abstract Object t6(int uid, boolean blockAds);

    /** u()Z */
    public abstract boolean getAnnoyancesBlockingEnabled();

    /** u9()V */
    public abstract void u9();

    /** ub(Z)V */
    public abstract void setStealthModeEnabled(boolean arg1);

    /** v9(Ljava/lang/String;)V */
    public abstract void setAllowListRules(String arg1);

    /** va(Z)Ljava/util/Set; */
    public abstract Object va(boolean fullFunctionalityAvailable);

    /** w7(Ljava/util/List;Z)Lm3/s; */
    public abstract Object w7(Object uids, boolean filterTraffic);

    /** w9(Z)V */
    public abstract void setHideIpAddress(boolean arg1);

    /** x0()Z */
    public abstract boolean getHttpSpaceJuggling();

    /** x3()Ljava/lang/String; */
    public abstract String getDisabledAllowListRules();

    /** x5(Ljava/lang/String;)V */
    public abstract void x5(String value);

    /** y1()Z */
    public abstract boolean getBlockLocation();

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.com.adguard.android.management.filtering.FilteringManager$b.a;
        api.com.adguard.android.management.filtering.FilteringManager.b = o0;
        return;
    }
}
