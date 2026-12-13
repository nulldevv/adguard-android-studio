package p093K2;

import p016B6.InterfaceC0107a;
import p492y2.DIDependencyBundle;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: K2.e, reason: use source file name */
/* JADX INFO: compiled from: DnsServersModuleDi.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m19802d2 = {"Ly2/e;", "Lm6/E;", "a", "(Ly2/e;)V", "dns_servers_release"}, m19803k = 2, m19804mv = {1, 9, 0})
public final class DnsServersModuleDi {

    /* JADX INFO: renamed from: K2.e$a */
    /* JADX INFO: compiled from: DnsServersModuleDi.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"LK2/b;", "a", "()LK2/b;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class a extends Lambda implements InterfaceC0107a<DnsServersDataResolver> {

        /* JADX INFO: renamed from: e */
        public static final a f2609e = new a();

        public a() {
            super(0);
        }

        @Override // p016B6.InterfaceC0107a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final DnsServersDataResolver invoke() {
            return new DnsServersDataResolverImpl();
        }
    }

    /* JADX INFO: renamed from: a */
    public static final void m3301a(DIDependencyBundle dIDependencyBundle) {
        Intrinsics.m19859f(dIDependencyBundle, "<this>");
        dIDependencyBundle.m26167a(Reflection.m19809b(DnsServersDataResolver.class), a.f2609e);
    }
}
