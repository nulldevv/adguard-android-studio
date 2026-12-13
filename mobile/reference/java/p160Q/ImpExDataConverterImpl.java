package p160Q;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import com.adguard.android.model.filter.FilterGroup;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p020C.Extension;
import p190T.DnsFilterImpExEntry;
import p190T.DnsFilterMetaImpExEntry;
import p200U.ExtensionImpExEntry;
import p200U.ExtensionMetaImpExEntry;
import p210V.FilterImpExEntry;
import p210V.FilterMetaImpExEntry;
import p234X3.JsonSerializer2;
import p323e7.Tuples;
import p323e7.Tuples3;
import p334f7.Iterables2;
import p427o1.DnsFilterWithMeta;
import p438p1.FilterWithMeta;
import p546z1.ExtensionInfo;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: Q.c, reason: use source file name */
/* JADX INFO: compiled from: ImpExDataConverterImpl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J;\u0010\f\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\b0\u00070\u00062\u0018\u0010\n\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u00070\u0006H\u0016¢\u0006\u0004\b\f\u0010\rJ)\u0010\u0012\u001a\u0004\u0018\u00010\b2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J1\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u00062\u001a\u0010\u0015\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0014\u0012\u0006\u0012\u0004\u0018\u00010\t0\u00070\u0006H\u0016¢\u0006\u0004\b\u0017\u0010\rJ1\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00062\u001a\u0010\u0019\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0018\u0012\u0006\u0012\u0004\u0018\u00010\t0\u00070\u0006H\u0016¢\u0006\u0004\b\u001b\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, m34209d2 = {"LQ/c;", "LQ/b;", "LX3/c;", "jsonSerializer", "<init>", "(LX3/c;)V", "", "Le7/n;", "LC/a;", "", "namedExtensionList", "LU/a;", DateTokenConverter.CONVERTER_KEY, "(Ljava/util/List;)Ljava/util/List;", "Lz1/g;", "info", "sourceContent", "metaContent", "b", "(Lz1/g;Ljava/lang/String;Ljava/lang/String;)LC/a;", "Lp1/d;", "filters", "LV/a;", "c", "Lo1/b;", "dnsFilters", "LT/a;", "a", "LX3/c;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class ImpExDataConverterImpl implements ImpExDataConverter {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final JsonSerializer2 jsonSerializer;

    public ImpExDataConverterImpl(JsonSerializer2 jsonSerializer) {
        Intrinsics3.m34267g(jsonSerializer, "jsonSerializer");
        this.jsonSerializer = jsonSerializer;
    }

    @Override // p160Q.ImpExDataConverter
    /* JADX INFO: renamed from: a */
    public List<DnsFilterImpExEntry> mo10109a(List<Tuples<DnsFilterWithMeta, String>> dnsFilters) {
        Intrinsics3.m34267g(dnsFilters, "dnsFilters");
        ArrayList arrayList = new ArrayList(Iterables2.m28635x(dnsFilters, 10));
        for (Iterator it = dnsFilters.iterator(); it.hasNext(); it = it) {
            DnsFilterWithMeta dnsFilterWithMeta = (DnsFilterWithMeta) ((Tuples) it.next()).m27664a();
            int id = dnsFilterWithMeta.getFilter().getId();
            int displayOrder = dnsFilterWithMeta.getFilter().getDisplayOrder();
            String str = dnsFilterWithMeta.getFilter().getCh.qos.logback.core.joran.action.Action.NAME_ATTRIBUTE java.lang.String();
            String description = dnsFilterWithMeta.getFilter().getDescription();
            String version = dnsFilterWithMeta.getFilter().getVersion();
            FilterGroup group = dnsFilterWithMeta.getFilter().getGroup();
            arrayList.add(new DnsFilterImpExEntry(new DnsFilterMetaImpExEntry(id, displayOrder, str, description, version, group != null ? group.name() : null, dnsFilterWithMeta.getFilter().getSubscriptionUrl(), dnsFilterWithMeta.getFilter().getHomepage(), dnsFilterWithMeta.getFilter().m37208l(), dnsFilterWithMeta.getFilter().getLastTimeDownloaded(), Boolean.valueOf(dnsFilterWithMeta.getMeta().getEnabled())), ImpExArchivePaths.f8560a.m10105a(dnsFilterWithMeta.m35470b())));
        }
        return arrayList;
    }

    @Override // p160Q.ImpExDataConverter
    /* JADX INFO: renamed from: b */
    public Extension mo10110b(ExtensionInfo info, String sourceContent, String metaContent) {
        Intrinsics3.m34267g(info, "info");
        Intrinsics3.m34267g(sourceContent, "sourceContent");
        Intrinsics3.m34267g(metaContent, "metaContent");
        return Extension.INSTANCE.m996b(this.jsonSerializer, info.getUrl(), info.getEnabled(), sourceContent, metaContent, info.getLastUpdateTime());
    }

    @Override // p160Q.ImpExDataConverter
    /* JADX INFO: renamed from: c */
    public List<FilterImpExEntry> mo10111c(List<? extends Tuples<? extends FilterWithMeta, String>> filters) {
        Intrinsics3.m34267g(filters, "filters");
        ArrayList arrayList = new ArrayList(Iterables2.m28635x(filters, 10));
        for (Iterator it = filters.iterator(); it.hasNext(); it = it) {
            FilterWithMeta filterWithMeta = (FilterWithMeta) ((Tuples) it.next()).m27664a();
            int id = filterWithMeta.getFilter().getId();
            int displayOrder = filterWithMeta.getFilter().getDisplayOrder();
            String str = filterWithMeta.getFilter().getCh.qos.logback.core.joran.action.Action.NAME_ATTRIBUTE java.lang.String();
            String description = filterWithMeta.getFilter().getDescription();
            String version = filterWithMeta.getFilter().getVersion();
            FilterGroup group = filterWithMeta.getFilter().getGroup();
            arrayList.add(new FilterImpExEntry(new FilterMetaImpExEntry(id, displayOrder, str, description, version, group != null ? group.name() : null, filterWithMeta.getFilter().getSubscriptionUrl(), filterWithMeta.getFilter().getHomepage(), filterWithMeta.getFilter().m37208l(), filterWithMeta.getFilter().getLastTimeDownloaded(), Boolean.valueOf(filterWithMeta.getMeta().getEnabled()), Boolean.valueOf(filterWithMeta.getMeta().getTrusted())), ImpExArchivePaths.f8560a.m10106b(filterWithMeta.m37226b())));
        }
        return arrayList;
    }

    @Override // p160Q.ImpExDataConverter
    /* JADX INFO: renamed from: d */
    public List<Tuples<ExtensionImpExEntry, Extension>> mo10112d(List<Tuples<Extension, String>> namedExtensionList) {
        Intrinsics3.m34267g(namedExtensionList, "namedExtensionList");
        ArrayList arrayList = new ArrayList(Iterables2.m28635x(namedExtensionList, 10));
        Iterator<T> it = namedExtensionList.iterator();
        while (it.hasNext()) {
            Tuples tuples = (Tuples) it.next();
            Extension extension = (Extension) tuples.m27664a();
            String str = (String) tuples.m27665b();
            ExtensionMetaImpExEntry extensionMetaImpExEntry = new ExtensionMetaImpExEntry(str, Boolean.valueOf(extension.getEnabled()), extension.getUrl(), Long.valueOf(extension.getLastTimeDownloaded()));
            ImpExArchivePaths impExArchivePaths = ImpExArchivePaths.f8560a;
            arrayList.add(Tuples3.m27680a(new ExtensionImpExEntry(extensionMetaImpExEntry, impExArchivePaths.m10107c(str), impExArchivePaths.m10108d(str)), extension));
        }
        return arrayList;
    }
}
