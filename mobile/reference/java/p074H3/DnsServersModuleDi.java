package p074H3;

import p488t7.InterfaceC10177a;
import p506v3.DIDependencyBundle;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: H3.e, reason: use source file name */
/* JADX INFO: compiled from: DnsServersModuleDi.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m34209d2 = {"Lv3/e;", "Le7/E;", "a", "(Lv3/e;)V", "dns_servers_release"}, m34210k = 2, m34211mv = {1, 9, 0})
public final class DnsServersModuleDi {

    /* JADX INFO: renamed from: H3.e$a */
    /* JADX INFO: compiled from: DnsServersModuleDi.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LH3/b;", "a", "()LH3/b;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class a extends Lambda implements InterfaceC10177a<DnsServersDataResolver> {

        /* JADX INFO: renamed from: e */
        public static final a f3227e = new a();

        public a() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final DnsServersDataResolver invoke() {
            return new DnsServersDataResolverImpl();
        }
    }

    /* JADX INFO: renamed from: a */
    public static final void m4402a(DIDependencyBundle dIDependencyBundle) {
        Intrinsics3.m34267g(dIDependencyBundle, "<this>");
        dIDependencyBundle.m39281a(Reflection.m34216b(DnsServersDataResolver.class), a.f3227e);
    }
}
