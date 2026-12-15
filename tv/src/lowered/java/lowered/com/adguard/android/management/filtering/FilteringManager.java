package lowered.com.adguard.android.management.filtering;

/** FilteringManager.kt (com.adguard.android.management.filtering.a) */
public abstract class FilteringManager {
    /** Lcom/adguard/android/management/filtering/a$b; */
    public static Object b;

    /** C1(Ljava/lang/String;)V */
    public abstract void setAllowListRules(String arg1);

    /** D(Ljava/lang/String;)V */
    public abstract void D(String rule);

    /** E()Z */
    public abstract boolean getWriteHar();

    /** F0(Z)V */
    public abstract void setBrowsingSecurityEnabled(boolean arg1);

    /** H(Ljava/lang/String;)V */
    public abstract void H(String rule);

    /** K0(Z)V */
    public abstract void setAllowListEnabled(boolean arg1);

    /** L0(IZ)Lp2/r; */
    public abstract Object L0(int uid, boolean filterTraffic);

    /** N(Ljava/lang/String;)V */
    public abstract void setDisabledAllowListRules(String arg1);

    /** N0(Z)V */
    public abstract void setAdBlockingEnabled(boolean arg1);

    /** Q1(Z)V */
    public abstract void setStealthModeEnabled(boolean arg1);

    /** U(Z)V */
    public abstract void setUserFiltersEnabled(boolean arg1);

    /** U0()Ljava/util/List; */
    public abstract Object U0();

    /** a()Ljava/util/List; */
    public abstract Object getAllUserRules();

    /** b(Z)Lcom/adguard/android/management/filtering/a$c; */
    public abstract Object b(boolean fullFunctionalityAvailable);

    /** b0()Z */
    public abstract boolean getStealthModeEnabled();

    /** c()Ljava/util/List; */
    public abstract Object getDisabledUserRules();

    /** d()Z */
    public abstract boolean getUserFiltersEnabled();

    /** g()Z */
    public abstract boolean getAllowListEnabled();

    /** g0()J */
    public abstract long getBrowsingSecurityRecommendedUpdateTime();

    /** h1()Ljava/util/Map; */
    public abstract Object h1();

    /** j0(Ljava/lang/String;)V */
    public abstract void j0(String rule);

    /** j1(Lh1/d;Z)V */
    public abstract void j1(Object filterWithMeta, boolean enabled);

    /** m0()Z */
    public abstract boolean getBrowsingSecurityEnabled();

    /** p1()Z */
    public abstract boolean p1();

    /** r0()Ljava/lang/String; */
    public abstract String getDisabledAllowListRules();

    /** t(Ljava/lang/String;)V */
    public abstract void t(String rule);

    /** u()Z */
    public abstract boolean getAdBlockingEnabled();

    /** u0(I)Lh1/d; */
    public abstract Object u0(int id);

    /** v1()Ljava/lang/String; */
    public abstract String getAllowListRules();

    /** w1(Z)V */
    public abstract void setWriteHar(boolean arg1);

    /** y1(Z)Lcom/adguard/android/management/filtering/a$c; */
    public abstract Object y1(boolean fullFunctionalityAvailable);

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.com.adguard.android.management.filtering.FilteringManager$b.a;
        api.com.adguard.android.management.filtering.FilteringManager.b = o0;
        return;
    }
}
