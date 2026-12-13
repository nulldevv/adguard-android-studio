package p032D1;

import java.util.List;
import p074H3.DnsProvidersParser;
import p074H3.DnsServersDataResolver;
import p084I3.DnsProvider;
import p234X3.JsonSerializer2;
import p334f7.Collections4;
import p530x5.AssetsProvider;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: D1.j, reason: use source file name */
/* JADX INFO: compiled from: PresetDnsProvidersSource.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0016¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m34209d2 = {"LD1/j;", "LD1/e;", "LH3/b;", "dnsServersDataResolver", "LX3/c;", "jsonSerializer", "<init>", "(LH3/b;LX3/c;)V", "", "LI3/a;", "a", "()Ljava/util/List;", "LH3/b;", "b", "LX3/c;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class PresetDnsProvidersSource implements DnsProvidersSource {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final DnsServersDataResolver dnsServersDataResolver;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final JsonSerializer2 jsonSerializer;

    public PresetDnsProvidersSource(DnsServersDataResolver dnsServersDataResolver, JsonSerializer2 jsonSerializer) {
        Intrinsics3.m34267g(dnsServersDataResolver, "dnsServersDataResolver");
        Intrinsics3.m34267g(jsonSerializer, "jsonSerializer");
        this.dnsServersDataResolver = dnsServersDataResolver;
        this.jsonSerializer = jsonSerializer;
    }

    @Override // p032D1.DnsProvidersSource
    /* JADX INFO: renamed from: a */
    public List<DnsProvider> mo1671a() {
        AssetsProvider assetsProvider = AssetsProvider.f41761a;
        String strM39880d = assetsProvider.m39880d("/preset/dns_providers.json");
        if (strM39880d == null) {
            return Collections4.m28624m();
        }
        String strM39880d2 = assetsProvider.m39880d("/preset/dns_providers_i18n.json");
        if (strM39880d2 == null) {
            strM39880d2 = "{}";
        }
        String str = strM39880d2;
        String strM39880d3 = assetsProvider.m39880d("/preset/dns_server_features.json");
        if (strM39880d3 == null) {
            strM39880d3 = "[]";
        }
        return DnsProvidersParser.f3140a.m4325k(strM39880d, str, strM39880d3, this.dnsServersDataResolver, this.jsonSerializer);
    }
}
