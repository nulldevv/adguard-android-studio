package lowered.I2;

/** ProtectionViewModel.kt (I2.U$b) */
public final class ProtectionViewModel$b {
    public boolean fullFunctionalityAvailable;
    public boolean showProtectionLevelBadge;
    /** Le3/d; */
    public Object integrationInfo;
    /** Lcom/adguard/android/storage/UpdateChannel; */
    public Object updateChannel;
    /** Ljava/util/List; */
    public Object annoyanceFiltersWithoutConsent;
    public boolean adGuardVpnPromotionAllowed;
    public boolean disableYoutubePlayer;
    public boolean securityRelatedFeaturesAllowed;
    public boolean usageAccessGiven;
    public String privacyUrl;
    public String filterPolicy;

    /** <init>(ZZLe3/d;Lcom/adguard/android/storage/UpdateChannel;Ljava/util/List;ZZZZLjava/lang/String;Ljava/lang/String;)V */
    public static void initialize(Object self, int fullFunctionalityAvailable, int showProtectionLevelBadge, Object integrationInfo, Object updateChannel, Object annoyanceFiltersWithoutConsent, int adGuardVpnPromotionAllowed, int disableYoutubePlayer, int securityRelatedFeaturesAllowed, int usageAccessGiven, Object privacyUrl, Object filterPolicy) throws Throwable {
        Object o0 = null;
        o0 = "integrationInfo";
        api.kotlin.jvm.internal.Intrinsics.g(integrationInfo, o0);
        o0 = "updateChannel";
        api.kotlin.jvm.internal.Intrinsics.g(updateChannel, o0);
        o0 = "annoyanceFiltersWithoutConsent";
        api.kotlin.jvm.internal.Intrinsics.g(annoyanceFiltersWithoutConsent, o0);
        o0 = "privacyUrl";
        api.kotlin.jvm.internal.Intrinsics.g(privacyUrl, o0);
        o0 = "filterPolicy";
        api.kotlin.jvm.internal.Intrinsics.g(filterPolicy, o0);
        ((api.java.lang.Object) self).$init();
        ((api.I2.ProtectionViewModel$b) self).fullFunctionalityAvailable = fullFunctionalityAvailable;
        ((api.I2.ProtectionViewModel$b) self).showProtectionLevelBadge = showProtectionLevelBadge;
        ((api.I2.ProtectionViewModel$b) self).integrationInfo = integrationInfo;
        ((api.I2.ProtectionViewModel$b) self).updateChannel = updateChannel;
        ((api.I2.ProtectionViewModel$b) self).annoyanceFiltersWithoutConsent = annoyanceFiltersWithoutConsent;
        ((api.I2.ProtectionViewModel$b) self).adGuardVpnPromotionAllowed = adGuardVpnPromotionAllowed;
        ((api.I2.ProtectionViewModel$b) self).disableYoutubePlayer = disableYoutubePlayer;
        ((api.I2.ProtectionViewModel$b) self).securityRelatedFeaturesAllowed = securityRelatedFeaturesAllowed;
        ((api.I2.ProtectionViewModel$b) self).usageAccessGiven = usageAccessGiven;
        ((api.I2.ProtectionViewModel$b) self).privacyUrl = privacyUrl;
        ((api.I2.ProtectionViewModel$b) self).filterPolicy = filterPolicy;
        return;
    }

    /** a()Z */
    public static int getAdGuardVpnPromotionAllowed(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.I2.ProtectionViewModel$b) self).adGuardVpnPromotionAllowed;
        return i0;
    }

    /** b()Ljava/util/List; */
    public static Object getAnnoyanceFiltersWithoutConsent(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.I2.ProtectionViewModel$b) self).annoyanceFiltersWithoutConsent;
        return o0;
    }

    /** c()Z */
    public static int getDisableYoutubePlayer(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.I2.ProtectionViewModel$b) self).disableYoutubePlayer;
        return i0;
    }

    /** d()Ljava/lang/String; */
    public static Object getFilterPolicy(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.I2.ProtectionViewModel$b) self).filterPolicy;
        return o0;
    }

    /** e()Z */
    public static int getFullFunctionalityAvailable(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.I2.ProtectionViewModel$b) self).fullFunctionalityAvailable;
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
                    i1 = (other instanceof api.I2.ProtectionViewModel$b ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    return i2;
                case 4:
                    other = bridge.Runtime.cast(other, api.I2.ProtectionViewModel$b.class);
                    i1 = ((api.I2.ProtectionViewModel$b) self).fullFunctionalityAvailable;
                    i3 = ((api.I2.ProtectionViewModel$b) other).fullFunctionalityAvailable;
                    if (i1 == i3) { block = 6; continue; }
                case 5:
                    return i2;
                case 6:
                    i1 = ((api.I2.ProtectionViewModel$b) self).showProtectionLevelBadge;
                    i3 = ((api.I2.ProtectionViewModel$b) other).showProtectionLevelBadge;
                    if (i1 == i3) { block = 8; continue; }
                case 7:
                    return i2;
                case 8:
                    o1 = ((api.I2.ProtectionViewModel$b) self).integrationInfo;
                    o3 = ((api.I2.ProtectionViewModel$b) other).integrationInfo;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 10; continue; }
                case 9:
                    return i2;
                case 10:
                    o1 = ((api.I2.ProtectionViewModel$b) self).updateChannel;
                    o3 = ((api.I2.ProtectionViewModel$b) other).updateChannel;
                    if (o1 == o3) { block = 12; continue; }
                case 11:
                    return i2;
                case 12:
                    o1 = ((api.I2.ProtectionViewModel$b) self).annoyanceFiltersWithoutConsent;
                    o3 = ((api.I2.ProtectionViewModel$b) other).annoyanceFiltersWithoutConsent;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 14; continue; }
                case 13:
                    return i2;
                case 14:
                    i1 = ((api.I2.ProtectionViewModel$b) self).adGuardVpnPromotionAllowed;
                    i3 = ((api.I2.ProtectionViewModel$b) other).adGuardVpnPromotionAllowed;
                    if (i1 == i3) { block = 16; continue; }
                case 15:
                    return i2;
                case 16:
                    i1 = ((api.I2.ProtectionViewModel$b) self).disableYoutubePlayer;
                    i3 = ((api.I2.ProtectionViewModel$b) other).disableYoutubePlayer;
                    if (i1 == i3) { block = 18; continue; }
                case 17:
                    return i2;
                case 18:
                    i1 = ((api.I2.ProtectionViewModel$b) self).securityRelatedFeaturesAllowed;
                    i3 = ((api.I2.ProtectionViewModel$b) other).securityRelatedFeaturesAllowed;
                    if (i1 == i3) { block = 20; continue; }
                case 19:
                    return i2;
                case 20:
                    i1 = ((api.I2.ProtectionViewModel$b) self).usageAccessGiven;
                    i3 = ((api.I2.ProtectionViewModel$b) other).usageAccessGiven;
                    if (i1 == i3) { block = 22; continue; }
                case 21:
                    return i2;
                case 22:
                    o1 = ((api.I2.ProtectionViewModel$b) self).privacyUrl;
                    o3 = ((api.I2.ProtectionViewModel$b) other).privacyUrl;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 24; continue; }
                case 23:
                    return i2;
                case 24:
                    o1 = ((api.I2.ProtectionViewModel$b) self).filterPolicy;
                    other = ((api.I2.ProtectionViewModel$b) other).filterPolicy;
                    iA1 = api.kotlin.jvm.internal.Intrinsics.b(o1, other);
                    if (iA1 != 0) { block = 26; continue; }
                case 25:
                    return i2;
                case 26:
                    return i0;
            }
        }
    }

    /** f()Le3/d; */
    public static Object getIntegrationInfo(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.I2.ProtectionViewModel$b) self).integrationInfo;
        return o0;
    }

    /** g()Ljava/lang/String; */
    public static Object getPrivacyUrl(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.I2.ProtectionViewModel$b) self).privacyUrl;
        return o0;
    }

    /** h()Z */
    public static int getSecurityRelatedFeaturesAllowed(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.I2.ProtectionViewModel$b) self).securityRelatedFeaturesAllowed;
        return i0;
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0;
        i0 = ((api.I2.ProtectionViewModel$b) self).fullFunctionalityAvailable;
        i0 = api.java.lang.Boolean.$hashCode(i0);
        i0 = i0 * 31;
        i1 = ((api.I2.ProtectionViewModel$b) self).showProtectionLevelBadge;
        i1 = api.java.lang.Boolean.$hashCode(i1);
        i0 = i0 + i1;
        i0 = i0 * 31;
        o1 = ((api.I2.ProtectionViewModel$b) self).integrationInfo;
        i1 = ((api.java.lang.Object) o1).$hashCode();
        i0 = i0 + i1;
        i0 = i0 * 31;
        o1 = ((api.I2.ProtectionViewModel$b) self).updateChannel;
        i1 = ((api.java.lang.Object) o1).$hashCode();
        i0 = i0 + i1;
        i0 = i0 * 31;
        o1 = ((api.I2.ProtectionViewModel$b) self).annoyanceFiltersWithoutConsent;
        i1 = ((api.java.lang.Object) o1).$hashCode();
        i0 = i0 + i1;
        i0 = i0 * 31;
        i1 = ((api.I2.ProtectionViewModel$b) self).adGuardVpnPromotionAllowed;
        i1 = api.java.lang.Boolean.$hashCode(i1);
        i0 = i0 + i1;
        i0 = i0 * 31;
        i1 = ((api.I2.ProtectionViewModel$b) self).disableYoutubePlayer;
        i1 = api.java.lang.Boolean.$hashCode(i1);
        i0 = i0 + i1;
        i0 = i0 * 31;
        i1 = ((api.I2.ProtectionViewModel$b) self).securityRelatedFeaturesAllowed;
        i1 = api.java.lang.Boolean.$hashCode(i1);
        i0 = i0 + i1;
        i0 = i0 * 31;
        i1 = ((api.I2.ProtectionViewModel$b) self).usageAccessGiven;
        i1 = api.java.lang.Boolean.$hashCode(i1);
        i0 = i0 + i1;
        i0 = i0 * 31;
        o1 = ((api.I2.ProtectionViewModel$b) self).privacyUrl;
        i1 = ((api.java.lang.String) o1).$hashCode();
        i0 = i0 + i1;
        i0 = i0 * 31;
        o1 = ((api.I2.ProtectionViewModel$b) self).filterPolicy;
        i1 = ((api.java.lang.String) o1).$hashCode();
        i0 = i0 + i1;
        return i0;
    }

    /** i()Z */
    public static int getShowProtectionLevelBadge(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.I2.ProtectionViewModel$b) self).showProtectionLevelBadge;
        return i0;
    }

    /** j()Z */
    public static int getUsageAccessGiven(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.I2.ProtectionViewModel$b) self).usageAccessGiven;
        return i0;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null, o9 = null, o10 = null, o11 = null, o12 = null;
        int i0 = 0, i1 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0;
        i0 = ((api.I2.ProtectionViewModel$b) self).fullFunctionalityAvailable;
        i1 = ((api.I2.ProtectionViewModel$b) self).showProtectionLevelBadge;
        o2 = ((api.I2.ProtectionViewModel$b) self).integrationInfo;
        o3 = ((api.I2.ProtectionViewModel$b) self).updateChannel;
        o4 = ((api.I2.ProtectionViewModel$b) self).annoyanceFiltersWithoutConsent;
        i5 = ((api.I2.ProtectionViewModel$b) self).adGuardVpnPromotionAllowed;
        i6 = ((api.I2.ProtectionViewModel$b) self).disableYoutubePlayer;
        i7 = ((api.I2.ProtectionViewModel$b) self).securityRelatedFeaturesAllowed;
        i8 = ((api.I2.ProtectionViewModel$b) self).usageAccessGiven;
        o9 = ((api.I2.ProtectionViewModel$b) self).privacyUrl;
        o10 = ((api.I2.ProtectionViewModel$b) self).filterPolicy;
        o11 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o11).$init();
        o12 = "Configuration(fullFunctionalityAvailable=";
        ((api.java.lang.StringBuilder) o11).append(o12);
        ((api.java.lang.StringBuilder) o11).append$2(i0);
        o0 = ", showProtectionLevelBadge=";
        ((api.java.lang.StringBuilder) o11).append(o0);
        ((api.java.lang.StringBuilder) o11).append$2(i1);
        o0 = ", integrationInfo=";
        ((api.java.lang.StringBuilder) o11).append(o0);
        ((api.java.lang.StringBuilder) o11).append$2(o2);
        o0 = ", updateChannel=";
        ((api.java.lang.StringBuilder) o11).append(o0);
        ((api.java.lang.StringBuilder) o11).append$2(o3);
        o0 = ", annoyanceFiltersWithoutConsent=";
        ((api.java.lang.StringBuilder) o11).append(o0);
        ((api.java.lang.StringBuilder) o11).append$2(o4);
        o0 = ", adGuardVpnPromotionAllowed=";
        ((api.java.lang.StringBuilder) o11).append(o0);
        ((api.java.lang.StringBuilder) o11).append$2(i5);
        o0 = ", disableYoutubePlayer=";
        ((api.java.lang.StringBuilder) o11).append(o0);
        ((api.java.lang.StringBuilder) o11).append$2(i6);
        o0 = ", securityRelatedFeaturesAllowed=";
        ((api.java.lang.StringBuilder) o11).append(o0);
        ((api.java.lang.StringBuilder) o11).append$2(i7);
        o0 = ", usageAccessGiven=";
        ((api.java.lang.StringBuilder) o11).append(o0);
        ((api.java.lang.StringBuilder) o11).append$2(i8);
        o0 = ", privacyUrl=";
        ((api.java.lang.StringBuilder) o11).append(o0);
        ((api.java.lang.StringBuilder) o11).append(o9);
        o0 = ", filterPolicy=";
        ((api.java.lang.StringBuilder) o11).append(o0);
        ((api.java.lang.StringBuilder) o11).append(o10);
        o0 = ")";
        ((api.java.lang.StringBuilder) o11).append(o0);
        o0 = ((api.java.lang.StringBuilder) o11).$toString();
        return o0;
    }
}
