package p546z1;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.util.List;
import p234X3.JsonDeserializable;
import p234X3.JsonSerializable2;
import p291c4.DeserializedJsonView;
import p291c4.SerializedJsonView;
import p323e7.Unit;
import p334f7.Collections4;
import p334f7._Collections;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.functions.Function2;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: z1.l, reason: use source file name and from toString */
/* JADX INFO: compiled from: PersistentCustomFirewallRuleBundle.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0017\b\u0016\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002BS\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0018\u001a\u00020\u00062\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0096\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u001d\u0010\u001eR(\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R$\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(\"\u0004\b%\u0010)R$\u0010\b\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b*\u0010&\u001a\u0004\b+\u0010(\"\u0004\b*\u0010)R$\u0010\t\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b,\u0010&\u001a\u0004\b\u001f\u0010(\"\u0004\b,\u0010)R$\u0010\n\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b-\u0010&\u001a\u0004\b.\u0010(\"\u0004\b-\u0010)R$\u0010\u000b\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b/\u0010&\u001a\u0004\b0\u0010(\"\u0004\b/\u0010)¨\u00061"}, m34209d2 = {"Lz1/l;", "LX3/b;", "LX3/a;", "", "", "packageNames", "", "internetOnCellularIsAllowed", "internetOnCellularIsAllowedWhenScreenTurnedOff", "internetOnWiFiIsAllowed", "internetOnWiFiIsAllowedWhenScreenTurnedOff", "internetRoamingState", "<init>", "(Ljava/util/List;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;)V", "Lc4/b;", "view", "Le7/E;", "serialize", "(Lc4/b;)V", "Lc4/a;", "b", "(Lc4/a;)Lz1/l;", "", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "()Ljava/lang/String;", "e", "Ljava/util/List;", "h", "()Ljava/util/List;", "n", "(Ljava/util/List;)V", IntegerTokenConverter.CONVERTER_KEY, "Ljava/lang/Boolean;", "c", "()Ljava/lang/Boolean;", "(Ljava/lang/Boolean;)V", "j", DateTokenConverter.CONVERTER_KEY, "k", "l", "f", "m", "g", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public class PersistentCustomFirewallRuleBundle implements JsonSerializable2, JsonDeserializable<PersistentCustomFirewallRuleBundle> {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    public List<String> packageNames;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
    public Boolean internetOnCellularIsAllowed;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata and from toString */
    public Boolean internetOnCellularIsAllowedWhenScreenTurnedOff;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata and from toString */
    public Boolean internetOnWiFiIsAllowed;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata and from toString */
    public Boolean internetOnWiFiIsAllowedWhenScreenTurnedOff;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata and from toString */
    public Boolean internetRoamingState;

    /* JADX INFO: renamed from: z1.l$a */
    /* JADX INFO: compiled from: PersistentCustomFirewallRuleBundle.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/a;", "it", "", "a", "(Lc4/a;)Ljava/lang/String;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class a extends Lambda implements Function1<DeserializedJsonView, String> {

        /* JADX INFO: renamed from: e */
        public static final a f42309e = new a();

        public a() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke(DeserializedJsonView it) {
            Intrinsics3.m34267g(it, "it");
            return it.mo13967e();
        }
    }

    /* JADX INFO: renamed from: z1.l$b */
    /* JADX INFO: compiled from: PersistentCustomFirewallRuleBundle.kt */
    @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"Lc4/b;", "arrayView", "", "packageName", "Le7/E;", "a", "(Lc4/b;Ljava/lang/String;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class b extends Lambda implements Function2<SerializedJsonView, String, Unit> {

        /* JADX INFO: renamed from: e */
        public static final b f42310e = new b();

        public b() {
            super(2);
        }

        /* JADX INFO: renamed from: a */
        public final void m40669a(SerializedJsonView arrayView, String packageName) {
            Intrinsics3.m34267g(arrayView, "arrayView");
            Intrinsics3.m34267g(packageName, "packageName");
            arrayView.mo13999g(packageName);
        }

        @Override // p568kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Unit mo40893invoke(SerializedJsonView serializedJsonView, String str) {
            m40669a(serializedJsonView, str);
            return Unit.f31232a;
        }
    }

    public PersistentCustomFirewallRuleBundle() {
        this(null, null, null, null, null, null, 63, null);
    }

    @Override // p234X3.JsonDeserializable
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public PersistentCustomFirewallRuleBundle mo0a(DeserializedJsonView view) {
        List listM28624m;
        Intrinsics3.m34267g(view, "view");
        Boolean boolMo13969g = view.mo13969g("internetOnCellularIsAllowed");
        Boolean boolMo13969g2 = view.mo13969g("internetOnCellularIsAllowedWhenScreenTurnedOff");
        Boolean boolMo13969g3 = view.mo13969g("internetOnWiFiIsAllowed");
        Boolean boolMo13969g4 = view.mo13969g("internetOnWiFiIsAllowedWhenScreenTurnedOff");
        Boolean boolMo13969g5 = view.mo13969g("internetRoamingState");
        List listMo13975m = view.mo13975m("packageNames", a.f42309e);
        if (listMo13975m == null || (listM28624m = _Collections.m28211i0(listMo13975m)) == null) {
            listM28624m = Collections4.m28624m();
        }
        return new PersistentCustomFirewallRuleBundle(listM28624m, boolMo13969g, boolMo13969g2, boolMo13969g3, boolMo13969g4, boolMo13969g5);
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final Boolean getInternetOnCellularIsAllowed() {
        return this.internetOnCellularIsAllowed;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final Boolean getInternetOnCellularIsAllowedWhenScreenTurnedOff() {
        return this.internetOnCellularIsAllowedWhenScreenTurnedOff;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final Boolean getInternetOnWiFiIsAllowed() {
        return this.internetOnWiFiIsAllowed;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PersistentCustomFirewallRuleBundle)) {
            return false;
        }
        List<String> list = this.packageNames;
        PersistentCustomFirewallRuleBundle persistentCustomFirewallRuleBundle = (PersistentCustomFirewallRuleBundle) other;
        List<String> list2 = persistentCustomFirewallRuleBundle.packageNames;
        if (list != null || list2 != null) {
            if (list != null && list2 != null && list.size() == list2.size()) {
                List listM28198b1 = _Collections.m28198b1(list);
                for (String str : list2) {
                    if (listM28198b1.contains(str)) {
                        listM28198b1.remove(str);
                    }
                }
            }
            return false;
        }
        return Intrinsics3.m34262b(this.internetOnCellularIsAllowed, persistentCustomFirewallRuleBundle.internetOnCellularIsAllowed) && Intrinsics3.m34262b(this.internetOnCellularIsAllowedWhenScreenTurnedOff, persistentCustomFirewallRuleBundle.internetOnCellularIsAllowedWhenScreenTurnedOff) && Intrinsics3.m34262b(this.internetOnWiFiIsAllowed, persistentCustomFirewallRuleBundle.internetOnWiFiIsAllowed) && Intrinsics3.m34262b(this.internetOnWiFiIsAllowedWhenScreenTurnedOff, persistentCustomFirewallRuleBundle.internetOnWiFiIsAllowedWhenScreenTurnedOff) && Intrinsics3.m34262b(this.internetRoamingState, persistentCustomFirewallRuleBundle.internetRoamingState);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final Boolean getInternetOnWiFiIsAllowedWhenScreenTurnedOff() {
        return this.internetOnWiFiIsAllowedWhenScreenTurnedOff;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final Boolean getInternetRoamingState() {
        return this.internetRoamingState;
    }

    /* JADX INFO: renamed from: h */
    public final List<String> m40661h() {
        return this.packageNames;
    }

    public int hashCode() {
        int iHashCode = _Collections.m28202d1(this.packageNames).hashCode() * 31;
        Boolean bool = this.internetOnCellularIsAllowed;
        int iHashCode2 = (iHashCode + (bool != null ? bool.hashCode() : 0)) * 31;
        Boolean bool2 = this.internetOnCellularIsAllowedWhenScreenTurnedOff;
        int iHashCode3 = (iHashCode2 + (bool2 != null ? bool2.hashCode() : 0)) * 31;
        Boolean bool3 = this.internetOnWiFiIsAllowed;
        int iHashCode4 = (iHashCode3 + (bool3 != null ? bool3.hashCode() : 0)) * 31;
        Boolean bool4 = this.internetOnWiFiIsAllowedWhenScreenTurnedOff;
        int iHashCode5 = (iHashCode4 + (bool4 != null ? bool4.hashCode() : 0)) * 31;
        Boolean bool5 = this.internetRoamingState;
        return iHashCode5 + (bool5 != null ? bool5.hashCode() : 0);
    }

    /* JADX INFO: renamed from: i */
    public final void m40662i(Boolean bool) {
        this.internetOnCellularIsAllowed = bool;
    }

    /* JADX INFO: renamed from: j */
    public final void m40663j(Boolean bool) {
        this.internetOnCellularIsAllowedWhenScreenTurnedOff = bool;
    }

    /* JADX INFO: renamed from: k */
    public final void m40664k(Boolean bool) {
        this.internetOnWiFiIsAllowed = bool;
    }

    /* JADX INFO: renamed from: l */
    public final void m40665l(Boolean bool) {
        this.internetOnWiFiIsAllowedWhenScreenTurnedOff = bool;
    }

    /* JADX INFO: renamed from: m */
    public final void m40666m(Boolean bool) {
        this.internetRoamingState = bool;
    }

    /* JADX INFO: renamed from: n */
    public final void m40667n(List<String> list) {
        Intrinsics3.m34267g(list, "<set-?>");
        this.packageNames = list;
    }

    @Override // p234X3.JsonSerializable2
    public void serialize(SerializedJsonView view) {
        Intrinsics3.m34267g(view, "view");
        view.mo14000h("packageNames", this.packageNames, b.f42310e);
        view.mo14007o("internetOnCellularIsAllowed", this.internetOnCellularIsAllowed);
        view.mo14007o("internetOnCellularIsAllowedWhenScreenTurnedOff", this.internetOnCellularIsAllowedWhenScreenTurnedOff);
        view.mo14007o("internetOnWiFiIsAllowed", this.internetOnWiFiIsAllowed);
        view.mo14007o("internetOnWiFiIsAllowedWhenScreenTurnedOff", this.internetOnWiFiIsAllowedWhenScreenTurnedOff);
        view.mo14007o("internetRoamingState", this.internetRoamingState);
    }

    public String toString() {
        return "PersistentCustomFirewallRuleBundle(packageNames=" + this.packageNames + ", internetOnCellularIsAllowed=" + this.internetOnCellularIsAllowed + ", internetOnCellularIsAllowedWhenScreenTurnedOff=" + this.internetOnCellularIsAllowedWhenScreenTurnedOff + ", internetOnWiFiIsAllowed=" + this.internetOnWiFiIsAllowed + ", internetOnWiFiIsAllowedWhenScreenTurnedOff=" + this.internetOnWiFiIsAllowedWhenScreenTurnedOff + ", internetRoamingState=" + this.internetRoamingState + ")";
    }

    public PersistentCustomFirewallRuleBundle(List<String> packageNames, Boolean bool, Boolean bool2, Boolean bool3, Boolean bool4, Boolean bool5) {
        Intrinsics3.m34267g(packageNames, "packageNames");
        this.packageNames = packageNames;
        this.internetOnCellularIsAllowed = bool;
        this.internetOnCellularIsAllowedWhenScreenTurnedOff = bool2;
        this.internetOnWiFiIsAllowed = bool3;
        this.internetOnWiFiIsAllowedWhenScreenTurnedOff = bool4;
        this.internetRoamingState = bool5;
    }

    public /* synthetic */ PersistentCustomFirewallRuleBundle(List list, Boolean bool, Boolean bool2, Boolean bool3, Boolean bool4, Boolean bool5, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? Collections4.m28624m() : list, (i10 & 2) != 0 ? null : bool, (i10 & 4) != 0 ? null : bool2, (i10 & 8) != 0 ? null : bool3, (i10 & 16) != 0 ? null : bool4, (i10 & 32) == 0 ? bool5 : null);
    }
}
