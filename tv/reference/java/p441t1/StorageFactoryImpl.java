package p441t1;

import p093K2.DnsServersDataResolver;
import p238a3.JsonSerializer2;
import p431s1.DnsProvidersSource;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: t1.V, reason: use source file name */
/* JADX INFO: compiled from: StorageFactoryImpl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m19802d2 = {"Lt1/V;", "Lt1/U;", "La3/c;", "jsonSerializer", "Ls1/e;", "presetDnsProvidersSource", "LK2/b;", "dnsServersDataResolver", "<init>", "(La3/c;Ls1/e;LK2/b;)V", "a", "La3/c;", "b", "Ls1/e;", "c", "LK2/b;", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class StorageFactoryImpl implements StorageFactory {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final JsonSerializer2 jsonSerializer;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final DnsProvidersSource presetDnsProvidersSource;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final DnsServersDataResolver dnsServersDataResolver;

    public StorageFactoryImpl(JsonSerializer2 jsonSerializer, DnsProvidersSource presetDnsProvidersSource, DnsServersDataResolver dnsServersDataResolver) {
        Intrinsics.m19859f(jsonSerializer, "jsonSerializer");
        Intrinsics.m19859f(presetDnsProvidersSource, "presetDnsProvidersSource");
        Intrinsics.m19859f(dnsServersDataResolver, "dnsServersDataResolver");
        this.jsonSerializer = jsonSerializer;
        this.presetDnsProvidersSource = presetDnsProvidersSource;
        this.dnsServersDataResolver = dnsServersDataResolver;
    }
}
