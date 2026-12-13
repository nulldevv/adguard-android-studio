package p536y1;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import java.net.InetSocketAddress;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: y1.c, reason: use source file name */
/* JADX INFO: compiled from: ConnectionIdFinderHolder.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003JA\u0010\u000b\u001a\u00020\n2\u0018\u0010\b\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0012\u0004\u0012\u00020\u00060\u0004j\u0002`\u00072\u0018\u0010\t\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0012\u0004\u0012\u00020\u00060\u0004j\u0002`\u0007¢\u0006\u0004\b\u000b\u0010\fJA\u0010\r\u001a\u00020\n2\u0018\u0010\b\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0012\u0004\u0012\u00020\u00060\u0004j\u0002`\u00072\u0018\u0010\t\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0012\u0004\u0012\u00020\u00060\u0004j\u0002`\u0007¢\u0006\u0004\b\r\u0010\fJ#\u0010\u000e\u001a\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0004j\u0004\u0018\u0001`\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ#\u0010\u0010\u001a\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0004j\u0004\u0018\u0001`\u0007¢\u0006\u0004\b\u0010\u0010\u000fR,\u0010\u0012\u001a\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0004j\u0004\u0018\u0001`\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u0011R,\u0010\u0013\u001a\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0004j\u0004\u0018\u0001`\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u0014"}, m34209d2 = {"Ly1/c;", "", "<init>", "()V", "Lkotlin/Function1;", "Ljava/net/InetSocketAddress;", "", "Lcom/adguard/android/service/vpn/ConnectionIdFinder;", "tcp", "udp", "Le7/E;", "c", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", DateTokenConverter.CONVERTER_KEY, "a", "()Lkotlin/jvm/functions/Function1;", "b", "Lkotlin/jvm/functions/Function1;", "tcpFinder", "udpFinder", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class ConnectionIdFinderHolder {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public volatile Function1<? super InetSocketAddress, Long> tcpFinder;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public volatile Function1<? super InetSocketAddress, Long> udpFinder;

    /* JADX INFO: renamed from: a */
    public final Function1<InetSocketAddress, Long> m40280a() {
        return this.tcpFinder;
    }

    /* JADX INFO: renamed from: b */
    public final Function1<InetSocketAddress, Long> m40281b() {
        return this.udpFinder;
    }

    /* JADX INFO: renamed from: c */
    public final void m40282c(Function1<? super InetSocketAddress, Long> tcp, Function1<? super InetSocketAddress, Long> udp) {
        Intrinsics3.m34267g(tcp, "tcp");
        Intrinsics3.m34267g(udp, "udp");
        this.tcpFinder = tcp;
        this.udpFinder = udp;
    }

    /* JADX INFO: renamed from: d */
    public final void m40283d(Function1<? super InetSocketAddress, Long> tcp, Function1<? super InetSocketAddress, Long> udp) {
        Intrinsics3.m34267g(tcp, "tcp");
        Intrinsics3.m34267g(udp, "udp");
        if (this.tcpFinder == tcp) {
            this.tcpFinder = null;
        }
        if (this.udpFinder == udp) {
            this.udpFinder = null;
        }
    }
}
