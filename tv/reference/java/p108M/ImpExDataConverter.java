package p108M;

import java.util.List;
import p000A.Extension;
import p135P.DnsFilterImpExEntry;
import p144Q.ExtensionImpExEntry;
import p153R.FilterImpExEntry;
import p311g1.DnsFilterWithMeta;
import p321h1.FilterWithMeta;
import p376m6.Tuples;
import p522kotlin.Metadata;

/* JADX INFO: renamed from: M.b, reason: use source file name */
/* JADX INFO: compiled from: ImpExDataConverter.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J;\u0010\b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00040\u00030\u00022\u0018\u0010\u0006\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00030\u0002H&¢\u0006\u0004\b\b\u0010\tJ1\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u00022\u001a\u0010\u000b\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00030\u0002H&¢\u0006\u0004\b\r\u0010\tJ1\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u00022\u001a\u0010\u000f\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00030\u0002H&¢\u0006\u0004\b\u0011\u0010\t¨\u0006\u0012"}, m19802d2 = {"LM/b;", "", "", "Lm6/n;", "LA/a;", "", "namedExtensionList", "LQ/a;", "c", "(Ljava/util/List;)Ljava/util/List;", "Lh1/d;", "filters", "LR/a;", "b", "Lg1/b;", "dnsFilters", "LP/a;", "a", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public interface ImpExDataConverter {
    /* JADX INFO: renamed from: a */
    List<DnsFilterImpExEntry> mo3985a(List<Tuples<DnsFilterWithMeta, String>> dnsFilters);

    /* JADX INFO: renamed from: b */
    List<FilterImpExEntry> mo3986b(List<? extends Tuples<? extends FilterWithMeta, String>> filters);

    /* JADX INFO: renamed from: c */
    List<Tuples<ExtensionImpExEntry, Extension>> mo3987c(List<Tuples<Extension, String>> namedExtensionList);
}
