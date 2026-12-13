package p070H;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import p234X3.JsonDeserializable;
import p234X3.JsonSerializable2;
import p291c4.DeserializedJsonView;
import p291c4.SerializedJsonView;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: H.B, reason: use source file name and from toString */
/* JADX INFO: compiled from: GlobalFirewallRule.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0014\b\u0086\b\u0018\u0000 (2\u00020\u0001:\u0001\u001bB/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0017\u001a\u00020\u00022\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\"\u0010\u0004\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010\u001a\u001a\u0004\b \u0010\u001c\"\u0004\b!\u0010\u001eR\"\u0010\u0005\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\"\u0010\u001a\u001a\u0004\b#\u0010\u001c\"\u0004\b$\u0010\u001eR\"\u0010\u0006\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b%\u0010\u001a\u001a\u0004\b&\u0010\u001c\"\u0004\b\u001f\u0010\u001eR\"\u0010\u0007\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b'\u0010\u001a\u001a\u0004\b\u0019\u0010\u001c\"\u0004\b\"\u0010\u001e¨\u0006)"}, m34209d2 = {"LH/B;", "LX3/b;", "", "internetOnCellularIsAllowed", "internetOnCellularIsAllowedWhenScreenTurnedOff", "internetOnWiFiIsAllowed", "internetOnWiFiIsAllowedWhenScreenTurnedOff", "internetRoamingState", "<init>", "(ZZZZZ)V", "Lc4/b;", "view", "Le7/E;", "serialize", "(Lc4/b;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "e", "Z", "a", "()Z", "f", "(Z)V", IntegerTokenConverter.CONVERTER_KEY, "b", "g", "j", "c", "h", "k", DateTokenConverter.CONVERTER_KEY, "l", "m", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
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

    /* JADX INFO: renamed from: H.B$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: GlobalFirewallRule.kt */
    @Metadata(m34208d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m34209d2 = {"LH/B$a;", "LX3/a;", "LH/B;", "<init>", "()V", "Lc4/a;", "view", "b", "(Lc4/a;)LH/B;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class Companion implements JsonDeserializable<GlobalFirewallRule> {
        public Companion() {
        }

        @Override // p234X3.JsonDeserializable
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public GlobalFirewallRule mo0a(DeserializedJsonView view) {
            Intrinsics3.m34267g(view, "view");
            Boolean boolMo13969g = view.mo13969g("internetOnCellularIsAllowed");
            boolean zBooleanValue = boolMo13969g != null ? boolMo13969g.booleanValue() : true;
            Boolean boolMo13969g2 = view.mo13969g("internetOnCellularIsAllowedWhenScreenTurnedOff");
            boolean zBooleanValue2 = boolMo13969g2 != null ? boolMo13969g2.booleanValue() : true;
            Boolean boolMo13969g3 = view.mo13969g("internetOnWiFiIsAllowed");
            boolean zBooleanValue3 = boolMo13969g3 != null ? boolMo13969g3.booleanValue() : true;
            Boolean boolMo13969g4 = view.mo13969g("internetOnWiFiIsAllowedWhenScreenTurnedOff");
            boolean zBooleanValue4 = boolMo13969g4 != null ? boolMo13969g4.booleanValue() : true;
            Boolean boolMo13969g5 = view.mo13969g("internetRoamingState");
            return new GlobalFirewallRule(zBooleanValue, zBooleanValue2, zBooleanValue3, zBooleanValue4, boolMo13969g5 != null ? boolMo13969g5.booleanValue() : true);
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

    /* JADX INFO: renamed from: f */
    public final void m4058f(boolean z9) {
        this.internetOnCellularIsAllowed = z9;
    }

    /* JADX INFO: renamed from: g */
    public final void m4059g(boolean z9) {
        this.internetOnCellularIsAllowedWhenScreenTurnedOff = z9;
    }

    /* JADX INFO: renamed from: h */
    public final void m4060h(boolean z9) {
        this.internetOnWiFiIsAllowed = z9;
    }

    public int hashCode() {
        return (((((((Boolean.hashCode(this.internetOnCellularIsAllowed) * 31) + Boolean.hashCode(this.internetOnCellularIsAllowedWhenScreenTurnedOff)) * 31) + Boolean.hashCode(this.internetOnWiFiIsAllowed)) * 31) + Boolean.hashCode(this.internetOnWiFiIsAllowedWhenScreenTurnedOff)) * 31) + Boolean.hashCode(this.internetRoamingState);
    }

    /* JADX INFO: renamed from: i */
    public final void m4061i(boolean z9) {
        this.internetOnWiFiIsAllowedWhenScreenTurnedOff = z9;
    }

    /* JADX INFO: renamed from: j */
    public final void m4062j(boolean z9) {
        this.internetRoamingState = z9;
    }

    @Override // p234X3.JsonSerializable2
    public void serialize(SerializedJsonView view) {
        Intrinsics3.m34267g(view, "view");
        view.mo14007o("internetOnCellularIsAllowed", Boolean.valueOf(this.internetOnCellularIsAllowed));
        view.mo14007o("internetOnCellularIsAllowedWhenScreenTurnedOff", Boolean.valueOf(this.internetOnCellularIsAllowedWhenScreenTurnedOff));
        view.mo14007o("internetOnWiFiIsAllowed", Boolean.valueOf(this.internetOnWiFiIsAllowed));
        view.mo14007o("internetOnWiFiIsAllowedWhenScreenTurnedOff", Boolean.valueOf(this.internetOnWiFiIsAllowedWhenScreenTurnedOff));
        view.mo14007o("internetRoamingState", Boolean.valueOf(this.internetRoamingState));
    }

    public String toString() {
        return "GlobalFirewallRule(internetOnCellularIsAllowed=" + this.internetOnCellularIsAllowed + ", internetOnCellularIsAllowedWhenScreenTurnedOff=" + this.internetOnCellularIsAllowedWhenScreenTurnedOff + ", internetOnWiFiIsAllowed=" + this.internetOnWiFiIsAllowed + ", internetOnWiFiIsAllowedWhenScreenTurnedOff=" + this.internetOnWiFiIsAllowedWhenScreenTurnedOff + ", internetRoamingState=" + this.internetRoamingState + ")";
    }
}
