package p213V2;

import p568kotlin.Metadata;

/* JADX INFO: renamed from: V2.i, reason: use source file name and from toString */
/* JADX INFO: compiled from: FilterRequestsViewModel.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000e\u001a\u00020\u00022\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0011\u001a\u0004\b\u0010\u0010\u0013¨\u0006\u0014"}, m34209d2 = {"LV2/i;", "", "", "isFirewallSelected", "isConnectionSelected", "<init>", "(ZZ)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Z", "b", "()Z", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final /* data */ class ConnectionGroupSelection {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final boolean isFirewallSelected;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final boolean isConnectionSelected;

    public ConnectionGroupSelection(boolean z9, boolean z10) {
        this.isFirewallSelected = z9;
        this.isConnectionSelected = z10;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final boolean getIsConnectionSelected() {
        return this.isConnectionSelected;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final boolean getIsFirewallSelected() {
        return this.isFirewallSelected;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ConnectionGroupSelection)) {
            return false;
        }
        ConnectionGroupSelection connectionGroupSelection = (ConnectionGroupSelection) other;
        return this.isFirewallSelected == connectionGroupSelection.isFirewallSelected && this.isConnectionSelected == connectionGroupSelection.isConnectionSelected;
    }

    public int hashCode() {
        return (Boolean.hashCode(this.isFirewallSelected) * 31) + Boolean.hashCode(this.isConnectionSelected);
    }

    public String toString() {
        return "ConnectionGroupSelection(isFirewallSelected=" + this.isFirewallSelected + ", isConnectionSelected=" + this.isConnectionSelected + ")";
    }
}
