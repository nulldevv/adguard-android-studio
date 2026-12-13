package p030D;

import com.adguard.android.model.filter.FilterGroup;
import p568kotlin.Metadata;

/* JADX INFO: renamed from: D.e, reason: use source file name */
/* JADX INFO: compiled from: FilteringDataResolverImpl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u0006B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0006\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m34209d2 = {"LD/e;", "LD/d;", "<init>", "()V", "Lcom/adguard/android/model/filter/FilterGroup;", "group", "a", "(Lcom/adguard/android/model/filter/FilterGroup;)Lcom/adguard/android/model/filter/FilterGroup;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class FilteringDataResolverImpl implements FilteringDataResolver {

    /* JADX INFO: renamed from: D.e$a */
    /* JADX INFO: compiled from: FilteringDataResolverImpl.kt */
    @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\n"}, m34209d2 = {"LD/e$a;", "", "<init>", "()V", "Lcom/adguard/android/model/filter/FilterGroup;", "b", "Lcom/adguard/android/model/filter/FilterGroup;", "a", "()Lcom/adguard/android/model/filter/FilterGroup;", "UNDECODABLE_FILTER_GROUP", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class a {

        /* JADX INFO: renamed from: a */
        public static final a f911a = new a();

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public static final FilterGroup UNDECODABLE_FILTER_GROUP = FilterGroup.Custom;

        /* JADX INFO: renamed from: a */
        public final FilterGroup m1502a() {
            return UNDECODABLE_FILTER_GROUP;
        }
    }

    @Override // p030D.FilteringDataResolver
    /* JADX INFO: renamed from: a */
    public FilterGroup mo1501a(FilterGroup group) {
        return group == null ? a.f911a.m1502a() : group;
    }
}
