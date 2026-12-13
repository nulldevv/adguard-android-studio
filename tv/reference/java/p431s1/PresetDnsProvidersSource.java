package p431s1;

import java.util.List;
import p093K2.DnsProvidersParser;
import p093K2.DnsServersDataResolver;
import p102L2.DnsProvider;
import p238a3.JsonSerializer2;
import p386n6.Collections5;
import p444t4.AssetsProvider;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: s1.j, reason: use source file name */
/* JADX INFO: compiled from: PresetDnsProvidersSource.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0016¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m19802d2 = {"Ls1/j;", "Ls1/e;", "LK2/b;", "dnsServersDataResolver", "La3/c;", "jsonSerializer", "<init>", "(LK2/b;La3/c;)V", "", "LL2/a;", "a", "()Ljava/util/List;", "LK2/b;", "b", "La3/c;", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class PresetDnsProvidersSource implements DnsProvidersSource {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final DnsServersDataResolver dnsServersDataResolver;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final JsonSerializer2 jsonSerializer;

    public PresetDnsProvidersSource(DnsServersDataResolver dnsServersDataResolver, JsonSerializer2 jsonSerializer) {
        Intrinsics.m19859f(dnsServersDataResolver, "dnsServersDataResolver");
        Intrinsics.m19859f(jsonSerializer, "jsonSerializer");
        this.dnsServersDataResolver = dnsServersDataResolver;
        this.jsonSerializer = jsonSerializer;
    }

    @Override // p431s1.DnsProvidersSource
    /* JADX INFO: renamed from: a */
    public List<DnsProvider> mo23862a() {
        AssetsProvider assetsProvider = AssetsProvider.f20767a;
        String strM24704d = assetsProvider.m24704d("/preset/dns_providers.json");
        if (strM24704d == null) {
            return Collections5.m22325m();
        }
        String strM24704d2 = assetsProvider.m24704d("/preset/dns_providers_i18n.json");
        if (strM24704d2 == null) {
            strM24704d2 = "{}";
        }
        String str = strM24704d2;
        String strM24704d3 = assetsProvider.m24704d("/preset/dns_server_features.json");
        if (strM24704d3 == null) {
            strM24704d3 = "[]";
        }
        return DnsProvidersParser.f2532a.m3230k(strM24704d, str, strM24704d3, this.dnsServersDataResolver, this.jsonSerializer);
    }
}
