package com.adguard.android.management.filtering;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.android.model.filter.FilterGroup;
import com.adguard.android.storage.FilteringQuality;
import java.util.List;
import java.util.Map;
import java.util.Set;
import p027D.FilteringPermissionsBundle;
import p138P2.UpdatableModule;
import p138P2.UpdateState;
import p153R.FilteringSettingsImpexParamsProvider;
import p321h1.FilterWithMeta;
import p386n6.Collections5;
import p386n6.CollectionsJVM;
import p386n6.Maps2;
import p402p2.Future;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.adguard.android.management.filtering.a, reason: use source file name */
/* JADX INFO: compiled from: FilteringManager.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\t\n\u0002\b\u001f\bf\u0018\u0000 \u001f2\u00020\u00012\u00020\u00022\u00020\u0003:\u0006<\u001f>9MNJ\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H&¢\u0006\u0004\b\t\u0010\nJ\u001b\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000bH&¢\u0006\u0004\b\u000e\u0010\u000fJ#\u0010\u0013\u001a\u0006\u0012\u0002\b\u00030\u00122\u0006\u0010\u0010\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u0006H&¢\u0006\u0004\b\u0013\u0010\u0014J\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0015\u001a\u00020\fH&¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0006H&¢\u0006\u0004\b\u0018\u0010\u0019J\u0015\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\f0\u001aH&¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u001d\u001a\u00020\u0006H&¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010!\u001a\u00020\u001e2\u0006\u0010\u001d\u001a\u00020\u0006H&¢\u0006\u0004\b!\u0010 J\u0017\u0010$\u001a\u00020\b2\u0006\u0010#\u001a\u00020\"H&¢\u0006\u0004\b$\u0010%J\u0017\u0010&\u001a\u00020\b2\u0006\u0010#\u001a\u00020\"H&¢\u0006\u0004\b&\u0010%J\u0017\u0010'\u001a\u00020\b2\u0006\u0010#\u001a\u00020\"H&¢\u0006\u0004\b'\u0010%J\u0017\u0010(\u001a\u00020\b2\u0006\u0010#\u001a\u00020\"H&¢\u0006\u0004\b(\u0010%R\u001c\u0010,\u001a\u00020\u00068&@&X¦\u000e¢\u0006\f\u001a\u0004\b)\u0010\u0019\"\u0004\b*\u0010+R\u001c\u0010/\u001a\u00020\u00068&@&X¦\u000e¢\u0006\f\u001a\u0004\b-\u0010\u0019\"\u0004\b.\u0010+R\u001c\u00105\u001a\u0002008&@&X¦\u000e¢\u0006\f\u001a\u0004\b1\u00102\"\u0004\b3\u00104R\u001c\u00108\u001a\u00020\u00068&@&X¦\u000e¢\u0006\f\u001a\u0004\b6\u0010\u0019\"\u0004\b7\u0010+R\u001c\u0010;\u001a\u00020\u00068&@&X¦\u000e¢\u0006\f\u001a\u0004\b9\u0010\u0019\"\u0004\b:\u0010+R\u001a\u0010=\u001a\b\u0012\u0004\u0012\u00020\"0\u001a8&X¦\u0004¢\u0006\u0006\u001a\u0004\b<\u0010\u001cR\u001a\u0010?\u001a\b\u0012\u0004\u0012\u00020\"0\u001a8&X¦\u0004¢\u0006\u0006\u001a\u0004\b>\u0010\u001cR\u001c\u0010B\u001a\u00020\u00068&@&X¦\u000e¢\u0006\f\u001a\u0004\b@\u0010\u0019\"\u0004\bA\u0010+R\u001c\u0010F\u001a\u00020\"8&@&X¦\u000e¢\u0006\f\u001a\u0004\bC\u0010D\"\u0004\bE\u0010%R\u001c\u0010I\u001a\u00020\"8&@&X¦\u000e¢\u0006\f\u001a\u0004\bG\u0010D\"\u0004\bH\u0010%R\u001c\u0010L\u001a\u00020\u00068&@&X¦\u000e¢\u0006\f\u001a\u0004\bJ\u0010\u0019\"\u0004\bK\u0010+¨\u0006O"}, m19802d2 = {"Lcom/adguard/android/management/filtering/a;", "LP2/b;", "LR/d;", "", "Lh1/d;", "filterWithMeta", "", "enabled", "Lm6/E;", "j1", "(Lh1/d;Z)V", "", "", "LD/a;", "h1", "()Ljava/util/Map;", "uid", "filterTraffic", "Lp2/r;", "L0", "(IZ)Lp2/r;", "id", "u0", "(I)Lh1/d;", "p1", "()Z", "", "U0", "()Ljava/util/List;", "fullFunctionalityAvailable", "Lcom/adguard/android/management/filtering/a$c;", "b", "(Z)Lcom/adguard/android/management/filtering/a$c;", "y1", "", "rule", "t", "(Ljava/lang/String;)V", "j0", "D", "H", "u", "N0", "(Z)V", "adBlockingEnabled", "m0", "F0", "browsingSecurityEnabled", "", "g0", "()J", "setBrowsingSecurityRecommendedUpdateTime", "(J)V", "browsingSecurityRecommendedUpdateTime", "b0", "Q1", "stealthModeEnabled", DateTokenConverter.CONVERTER_KEY, "U", "userFiltersEnabled", "a", "allUserRules", "c", "disabledUserRules", "g", "K0", "allowListEnabled", "v1", "()Ljava/lang/String;", "C1", "allowListRules", "r0", "N", "disabledAllowListRules", "E", "w1", "writeHar", "e", "f", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public interface FilteringManager extends UpdatableModule, FilteringSettingsImpexParamsProvider {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.f9229a;

    /* JADX INFO: renamed from: com.adguard.android.management.filtering.a$a */
    /* JADX INFO: compiled from: FilteringManager.kt */
    @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m19802d2 = {"Lcom/adguard/android/management/filtering/a$a;", "", "<init>", "()V", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class a {

        /* JADX INFO: renamed from: a */
        public static final a f9228a = new a();
    }

    /* JADX INFO: renamed from: com.adguard.android.management.filtering.a$b, reason: from kotlin metadata */
    /* JADX INFO: compiled from: FilteringManager.kt */
    @Metadata(m19801d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\t\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tR\u001d\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0007\u001a\u0004\b\u000b\u0010\tR\u001d\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u0007\u001a\u0004\b\u000e\u0010\tR\u001d\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0007\u001a\u0004\b\r\u0010\tR\u001d\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00120\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0007\u001a\u0004\b\u0014\u0010\tR\u001d\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00120\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0007\u001a\u0004\b\u0006\u0010\tR\u001d\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00120\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0007\u001a\u0004\b\u0019\u0010\t¨\u0006\u001b"}, m19802d2 = {"Lcom/adguard/android/management/filtering/a$b;", "", "<init>", "()V", "", "Lcom/adguard/android/model/filter/FilterGroup;", "b", "Ljava/util/List;", "a", "()Ljava/util/List;", "AD_BLOCKING_FILTERS_GROUPS", "c", "BLOCK_ANNOYANCES_FILTERS_GROUPS", DateTokenConverter.CONVERTER_KEY, "getTRACKING_PROTECTION_FILTERS_GROUPS", "TRACKING_PROTECTION_FILTERS_GROUPS", "e", "PREMIUM_FILTERS_GROUPS", "", "f", "getDEFAULT_SOCIAL_FILTERS_IDS", "DEFAULT_SOCIAL_FILTERS_IDS", "g", "BASE_PROTECTION_FILTERS_IDS", "h", "getDEFAULT_ANNOYANCES_FILTERS_IDS", "DEFAULT_ANNOYANCES_FILTERS_IDS", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class Companion {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ Companion f9229a = new Companion();

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public static final List<FilterGroup> AD_BLOCKING_FILTERS_GROUPS;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public static final List<FilterGroup> BLOCK_ANNOYANCES_FILTERS_GROUPS;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        public static final List<FilterGroup> TRACKING_PROTECTION_FILTERS_GROUPS;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        public static final List<FilterGroup> PREMIUM_FILTERS_GROUPS;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        public static final List<Integer> DEFAULT_SOCIAL_FILTERS_IDS;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        public static final List<Integer> BASE_PROTECTION_FILTERS_IDS;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        public static final List<Integer> DEFAULT_ANNOYANCES_FILTERS_IDS;

        static {
            FilterGroup filterGroup = FilterGroup.Ads;
            FilterGroup filterGroup2 = FilterGroup.Language;
            FilterGroup filterGroup3 = FilterGroup.Other;
            FilterGroup filterGroup4 = FilterGroup.Custom;
            AD_BLOCKING_FILTERS_GROUPS = Collections5.m22328p(filterGroup, filterGroup2, filterGroup3, filterGroup4);
            BLOCK_ANNOYANCES_FILTERS_GROUPS = Collections5.m22328p(FilterGroup.Annoyances, FilterGroup.Social);
            FilterGroup filterGroup5 = FilterGroup.Privacy;
            TRACKING_PROTECTION_FILTERS_GROUPS = CollectionsJVM.m22317e(filterGroup5);
            PREMIUM_FILTERS_GROUPS = Collections5.m22328p(filterGroup4, filterGroup5);
            DEFAULT_SOCIAL_FILTERS_IDS = CollectionsJVM.m22317e(4);
            BASE_PROTECTION_FILTERS_IDS = Collections5.m22328p(2, 11);
            DEFAULT_ANNOYANCES_FILTERS_IDS = Collections5.m22328p(18, 19, 20, 21, 22);
        }

        /* JADX INFO: renamed from: a */
        public final List<FilterGroup> m10503a() {
            return AD_BLOCKING_FILTERS_GROUPS;
        }

        /* JADX INFO: renamed from: b */
        public final List<Integer> m10504b() {
            return BASE_PROTECTION_FILTERS_IDS;
        }

        /* JADX INFO: renamed from: c */
        public final List<FilterGroup> m10505c() {
            return BLOCK_ANNOYANCES_FILTERS_GROUPS;
        }

        /* JADX INFO: renamed from: d */
        public final List<FilterGroup> m10506d() {
            return PREMIUM_FILTERS_GROUPS;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.management.filtering.a$c, reason: from toString */
    /* JADX INFO: compiled from: FilteringManager.kt */
    @Metadata(m19801d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0013\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001:\u0007\u0016\u001a\u0018\u001e \u001d(B1\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0014\u001a\u00020\u00042\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001a\u0010\u001cR\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u001b\u001a\u0004\b\u001d\u0010\u001cR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b \u0010\"\u001a\u0004\b\u001e\u0010#R.\u0010*\u001a\u000e\u0012\u0004\u0012\u00020%\u0012\u0004\u0012\u00020\r0$8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010&\u001a\u0004\b\u0016\u0010'\"\u0004\b(\u0010)¨\u0006+"}, m19802d2 = {"Lcom/adguard/android/management/filtering/a$c;", "", "Lcom/adguard/android/storage/FilteringQuality;", "filteringQuality", "", "browsingSecurityEnabled", "writeHar", "Lcom/adguard/android/management/filtering/a$c$f;", "stealthModeParams", "Lcom/adguard/android/management/filtering/a$d;", "rulesSnapshot", "<init>", "(Lcom/adguard/android/storage/FilteringQuality;ZZLcom/adguard/android/management/filtering/a$c$f;Lcom/adguard/android/management/filtering/a$d;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Lcom/adguard/android/storage/FilteringQuality;", "c", "()Lcom/adguard/android/storage/FilteringQuality;", "b", "Z", "()Z", "f", DateTokenConverter.CONVERTER_KEY, "Lcom/adguard/android/management/filtering/a$c$f;", "e", "()Lcom/adguard/android/management/filtering/a$c$f;", "Lcom/adguard/android/management/filtering/a$d;", "()Lcom/adguard/android/management/filtering/a$d;", "", "Lh1/d;", "Ljava/util/Map;", "()Ljava/util/Map;", "g", "(Ljava/util/Map;)V", "availableRules", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final /* data */ class ParamsForProtection {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final FilteringQuality filteringQuality;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final boolean browsingSecurityEnabled;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        public final boolean writeHar;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
        public final StealthModeParams stealthModeParams;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
        public final RulesSnapshot rulesSnapshot;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        public Map<FilterWithMeta, String> availableRules;

        /* JADX INFO: renamed from: com.adguard.android.management.filtering.a$c$a, reason: from toString */
        /* JADX INFO: compiled from: FilteringManager.kt */
        @Metadata(m19801d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000e\u001a\u00020\u00022\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0014\u001a\u0004\b\u0010\u0010\t¨\u0006\u0015"}, m19802d2 = {"Lcom/adguard/android/management/filtering/a$c$a;", "", "", "hideIpAddress", "", "customIpAddress", "<init>", "(ZLjava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Z", "b", "()Z", "Ljava/lang/String;", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
        public static final /* data */ class CustomIPAddressParams {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
            public final boolean hideIpAddress;

            /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
            public final String customIpAddress;

            public CustomIPAddressParams(boolean z9, String customIpAddress) {
                Intrinsics.m19859f(customIpAddress, "customIpAddress");
                this.hideIpAddress = z9;
                this.customIpAddress = customIpAddress;
            }

            /* JADX INFO: renamed from: a, reason: from getter */
            public final String getCustomIpAddress() {
                return this.customIpAddress;
            }

            /* JADX INFO: renamed from: b, reason: from getter */
            public final boolean getHideIpAddress() {
                return this.hideIpAddress;
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof CustomIPAddressParams)) {
                    return false;
                }
                CustomIPAddressParams customIPAddressParams = (CustomIPAddressParams) other;
                return this.hideIpAddress == customIPAddressParams.hideIpAddress && Intrinsics.m19854a(this.customIpAddress, customIPAddressParams.customIpAddress);
            }

            public int hashCode() {
                return (Boolean.hashCode(this.hideIpAddress) * 31) + this.customIpAddress.hashCode();
            }

            public String toString() {
                return "CustomIPAddressParams(hideIpAddress=" + this.hideIpAddress + ", customIpAddress=" + this.customIpAddress + ")";
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.management.filtering.a$c$b, reason: from toString */
        /* JADX INFO: compiled from: FilteringManager.kt */
        @Metadata(m19801d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000e\u001a\u00020\u00022\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0014\u001a\u0004\b\u0010\u0010\t¨\u0006\u0015"}, m19802d2 = {"Lcom/adguard/android/management/filtering/a$c$b;", "", "", "hideRefererFromThirdParties", "", "customReferer", "<init>", "(ZLjava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Z", "b", "()Z", "Ljava/lang/String;", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
        public static final /* data */ class CustomRefererParams {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
            public final boolean hideRefererFromThirdParties;

            /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
            public final String customReferer;

            public CustomRefererParams(boolean z9, String customReferer) {
                Intrinsics.m19859f(customReferer, "customReferer");
                this.hideRefererFromThirdParties = z9;
                this.customReferer = customReferer;
            }

            /* JADX INFO: renamed from: a, reason: from getter */
            public final String getCustomReferer() {
                return this.customReferer;
            }

            /* JADX INFO: renamed from: b, reason: from getter */
            public final boolean getHideRefererFromThirdParties() {
                return this.hideRefererFromThirdParties;
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof CustomRefererParams)) {
                    return false;
                }
                CustomRefererParams customRefererParams = (CustomRefererParams) other;
                return this.hideRefererFromThirdParties == customRefererParams.hideRefererFromThirdParties && Intrinsics.m19854a(this.customReferer, customRefererParams.customReferer);
            }

            public int hashCode() {
                return (Boolean.hashCode(this.hideRefererFromThirdParties) * 31) + this.customReferer.hashCode();
            }

            public String toString() {
                return "CustomRefererParams(hideRefererFromThirdParties=" + this.hideRefererFromThirdParties + ", customReferer=" + this.customReferer + ")";
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.management.filtering.a$c$c, reason: collision with other inner class name and from toString */
        /* JADX INFO: compiled from: FilteringManager.kt */
        @Metadata(m19801d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000e\u001a\u00020\u00022\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0014\u001a\u0004\b\u0010\u0010\t¨\u0006\u0015"}, m19802d2 = {"Lcom/adguard/android/management/filtering/a$c$c;", "", "", "hideUserAgent", "", "customUserAgent", "<init>", "(ZLjava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Z", "b", "()Z", "Ljava/lang/String;", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
        public static final /* data */ class CustomUserAgentParams {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
            public final boolean hideUserAgent;

            /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
            public final String customUserAgent;

            public CustomUserAgentParams(boolean z9, String customUserAgent) {
                Intrinsics.m19859f(customUserAgent, "customUserAgent");
                this.hideUserAgent = z9;
                this.customUserAgent = customUserAgent;
            }

            /* JADX INFO: renamed from: a, reason: from getter */
            public final String getCustomUserAgent() {
                return this.customUserAgent;
            }

            /* JADX INFO: renamed from: b, reason: from getter */
            public final boolean getHideUserAgent() {
                return this.hideUserAgent;
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof CustomUserAgentParams)) {
                    return false;
                }
                CustomUserAgentParams customUserAgentParams = (CustomUserAgentParams) other;
                return this.hideUserAgent == customUserAgentParams.hideUserAgent && Intrinsics.m19854a(this.customUserAgent, customUserAgentParams.customUserAgent);
            }

            public int hashCode() {
                return (Boolean.hashCode(this.hideUserAgent) * 31) + this.customUserAgent.hashCode();
            }

            public String toString() {
                return "CustomUserAgentParams(hideUserAgent=" + this.hideUserAgent + ", customUserAgent=" + this.customUserAgent + ")";
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.management.filtering.a$c$d, reason: from toString */
        /* JADX INFO: compiled from: FilteringManager.kt */
        @Metadata(m19801d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\r\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000e\u001a\u00020\u00022\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0014\u001a\u0004\b\u0010\u0010\f¨\u0006\u0015"}, m19802d2 = {"Lcom/adguard/android/management/filtering/a$c$d;", "", "", "selfDestructingFirstPartyCookie", "", "firstPartyCookieValue", "<init>", "(ZI)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Z", "b", "()Z", "I", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
        public static final /* data */ class FirstPartyCookieParams {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
            public final boolean selfDestructingFirstPartyCookie;

            /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
            public final int firstPartyCookieValue;

            public FirstPartyCookieParams(boolean z9, int i9) {
                this.selfDestructingFirstPartyCookie = z9;
                this.firstPartyCookieValue = i9;
            }

            /* JADX INFO: renamed from: a, reason: from getter */
            public final int getFirstPartyCookieValue() {
                return this.firstPartyCookieValue;
            }

            /* JADX INFO: renamed from: b, reason: from getter */
            public final boolean getSelfDestructingFirstPartyCookie() {
                return this.selfDestructingFirstPartyCookie;
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof FirstPartyCookieParams)) {
                    return false;
                }
                FirstPartyCookieParams firstPartyCookieParams = (FirstPartyCookieParams) other;
                return this.selfDestructingFirstPartyCookie == firstPartyCookieParams.selfDestructingFirstPartyCookie && this.firstPartyCookieValue == firstPartyCookieParams.firstPartyCookieValue;
            }

            public int hashCode() {
                return (Boolean.hashCode(this.selfDestructingFirstPartyCookie) * 31) + Integer.hashCode(this.firstPartyCookieValue);
            }

            public String toString() {
                return "FirstPartyCookieParams(selfDestructingFirstPartyCookie=" + this.selfDestructingFirstPartyCookie + ", firstPartyCookieValue=" + this.firstPartyCookieValue + ")";
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.management.filtering.a$c$e, reason: from toString */
        /* JADX INFO: compiled from: FilteringManager.kt */
        @Metadata(m19801d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0013\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0004\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\u0006\u0010\n\u001a\u00020\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0013\u001a\u00020\u00022\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0015\u0010\u0011R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u0019\u0010\u001dR\u0017\u0010\b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001a\u001a\u0004\b\u001e\u0010\u0011R\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u0016\u001a\u0004\b\u001b\u0010\u0018R\u0017\u0010\n\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0016\u001a\u0004\b\u001f\u0010\u0018¨\u0006 "}, m19802d2 = {"Lcom/adguard/android/management/filtering/a$c$e;", "", "", "protectFromDpi", "", "clientHelloSplitFragmentSize", "Lcom/adguard/android/management/filtering/ClientHelloSplitStrategy;", "clientHelloSplitStrategy", "httpSplitFragmentSize", "httpSpaceJuggling", "increaseFirstPacketSize", "<init>", "(ZILcom/adguard/android/management/filtering/ClientHelloSplitStrategy;IZZ)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Z", "f", "()Z", "b", "I", "c", "Lcom/adguard/android/management/filtering/ClientHelloSplitStrategy;", "()Lcom/adguard/android/management/filtering/ClientHelloSplitStrategy;", DateTokenConverter.CONVERTER_KEY, "e", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
        public static final /* data */ class ProtectAgainstDPIParams {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
            public final boolean protectFromDpi;

            /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
            public final int clientHelloSplitFragmentSize;

            /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
            public final ClientHelloSplitStrategy clientHelloSplitStrategy;

            /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
            public final int httpSplitFragmentSize;

            /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
            public final boolean httpSpaceJuggling;

            /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
            public final boolean increaseFirstPacketSize;

            public ProtectAgainstDPIParams(boolean z9, int i9, ClientHelloSplitStrategy clientHelloSplitStrategy, int i10, boolean z10, boolean z11) {
                Intrinsics.m19859f(clientHelloSplitStrategy, "clientHelloSplitStrategy");
                this.protectFromDpi = z9;
                this.clientHelloSplitFragmentSize = i9;
                this.clientHelloSplitStrategy = clientHelloSplitStrategy;
                this.httpSplitFragmentSize = i10;
                this.httpSpaceJuggling = z10;
                this.increaseFirstPacketSize = z11;
            }

            /* JADX INFO: renamed from: a, reason: from getter */
            public final int getClientHelloSplitFragmentSize() {
                return this.clientHelloSplitFragmentSize;
            }

            /* JADX INFO: renamed from: b, reason: from getter */
            public final ClientHelloSplitStrategy getClientHelloSplitStrategy() {
                return this.clientHelloSplitStrategy;
            }

            /* JADX INFO: renamed from: c, reason: from getter */
            public final boolean getHttpSpaceJuggling() {
                return this.httpSpaceJuggling;
            }

            /* JADX INFO: renamed from: d, reason: from getter */
            public final int getHttpSplitFragmentSize() {
                return this.httpSplitFragmentSize;
            }

            /* JADX INFO: renamed from: e, reason: from getter */
            public final boolean getIncreaseFirstPacketSize() {
                return this.increaseFirstPacketSize;
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof ProtectAgainstDPIParams)) {
                    return false;
                }
                ProtectAgainstDPIParams protectAgainstDPIParams = (ProtectAgainstDPIParams) other;
                return this.protectFromDpi == protectAgainstDPIParams.protectFromDpi && this.clientHelloSplitFragmentSize == protectAgainstDPIParams.clientHelloSplitFragmentSize && this.clientHelloSplitStrategy == protectAgainstDPIParams.clientHelloSplitStrategy && this.httpSplitFragmentSize == protectAgainstDPIParams.httpSplitFragmentSize && this.httpSpaceJuggling == protectAgainstDPIParams.httpSpaceJuggling && this.increaseFirstPacketSize == protectAgainstDPIParams.increaseFirstPacketSize;
            }

            /* JADX INFO: renamed from: f, reason: from getter */
            public final boolean getProtectFromDpi() {
                return this.protectFromDpi;
            }

            public int hashCode() {
                return (((((((((Boolean.hashCode(this.protectFromDpi) * 31) + Integer.hashCode(this.clientHelloSplitFragmentSize)) * 31) + this.clientHelloSplitStrategy.hashCode()) * 31) + Integer.hashCode(this.httpSplitFragmentSize)) * 31) + Boolean.hashCode(this.httpSpaceJuggling)) * 31) + Boolean.hashCode(this.increaseFirstPacketSize);
            }

            public String toString() {
                return "ProtectAgainstDPIParams(protectFromDpi=" + this.protectFromDpi + ", clientHelloSplitFragmentSize=" + this.clientHelloSplitFragmentSize + ", clientHelloSplitStrategy=" + this.clientHelloSplitStrategy + ", httpSplitFragmentSize=" + this.httpSplitFragmentSize + ", httpSpaceJuggling=" + this.httpSpaceJuggling + ", increaseFirstPacketSize=" + this.increaseFirstPacketSize + ")";
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.management.filtering.a$c$f, reason: from toString */
        /* JADX INFO: compiled from: FilteringManager.kt */
        @Metadata(m19801d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b&\b\u0086\b\u0018\u00002\u00020\u0001B\u007f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000e\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\f\u0012\u0006\u0010\u0010\u001a\u00020\f\u0012\u0006\u0010\u0011\u001a\u00020\f\u0012\u0006\u0010\u0012\u001a\u00020\f\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u0012\u0006\u0010\u0016\u001a\u00020\u0015\u0012\u0006\u0010\u0017\u001a\u00020\f\u0012\u0006\u0010\u0018\u001a\u00020\f¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001c\u001a\u00020\u001bHÖ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u001a\u0010!\u001a\u00020\f2\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b!\u0010\"R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b/\u00101R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b2\u00104R\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b-\u00105\u001a\u0004\b#\u00106R\u0017\u0010\u000e\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b7\u00105\u001a\u0004\b'\u00106R\u0017\u0010\u000f\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b8\u00105\u001a\u0004\b+\u00106R\u0017\u0010\u0010\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b%\u00105\u001a\u0004\b8\u00106R\u0017\u0010\u0011\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b9\u00105\u001a\u0004\b7\u00106R\u0017\u0010\u0012\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b:\u00105\u001a\u0004\b;\u00106R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b;\u0010<\u001a\u0004\b:\u0010=R\u0017\u0010\u0016\u001a\u00020\u00158\u0006¢\u0006\f\n\u0004\b>\u0010?\u001a\u0004\b@\u0010\u001fR\u0017\u0010\u0017\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b@\u00105\u001a\u0004\b>\u00106R\u0017\u0010\u0018\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b)\u00105\u001a\u0004\b9\u00106¨\u0006A"}, m19802d2 = {"Lcom/adguard/android/management/filtering/a$c$f;", "", "Lcom/adguard/android/management/filtering/a$c$d;", "firstPartyCookieParams", "Lcom/adguard/android/management/filtering/a$c$g;", "thirdPartyCookieParams", "Lcom/adguard/android/management/filtering/a$c$c;", "customUserAgentParams", "Lcom/adguard/android/management/filtering/a$c$a;", "customIPAddressParams", "Lcom/adguard/android/management/filtering/a$c$b;", "customRefererParams", "", "blockLocation", "blockPushApi", "blockWebRtc", "disableThirdPartyRequestsAuthorization", "disableCacheForThirdPartyRequests", "removeXClientDataHeader", "Lcom/adguard/android/management/filtering/a$c$e;", "protectFromDpiParams", "", "splitDelayMs", "sendDoNotTrackSignals", "hideSearchQuery", "<init>", "(Lcom/adguard/android/management/filtering/a$c$d;Lcom/adguard/android/management/filtering/a$c$g;Lcom/adguard/android/management/filtering/a$c$c;Lcom/adguard/android/management/filtering/a$c$a;Lcom/adguard/android/management/filtering/a$c$b;ZZZZZZLcom/adguard/android/management/filtering/a$c$e;IZZ)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Lcom/adguard/android/management/filtering/a$c$d;", IntegerTokenConverter.CONVERTER_KEY, "()Lcom/adguard/android/management/filtering/a$c$d;", "b", "Lcom/adguard/android/management/filtering/a$c$g;", "o", "()Lcom/adguard/android/management/filtering/a$c$g;", "c", "Lcom/adguard/android/management/filtering/a$c$c;", "f", "()Lcom/adguard/android/management/filtering/a$c$c;", DateTokenConverter.CONVERTER_KEY, "Lcom/adguard/android/management/filtering/a$c$a;", "()Lcom/adguard/android/management/filtering/a$c$a;", "e", "Lcom/adguard/android/management/filtering/a$c$b;", "()Lcom/adguard/android/management/filtering/a$c$b;", "Z", "()Z", "g", "h", "j", "k", "l", "Lcom/adguard/android/management/filtering/a$c$e;", "()Lcom/adguard/android/management/filtering/a$c$e;", "m", "I", "n", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
        public static final /* data */ class StealthModeParams {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
            public final FirstPartyCookieParams firstPartyCookieParams;

            /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
            public final ThirdPartyCookieParams thirdPartyCookieParams;

            /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
            public final CustomUserAgentParams customUserAgentParams;

            /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
            public final CustomIPAddressParams customIPAddressParams;

            /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
            public final CustomRefererParams customRefererParams;

            /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
            public final boolean blockLocation;

            /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
            public final boolean blockPushApi;

            /* JADX INFO: renamed from: h, reason: from kotlin metadata and from toString */
            public final boolean blockWebRtc;

            /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
            public final boolean disableThirdPartyRequestsAuthorization;

            /* JADX INFO: renamed from: j, reason: from kotlin metadata and from toString */
            public final boolean disableCacheForThirdPartyRequests;

            /* JADX INFO: renamed from: k, reason: from kotlin metadata and from toString */
            public final boolean removeXClientDataHeader;

            /* JADX INFO: renamed from: l, reason: from kotlin metadata and from toString */
            public final ProtectAgainstDPIParams protectFromDpiParams;

            /* JADX INFO: renamed from: m, reason: from kotlin metadata and from toString */
            public final int splitDelayMs;

            /* JADX INFO: renamed from: n, reason: from kotlin metadata and from toString */
            public final boolean sendDoNotTrackSignals;

            /* JADX INFO: renamed from: o, reason: from kotlin metadata and from toString */
            public final boolean hideSearchQuery;

            public StealthModeParams(FirstPartyCookieParams firstPartyCookieParams, ThirdPartyCookieParams thirdPartyCookieParams, CustomUserAgentParams customUserAgentParams, CustomIPAddressParams customIPAddressParams, CustomRefererParams customRefererParams, boolean z9, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, ProtectAgainstDPIParams protectFromDpiParams, int i9, boolean z15, boolean z16) {
                Intrinsics.m19859f(firstPartyCookieParams, "firstPartyCookieParams");
                Intrinsics.m19859f(thirdPartyCookieParams, "thirdPartyCookieParams");
                Intrinsics.m19859f(customUserAgentParams, "customUserAgentParams");
                Intrinsics.m19859f(customIPAddressParams, "customIPAddressParams");
                Intrinsics.m19859f(customRefererParams, "customRefererParams");
                Intrinsics.m19859f(protectFromDpiParams, "protectFromDpiParams");
                this.firstPartyCookieParams = firstPartyCookieParams;
                this.thirdPartyCookieParams = thirdPartyCookieParams;
                this.customUserAgentParams = customUserAgentParams;
                this.customIPAddressParams = customIPAddressParams;
                this.customRefererParams = customRefererParams;
                this.blockLocation = z9;
                this.blockPushApi = z10;
                this.blockWebRtc = z11;
                this.disableThirdPartyRequestsAuthorization = z12;
                this.disableCacheForThirdPartyRequests = z13;
                this.removeXClientDataHeader = z14;
                this.protectFromDpiParams = protectFromDpiParams;
                this.splitDelayMs = i9;
                this.sendDoNotTrackSignals = z15;
                this.hideSearchQuery = z16;
            }

            /* JADX INFO: renamed from: a, reason: from getter */
            public final boolean getBlockLocation() {
                return this.blockLocation;
            }

            /* JADX INFO: renamed from: b, reason: from getter */
            public final boolean getBlockPushApi() {
                return this.blockPushApi;
            }

            /* JADX INFO: renamed from: c, reason: from getter */
            public final boolean getBlockWebRtc() {
                return this.blockWebRtc;
            }

            /* JADX INFO: renamed from: d, reason: from getter */
            public final CustomIPAddressParams getCustomIPAddressParams() {
                return this.customIPAddressParams;
            }

            /* JADX INFO: renamed from: e, reason: from getter */
            public final CustomRefererParams getCustomRefererParams() {
                return this.customRefererParams;
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof StealthModeParams)) {
                    return false;
                }
                StealthModeParams stealthModeParams = (StealthModeParams) other;
                return Intrinsics.m19854a(this.firstPartyCookieParams, stealthModeParams.firstPartyCookieParams) && Intrinsics.m19854a(this.thirdPartyCookieParams, stealthModeParams.thirdPartyCookieParams) && Intrinsics.m19854a(this.customUserAgentParams, stealthModeParams.customUserAgentParams) && Intrinsics.m19854a(this.customIPAddressParams, stealthModeParams.customIPAddressParams) && Intrinsics.m19854a(this.customRefererParams, stealthModeParams.customRefererParams) && this.blockLocation == stealthModeParams.blockLocation && this.blockPushApi == stealthModeParams.blockPushApi && this.blockWebRtc == stealthModeParams.blockWebRtc && this.disableThirdPartyRequestsAuthorization == stealthModeParams.disableThirdPartyRequestsAuthorization && this.disableCacheForThirdPartyRequests == stealthModeParams.disableCacheForThirdPartyRequests && this.removeXClientDataHeader == stealthModeParams.removeXClientDataHeader && Intrinsics.m19854a(this.protectFromDpiParams, stealthModeParams.protectFromDpiParams) && this.splitDelayMs == stealthModeParams.splitDelayMs && this.sendDoNotTrackSignals == stealthModeParams.sendDoNotTrackSignals && this.hideSearchQuery == stealthModeParams.hideSearchQuery;
            }

            /* JADX INFO: renamed from: f, reason: from getter */
            public final CustomUserAgentParams getCustomUserAgentParams() {
                return this.customUserAgentParams;
            }

            /* JADX INFO: renamed from: g, reason: from getter */
            public final boolean getDisableCacheForThirdPartyRequests() {
                return this.disableCacheForThirdPartyRequests;
            }

            /* JADX INFO: renamed from: h, reason: from getter */
            public final boolean getDisableThirdPartyRequestsAuthorization() {
                return this.disableThirdPartyRequestsAuthorization;
            }

            public int hashCode() {
                return (((((((((((((((((((((((((((this.firstPartyCookieParams.hashCode() * 31) + this.thirdPartyCookieParams.hashCode()) * 31) + this.customUserAgentParams.hashCode()) * 31) + this.customIPAddressParams.hashCode()) * 31) + this.customRefererParams.hashCode()) * 31) + Boolean.hashCode(this.blockLocation)) * 31) + Boolean.hashCode(this.blockPushApi)) * 31) + Boolean.hashCode(this.blockWebRtc)) * 31) + Boolean.hashCode(this.disableThirdPartyRequestsAuthorization)) * 31) + Boolean.hashCode(this.disableCacheForThirdPartyRequests)) * 31) + Boolean.hashCode(this.removeXClientDataHeader)) * 31) + this.protectFromDpiParams.hashCode()) * 31) + Integer.hashCode(this.splitDelayMs)) * 31) + Boolean.hashCode(this.sendDoNotTrackSignals)) * 31) + Boolean.hashCode(this.hideSearchQuery);
            }

            /* JADX INFO: renamed from: i, reason: from getter */
            public final FirstPartyCookieParams getFirstPartyCookieParams() {
                return this.firstPartyCookieParams;
            }

            /* JADX INFO: renamed from: j, reason: from getter */
            public final boolean getHideSearchQuery() {
                return this.hideSearchQuery;
            }

            /* JADX INFO: renamed from: k, reason: from getter */
            public final ProtectAgainstDPIParams getProtectFromDpiParams() {
                return this.protectFromDpiParams;
            }

            /* JADX INFO: renamed from: l, reason: from getter */
            public final boolean getRemoveXClientDataHeader() {
                return this.removeXClientDataHeader;
            }

            /* JADX INFO: renamed from: m, reason: from getter */
            public final boolean getSendDoNotTrackSignals() {
                return this.sendDoNotTrackSignals;
            }

            /* JADX INFO: renamed from: n, reason: from getter */
            public final int getSplitDelayMs() {
                return this.splitDelayMs;
            }

            /* JADX INFO: renamed from: o, reason: from getter */
            public final ThirdPartyCookieParams getThirdPartyCookieParams() {
                return this.thirdPartyCookieParams;
            }

            public String toString() {
                return "StealthModeParams(firstPartyCookieParams=" + this.firstPartyCookieParams + ", thirdPartyCookieParams=" + this.thirdPartyCookieParams + ", customUserAgentParams=" + this.customUserAgentParams + ", customIPAddressParams=" + this.customIPAddressParams + ", customRefererParams=" + this.customRefererParams + ", blockLocation=" + this.blockLocation + ", blockPushApi=" + this.blockPushApi + ", blockWebRtc=" + this.blockWebRtc + ", disableThirdPartyRequestsAuthorization=" + this.disableThirdPartyRequestsAuthorization + ", disableCacheForThirdPartyRequests=" + this.disableCacheForThirdPartyRequests + ", removeXClientDataHeader=" + this.removeXClientDataHeader + ", protectFromDpiParams=" + this.protectFromDpiParams + ", splitDelayMs=" + this.splitDelayMs + ", sendDoNotTrackSignals=" + this.sendDoNotTrackSignals + ", hideSearchQuery=" + this.hideSearchQuery + ")";
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.management.filtering.a$c$g, reason: from toString */
        /* JADX INFO: compiled from: FilteringManager.kt */
        @Metadata(m19801d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\r\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000e\u001a\u00020\u00022\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\f¨\u0006\u0015"}, m19802d2 = {"Lcom/adguard/android/management/filtering/a$c$g;", "", "", "selfDestructingThirdPartyCookie", "", "thirdPartyCookieValue", "<init>", "(ZI)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Z", "()Z", "b", "I", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
        public static final /* data */ class ThirdPartyCookieParams {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
            public final boolean selfDestructingThirdPartyCookie;

            /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
            public final int thirdPartyCookieValue;

            public ThirdPartyCookieParams(boolean z9, int i9) {
                this.selfDestructingThirdPartyCookie = z9;
                this.thirdPartyCookieValue = i9;
            }

            /* JADX INFO: renamed from: a, reason: from getter */
            public final boolean getSelfDestructingThirdPartyCookie() {
                return this.selfDestructingThirdPartyCookie;
            }

            /* JADX INFO: renamed from: b, reason: from getter */
            public final int getThirdPartyCookieValue() {
                return this.thirdPartyCookieValue;
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof ThirdPartyCookieParams)) {
                    return false;
                }
                ThirdPartyCookieParams thirdPartyCookieParams = (ThirdPartyCookieParams) other;
                return this.selfDestructingThirdPartyCookie == thirdPartyCookieParams.selfDestructingThirdPartyCookie && this.thirdPartyCookieValue == thirdPartyCookieParams.thirdPartyCookieValue;
            }

            public int hashCode() {
                return (Boolean.hashCode(this.selfDestructingThirdPartyCookie) * 31) + Integer.hashCode(this.thirdPartyCookieValue);
            }

            public String toString() {
                return "ThirdPartyCookieParams(selfDestructingThirdPartyCookie=" + this.selfDestructingThirdPartyCookie + ", thirdPartyCookieValue=" + this.thirdPartyCookieValue + ")";
            }
        }

        public ParamsForProtection(FilteringQuality filteringQuality, boolean z9, boolean z10, StealthModeParams stealthModeParams, RulesSnapshot rulesSnapshot) {
            Intrinsics.m19859f(filteringQuality, "filteringQuality");
            Intrinsics.m19859f(rulesSnapshot, "rulesSnapshot");
            this.filteringQuality = filteringQuality;
            this.browsingSecurityEnabled = z9;
            this.writeHar = z10;
            this.stealthModeParams = stealthModeParams;
            this.rulesSnapshot = rulesSnapshot;
            this.availableRules = Maps2.m21986h();
        }

        /* JADX INFO: renamed from: a */
        public final Map<FilterWithMeta, String> m10507a() {
            return this.availableRules;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final boolean getBrowsingSecurityEnabled() {
            return this.browsingSecurityEnabled;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final FilteringQuality getFilteringQuality() {
            return this.filteringQuality;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final RulesSnapshot getRulesSnapshot() {
            return this.rulesSnapshot;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final StealthModeParams getStealthModeParams() {
            return this.stealthModeParams;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ParamsForProtection)) {
                return false;
            }
            ParamsForProtection paramsForProtection = (ParamsForProtection) other;
            return this.filteringQuality == paramsForProtection.filteringQuality && this.browsingSecurityEnabled == paramsForProtection.browsingSecurityEnabled && this.writeHar == paramsForProtection.writeHar && Intrinsics.m19854a(this.stealthModeParams, paramsForProtection.stealthModeParams) && Intrinsics.m19854a(this.rulesSnapshot, paramsForProtection.rulesSnapshot);
        }

        /* JADX INFO: renamed from: f, reason: from getter */
        public final boolean getWriteHar() {
            return this.writeHar;
        }

        /* JADX INFO: renamed from: g */
        public final void m10513g(Map<FilterWithMeta, String> map) {
            Intrinsics.m19859f(map, "<set-?>");
            this.availableRules = map;
        }

        public int hashCode() {
            int iHashCode = ((((this.filteringQuality.hashCode() * 31) + Boolean.hashCode(this.browsingSecurityEnabled)) * 31) + Boolean.hashCode(this.writeHar)) * 31;
            StealthModeParams stealthModeParams = this.stealthModeParams;
            return ((iHashCode + (stealthModeParams == null ? 0 : stealthModeParams.hashCode())) * 31) + this.rulesSnapshot.hashCode();
        }

        public String toString() {
            return "ParamsForProtection(filteringQuality=" + this.filteringQuality + ", browsingSecurityEnabled=" + this.browsingSecurityEnabled + ", writeHar=" + this.writeHar + ", stealthModeParams=" + this.stealthModeParams + ", rulesSnapshot=" + this.rulesSnapshot + ")";
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.management.filtering.a$d, reason: from toString */
    /* JADX INFO: compiled from: FilteringManager.kt */
    @Metadata(m19801d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0014\b\u0086\b\u0018\u00002\u00020\u0001B5\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0005\u0012\u0006\u0010\n\u001a\u00020\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0013\u001a\u00020\u00052\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u000eR\u0017\u0010\t\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u0019\u001a\u0004\b \u0010\u001bR\u0017\u0010\n\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b!\u0010\u001d\u001a\u0004\b\"\u0010\u000e¨\u0006#"}, m19802d2 = {"Lcom/adguard/android/management/filtering/a$d;", "", "", "Lh1/d;", "filters", "", "userFiltersEnabled", "", "userRules", "allowListEnabled", "allowListRules", "<init>", "(Ljava/util/Set;ZLjava/lang/String;ZLjava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/util/Set;", "()Ljava/util/Set;", "b", "Z", "getUserFiltersEnabled", "()Z", "c", "Ljava/lang/String;", "getUserRules", DateTokenConverter.CONVERTER_KEY, "getAllowListEnabled", "e", "getAllowListRules", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final /* data */ class RulesSnapshot {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final Set<FilterWithMeta> filters;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final boolean userFiltersEnabled;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        public final String userRules;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
        public final boolean allowListEnabled;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
        public final String allowListRules;

        /* JADX WARN: Multi-variable type inference failed */
        public RulesSnapshot(Set<? extends FilterWithMeta> filters, boolean z9, String userRules, boolean z10, String allowListRules) {
            Intrinsics.m19859f(filters, "filters");
            Intrinsics.m19859f(userRules, "userRules");
            Intrinsics.m19859f(allowListRules, "allowListRules");
            this.filters = filters;
            this.userFiltersEnabled = z9;
            this.userRules = userRules;
            this.allowListEnabled = z10;
            this.allowListRules = allowListRules;
        }

        /* JADX INFO: renamed from: a */
        public final Set<FilterWithMeta> m10545a() {
            return this.filters;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof RulesSnapshot)) {
                return false;
            }
            RulesSnapshot rulesSnapshot = (RulesSnapshot) other;
            return Intrinsics.m19854a(this.filters, rulesSnapshot.filters) && this.userFiltersEnabled == rulesSnapshot.userFiltersEnabled && Intrinsics.m19854a(this.userRules, rulesSnapshot.userRules) && this.allowListEnabled == rulesSnapshot.allowListEnabled && Intrinsics.m19854a(this.allowListRules, rulesSnapshot.allowListRules);
        }

        public int hashCode() {
            return (((((((this.filters.hashCode() * 31) + Boolean.hashCode(this.userFiltersEnabled)) * 31) + this.userRules.hashCode()) * 31) + Boolean.hashCode(this.allowListEnabled)) * 31) + this.allowListRules.hashCode();
        }

        public String toString() {
            return "RulesSnapshot(filters=" + this.filters + ", userFiltersEnabled=" + this.userFiltersEnabled + ", userRules=" + this.userRules + ", allowListEnabled=" + this.allowListEnabled + ", allowListRules=" + this.allowListRules + ")";
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.management.filtering.a$e */
    /* JADX INFO: compiled from: FilteringManager.kt */
    @Metadata(m19801d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004\u0082\u0001\u0003\u0005\u0006\u0007¨\u0006\b"}, m19802d2 = {"Lcom/adguard/android/management/filtering/a$e;", "", "a", "b", "c", "Lcom/adguard/android/management/filtering/a$e$a;", "Lcom/adguard/android/management/filtering/a$e$b;", "Lcom/adguard/android/management/filtering/a$e$c;", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public interface e {

        /* JADX INFO: renamed from: com.adguard.android.management.filtering.a$e$a */
        /* JADX INFO: compiled from: FilteringManager.kt */
        @Metadata(m19801d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m19802d2 = {"Lcom/adguard/android/management/filtering/a$e$a;", "Lcom/adguard/android/management/filtering/a$e;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
        public static final /* data */ class a implements e {

            /* JADX INFO: renamed from: a */
            public static final a f9279a = new a();

            public boolean equals(Object other) {
                return this == other || (other instanceof a);
            }

            public int hashCode() {
                return -1994337237;
            }

            public String toString() {
                return "Failure";
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.management.filtering.a$e$b, reason: from toString */
        /* JADX INFO: compiled from: FilteringManager.kt */
        @Metadata(m19801d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, m19802d2 = {"Lcom/adguard/android/management/filtering/a$e$b;", "Lcom/adguard/android/management/filtering/a$e;", "", "millis", "<init>", "(J)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "J", "()J", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
        public static final /* data */ class Success implements e {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
            public final long millis;

            public Success(long j9) {
                this.millis = j9;
            }

            /* JADX INFO: renamed from: a, reason: from getter */
            public final long getMillis() {
                return this.millis;
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Success) && this.millis == ((Success) other).millis;
            }

            public int hashCode() {
                return Long.hashCode(this.millis);
            }

            public String toString() {
                return "Success(millis=" + this.millis + ")";
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.management.filtering.a$e$c, reason: from toString */
        /* JADX INFO: compiled from: FilteringManager.kt */
        @Metadata(m19801d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, m19802d2 = {"Lcom/adguard/android/management/filtering/a$e$c;", "Lcom/adguard/android/management/filtering/a$e;", "", "millis", "<init>", "(J)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "J", "()J", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
        public static final /* data */ class UpToDate implements e {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
            public final long millis;

            public UpToDate(long j9) {
                this.millis = j9;
            }

            /* JADX INFO: renamed from: a, reason: from getter */
            public final long getMillis() {
                return this.millis;
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof UpToDate) && this.millis == ((UpToDate) other).millis;
            }

            public int hashCode() {
                return Long.hashCode(this.millis);
            }

            public String toString() {
                return "UpToDate(millis=" + this.millis + ")";
            }
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.management.filtering.a$f */
    /* JADX INFO: compiled from: FilteringManager.kt */
    @Metadata(m19801d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005¨\u0006\u0006"}, m19802d2 = {"Lcom/adguard/android/management/filtering/a$f;", "", "a", "b", "Lcom/adguard/android/management/filtering/a$f$a;", "Lcom/adguard/android/management/filtering/a$f$b;", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public interface f {

        /* JADX INFO: renamed from: com.adguard.android.management.filtering.a$f$a, reason: from toString */
        /* JADX INFO: compiled from: FilteringManager.kt */
        @Metadata(m19801d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014¨\u0006\u0015"}, m19802d2 = {"Lcom/adguard/android/management/filtering/a$f$a;", "LP2/d$a;", "Lcom/adguard/android/management/filtering/a$f;", "Lcom/adguard/android/management/filtering/a$e;", "safebrowsingDBUpdate", "<init>", "(Lcom/adguard/android/management/filtering/a$e;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lcom/adguard/android/management/filtering/a$e;", "()Lcom/adguard/android/management/filtering/a$e;", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
        public static final /* data */ class Finished implements UpdateState.a, f {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
            public final e safebrowsingDBUpdate;

            public Finished(e safebrowsingDBUpdate) {
                Intrinsics.m19859f(safebrowsingDBUpdate, "safebrowsingDBUpdate");
                this.safebrowsingDBUpdate = safebrowsingDBUpdate;
            }

            /* JADX INFO: renamed from: a, reason: from getter */
            public final e getSafebrowsingDBUpdate() {
                return this.safebrowsingDBUpdate;
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Finished) && Intrinsics.m19854a(this.safebrowsingDBUpdate, ((Finished) other).safebrowsingDBUpdate);
            }

            public int hashCode() {
                return this.safebrowsingDBUpdate.hashCode();
            }

            public String toString() {
                return "Finished(safebrowsingDBUpdate=" + this.safebrowsingDBUpdate + ")";
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.management.filtering.a$f$b */
        /* JADX INFO: compiled from: FilteringManager.kt */
        @Metadata(m19801d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u00012\u00020\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m19802d2 = {"Lcom/adguard/android/management/filtering/a$f$b;", "", "Lcom/adguard/android/management/filtering/a$f;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
        public static final /* data */ class b implements UpdateState, f {

            /* JADX INFO: renamed from: a */
            public static final b f9283a = new b();

            public boolean equals(Object other) {
                return this == other || (other instanceof b);
            }

            public int hashCode() {
                return 210000864;
            }

            public String toString() {
                return "InProgress";
            }
        }
    }

    /* JADX INFO: renamed from: C1 */
    void mo10472C1(String str);

    /* JADX INFO: renamed from: D */
    void mo10473D(String rule);

    /* JADX INFO: renamed from: E */
    boolean mo10474E();

    /* JADX INFO: renamed from: F0 */
    void mo10475F0(boolean z9);

    /* JADX INFO: renamed from: H */
    void mo10476H(String rule);

    /* JADX INFO: renamed from: K0 */
    void mo10477K0(boolean z9);

    /* JADX INFO: renamed from: L0 */
    Future<?> mo10478L0(int uid, boolean filterTraffic);

    /* JADX INFO: renamed from: N */
    void mo10479N(String str);

    /* JADX INFO: renamed from: N0 */
    void mo10480N0(boolean z9);

    /* JADX INFO: renamed from: Q1 */
    void mo10481Q1(boolean z9);

    /* JADX INFO: renamed from: U */
    void mo10482U(boolean z9);

    /* JADX INFO: renamed from: U0 */
    List<Integer> mo10483U0();

    /* JADX INFO: renamed from: a */
    List<String> mo10484a();

    /* JADX INFO: renamed from: b */
    ParamsForProtection mo10485b(boolean fullFunctionalityAvailable);

    /* JADX INFO: renamed from: b0 */
    boolean mo10486b0();

    /* JADX INFO: renamed from: c */
    List<String> mo10487c();

    /* JADX INFO: renamed from: d */
    boolean mo10488d();

    /* JADX INFO: renamed from: g */
    boolean mo10489g();

    /* JADX INFO: renamed from: g0 */
    long mo10490g0();

    /* JADX INFO: renamed from: h1 */
    Map<Integer, FilteringPermissionsBundle> mo10491h1();

    /* JADX INFO: renamed from: j0 */
    void mo10492j0(String rule);

    /* JADX INFO: renamed from: j1 */
    void mo10493j1(FilterWithMeta filterWithMeta, boolean enabled);

    /* JADX INFO: renamed from: m0 */
    boolean mo10494m0();

    /* JADX INFO: renamed from: p1 */
    boolean mo10495p1();

    /* JADX INFO: renamed from: r0 */
    String mo10496r0();

    /* JADX INFO: renamed from: t */
    void mo10497t(String rule);

    /* JADX INFO: renamed from: u */
    boolean mo10498u();

    /* JADX INFO: renamed from: u0 */
    FilterWithMeta mo10499u0(int id);

    /* JADX INFO: renamed from: v1 */
    String mo10500v1();

    /* JADX INFO: renamed from: w1 */
    void mo10501w1(boolean z9);

    /* JADX INFO: renamed from: y1 */
    ParamsForProtection mo10502y1(boolean fullFunctionalityAvailable);
}
