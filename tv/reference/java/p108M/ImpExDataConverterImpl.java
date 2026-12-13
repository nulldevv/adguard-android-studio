package p108M;

import com.adguard.android.model.filter.FilterGroup;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p000A.Extension;
import p135P.DnsFilterImpExEntry;
import p135P.DnsFilterMetaImpExEntry;
import p144Q.ExtensionImpExEntry;
import p144Q.ExtensionMetaImpExEntry;
import p153R.FilterImpExEntry;
import p153R.FilterMetaImpExEntry;
import p238a3.JsonSerializer2;
import p311g1.DnsFilterWithMeta;
import p321h1.FilterWithMeta;
import p376m6.Tuples;
import p376m6.Tuples3;
import p386n6.Iterables2;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: M.c, reason: use source file name */
/* JADX INFO: compiled from: ImpExDataConverterImpl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J;\u0010\f\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\b0\u00070\u00062\u0018\u0010\n\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u00070\u0006H\u0016¢\u0006\u0004\b\f\u0010\rJ1\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u00062\u001a\u0010\u000f\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u000e\u0012\u0006\u0012\u0004\u0018\u00010\t0\u00070\u0006H\u0016¢\u0006\u0004\b\u0011\u0010\rJ1\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u00062\u001a\u0010\u0013\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0012\u0012\u0006\u0012\u0004\u0018\u00010\t0\u00070\u0006H\u0016¢\u0006\u0004\b\u0015\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m19802d2 = {"LM/c;", "LM/b;", "La3/c;", "jsonSerializer", "<init>", "(La3/c;)V", "", "Lm6/n;", "LA/a;", "", "namedExtensionList", "LQ/a;", "c", "(Ljava/util/List;)Ljava/util/List;", "Lh1/d;", "filters", "LR/a;", "b", "Lg1/b;", "dnsFilters", "LP/a;", "a", "La3/c;", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class ImpExDataConverterImpl implements ImpExDataConverter {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final JsonSerializer2 jsonSerializer;

    public ImpExDataConverterImpl(JsonSerializer2 jsonSerializer) {
        Intrinsics.m19859f(jsonSerializer, "jsonSerializer");
        this.jsonSerializer = jsonSerializer;
    }

    @Override // p108M.ImpExDataConverter
    /* JADX INFO: renamed from: a */
    public List<DnsFilterImpExEntry> mo3985a(List<Tuples<DnsFilterWithMeta, String>> dnsFilters) {
        Intrinsics.m19859f(dnsFilters, "dnsFilters");
        ArrayList arrayList = new ArrayList(Iterables2.m22336x(dnsFilters, 10));
        for (Iterator it = dnsFilters.iterator(); it.hasNext(); it = it) {
            DnsFilterWithMeta dnsFilterWithMeta = (DnsFilterWithMeta) ((Tuples) it.next()).m21608a();
            int id = dnsFilterWithMeta.getFilter().getId();
            int displayOrder = dnsFilterWithMeta.getFilter().getDisplayOrder();
            String str = dnsFilterWithMeta.getFilter().getCh.qos.logback.core.joran.action.Action.NAME_ATTRIBUTE java.lang.String();
            String description = dnsFilterWithMeta.getFilter().getDescription();
            String version = dnsFilterWithMeta.getFilter().getVersion();
            FilterGroup group = dnsFilterWithMeta.getFilter().getGroup();
            arrayList.add(new DnsFilterImpExEntry(new DnsFilterMetaImpExEntry(id, displayOrder, str, description, version, group != null ? group.name() : null, dnsFilterWithMeta.getFilter().getSubscriptionUrl(), dnsFilterWithMeta.getFilter().getHomepage(), dnsFilterWithMeta.getFilter().m15341k(), dnsFilterWithMeta.getFilter().getLastTimeDownloaded(), Boolean.valueOf(dnsFilterWithMeta.getMeta().getEnabled())), ImpExArchivePaths.f3260a.m3981a(dnsFilterWithMeta.m15034b())));
        }
        return arrayList;
    }

    @Override // p108M.ImpExDataConverter
    /* JADX INFO: renamed from: b */
    public List<FilterImpExEntry> mo3986b(List<? extends Tuples<? extends FilterWithMeta, String>> filters) {
        Intrinsics.m19859f(filters, "filters");
        ArrayList arrayList = new ArrayList(Iterables2.m22336x(filters, 10));
        for (Iterator it = filters.iterator(); it.hasNext(); it = it) {
            FilterWithMeta filterWithMeta = (FilterWithMeta) ((Tuples) it.next()).m21608a();
            int id = filterWithMeta.getFilter().getId();
            int displayOrder = filterWithMeta.getFilter().getDisplayOrder();
            String str = filterWithMeta.getFilter().getCh.qos.logback.core.joran.action.Action.NAME_ATTRIBUTE java.lang.String();
            String description = filterWithMeta.getFilter().getDescription();
            String version = filterWithMeta.getFilter().getVersion();
            FilterGroup group = filterWithMeta.getFilter().getGroup();
            arrayList.add(new FilterImpExEntry(new FilterMetaImpExEntry(id, displayOrder, str, description, version, group != null ? group.name() : null, filterWithMeta.getFilter().getSubscriptionUrl(), filterWithMeta.getFilter().getHomepage(), filterWithMeta.getFilter().m15341k(), filterWithMeta.getFilter().getLastTimeDownloaded(), Boolean.valueOf(filterWithMeta.getMeta().getEnabled()), Boolean.valueOf(filterWithMeta.getMeta().getTrusted())), ImpExArchivePaths.f3260a.m3982b(filterWithMeta.m15353b())));
        }
        return arrayList;
    }

    @Override // p108M.ImpExDataConverter
    /* JADX INFO: renamed from: c */
    public List<Tuples<ExtensionImpExEntry, Extension>> mo3987c(List<Tuples<Extension, String>> namedExtensionList) {
        Intrinsics.m19859f(namedExtensionList, "namedExtensionList");
        ArrayList arrayList = new ArrayList(Iterables2.m22336x(namedExtensionList, 10));
        Iterator<T> it = namedExtensionList.iterator();
        while (it.hasNext()) {
            Tuples tuples = (Tuples) it.next();
            Extension extension = (Extension) tuples.m21608a();
            String str = (String) tuples.m21609b();
            ExtensionMetaImpExEntry extensionMetaImpExEntry = new ExtensionMetaImpExEntry(str, Boolean.valueOf(extension.getEnabled()), extension.getUrl(), Long.valueOf(extension.getLastTimeDownloaded()));
            ImpExArchivePaths impExArchivePaths = ImpExArchivePaths.f3260a;
            arrayList.add(Tuples3.m21624a(new ExtensionImpExEntry(extensionMetaImpExEntry, impExArchivePaths.m3983c(str), impExArchivePaths.m3984d(str)), extension));
        }
        return arrayList;
    }
}
