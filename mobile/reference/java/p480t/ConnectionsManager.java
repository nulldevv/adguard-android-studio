package p480t;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.pm.PackageManager;
import android.net.ConnectivityManager;
import androidx.constraintlayout.widget.ConstraintLayout;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.corelibs.CoreLibs;
import com.adguard.corelibs.network.Protocol;
import com.adguard.corelibs.proxy.ConnectionInfo;
import com.adguard.corelibs.tcpip.ConnectionRequestResult;
import com.adguard.corelibs.tcpip.ConnectionRequestResultType;
import io.sentry.instrumentation.file.SentryFileInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.CharBuffer;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.Logger2;
import kotlin.LoggerFactory;
import p066G5.C0661e;
import p086I5.Scp343;
import p086I5.ShellResult;
import p139N8.CharJVM;
import p139N8.StringsJVM;
import p139N8.UStrings;
import p323e7.NoWhenBranchMatchedException;
import p323e7.Tuples;
import p323e7.Tuples3;
import p334f7._Arrays;
import p385k3.AndroidVersion;
import p455q7.Closeable;
import p530x5.ReservedApps;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: t.c, reason: use source file name */
/* JADX INFO: compiled from: ConnectionsManager.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000\u008c\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u000e2\u00020\u0001:\u0001FB\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J)\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\t\u001a\u00020\b2\b\u0010\n\u001a\u0004\u0018\u00010\b2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ5\u0010\u0011\u001a\u0004\u0018\u00010\r2\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\n\u001a\u0004\u0018\u00010\b2\u0006\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\u0010\u001a\u00020\u0004¢\u0006\u0004\b\u0011\u0010\u0012J!\u0010\u0015\u001a\u00020\r2\b\u0010\u0013\u001a\u0004\u0018\u00010\b2\b\u0010\u0014\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u0015\u0010\u0016J%\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\r2\u0006\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001d\u0010\u001eJ\u0015\u0010\u001f\u001a\u00020\u001c2\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u001f\u0010 J\u0015\u0010#\u001a\u00020\u00042\u0006\u0010\"\u001a\u00020!¢\u0006\u0004\b#\u0010$J\u0015\u0010%\u001a\u00020\u001c2\u0006\u0010\"\u001a\u00020!¢\u0006\u0004\b%\u0010&J\u0017\u0010'\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b'\u0010(J\u0015\u0010)\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b)\u0010*J\u0015\u0010+\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b+\u0010*J+\u0010,\u001a\u0004\u0018\u00010\r2\u0006\u0010\t\u001a\u00020\b2\b\u0010\n\u001a\u0004\u0018\u00010\b2\u0006\u0010\f\u001a\u00020\u000bH\u0003¢\u0006\u0004\b,\u0010\u000fJ5\u0010-\u001a\u0004\u0018\u00010\r2\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\n\u001a\u0004\u0018\u00010\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u0004H\u0002¢\u0006\u0004\b-\u0010\u0012J;\u00103\u001a\u0004\u0018\u00010\r2\u0006\u0010.\u001a\u00020\b2\b\u0010\n\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0010\u001a\u00020\u00042\u0006\u00100\u001a\u00020/2\u0006\u00102\u001a\u000201H\u0002¢\u0006\u0004\b3\u00104J\u001f\u00108\u001a\u00020\u00042\u0006\u00105\u001a\u0002012\u0006\u00107\u001a\u000206H\u0002¢\u0006\u0004\b8\u00109J\u0017\u0010;\u001a\u0002012\u0006\u0010:\u001a\u00020!H\u0002¢\u0006\u0004\b;\u0010<J\u0019\u0010=\u001a\u0004\u0018\u0001012\u0006\u0010:\u001a\u00020!H\u0002¢\u0006\u0004\b=\u0010<J!\u0010@\u001a\u0004\u0018\u00010\b2\u0006\u0010>\u001a\u0002012\u0006\u0010?\u001a\u000201H\u0002¢\u0006\u0004\b@\u0010AJ\u001b\u0010C\u001a\u0004\u0018\u00010B2\b\u0010>\u001a\u0004\u0018\u000101H\u0002¢\u0006\u0004\bC\u0010DJ+\u0010F\u001a\u00020\r2\b\u0010.\u001a\u0004\u0018\u00010\b2\b\u0010E\u001a\u0004\u0018\u00010\b2\u0006\u0010:\u001a\u00020!H\u0002¢\u0006\u0004\bF\u0010GJ\u0015\u0010H\u001a\u0004\u0018\u00010B*\u000201H\u0002¢\u0006\u0004\bH\u0010DJ\u0015\u0010I\u001a\u0004\u0018\u00010B*\u000201H\u0002¢\u0006\u0004\bI\u0010DR\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bF\u0010JR\u0016\u0010M\u001a\u0004\u0018\u00010K8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010LR\u001c\u0010Q\u001a\n O*\u0004\u0018\u00010N0N8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bC\u0010PR \u0010U\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020S0R8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u0010TR\u0014\u0010X\u001a\u00020V8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010W¨\u0006Y"}, m34209d2 = {"Lt/c;", "", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "", "isRootAccessGiven", "<init>", "(Landroid/content/Context;Ljava/lang/Boolean;)V", "Ljava/net/InetSocketAddress;", "source", "destination", "Lcom/adguard/corelibs/network/Protocol;", "protocol", "Lcom/adguard/corelibs/proxy/ConnectionInfo;", "f", "(Ljava/net/InetSocketAddress;Ljava/net/InetSocketAddress;Lcom/adguard/corelibs/network/Protocol;)Lcom/adguard/corelibs/proxy/ConnectionInfo;", "nullifyDestination", "g", "(Ljava/net/InetSocketAddress;Ljava/net/InetSocketAddress;Lcom/adguard/corelibs/network/Protocol;Z)Lcom/adguard/corelibs/proxy/ConnectionInfo;", "local", "remote", "b", "(Ljava/net/InetSocketAddress;Ljava/net/InetSocketAddress;)Lcom/adguard/corelibs/proxy/ConnectionInfo;", "", "id", "info", "Lcom/adguard/corelibs/tcpip/ConnectionRequestResult;", "requestResult", "Le7/E;", "t", "(JLcom/adguard/corelibs/proxy/ConnectionInfo;Lcom/adguard/corelibs/tcpip/ConnectionRequestResult;)V", "r", "(J)V", "", "number", "n", "(I)Z", "e", "(I)V", "l", "(J)Lcom/adguard/corelibs/proxy/ConnectionInfo;", "p", "(J)Z", "o", IntegerTokenConverter.CONVERTER_KEY, "j", "sourceAddress", "Ljava/util/regex/Pattern;", "parserPattern", "", "procNetFilePath", "k", "(Ljava/net/InetSocketAddress;Ljava/net/InetSocketAddress;ZLjava/util/regex/Pattern;Ljava/lang/String;)Lcom/adguard/corelibs/proxy/ConnectionInfo;", "procFilePath", "Ljava/nio/CharBuffer;", "buffer", "q", "(Ljava/lang/String;Ljava/nio/CharBuffer;)Z", "uid", "s", "(I)Ljava/lang/String;", "m", "addressHex", "portEntry", DateTokenConverter.CONVERTER_KEY, "(Ljava/lang/String;Ljava/lang/String;)Ljava/net/InetSocketAddress;", "Ljava/net/InetAddress;", "c", "(Ljava/lang/String;)Ljava/net/InetAddress;", "destinationAddress", "a", "(Ljava/net/InetSocketAddress;Ljava/net/InetSocketAddress;I)Lcom/adguard/corelibs/proxy/ConnectionInfo;", "u", "v", "Ljava/lang/Boolean;", "Landroid/net/ConnectivityManager;", "Landroid/net/ConnectivityManager;", "connectivityManager", "Landroid/content/pm/PackageManager;", "kotlin.jvm.PlatformType", "Landroid/content/pm/PackageManager;", "packageManager", "Ljava/util/concurrent/ConcurrentHashMap;", "Lt/a;", "Ljava/util/concurrent/ConcurrentHashMap;", "connections", "Ljava/util/concurrent/atomic/AtomicInteger;", "Ljava/util/concurrent/atomic/AtomicInteger;", "socketsCount", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class ConnectionsManager {

    /* JADX INFO: renamed from: g */
    public static final Logger2 f39807g = LoggerFactory.f756a.m1215b(Reflection.m34216b(ConnectionsManager.class));

    /* JADX INFO: renamed from: h */
    public static final ByteBuffer f39808h = ByteBuffer.allocateDirect(400000);

    /* JADX INFO: renamed from: i */
    public static final CharBuffer f39809i = CharBuffer.allocate(400000);

    /* JADX INFO: renamed from: j */
    public static final Pattern f39810j = Pattern.compile("\\s+\\d+:\\s([0-9A-F]{32}):([0-9A-F]{4})\\s([0-9A-F]{32}):([0-9A-F]{4})\\s([0-9A-F]{2})\\s[0-9A-F]{8}:[0-9A-F]{8}\\s[0-9A-F]{2}:[0-9A-F]{8}\\s[0-9A-F]{8}\\s+([0-9A-F]+)", 3);

    /* JADX INFO: renamed from: k */
    public static final Pattern f39811k = Pattern.compile("\\s+\\d+:\\s([0-9A-F]{8}):([0-9A-F]{4})\\s([0-9A-F]{8}):([0-9A-F]{4})\\s([0-9A-F]{2})\\s[0-9A-F]{8}:[0-9A-F]{8}\\s[0-9A-F]{2}:[0-9A-F]{8}\\s[0-9A-F]{8}\\s+([0-9A-F]+)", 3);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Boolean isRootAccessGiven;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final ConnectivityManager connectivityManager;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final PackageManager packageManager;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final ConcurrentHashMap<Long, Connection2> connections;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final AtomicInteger socketsCount;

    /* JADX INFO: renamed from: t.c$b */
    /* JADX INFO: compiled from: ConnectionsManager.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f39817a;

        static {
            int[] iArr = new int[Protocol.values().length];
            try {
                iArr[Protocol.STUN_TURN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Protocol.IQUIC.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Protocol.GQUIC.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[Protocol.UDP.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[Protocol.TCP.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[Protocol.HTTP1.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[Protocol.HTTP2.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[Protocol.HTTP3.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[Protocol.TLS.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            f39817a = iArr;
        }
    }

    public ConnectionsManager(Context context, Boolean bool) {
        Intrinsics3.m34267g(context, "context");
        this.isRootAccessGiven = bool;
        Object systemService = context.getSystemService("connectivity");
        this.connectivityManager = systemService instanceof ConnectivityManager ? (ConnectivityManager) systemService : null;
        this.packageManager = context.getPackageManager();
        this.connections = new ConcurrentHashMap<>();
        this.socketsCount = new AtomicInteger(0);
    }

    /* JADX INFO: renamed from: h */
    public static /* synthetic */ ConnectionInfo m37990h(ConnectionsManager connectionsManager, InetSocketAddress inetSocketAddress, InetSocketAddress inetSocketAddress2, Protocol protocol, boolean z9, int i10, Object obj) {
        if ((i10 & 8) != 0) {
            z9 = false;
        }
        return connectionsManager.m37997g(inetSocketAddress, inetSocketAddress2, protocol, z9);
    }

    /* JADX INFO: renamed from: a */
    public final ConnectionInfo m37991a(InetSocketAddress sourceAddress, InetSocketAddress destinationAddress, int uid) {
        String strM38008s = m38008s(uid);
        if (Intrinsics3.m34262b(strM38008s, "com.adguard.system") && uid == -1) {
            uid = 1000;
        }
        return new ConnectionInfo(sourceAddress, destinationAddress, uid, strM38008s);
    }

    /* JADX INFO: renamed from: b */
    public final ConnectionInfo m37992b(InetSocketAddress local, InetSocketAddress remote) {
        return new ConnectionInfo(local, remote, 0, "com.adguard.system");
    }

    /* JADX INFO: renamed from: c */
    public final InetAddress m37993c(String addressHex) {
        Integer numValueOf;
        if (addressHex != null) {
            try {
                numValueOf = Integer.valueOf(addressHex.length());
            } catch (Exception e10) {
                f39807g.error("Cannot make InetAddress from " + addressHex, e10);
                return null;
            }
        } else {
            numValueOf = null;
        }
        if (numValueOf != null && numValueOf.intValue() == 8) {
            return m38010u(addressHex);
        }
        if (numValueOf != null && numValueOf.intValue() == 32) {
            if (!StringsJVM.m8988K(addressHex, "0000000000000000FFFF0000", false, 2, null)) {
                return m38011v(addressHex);
            }
            String strSubstring = addressHex.substring(24);
            Intrinsics3.m34266f(strSubstring, "substring(...)");
            return m38010u(strSubstring);
        }
        f39807g.warn("Wrong InetAddress hex " + addressHex);
        return null;
    }

    /* JADX INFO: renamed from: d */
    public final InetSocketAddress m37994d(String addressHex, String portEntry) {
        InetAddress inetAddressM37993c = m37993c(addressHex);
        if (inetAddressM37993c == null) {
            return null;
        }
        try {
            Integer numValueOf = Integer.valueOf(portEntry, 16);
            Intrinsics3.m34264d(numValueOf);
            return new InetSocketAddress(inetAddressM37993c, numValueOf.intValue());
        } catch (NumberFormatException unused) {
            f39807g.error("Port cannot be parsed from the " + portEntry + " string");
            return null;
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m37995e(int number) {
        int iAddAndGet = this.socketsCount.addAndGet(-number);
        f39807g.debug("Sockets count decreased on " + number + ", total count: " + iAddAndGet);
        if (iAddAndGet < 0) {
            this.socketsCount.set(0);
        }
    }

    /* JADX INFO: renamed from: f */
    public final ConnectionInfo m37996f(InetSocketAddress source, InetSocketAddress destination, Protocol protocol) {
        Intrinsics3.m34267g(source, "source");
        Intrinsics3.m34267g(protocol, "protocol");
        return AndroidVersion.f36465a.m33748e() ? m37998i(source, destination, protocol) : m37999j(source, destination, protocol, false);
    }

    /* JADX INFO: renamed from: g */
    public final ConnectionInfo m37997g(InetSocketAddress source, InetSocketAddress destination, Protocol protocol, boolean nullifyDestination) {
        Intrinsics3.m34267g(protocol, "protocol");
        return m37999j(source, destination, protocol, nullifyDestination);
    }

    @TargetApi(ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_HORIZONTAL_BIAS)
    /* JADX INFO: renamed from: i */
    public final ConnectionInfo m37998i(InetSocketAddress source, InetSocketAddress destination, Protocol protocol) {
        if (destination == null) {
            f39807g.error("The destination address is null, do nothing");
            return null;
        }
        try {
            int i10 = protocol == Protocol.TCP ? 6 : 17;
            ConnectivityManager connectivityManager = this.connectivityManager;
            if (connectivityManager != null) {
                return m37991a(source, destination, connectivityManager.getConnectionOwnerUid(i10, source, destination));
            }
            f39807g.warn("Can't get the Connectivity service");
            return null;
        } catch (Exception e10) {
            f39807g.warn("Can't find a connection info by Connectivity service", e10);
            return null;
        }
    }

    /* JADX INFO: renamed from: j */
    public final ConnectionInfo m37999j(InetSocketAddress source, InetSocketAddress destination, Protocol protocol, boolean nullifyDestination) {
        Tuples tuplesM27680a;
        if (source == null) {
            f39807g.warn("source address is null, protocol=" + protocol);
            return null;
        }
        switch (b.f39817a[protocol.ordinal()]) {
            case 1:
            case 2:
            case 3:
            case 4:
                tuplesM27680a = Tuples3.m27680a("/proc/net/udp", "/proc/net/udp6");
                break;
            case 5:
                tuplesM27680a = Tuples3.m27680a("/proc/net/tcp", "/proc/net/tcp6");
                break;
            case 6:
            case 7:
            case 8:
            case 9:
                f39807g.error("Protocol " + protocol + " couldn't be received, it's an error");
                return null;
            default:
                throw new NoWhenBranchMatchedException();
        }
        String str = (String) tuplesM27680a.m27664a();
        String str2 = (String) tuplesM27680a.m27665b();
        Pattern IPV4_PATTERN = f39811k;
        Intrinsics3.m34266f(IPV4_PATTERN, "IPV4_PATTERN");
        ConnectionInfo connectionInfoM38000k = m38000k(source, destination, nullifyDestination, IPV4_PATTERN, str);
        if (connectionInfoM38000k != null) {
            return connectionInfoM38000k;
        }
        Pattern IPV6_PATTERN = f39810j;
        Intrinsics3.m34266f(IPV6_PATTERN, "IPV6_PATTERN");
        return m38000k(source, destination, nullifyDestination, IPV6_PATTERN, str2);
    }

    /* JADX INFO: renamed from: k */
    public final synchronized ConnectionInfo m38000k(InetSocketAddress sourceAddress, InetSocketAddress destination, boolean nullifyDestination, Pattern parserPattern, String procNetFilePath) {
        InetAddress address;
        CharBuffer charBuffer;
        Logger2 logger2 = f39807g;
        ConnectionInfo connectionInfoM37991a = null;
        try {
            if (AndroidVersion.f36465a.m33747d()) {
                ByteBuffer FILE_BUFFER = f39808h;
                Intrinsics3.m34266f(FILE_BUFFER, "FILE_BUFFER");
                CharBuffer CHAR_BUFFER = f39809i;
                Intrinsics3.m34266f(CHAR_BUFFER, "CHAR_BUFFER");
                boolean z9 = false;
                try {
                    File file = new File(procNetFilePath);
                    if (file.exists()) {
                        FileInputStream fileInputStreamM31775a = SentryFileInputStream.b.m31775a(new FileInputStream(file), file);
                        try {
                            int iCapacity = FILE_BUFFER.capacity();
                            long jCurrentTimeMillis = System.currentTimeMillis();
                            int i10 = 0;
                            while (true) {
                                int i11 = fileInputStreamM31775a.read(FILE_BUFFER.array(), i10, iCapacity);
                                i10 += i11;
                                iCapacity -= i11;
                                if (i11 < 0) {
                                    charBuffer = CHAR_BUFFER;
                                    break;
                                }
                                charBuffer = CHAR_BUFFER;
                                if (System.currentTimeMillis() - jCurrentTimeMillis > 1000) {
                                    f39807g.warn("Hit timeout 1000ms while reading from the " + procNetFilePath + ": already read=" + i10);
                                    break;
                                }
                                if (iCapacity == 0) {
                                    f39807g.warn("Buffer was exhausted while reading " + procNetFilePath);
                                    break;
                                }
                                CHAR_BUFFER = charBuffer;
                            }
                            Closeable.m37581a(fileInputStreamM31775a, null);
                            charBuffer.clear();
                            int i12 = 0;
                            while (i12 < i10) {
                                CharBuffer charBuffer2 = charBuffer;
                                charBuffer2.put((char) FILE_BUFFER.get(i12));
                                i12++;
                                charBuffer = charBuffer2;
                            }
                            CharBuffer charBuffer3 = charBuffer;
                            charBuffer3.flip();
                            charBuffer3.limit(i10);
                            z9 = true;
                        } catch (Throwable th) {
                            try {
                                throw th;
                            } catch (Throwable th2) {
                                Closeable.m37581a(fileInputStreamM31775a, th);
                                throw th2;
                            }
                        }
                    } else {
                        logger2.debug("File " + procNetFilePath + " does not exist");
                    }
                } catch (Throwable th3) {
                    logger2.error("The error occurred while reading the '" + procNetFilePath + "' file", th3);
                }
                if (!z9) {
                    return null;
                }
            } else {
                if (!Intrinsics3.m34262b(this.isRootAccessGiven, Boolean.TRUE)) {
                    logger2.error("The device is not rooted, we can't read system files on Android 10 or newer without root");
                    return null;
                }
                CharBuffer CHAR_BUFFER2 = f39809i;
                Intrinsics3.m34266f(CHAR_BUFFER2, "CHAR_BUFFER");
                if (!m38006q(procNetFilePath, CHAR_BUFFER2)) {
                    return null;
                }
            }
            CharBuffer CHAR_BUFFER3 = f39809i;
            if (CHAR_BUFFER3.limit() == 0) {
                f39807g.warn("Proc file contains nothing, path: " + procNetFilePath);
                return null;
            }
            Intrinsics3.m34266f(CHAR_BUFFER3, "CHAR_BUFFER");
            Logger2 logger3 = f39807g;
            try {
                Matcher matcher = parserPattern.matcher(CHAR_BUFFER3);
                while (matcher.find()) {
                    String strGroup = matcher.group(1);
                    if (strGroup == null) {
                        f39807g.mo1130n("Source address not found, the matcher " + matcher);
                        break;
                    }
                    Intrinsics3.m34264d(strGroup);
                    String strGroup2 = matcher.group(2);
                    if (strGroup2 == null) {
                        f39807g.mo1130n("Source port not found, the matcher: " + matcher);
                        break;
                    }
                    Intrinsics3.m34264d(strGroup2);
                    String strGroup3 = matcher.group(6);
                    if (strGroup3 == null) {
                        f39807g.mo1130n("Uid not found the matcher: " + matcher);
                        break;
                    }
                    Intrinsics3.m34264d(strGroup3);
                    Integer numValueOf = Integer.valueOf(strGroup2, 16);
                    int port = sourceAddress.getPort();
                    if (numValueOf != null && numValueOf.intValue() == port) {
                        InetSocketAddress inetSocketAddressM37994d = m37994d(strGroup, strGroup2);
                        if (Intrinsics3.m34262b(inetSocketAddressM37994d, sourceAddress)) {
                            if (!nullifyDestination) {
                                String strGroup4 = matcher.group(3);
                                if (strGroup4 != null) {
                                    Intrinsics3.m34264d(strGroup4);
                                    String strGroup5 = matcher.group(4);
                                    if (strGroup5 != null) {
                                        Intrinsics3.m34264d(strGroup5);
                                        InetSocketAddress inetSocketAddressM37994d2 = m37994d(strGroup4, strGroup5);
                                        if (inetSocketAddressM37994d2 == null || (address = inetSocketAddressM37994d2.getAddress()) == null || address.isAnyLocalAddress()) {
                                            inetSocketAddressM37994d2 = destination == null ? null : destination;
                                        }
                                        Integer numValueOf2 = Integer.valueOf(strGroup3);
                                        Intrinsics3.m34264d(numValueOf2);
                                        connectionInfoM37991a = m37991a(inetSocketAddressM37994d, inetSocketAddressM37994d2, numValueOf2.intValue());
                                        break;
                                    }
                                    f39807g.mo1130n("Destination port not found, the matcher: " + matcher);
                                    break;
                                }
                                f39807g.mo1130n("Destination address not found, the mather: " + matcher);
                                break;
                            }
                            Integer numValueOf3 = Integer.valueOf(strGroup3);
                            Intrinsics3.m34264d(numValueOf3);
                            connectionInfoM37991a = m37991a(inetSocketAddressM37994d, inetSocketAddressM37994d2, numValueOf3.intValue());
                            break;
                        }
                    }
                }
            } catch (Throwable th4) {
                logger3.error("The error occurred while finding the connection info from the /proc/net table", th4);
            }
            return connectionInfoM37991a;
        } catch (Throwable th5) {
            logger2.error("The error occurred while finding the connection info from '" + procNetFilePath + "' file", th5);
            return null;
        }
    }

    /* JADX INFO: renamed from: l */
    public final ConnectionInfo m38001l(long id) {
        Connection2 connection2 = this.connections.get(Long.valueOf(id));
        if (connection2 != null) {
            return connection2.getInfo();
        }
        return null;
    }

    /* JADX INFO: renamed from: m */
    public final String m38002m(int uid) {
        Logger2 logger2 = f39807g;
        try {
            String[] packagesForUid = this.packageManager.getPackagesForUid(uid);
            if (packagesForUid == null) {
                return null;
            }
            Intrinsics3.m34264d(packagesForUid);
            return (String) _Arrays.m28470J(packagesForUid);
        } catch (Throwable th) {
            logger2.error("Error getting package name, uid=" + uid, th);
            return null;
        }
    }

    /* JADX INFO: renamed from: n */
    public final boolean m38003n(int number) {
        int iAddAndGet = this.socketsCount.addAndGet(number);
        Logger2 logger2 = f39807g;
        logger2.debug("Sockets count increased on " + number + ", total count: " + iAddAndGet);
        long openDescriptorsLimit = CoreLibs.getOpenDescriptorsLimit() - 100;
        if (iAddAndGet <= openDescriptorsLimit) {
            return true;
        }
        logger2.mo1120a("The number of open connections has been maxed out. Current limit: " + openDescriptorsLimit);
        return false;
    }

    /* JADX INFO: renamed from: o */
    public final boolean m38004o(long id) {
        ConnectionRequestResult requestResult;
        Connection2 connection2 = this.connections.get(Long.valueOf(id));
        return ((connection2 == null || (requestResult = connection2.getRequestResult()) == null) ? null : requestResult.getResultType()) == ConnectionRequestResultType.BYPASS;
    }

    /* JADX INFO: renamed from: p */
    public final boolean m38005p(long id) {
        ConnectionRequestResult requestResult;
        Connection2 connection2 = this.connections.get(Long.valueOf(id));
        return ((connection2 == null || (requestResult = connection2.getRequestResult()) == null) ? null : requestResult.getResultType()) == ConnectionRequestResultType.REDIRECT;
    }

    /* JADX INFO: renamed from: q */
    public final boolean m38006q(String procFilePath, CharBuffer buffer) {
        Logger2 logger2 = f39807g;
        try {
            ShellResult.a aVarM6352a = Scp343.f5406a.m6352a("cat " + procFilePath, buffer);
            aVarM6352a.get();
            if (!aVarM6352a.getCanceled()) {
                return true;
            }
            logger2.warn("Buffer was exhausted while reading the '" + procFilePath + "' file");
            return false;
        } catch (Throwable th) {
            logger2.error("The error occurred while reading the '" + procFilePath + "' file under root", th);
            return false;
        }
    }

    /* JADX INFO: renamed from: r */
    public final void m38007r(long id) {
        this.connections.remove(Long.valueOf(id));
    }

    /* JADX INFO: renamed from: s */
    public final String m38008s(int uid) {
        if (uid == -1) {
            f39807g.info("Invalid UID is returned which means that connection not found");
            return "com.adguard.system";
        }
        String strM39926c = ReservedApps.f41794a.m39926c(uid);
        if (strM39926c != null || (strM39926c = m38002m(uid)) != null) {
            return strM39926c;
        }
        f39807g.warn("Cannot find packages for uid " + uid);
        return "com.adguard.system";
    }

    /* JADX INFO: renamed from: t */
    public final void m38009t(long id, ConnectionInfo info, ConnectionRequestResult requestResult) {
        Intrinsics3.m34267g(info, "info");
        Intrinsics3.m34267g(requestResult, "requestResult");
        this.connections.put(Long.valueOf(id), new Connection2(info, requestResult));
    }

    /* JADX INFO: renamed from: u */
    public final InetAddress m38010u(String str) {
        byte[] bArr = new byte[4];
        for (int i10 = 0; i10 < 4; i10++) {
            int i11 = i10 * 2;
            String strSubstring = str.substring(i11, i11 + 2);
            Intrinsics3.m34266f(strSubstring, "substring(...)");
            bArr[3 - i10] = (byte) Integer.parseInt(strSubstring, CharJVM.m8842a(16));
        }
        return C0661e.m3762y(C0661e.f2609n, bArr, false, 2, null);
    }

    /* JADX INFO: renamed from: v */
    public final InetAddress m38011v(String str) {
        byte[] bArr = new byte[16];
        ByteBuffer byteBufferOrder = ByteBuffer.wrap(bArr).order(ByteOrder.nativeOrder());
        int i10 = 0;
        while (i10 < 4) {
            int i11 = i10 * 8;
            i10++;
            String strSubstring = str.substring(i11, i10 * 8);
            Intrinsics3.m34266f(strSubstring, "substring(...)");
            byteBufferOrder.putInt(UStrings.m8832b(strSubstring, 16));
        }
        return C0661e.m3762y(C0661e.f2609n, bArr, false, 2, null);
    }
}
