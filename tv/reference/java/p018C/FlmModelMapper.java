package p018C;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.android.model.filter.FilterGroup;
import com.adguard.flm.protobuf.FilterTag;
import com.adguard.flm.protobuf.StoredFilterMetadata;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import p003A2.StringExtensions;
import p311g1.DnsFilterMeta;
import p311g1.DnsFilterWithMeta;
import p321h1.Filter2;
import p321h1.FilterMeta;
import p321h1.FilterWithMeta;
import p386n6.Iterables2;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: C.e, reason: use source file name */
/* JADX INFO: compiled from: FlmModelMapper.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0011\u0010\u0005\u001a\u00020\u0004*\u00020\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0011\u0010\b\u001a\u00020\u0007*\u00020\u0000¢\u0006\u0004\b\b\u0010\t\u001a\u0011\u0010\u000b\u001a\u00020\n*\u00020\u0000¢\u0006\u0004\b\u000b\u0010\f\u001a\u0011\u0010\u000e\u001a\u00020\r*\u00020\u0000¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u001d\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00070\u0010*\b\u0012\u0004\u0012\u00020\u00000\u0010¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u001d\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\r0\u0010*\b\u0012\u0004\u0012\u00020\u00000\u0010¢\u0006\u0004\b\u0013\u0010\u0012\u001a!\u0010\u0018\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0018\u0010\u0019\u001a\u0013\u0010\u001c\u001a\u00020\u001b*\u00020\u001aH\u0002¢\u0006\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, m19802d2 = {"Lcom/adguard/flm/protobuf/StoredFilterMetadata;", "Lh1/a;", "e", "(Lcom/adguard/flm/protobuf/StoredFilterMetadata;)Lh1/a;", "Lh1/b;", "g", "(Lcom/adguard/flm/protobuf/StoredFilterMetadata;)Lh1/b;", "Lh1/d;", "h", "(Lcom/adguard/flm/protobuf/StoredFilterMetadata;)Lh1/d;", "Lg1/a;", "b", "(Lcom/adguard/flm/protobuf/StoredFilterMetadata;)Lg1/a;", "Lg1/b;", "c", "(Lcom/adguard/flm/protobuf/StoredFilterMetadata;)Lg1/b;", "", IntegerTokenConverter.CONVERTER_KEY, "(Ljava/util/List;)Ljava/util/List;", DateTokenConverter.CONVERTER_KEY, "", "lastDownloadTime", "timeUpdated", "Ljava/util/Date;", "a", "(JJ)Ljava/util/Date;", "", "Lcom/adguard/android/model/filter/FilterGroup;", "f", "(I)Lcom/adguard/android/model/filter/FilterGroup;", "base_tvRelease"}, m19803k = 2, m19804mv = {1, 9, 0})
public final class FlmModelMapper {
    /* JADX INFO: renamed from: a */
    public static final Date m464a(long j9, long j10) {
        if (j9 <= 0) {
            j9 = j10;
        }
        if (j9 > 0) {
            return new Date(j9 * ((long) 1000));
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public static final DnsFilterMeta m465b(StoredFilterMetadata storedFilterMetadata) {
        Intrinsics.m19859f(storedFilterMetadata, "<this>");
        return new DnsFilterMeta(storedFilterMetadata.getId(), storedFilterMetadata.getIs_enabled());
    }

    /* JADX INFO: renamed from: c */
    public static final DnsFilterWithMeta m466c(StoredFilterMetadata storedFilterMetadata) {
        Intrinsics.m19859f(storedFilterMetadata, "<this>");
        return new DnsFilterWithMeta(m468e(storedFilterMetadata), m465b(storedFilterMetadata));
    }

    /* JADX INFO: renamed from: d */
    public static final List<DnsFilterWithMeta> m467d(List<StoredFilterMetadata> list) {
        Intrinsics.m19859f(list, "<this>");
        ArrayList arrayList = new ArrayList(Iterables2.m22336x(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(m466c((StoredFilterMetadata) it.next()));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: e */
    public static final Filter2 m468e(StoredFilterMetadata storedFilterMetadata) {
        Intrinsics.m19859f(storedFilterMetadata, "<this>");
        int id = storedFilterMetadata.getId();
        int display_number = storedFilterMetadata.getDisplay_number();
        String title = storedFilterMetadata.getTitle();
        String description = storedFilterMetadata.getDescription();
        String version = storedFilterMetadata.getVersion();
        FilterGroup filterGroupM469f = m469f(storedFilterMetadata.getGroup_id());
        String str = (String) StringExtensions.m110e(storedFilterMetadata.getSubscription_url());
        if (str == null) {
            str = (String) StringExtensions.m110e(storedFilterMetadata.getDownload_url());
        }
        String str2 = str;
        String homepage = storedFilterMetadata.getHomepage();
        List<FilterTag> tags = storedFilterMetadata.getTags();
        ArrayList arrayList = new ArrayList(Iterables2.m22336x(tags, 10));
        for (FilterTag filterTag : tags) {
            arrayList.add(new p321h1.FilterTag(filterTag.getId(), filterTag.getKeyword()));
        }
        return new Filter2(id, display_number, title, description, version, filterGroupM469f, str2, homepage, arrayList, m464a(storedFilterMetadata.getLast_download_time(), storedFilterMetadata.getTime_updated()));
    }

    /* JADX INFO: renamed from: f */
    public static final FilterGroup m469f(int i9) {
        switch (i9) {
            case 1:
                return FilterGroup.Ads;
            case 2:
                return FilterGroup.Privacy;
            case 3:
                return FilterGroup.Social;
            case 4:
                return FilterGroup.Annoyances;
            case 5:
                return FilterGroup.Security;
            case 6:
                return FilterGroup.Other;
            case 7:
                return FilterGroup.Language;
            default:
                return i9 < 0 ? FilterGroup.Custom : FilterGroup.Other;
        }
    }

    /* JADX INFO: renamed from: g */
    public static final FilterMeta m470g(StoredFilterMetadata storedFilterMetadata) {
        Intrinsics.m19859f(storedFilterMetadata, "<this>");
        return new FilterMeta(storedFilterMetadata.getId(), storedFilterMetadata.getIs_enabled(), storedFilterMetadata.getIs_trusted());
    }

    /* JADX INFO: renamed from: h */
    public static final FilterWithMeta m471h(StoredFilterMetadata storedFilterMetadata) {
        Intrinsics.m19859f(storedFilterMetadata, "<this>");
        return new FilterWithMeta(m468e(storedFilterMetadata), m470g(storedFilterMetadata));
    }

    /* JADX INFO: renamed from: i */
    public static final List<FilterWithMeta> m472i(List<StoredFilterMetadata> list) {
        Intrinsics.m19859f(list, "<this>");
        ArrayList arrayList = new ArrayList(Iterables2.m22336x(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(m471h((StoredFilterMetadata) it.next()));
        }
        return arrayList;
    }
}
