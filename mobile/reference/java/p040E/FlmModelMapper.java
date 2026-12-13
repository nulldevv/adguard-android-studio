package p040E;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.android.model.filter.FilterGroup;
import com.adguard.flm.protobuf.FilterTag;
import com.adguard.flm.protobuf.FullFilterList;
import com.adguard.flm.protobuf.StoredFilterMetadata;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import p334f7.Iterables2;
import p427o1.DnsFilterMeta;
import p427o1.DnsFilterWithMeta;
import p438p1.Filter2;
import p438p1.FilterMeta;
import p438p1.FilterWithMeta;
import p528x3.StringExtensions3;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: E.e, reason: use source file name */
/* JADX INFO: compiled from: FlmModelMapper.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0011\u0010\u0005\u001a\u00020\u0004*\u00020\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0011\u0010\b\u001a\u00020\u0007*\u00020\u0000¢\u0006\u0004\b\b\u0010\t\u001a\u0011\u0010\u000b\u001a\u00020\n*\u00020\u0000¢\u0006\u0004\b\u000b\u0010\f\u001a\u0011\u0010\u000e\u001a\u00020\r*\u00020\u0000¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u0011\u0010\u0011\u001a\u00020\u0001*\u00020\u0010¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u0011\u0010\u0013\u001a\u00020\u0004*\u00020\u0010¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u0011\u0010\u0015\u001a\u00020\u0007*\u00020\u0010¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u0011\u0010\u0017\u001a\u00020\n*\u00020\u0010¢\u0006\u0004\b\u0017\u0010\u0018\u001a\u0011\u0010\u0019\u001a\u00020\r*\u00020\u0010¢\u0006\u0004\b\u0019\u0010\u001a\u001a\u001d\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00070\u001b*\b\u0012\u0004\u0012\u00020\u00000\u001b¢\u0006\u0004\b\u001c\u0010\u001d\u001a\u001d\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\r0\u001b*\b\u0012\u0004\u0012\u00020\u00000\u001b¢\u0006\u0004\b\u001e\u0010\u001d\u001a!\u0010#\u001a\u0004\u0018\u00010\"2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010!\u001a\u00020\u001fH\u0002¢\u0006\u0004\b#\u0010$\u001a\u0013\u0010'\u001a\u00020&*\u00020%H\u0002¢\u0006\u0004\b'\u0010(¨\u0006)"}, m34209d2 = {"Lcom/adguard/flm/protobuf/StoredFilterMetadata;", "Lp1/a;", "h", "(Lcom/adguard/flm/protobuf/StoredFilterMetadata;)Lp1/a;", "Lp1/b;", "k", "(Lcom/adguard/flm/protobuf/StoredFilterMetadata;)Lp1/b;", "Lp1/d;", "m", "(Lcom/adguard/flm/protobuf/StoredFilterMetadata;)Lp1/d;", "Lo1/a;", "c", "(Lcom/adguard/flm/protobuf/StoredFilterMetadata;)Lo1/a;", "Lo1/b;", "e", "(Lcom/adguard/flm/protobuf/StoredFilterMetadata;)Lo1/b;", "Lcom/adguard/flm/protobuf/FullFilterList;", "g", "(Lcom/adguard/flm/protobuf/FullFilterList;)Lp1/a;", "j", "(Lcom/adguard/flm/protobuf/FullFilterList;)Lp1/b;", "l", "(Lcom/adguard/flm/protobuf/FullFilterList;)Lp1/d;", "b", "(Lcom/adguard/flm/protobuf/FullFilterList;)Lo1/a;", DateTokenConverter.CONVERTER_KEY, "(Lcom/adguard/flm/protobuf/FullFilterList;)Lo1/b;", "", "n", "(Ljava/util/List;)Ljava/util/List;", "f", "", "lastDownloadTime", "timeUpdated", "Ljava/util/Date;", "a", "(JJ)Ljava/util/Date;", "", "Lcom/adguard/android/model/filter/FilterGroup;", IntegerTokenConverter.CONVERTER_KEY, "(I)Lcom/adguard/android/model/filter/FilterGroup;", "base_mobileRelease"}, m34210k = 2, m34211mv = {1, 9, 0})
public final class FlmModelMapper {
    /* JADX INFO: renamed from: a */
    public static final Date m2164a(long j10, long j11) {
        if (j10 <= 0) {
            j10 = j11;
        }
        if (j10 > 0) {
            return new Date(j10 * ((long) 1000));
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public static final DnsFilterMeta m2165b(FullFilterList fullFilterList) {
        Intrinsics3.m34267g(fullFilterList, "<this>");
        return new DnsFilterMeta(fullFilterList.getId(), fullFilterList.getIs_enabled());
    }

    /* JADX INFO: renamed from: c */
    public static final DnsFilterMeta m2166c(StoredFilterMetadata storedFilterMetadata) {
        Intrinsics3.m34267g(storedFilterMetadata, "<this>");
        return new DnsFilterMeta(storedFilterMetadata.getId(), storedFilterMetadata.getIs_enabled());
    }

    /* JADX INFO: renamed from: d */
    public static final DnsFilterWithMeta m2167d(FullFilterList fullFilterList) {
        Intrinsics3.m34267g(fullFilterList, "<this>");
        return new DnsFilterWithMeta(m2170g(fullFilterList), m2165b(fullFilterList));
    }

    /* JADX INFO: renamed from: e */
    public static final DnsFilterWithMeta m2168e(StoredFilterMetadata storedFilterMetadata) {
        Intrinsics3.m34267g(storedFilterMetadata, "<this>");
        return new DnsFilterWithMeta(m2171h(storedFilterMetadata), m2166c(storedFilterMetadata));
    }

    /* JADX INFO: renamed from: f */
    public static final List<DnsFilterWithMeta> m2169f(List<StoredFilterMetadata> list) {
        Intrinsics3.m34267g(list, "<this>");
        ArrayList arrayList = new ArrayList(Iterables2.m28635x(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(m2168e((StoredFilterMetadata) it.next()));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: g */
    public static final Filter2 m2170g(FullFilterList fullFilterList) {
        Intrinsics3.m34267g(fullFilterList, "<this>");
        int id = fullFilterList.getId();
        int display_number = fullFilterList.getDisplay_number();
        String title = fullFilterList.getTitle();
        String description = fullFilterList.getDescription();
        String version = fullFilterList.getVersion();
        FilterGroup filterGroupM2172i = m2172i(fullFilterList.getGroup_id());
        String str = (String) StringExtensions3.m39841e(fullFilterList.getSubscription_url());
        if (str == null) {
            str = (String) StringExtensions3.m39841e(fullFilterList.getDownload_url());
        }
        String str2 = str;
        String homepage = fullFilterList.getHomepage();
        List<FilterTag> tags = fullFilterList.getTags();
        ArrayList arrayList = new ArrayList(Iterables2.m28635x(tags, 10));
        for (FilterTag filterTag : tags) {
            arrayList.add(new p438p1.FilterTag(filterTag.getId(), filterTag.getKeyword()));
        }
        return new Filter2(id, display_number, title, description, version, filterGroupM2172i, str2, homepage, arrayList, m2164a(fullFilterList.getLast_download_time(), fullFilterList.getTime_updated()));
    }

    /* JADX INFO: renamed from: h */
    public static final Filter2 m2171h(StoredFilterMetadata storedFilterMetadata) {
        Intrinsics3.m34267g(storedFilterMetadata, "<this>");
        int id = storedFilterMetadata.getId();
        int display_number = storedFilterMetadata.getDisplay_number();
        String title = storedFilterMetadata.getTitle();
        String description = storedFilterMetadata.getDescription();
        String version = storedFilterMetadata.getVersion();
        FilterGroup filterGroupM2172i = m2172i(storedFilterMetadata.getGroup_id());
        String str = (String) StringExtensions3.m39841e(storedFilterMetadata.getSubscription_url());
        if (str == null) {
            str = (String) StringExtensions3.m39841e(storedFilterMetadata.getDownload_url());
        }
        String str2 = str;
        String homepage = storedFilterMetadata.getHomepage();
        List<FilterTag> tags = storedFilterMetadata.getTags();
        ArrayList arrayList = new ArrayList(Iterables2.m28635x(tags, 10));
        for (FilterTag filterTag : tags) {
            arrayList.add(new p438p1.FilterTag(filterTag.getId(), filterTag.getKeyword()));
        }
        return new Filter2(id, display_number, title, description, version, filterGroupM2172i, str2, homepage, arrayList, m2164a(storedFilterMetadata.getLast_download_time(), storedFilterMetadata.getTime_updated()));
    }

    /* JADX INFO: renamed from: i */
    public static final FilterGroup m2172i(int i10) {
        switch (i10) {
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
                return i10 < 0 ? FilterGroup.Custom : FilterGroup.Other;
        }
    }

    /* JADX INFO: renamed from: j */
    public static final FilterMeta m2173j(FullFilterList fullFilterList) {
        Intrinsics3.m34267g(fullFilterList, "<this>");
        return new FilterMeta(fullFilterList.getId(), fullFilterList.getIs_enabled(), fullFilterList.getIs_trusted());
    }

    /* JADX INFO: renamed from: k */
    public static final FilterMeta m2174k(StoredFilterMetadata storedFilterMetadata) {
        Intrinsics3.m34267g(storedFilterMetadata, "<this>");
        return new FilterMeta(storedFilterMetadata.getId(), storedFilterMetadata.getIs_enabled(), storedFilterMetadata.getIs_trusted());
    }

    /* JADX INFO: renamed from: l */
    public static final FilterWithMeta m2175l(FullFilterList fullFilterList) {
        Intrinsics3.m34267g(fullFilterList, "<this>");
        return new FilterWithMeta(m2170g(fullFilterList), m2173j(fullFilterList));
    }

    /* JADX INFO: renamed from: m */
    public static final FilterWithMeta m2176m(StoredFilterMetadata storedFilterMetadata) {
        Intrinsics3.m34267g(storedFilterMetadata, "<this>");
        return new FilterWithMeta(m2171h(storedFilterMetadata), m2174k(storedFilterMetadata));
    }

    /* JADX INFO: renamed from: n */
    public static final List<FilterWithMeta> m2177n(List<StoredFilterMetadata> list) {
        Intrinsics3.m34267g(list, "<this>");
        ArrayList arrayList = new ArrayList(Iterables2.m28635x(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(m2176m((StoredFilterMetadata) it.next()));
        }
        return arrayList;
    }
}
