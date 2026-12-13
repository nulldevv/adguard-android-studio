package p160Q;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import java.util.List;
import p020C.Extension;
import p190T.DnsFilterImpExEntry;
import p200U.ExtensionImpExEntry;
import p210V.FilterImpExEntry;
import p323e7.Tuples;
import p427o1.DnsFilterWithMeta;
import p438p1.FilterWithMeta;
import p546z1.ExtensionInfo;
import p568kotlin.Metadata;

/* JADX INFO: renamed from: Q.b, reason: use source file name */
/* JADX INFO: compiled from: ImpExDataConverter.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J;\u0010\b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00040\u00030\u00022\u0018\u0010\u0006\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00030\u0002H&¢\u0006\u0004\b\b\u0010\tJ)\u0010\u000e\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u0005H&¢\u0006\u0004\b\u000e\u0010\u000fJ1\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00022\u001a\u0010\u0011\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00030\u0002H&¢\u0006\u0004\b\u0013\u0010\tJ1\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u00022\u001a\u0010\u0015\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00030\u0002H&¢\u0006\u0004\b\u0017\u0010\t¨\u0006\u0018"}, m34209d2 = {"LQ/b;", "", "", "Le7/n;", "LC/a;", "", "namedExtensionList", "LU/a;", DateTokenConverter.CONVERTER_KEY, "(Ljava/util/List;)Ljava/util/List;", "Lz1/g;", "info", "sourceContent", "metaContent", "b", "(Lz1/g;Ljava/lang/String;Ljava/lang/String;)LC/a;", "Lp1/d;", "filters", "LV/a;", "c", "Lo1/b;", "dnsFilters", "LT/a;", "a", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public interface ImpExDataConverter {
    /* JADX INFO: renamed from: a */
    List<DnsFilterImpExEntry> mo10109a(List<Tuples<DnsFilterWithMeta, String>> dnsFilters);

    /* JADX INFO: renamed from: b */
    Extension mo10110b(ExtensionInfo info, String sourceContent, String metaContent);

    /* JADX INFO: renamed from: c */
    List<FilterImpExEntry> mo10111c(List<? extends Tuples<? extends FilterWithMeta, String>> filters);

    /* JADX INFO: renamed from: d */
    List<Tuples<ExtensionImpExEntry, Extension>> mo10112d(List<Tuples<Extension, String>> namedExtensionList);
}
