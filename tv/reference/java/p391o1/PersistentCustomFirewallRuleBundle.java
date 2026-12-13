package p391o1;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.util.List;
import p238a3.JsonDeserializable;
import p238a3.JsonSerializable2;
import p303f3.DeserializedJsonView;
import p303f3.SerializedJsonView;
import p376m6.Unit;
import p386n6.Collections5;
import p386n6._Collections;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.functions.Function2;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: o1.l, reason: use source file name and from toString */
/* JADX INFO: compiled from: PersistentCustomFirewallRuleBundle.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0017\b\u0016\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002BS\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0018\u001a\u00020\u00062\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0096\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u001d\u0010\u001eR(\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R$\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(\"\u0004\b%\u0010)R$\u0010\b\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b*\u0010&\u001a\u0004\b+\u0010(\"\u0004\b*\u0010)R$\u0010\t\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b,\u0010&\u001a\u0004\b\u001f\u0010(\"\u0004\b,\u0010)R$\u0010\n\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b-\u0010&\u001a\u0004\b.\u0010(\"\u0004\b-\u0010)R$\u0010\u000b\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b/\u0010&\u001a\u0004\b0\u0010(\"\u0004\b/\u0010)¨\u00061"}, m19802d2 = {"Lo1/l;", "La3/b;", "La3/a;", "", "", "packageNames", "", "internetOnCellularIsAllowed", "internetOnCellularIsAllowedWhenScreenTurnedOff", "internetOnWiFiIsAllowed", "internetOnWiFiIsAllowedWhenScreenTurnedOff", "internetRoamingState", "<init>", "(Ljava/util/List;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;)V", "Lf3/b;", "view", "Lm6/E;", "serialize", "(Lf3/b;)V", "Lf3/a;", "b", "(Lf3/a;)Lo1/l;", "", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "()Ljava/lang/String;", "e", "Ljava/util/List;", "h", "()Ljava/util/List;", "n", "(Ljava/util/List;)V", IntegerTokenConverter.CONVERTER_KEY, "Ljava/lang/Boolean;", "c", "()Ljava/lang/Boolean;", "(Ljava/lang/Boolean;)V", "j", DateTokenConverter.CONVERTER_KEY, "k", "l", "f", "m", "g", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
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

    /* JADX INFO: renamed from: o1.l$a */
    /* JADX INFO: compiled from: PersistentCustomFirewallRuleBundle.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Lf3/a;", "it", "", "a", "(Lf3/a;)Ljava/lang/String;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class a extends Lambda implements Function1<DeserializedJsonView, String> {

        /* JADX INFO: renamed from: e */
        public static final a f18960e = new a();

        public a() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke(DeserializedJsonView it) {
            Intrinsics.m19859f(it, "it");
            return it.mo10211e();
        }
    }

    /* JADX INFO: renamed from: o1.l$b */
    /* JADX INFO: compiled from: PersistentCustomFirewallRuleBundle.kt */
    @Metadata(m19801d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m19802d2 = {"Lf3/b;", "arrayView", "", "packageName", "Lm6/E;", "a", "(Lf3/b;Ljava/lang/String;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class b extends Lambda implements Function2<SerializedJsonView, String, Unit> {

        /* JADX INFO: renamed from: e */
        public static final b f18961e = new b();

        public b() {
            super(2);
        }

        /* JADX INFO: renamed from: a */
        public final void m22495a(SerializedJsonView arrayView, String packageName) {
            Intrinsics.m19859f(arrayView, "arrayView");
            Intrinsics.m19859f(packageName, "packageName");
            arrayView.mo10238d(packageName);
        }

        @Override // p522kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Unit mo26418invoke(SerializedJsonView serializedJsonView, String str) {
            m22495a(serializedJsonView, str);
            return Unit.f18551a;
        }
    }

    public PersistentCustomFirewallRuleBundle() {
        this(null, null, null, null, null, null, 63, null);
    }

    @Override // p238a3.JsonDeserializable
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public PersistentCustomFirewallRuleBundle mo7a(DeserializedJsonView view) {
        List listM22325m;
        Intrinsics.m19859f(view, "view");
        Boolean boolMo10213g = view.mo10213g("internetOnCellularIsAllowed");
        Boolean boolMo10213g2 = view.mo10213g("internetOnCellularIsAllowedWhenScreenTurnedOff");
        Boolean boolMo10213g3 = view.mo10213g("internetOnWiFiIsAllowed");
        Boolean boolMo10213g4 = view.mo10213g("internetOnWiFiIsAllowedWhenScreenTurnedOff");
        Boolean boolMo10213g5 = view.mo10213g("internetRoamingState");
        List listMo10219m = view.mo10219m("packageNames", a.f18960e);
        if (listMo10219m == null || (listM22325m = _Collections.m21920j0(listMo10219m)) == null) {
            listM22325m = Collections5.m22325m();
        }
        return new PersistentCustomFirewallRuleBundle(listM22325m, boolMo10213g, boolMo10213g2, boolMo10213g3, boolMo10213g4, boolMo10213g5);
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
                List listM21906b1 = _Collections.m21906b1(list);
                for (String str : list2) {
                    if (listM21906b1.contains(str)) {
                        listM21906b1.remove(str);
                    }
                }
            }
            return false;
        }
        return Intrinsics.m19854a(this.internetOnCellularIsAllowed, persistentCustomFirewallRuleBundle.internetOnCellularIsAllowed) && Intrinsics.m19854a(this.internetOnCellularIsAllowedWhenScreenTurnedOff, persistentCustomFirewallRuleBundle.internetOnCellularIsAllowedWhenScreenTurnedOff) && Intrinsics.m19854a(this.internetOnWiFiIsAllowed, persistentCustomFirewallRuleBundle.internetOnWiFiIsAllowed) && Intrinsics.m19854a(this.internetOnWiFiIsAllowedWhenScreenTurnedOff, persistentCustomFirewallRuleBundle.internetOnWiFiIsAllowedWhenScreenTurnedOff) && Intrinsics.m19854a(this.internetRoamingState, persistentCustomFirewallRuleBundle.internetRoamingState);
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
    public final List<String> m22487h() {
        return this.packageNames;
    }

    public int hashCode() {
        int iHashCode = _Collections.m21910d1(this.packageNames).hashCode() * 31;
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
    public final void m22488i(Boolean bool) {
        this.internetOnCellularIsAllowed = bool;
    }

    /* JADX INFO: renamed from: j */
    public final void m22489j(Boolean bool) {
        this.internetOnCellularIsAllowedWhenScreenTurnedOff = bool;
    }

    /* JADX INFO: renamed from: k */
    public final void m22490k(Boolean bool) {
        this.internetOnWiFiIsAllowed = bool;
    }

    /* JADX INFO: renamed from: l */
    public final void m22491l(Boolean bool) {
        this.internetOnWiFiIsAllowedWhenScreenTurnedOff = bool;
    }

    /* JADX INFO: renamed from: m */
    public final void m22492m(Boolean bool) {
        this.internetRoamingState = bool;
    }

    /* JADX INFO: renamed from: n */
    public final void m22493n(List<String> list) {
        Intrinsics.m19859f(list, "<set-?>");
        this.packageNames = list;
    }

    @Override // p238a3.JsonSerializable2
    public void serialize(SerializedJsonView view) {
        Intrinsics.m19859f(view, "view");
        view.mo10239e("packageNames", this.packageNames, b.f18961e);
        view.mo10246l("internetOnCellularIsAllowed", this.internetOnCellularIsAllowed);
        view.mo10246l("internetOnCellularIsAllowedWhenScreenTurnedOff", this.internetOnCellularIsAllowedWhenScreenTurnedOff);
        view.mo10246l("internetOnWiFiIsAllowed", this.internetOnWiFiIsAllowed);
        view.mo10246l("internetOnWiFiIsAllowedWhenScreenTurnedOff", this.internetOnWiFiIsAllowedWhenScreenTurnedOff);
        view.mo10246l("internetRoamingState", this.internetRoamingState);
    }

    public String toString() {
        return "PersistentCustomFirewallRuleBundle(packageNames=" + this.packageNames + ", internetOnCellularIsAllowed=" + this.internetOnCellularIsAllowed + ", internetOnCellularIsAllowedWhenScreenTurnedOff=" + this.internetOnCellularIsAllowedWhenScreenTurnedOff + ", internetOnWiFiIsAllowed=" + this.internetOnWiFiIsAllowed + ", internetOnWiFiIsAllowedWhenScreenTurnedOff=" + this.internetOnWiFiIsAllowedWhenScreenTurnedOff + ", internetRoamingState=" + this.internetRoamingState + ")";
    }

    public PersistentCustomFirewallRuleBundle(List<String> packageNames, Boolean bool, Boolean bool2, Boolean bool3, Boolean bool4, Boolean bool5) {
        Intrinsics.m19859f(packageNames, "packageNames");
        this.packageNames = packageNames;
        this.internetOnCellularIsAllowed = bool;
        this.internetOnCellularIsAllowedWhenScreenTurnedOff = bool2;
        this.internetOnWiFiIsAllowed = bool3;
        this.internetOnWiFiIsAllowedWhenScreenTurnedOff = bool4;
        this.internetRoamingState = bool5;
    }

    public /* synthetic */ PersistentCustomFirewallRuleBundle(List list, Boolean bool, Boolean bool2, Boolean bool3, Boolean bool4, Boolean bool5, int i9, DefaultConstructorMarker defaultConstructorMarker) {
        this((i9 & 1) != 0 ? Collections5.m22325m() : list, (i9 & 2) != 0 ? null : bool, (i9 & 4) != 0 ? null : bool2, (i9 & 8) != 0 ? null : bool3, (i9 & 16) != 0 ? null : bool4, (i9 & 32) == 0 ? bool5 : null);
    }
}
