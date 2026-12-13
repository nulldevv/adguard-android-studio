package p483t2;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import com.adguard.android.management.filtering.FilteringManager;
import com.adguard.android.model.filter.FilterGroup;
import p437p0.LocalizationManager;
import p438p1.Filter2;
import p438p1.FilterWithMeta;
import p449q1.LocalizationInfo;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: t2.a, reason: use source file name */
/* JADX INFO: compiled from: FilterExtensions.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a\u0019\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0019\u0010\b\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\t\u001a!\u0010\r\u001a\u00020\u000b*\u00020\n2\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000e\u001a/\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u000b¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m34209d2 = {"Lp0/a;", "Lp1/d;", "filterWithMeta", "", DateTokenConverter.CONVERTER_KEY, "(Lp0/a;Lp1/d;)Ljava/lang/String;", "Lp1/a;", "filter", "c", "(Lp0/a;Lp1/a;)Ljava/lang/String;", "Lcom/adguard/android/management/filtering/a;", "", "enabled", "b", "(Lcom/adguard/android/management/filtering/a;Lp1/d;Z)Z", "Lcom/adguard/android/model/filter/FilterGroup;", "group", "annoyancesBlockingEnabled", "consentAlreadyReceived", "a", "(ZLcom/adguard/android/model/filter/FilterGroup;ZZ)Z", "base_mobileRelease"}, m34210k = 2, m34211mv = {1, 9, 0})
public final class FilterExtensions {
    /* JADX INFO: renamed from: a */
    public static final boolean m38035a(boolean z9, FilterGroup filterGroup, boolean z10, boolean z11) {
        return z9 && filterGroup == FilterGroup.Annoyances && z10 && !z11;
    }

    /* JADX INFO: renamed from: b */
    public static final boolean m38036b(FilteringManager filteringManager, FilterWithMeta filterWithMeta, boolean z9) {
        Intrinsics3.m34267g(filteringManager, "<this>");
        Intrinsics3.m34267g(filterWithMeta, "filterWithMeta");
        return m38035a(z9, filterWithMeta.getFilter().getGroup(), filteringManager.mo16583u(), filteringManager.mo16568p7().contains(Integer.valueOf(filterWithMeta.m37226b())));
    }

    /* JADX INFO: renamed from: c */
    public static final String m38037c(LocalizationManager localizationManager, Filter2 filter) {
        String name;
        Intrinsics3.m34267g(localizationManager, "<this>");
        Intrinsics3.m34267g(filter, "filter");
        LocalizationInfo localizationInfoMo37175P0 = localizationManager.mo37175P0(filter.getId());
        return (localizationInfoMo37175P0 == null || (name = localizationInfoMo37175P0.getName()) == null) ? filter.getCh.qos.logback.core.joran.action.Action.NAME_ATTRIBUTE java.lang.String() : name;
    }

    /* JADX INFO: renamed from: d */
    public static final String m38038d(LocalizationManager localizationManager, FilterWithMeta filterWithMeta) {
        Intrinsics3.m34267g(localizationManager, "<this>");
        Intrinsics3.m34267g(filterWithMeta, "filterWithMeta");
        return m38037c(localizationManager, filterWithMeta.getFilter());
    }
}
