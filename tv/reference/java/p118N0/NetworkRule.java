package p118N0;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import com.adguard.corelibs.network.Protocol;
import java.net.InetSocketAddress;
import p391o1.PortRange;
import p456u6.EnumEntries;
import p456u6.EnumEntries2;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: N0.b, reason: use source file name */
/* JADX INFO: compiled from: NetworkRule.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001:\u0001\u0012B;\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ%\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0015\u001a\u00020\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b\u001f\u0010!R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b\"\u0010$R$\u0010\n\u001a\u0004\u0018\u00010%8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*¨\u0006+"}, m19802d2 = {"LN0/b;", "", "LN0/b$a;", "action", "Lcom/adguard/corelibs/network/Protocol;", "protocol", "", "destinationAddress", "Lo1/o;", "destinationPortRange", "redirectAddress", "", "redirectPort", "<init>", "(LN0/b$a;Lcom/adguard/corelibs/network/Protocol;Ljava/lang/String;Lo1/o;Ljava/lang/String;I)V", "remoteHost", "remotePort", "", "a", "(Ljava/lang/String;ILcom/adguard/corelibs/network/Protocol;)Z", "other", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "LN0/b$a;", "b", "()LN0/b$a;", "Lcom/adguard/corelibs/network/Protocol;", "e", "()Lcom/adguard/corelibs/network/Protocol;", "c", "Ljava/lang/String;", "()Ljava/lang/String;", DateTokenConverter.CONVERTER_KEY, "Lo1/o;", "()Lo1/o;", "Ljava/net/InetSocketAddress;", "Ljava/net/InetSocketAddress;", "f", "()Ljava/net/InetSocketAddress;", "setRedirectAddress", "(Ljava/net/InetSocketAddress;)V", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class NetworkRule {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final a action;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Protocol protocol;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final String destinationAddress;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final PortRange destinationPortRange;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public InetSocketAddress redirectAddress;

    /* JADX INFO: renamed from: N0.b$a */
    /* JADX INFO: compiled from: NetworkRule.kt */
    @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004¨\u0006\u0005"}, m19802d2 = {"LN0/b$a;", "", "<init>", "(Ljava/lang/String;I)V", "Redirect", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public enum a {
        Redirect;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntries2.m25252a(values());

        public static EnumEntries<a> getEntries() {
            return $ENTRIES;
        }
    }

    public NetworkRule(a action, Protocol protocol, String str, PortRange destinationPortRange, String str2, int i9) {
        Intrinsics.m19859f(action, "action");
        Intrinsics.m19859f(protocol, "protocol");
        Intrinsics.m19859f(destinationPortRange, "destinationPortRange");
        this.action = action;
        this.protocol = protocol;
        this.destinationAddress = str;
        this.destinationPortRange = destinationPortRange;
        this.redirectAddress = (str2 == null || i9 <= 0) ? null : new InetSocketAddress(str2, i9);
    }

    /* JADX INFO: renamed from: a */
    public final boolean m4293a(String remoteHost, int remotePort, Protocol protocol) {
        Intrinsics.m19859f(remoteHost, "remoteHost");
        Intrinsics.m19859f(protocol, "protocol");
        String str = this.destinationAddress;
        return (str == null || Intrinsics.m19854a(str, remoteHost)) && this.destinationPortRange.m22514a(remotePort) && this.protocol == protocol;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final a getAction() {
        return this.action;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getDestinationAddress() {
        return this.destinationAddress;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final PortRange getDestinationPortRange() {
        return this.destinationPortRange;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final Protocol getProtocol() {
        return this.protocol;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NetworkRule)) {
            return false;
        }
        NetworkRule networkRule = (NetworkRule) other;
        return this.action == networkRule.action && this.protocol == networkRule.protocol && Intrinsics.m19854a(this.destinationAddress, networkRule.destinationAddress) && Intrinsics.m19854a(this.destinationPortRange, networkRule.destinationPortRange) && Intrinsics.m19854a(this.redirectAddress, networkRule.redirectAddress);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final InetSocketAddress getRedirectAddress() {
        return this.redirectAddress;
    }

    public int hashCode() {
        int iHashCode = ((this.action.hashCode() * 31) + this.protocol.hashCode()) * 31;
        String str = this.destinationAddress;
        int iHashCode2 = (((iHashCode + (str != null ? str.hashCode() : 0)) * 31) + this.destinationPortRange.hashCode()) * 31;
        InetSocketAddress inetSocketAddress = this.redirectAddress;
        return iHashCode2 + (inetSocketAddress != null ? inetSocketAddress.hashCode() : 0);
    }
}
