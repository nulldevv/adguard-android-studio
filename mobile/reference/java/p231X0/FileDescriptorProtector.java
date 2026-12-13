package p231X0;

import kotlin.Logger2;
import kotlin.LoggerFactory;
import p323e7.Unit;
import p361i1.IPv6RoutingStrategy;
import p361i1.RoutingManager;
import p488t7.InterfaceC10177a;
import p536y1.VpnSocketProtector;
import p536y1.VpnSocketProtectorHolder;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: X0.a, reason: use source file name */
/* JADX INFO: compiled from: FileDescriptorProtector.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001:\u0003\u0005\u0007\bJ\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0007\u0010\u0006¨\u0006\t"}, m34209d2 = {"LX0/a;", "", "", "fd", "", "a", "(I)Z", "b", "c", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public interface FileDescriptorProtector {

    /* JADX INFO: renamed from: X0.a$a */
    /* JADX INFO: compiled from: FileDescriptorProtector.kt */
    @Metadata(m34208d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0010\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0010\u0010\u000fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0011R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0012R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m34209d2 = {"LX0/a$a;", "LX0/a;", "Li1/h;", "routingManager", "Li1/g;", "iPv6RoutingStrategy", "Lkotlin/Function0;", "Le7/E;", "processBeforeMakeSocketTransparent", "<init>", "(Li1/h;Li1/g;Lt7/a;)V", "", "fd", "", "a", "(I)Z", "b", "Li1/h;", "Li1/g;", "c", "Lt7/a;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class a implements FileDescriptorProtector {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final RoutingManager routingManager;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public final IPv6RoutingStrategy iPv6RoutingStrategy;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public final InterfaceC10177a<Unit> processBeforeMakeSocketTransparent;

        public a(RoutingManager routingManager, IPv6RoutingStrategy iPv6RoutingStrategy, InterfaceC10177a<Unit> processBeforeMakeSocketTransparent) {
            Intrinsics3.m34267g(routingManager, "routingManager");
            Intrinsics3.m34267g(iPv6RoutingStrategy, "iPv6RoutingStrategy");
            Intrinsics3.m34267g(processBeforeMakeSocketTransparent, "processBeforeMakeSocketTransparent");
            this.routingManager = routingManager;
            this.iPv6RoutingStrategy = iPv6RoutingStrategy;
            this.processBeforeMakeSocketTransparent = processBeforeMakeSocketTransparent;
        }

        @Override // p231X0.FileDescriptorProtector
        /* JADX INFO: renamed from: a */
        public boolean mo13395a(int fd) {
            return true;
        }

        @Override // p231X0.FileDescriptorProtector
        /* JADX INFO: renamed from: b */
        public boolean mo13396b(int fd) {
            return this.routingManager.m29766n(fd, this.iPv6RoutingStrategy, this.processBeforeMakeSocketTransparent);
        }
    }

    /* JADX INFO: renamed from: X0.a$b */
    /* JADX INFO: compiled from: FileDescriptorProtector.kt */
    @Metadata(m34208d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\t\u0010\b¨\u0006\n"}, m34209d2 = {"LX0/a$b;", "LX0/a;", "<init>", "()V", "", "fd", "", "a", "(I)Z", "b", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class b implements FileDescriptorProtector {
        @Override // p231X0.FileDescriptorProtector
        /* JADX INFO: renamed from: a */
        public boolean mo13395a(int fd) {
            return true;
        }

        @Override // p231X0.FileDescriptorProtector
        /* JADX INFO: renamed from: b */
        public boolean mo13396b(int fd) {
            return true;
        }
    }

    /* JADX INFO: renamed from: a */
    boolean mo13395a(int fd);

    /* JADX INFO: renamed from: b */
    boolean mo13396b(int fd);

    /* JADX INFO: renamed from: X0.a$c */
    /* JADX INFO: compiled from: FileDescriptorProtector.kt */
    @Metadata(m34208d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\u0018\u0000 \u00102\u00020\u0001:\u0001\u000bB\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\r\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u000eR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000f¨\u0006\u0011"}, m34209d2 = {"LX0/a$c;", "LX0/a;", "Ly1/l;", "socketProtectorHolder", "", "waitForProtectorTimeMs", "<init>", "(Ly1/l;J)V", "", "fd", "", "a", "(I)Z", "b", "Ly1/l;", "J", "c", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class c implements FileDescriptorProtector {

        /* JADX INFO: renamed from: d */
        public static final Logger2 f12036d = LoggerFactory.f756a.m1215b(Reflection.m34216b(c.class));

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final VpnSocketProtectorHolder socketProtectorHolder;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public final long waitForProtectorTimeMs;

        public c(VpnSocketProtectorHolder socketProtectorHolder, long j10) {
            Intrinsics3.m34267g(socketProtectorHolder, "socketProtectorHolder");
            this.socketProtectorHolder = socketProtectorHolder;
            this.waitForProtectorTimeMs = j10;
        }

        @Override // p231X0.FileDescriptorProtector
        /* JADX INFO: renamed from: a */
        public boolean mo13395a(int fd) {
            Logger2 logger2 = f12036d;
            logger2.debug("Request 'protect socket' received in the Proxy server, descriptor=" + fd);
            VpnSocketProtector vpnSocketProtectorM40340a = this.socketProtectorHolder.m40340a(this.waitForProtectorTimeMs);
            if (vpnSocketProtectorM40340a == null) {
                logger2.error("The socket " + fd + " hasn't been protected: the VPN service is not available");
                return false;
            }
            if (vpnSocketProtectorM40340a.mo17054a(fd)) {
                return true;
            }
            logger2.error("The socket " + fd + " hasn't been protected: the VPN service couldn't protect it");
            return false;
        }

        @Override // p231X0.FileDescriptorProtector
        /* JADX INFO: renamed from: b */
        public boolean mo13396b(int fd) {
            return true;
        }

        public /* synthetic */ c(VpnSocketProtectorHolder vpnSocketProtectorHolder, long j10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this(vpnSocketProtectorHolder, (i10 & 2) != 0 ? 1000L : j10);
        }
    }
}
