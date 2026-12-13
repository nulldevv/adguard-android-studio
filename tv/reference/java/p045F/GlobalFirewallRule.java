package p045F;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import p238a3.JsonDeserializable;
import p238a3.JsonSerializable2;
import p303f3.DeserializedJsonView;
import p303f3.SerializedJsonView;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: F.B, reason: use source file name and from toString */
/* JADX INFO: compiled from: GlobalFirewallRule.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0016\b\u0086\b\u0018\u0000 *2\u00020\u0001:\u0001\u001bB/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0017\u001a\u00020\u00022\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\"\u0010\u0004\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010\u001a\u001a\u0004\b \u0010\u001c\"\u0004\b!\u0010\u001eR\"\u0010\u0005\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\"\u0010\u001a\u001a\u0004\b#\u0010\u001c\"\u0004\b$\u0010\u001eR\"\u0010\u0006\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b%\u0010\u001a\u001a\u0004\b&\u0010\u001c\"\u0004\b'\u0010\u001eR\"\u0010\u0007\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b(\u0010\u001a\u001a\u0004\b\u0019\u0010\u001c\"\u0004\b)\u0010\u001e¨\u0006+"}, m19802d2 = {"LF/B;", "La3/b;", "", "internetOnCellularIsAllowed", "internetOnCellularIsAllowedWhenScreenTurnedOff", "internetOnWiFiIsAllowed", "internetOnWiFiIsAllowedWhenScreenTurnedOff", "internetRoamingState", "<init>", "(ZZZZZ)V", "Lf3/b;", "view", "Lm6/E;", "serialize", "(Lf3/b;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "e", "Z", "a", "()Z", "setInternetOnCellularIsAllowed", "(Z)V", IntegerTokenConverter.CONVERTER_KEY, "b", "setInternetOnCellularIsAllowedWhenScreenTurnedOff", "j", "c", "setInternetOnWiFiIsAllowed", "k", DateTokenConverter.CONVERTER_KEY, "setInternetOnWiFiIsAllowedWhenScreenTurnedOff", "l", "setInternetRoamingState", "m", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final /* data */ class GlobalFirewallRule implements JsonSerializable2 {

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    public boolean internetOnCellularIsAllowed;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
    public boolean internetOnCellularIsAllowedWhenScreenTurnedOff;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata and from toString */
    public boolean internetOnWiFiIsAllowed;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata and from toString */
    public boolean internetOnWiFiIsAllowedWhenScreenTurnedOff;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata and from toString */
    public boolean internetRoamingState;

    /* JADX INFO: renamed from: F.B$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: GlobalFirewallRule.kt */
    @Metadata(m19801d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m19802d2 = {"LF/B$a;", "La3/a;", "LF/B;", "<init>", "()V", "Lf3/a;", "view", "b", "(Lf3/a;)LF/B;", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class Companion implements JsonDeserializable<GlobalFirewallRule> {
        public Companion() {
        }

        @Override // p238a3.JsonDeserializable
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public GlobalFirewallRule mo7a(DeserializedJsonView view) {
            Intrinsics.m19859f(view, "view");
            Boolean boolMo10213g = view.mo10213g("internetOnCellularIsAllowed");
            boolean zBooleanValue = boolMo10213g != null ? boolMo10213g.booleanValue() : true;
            Boolean boolMo10213g2 = view.mo10213g("internetOnCellularIsAllowedWhenScreenTurnedOff");
            boolean zBooleanValue2 = boolMo10213g2 != null ? boolMo10213g2.booleanValue() : true;
            Boolean boolMo10213g3 = view.mo10213g("internetOnWiFiIsAllowed");
            boolean zBooleanValue3 = boolMo10213g3 != null ? boolMo10213g3.booleanValue() : true;
            Boolean boolMo10213g4 = view.mo10213g("internetOnWiFiIsAllowedWhenScreenTurnedOff");
            boolean zBooleanValue4 = boolMo10213g4 != null ? boolMo10213g4.booleanValue() : true;
            Boolean boolMo10213g5 = view.mo10213g("internetRoamingState");
            return new GlobalFirewallRule(zBooleanValue, zBooleanValue2, zBooleanValue3, zBooleanValue4, boolMo10213g5 != null ? boolMo10213g5.booleanValue() : true);
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public GlobalFirewallRule(boolean z9, boolean z10, boolean z11, boolean z12, boolean z13) {
        this.internetOnCellularIsAllowed = z9;
        this.internetOnCellularIsAllowedWhenScreenTurnedOff = z10;
        this.internetOnWiFiIsAllowed = z11;
        this.internetOnWiFiIsAllowedWhenScreenTurnedOff = z12;
        this.internetRoamingState = z13;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final boolean getInternetOnCellularIsAllowed() {
        return this.internetOnCellularIsAllowed;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final boolean getInternetOnCellularIsAllowedWhenScreenTurnedOff() {
        return this.internetOnCellularIsAllowedWhenScreenTurnedOff;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final boolean getInternetOnWiFiIsAllowed() {
        return this.internetOnWiFiIsAllowed;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final boolean getInternetOnWiFiIsAllowedWhenScreenTurnedOff() {
        return this.internetOnWiFiIsAllowedWhenScreenTurnedOff;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final boolean getInternetRoamingState() {
        return this.internetRoamingState;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GlobalFirewallRule)) {
            return false;
        }
        GlobalFirewallRule globalFirewallRule = (GlobalFirewallRule) other;
        return this.internetOnCellularIsAllowed == globalFirewallRule.internetOnCellularIsAllowed && this.internetOnCellularIsAllowedWhenScreenTurnedOff == globalFirewallRule.internetOnCellularIsAllowedWhenScreenTurnedOff && this.internetOnWiFiIsAllowed == globalFirewallRule.internetOnWiFiIsAllowed && this.internetOnWiFiIsAllowedWhenScreenTurnedOff == globalFirewallRule.internetOnWiFiIsAllowedWhenScreenTurnedOff && this.internetRoamingState == globalFirewallRule.internetRoamingState;
    }

    public int hashCode() {
        return (((((((Boolean.hashCode(this.internetOnCellularIsAllowed) * 31) + Boolean.hashCode(this.internetOnCellularIsAllowedWhenScreenTurnedOff)) * 31) + Boolean.hashCode(this.internetOnWiFiIsAllowed)) * 31) + Boolean.hashCode(this.internetOnWiFiIsAllowedWhenScreenTurnedOff)) * 31) + Boolean.hashCode(this.internetRoamingState);
    }

    @Override // p238a3.JsonSerializable2
    public void serialize(SerializedJsonView view) {
        Intrinsics.m19859f(view, "view");
        view.mo10246l("internetOnCellularIsAllowed", Boolean.valueOf(this.internetOnCellularIsAllowed));
        view.mo10246l("internetOnCellularIsAllowedWhenScreenTurnedOff", Boolean.valueOf(this.internetOnCellularIsAllowedWhenScreenTurnedOff));
        view.mo10246l("internetOnWiFiIsAllowed", Boolean.valueOf(this.internetOnWiFiIsAllowed));
        view.mo10246l("internetOnWiFiIsAllowedWhenScreenTurnedOff", Boolean.valueOf(this.internetOnWiFiIsAllowedWhenScreenTurnedOff));
        view.mo10246l("internetRoamingState", Boolean.valueOf(this.internetRoamingState));
    }

    public String toString() {
        return "GlobalFirewallRule(internetOnCellularIsAllowed=" + this.internetOnCellularIsAllowed + ", internetOnCellularIsAllowedWhenScreenTurnedOff=" + this.internetOnCellularIsAllowedWhenScreenTurnedOff + ", internetOnWiFiIsAllowed=" + this.internetOnWiFiIsAllowed + ", internetOnWiFiIsAllowedWhenScreenTurnedOff=" + this.internetOnWiFiIsAllowedWhenScreenTurnedOff + ", internetRoamingState=" + this.internetRoamingState + ")";
    }
}
