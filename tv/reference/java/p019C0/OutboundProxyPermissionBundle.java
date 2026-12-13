package p019C0;

import java.util.List;
import p391o1.PersistentOutboundProxyPermissionBundle;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: C0.f, reason: use source file name and from toString */
/* JADX INFO: compiled from: OutboundProxyPermissionBundle.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0011\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001cB\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B)\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u0004\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\t2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0096\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0011\"\u0004\b\u0017\u0010\u0005R\u0011\u0010\u001a\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001d"}, m19802d2 = {"LC0/f;", "Lo1/n;", "", "uid", "<init>", "(I)V", "", "", "packageNames", "", "processThroughOutboundProxy", "(ILjava/util/List;Ljava/lang/Boolean;)V", "", "other", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "toString", "()Ljava/lang/String;", "j", "I", "getUid", "setUid", "g", "()Z", "processThroughOutboundProxyOrDefault", "k", "a", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class OutboundProxyPermissionBundle extends PersistentOutboundProxyPermissionBundle {

    /* JADX INFO: renamed from: j, reason: from kotlin metadata and from toString */
    public int uid;

    public OutboundProxyPermissionBundle() {
        this(0, 1, (DefaultConstructorMarker) null);
    }

    @Override // p391o1.PersistentOutboundProxyPermissionBundle
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof OutboundProxyPermissionBundle) && super.equals(other) && this.uid == ((OutboundProxyPermissionBundle) other).uid;
    }

    /* JADX INFO: renamed from: g */
    public final boolean m576g() {
        Boolean processThroughOutboundProxy = getProcessThroughOutboundProxy();
        if (processThroughOutboundProxy != null) {
            return processThroughOutboundProxy.booleanValue();
        }
        return true;
    }

    @Override // p391o1.PersistentOutboundProxyPermissionBundle
    public int hashCode() {
        return (super.hashCode() * 31) + this.uid;
    }

    @Override // p391o1.PersistentOutboundProxyPermissionBundle
    public String toString() {
        return "OutboundProxyPermissionBundle(uid=" + this.uid + ", packageNames=" + m22508c() + ", processThroughOutboundProxy=" + getProcessThroughOutboundProxy() + ")";
    }

    public /* synthetic */ OutboundProxyPermissionBundle(int i9, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? -1 : i9);
    }

    public OutboundProxyPermissionBundle(int i9) {
        super(null, null, 3, null);
        this.uid = i9;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public OutboundProxyPermissionBundle(int i9, List<String> packageNames, Boolean bool) {
        this(i9);
        Intrinsics.m19859f(packageNames, "packageNames");
        m22510e(packageNames);
        m22511f(bool);
    }
}
