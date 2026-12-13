package p070H;

import java.util.List;
import p546z1.PersistedFirewallNotificationRule;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: H.z, reason: use source file name and from toString */
/* JADX INFO: compiled from: FirewallNotificationRule.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B'\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0004\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\t2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u000f¨\u0006\u0017"}, m34209d2 = {"LH/z;", "Lz1/k;", "", "uid", "<init>", "(I)V", "", "", "packageNames", "", "notificationEnabled", "(ILjava/util/List;Z)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "j", "I", "getUid", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final /* data */ class FirewallNotificationRule extends PersistedFirewallNotificationRule {

    /* JADX INFO: renamed from: j, reason: from kotlin metadata and from toString */
    public final int uid;

    public FirewallNotificationRule(int i10) {
        super(null, false, 3, null);
        this.uid = i10;
    }

    @Override // p546z1.PersistedFirewallNotificationRule
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof FirewallNotificationRule) && this.uid == ((FirewallNotificationRule) other).uid;
    }

    @Override // p546z1.PersistedFirewallNotificationRule
    public int hashCode() {
        return Integer.hashCode(this.uid);
    }

    @Override // p546z1.PersistedFirewallNotificationRule
    public String toString() {
        return "FirewallNotificationRule(uid=" + this.uid + ")";
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FirewallNotificationRule(int i10, List<String> packageNames, boolean z9) {
        this(i10);
        Intrinsics3.m34267g(packageNames, "packageNames");
        m40652f(packageNames);
        m40651e(z9);
    }
}
