package p112L1;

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

/* JADX INFO: renamed from: L1.B, reason: use source file name and from toString */
/* JADX INFO: compiled from: PersistentCustomFirewallRuleBundle_N93_3707ec4543.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u001e\b\u0086\b\u0018\u0000 32\u00020\u0001:\u00014BG\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u0019\u001a\u00020\u00052\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR(\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R$\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R$\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b'\u0010\"\u001a\u0004\b(\u0010$\"\u0004\b)\u0010&R$\u0010\b\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b*\u0010\"\u001a\u0004\b+\u0010$\"\u0004\b,\u0010&R$\u0010\t\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b-\u0010\"\u001a\u0004\b.\u0010$\"\u0004\b/\u0010&R$\u0010\n\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b0\u0010\"\u001a\u0004\b1\u0010$\"\u0004\b2\u0010&¨\u00065"}, m34209d2 = {"LL1/B;", "LX3/b;", "", "", "packageNames", "", "internetOnCellularIsAllowed", "internetOnCellularIsAllowedWhenScreenTurnedOff", "internetOnWiFiIsAllowed", "internetOnWiFiIsAllowedWhenScreenTurnedOff", "internetRoamingState", "<init>", "(Ljava/util/List;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;)V", "Lc4/b;", "view", "Le7/E;", "serialize", "(Lc4/b;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "e", "Ljava/util/List;", "getPackageNames", "()Ljava/util/List;", "setPackageNames", "(Ljava/util/List;)V", IntegerTokenConverter.CONVERTER_KEY, "Ljava/lang/Boolean;", "getInternetOnCellularIsAllowed", "()Ljava/lang/Boolean;", "setInternetOnCellularIsAllowed", "(Ljava/lang/Boolean;)V", "j", "getInternetOnCellularIsAllowedWhenScreenTurnedOff", "setInternetOnCellularIsAllowedWhenScreenTurnedOff", "k", "getInternetOnWiFiIsAllowed", "setInternetOnWiFiIsAllowed", "l", "getInternetOnWiFiIsAllowedWhenScreenTurnedOff", "setInternetOnWiFiIsAllowedWhenScreenTurnedOff", "m", "getInternetRoamingState", "setInternetRoamingState", "n", "a", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final /* data */ class PersistentCustomFirewallRuleBundle_N93_3707ec4543 implements JsonSerializable2 {

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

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

    /* JADX INFO: renamed from: L1.B$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: PersistentCustomFirewallRuleBundle_N93_3707ec4543.kt */
    @Metadata(m34208d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m34209d2 = {"LL1/B$a;", "LX3/a;", "LL1/B;", "<init>", "()V", "Lc4/a;", "view", "b", "(Lc4/a;)LL1/B;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class Companion implements JsonDeserializable<PersistentCustomFirewallRuleBundle_N93_3707ec4543> {

        /* JADX INFO: renamed from: L1.B$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: PersistentCustomFirewallRuleBundle_N93_3707ec4543.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/a;", "arrayView", "", "a", "(Lc4/a;)Ljava/lang/String;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class C10946a extends Lambda implements Function1<DeserializedJsonView, String> {

            /* JADX INFO: renamed from: e */
            public static final C10946a f6299e = new C10946a();

            public C10946a() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final String invoke(DeserializedJsonView arrayView) {
                Intrinsics3.m34267g(arrayView, "arrayView");
                return arrayView.mo13967e();
            }
        }

        public Companion() {
        }

        @Override // p234X3.JsonDeserializable
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public PersistentCustomFirewallRuleBundle_N93_3707ec4543 mo0a(DeserializedJsonView view) {
            List listM28624m;
            Intrinsics3.m34267g(view, "view");
            List listMo13975m = view.mo13975m("packageNames", C10946a.f6299e);
            if (listMo13975m == null || (listM28624m = _Collections.m28211i0(listMo13975m)) == null) {
                listM28624m = Collections4.m28624m();
            }
            return new PersistentCustomFirewallRuleBundle_N93_3707ec4543(listM28624m, view.mo13969g("internetOnCellularIsAllowed"), view.mo13969g("internetOnCellularIsAllowedWhenScreenTurnedOff"), view.mo13969g("internetOnWiFiIsAllowed"), view.mo13969g("internetOnWiFiIsAllowedWhenScreenTurnedOff"), view.mo13969g("internetRoamingState"));
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: L1.B$b */
    /* JADX INFO: compiled from: PersistentCustomFirewallRuleBundle_N93_3707ec4543.kt */
    @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"Lc4/b;", "arrayView", "", "packageName", "Le7/E;", "a", "(Lc4/b;Ljava/lang/String;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class b extends Lambda implements Function2<SerializedJsonView, String, Unit> {

        /* JADX INFO: renamed from: e */
        public static final b f6300e = new b();

        public b() {
            super(2);
        }

        /* JADX INFO: renamed from: a */
        public final void m7402a(SerializedJsonView arrayView, String packageName) {
            Intrinsics3.m34267g(arrayView, "arrayView");
            Intrinsics3.m34267g(packageName, "packageName");
            arrayView.mo13999g(packageName);
        }

        @Override // p568kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Unit mo40893invoke(SerializedJsonView serializedJsonView, String str) {
            m7402a(serializedJsonView, str);
            return Unit.f31232a;
        }
    }

    public PersistentCustomFirewallRuleBundle_N93_3707ec4543(List<String> packageNames, Boolean bool, Boolean bool2, Boolean bool3, Boolean bool4, Boolean bool5) {
        Intrinsics3.m34267g(packageNames, "packageNames");
        this.packageNames = packageNames;
        this.internetOnCellularIsAllowed = bool;
        this.internetOnCellularIsAllowedWhenScreenTurnedOff = bool2;
        this.internetOnWiFiIsAllowed = bool3;
        this.internetOnWiFiIsAllowedWhenScreenTurnedOff = bool4;
        this.internetRoamingState = bool5;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PersistentCustomFirewallRuleBundle_N93_3707ec4543)) {
            return false;
        }
        PersistentCustomFirewallRuleBundle_N93_3707ec4543 persistentCustomFirewallRuleBundle_N93_3707ec4543 = (PersistentCustomFirewallRuleBundle_N93_3707ec4543) other;
        return Intrinsics3.m34262b(this.packageNames, persistentCustomFirewallRuleBundle_N93_3707ec4543.packageNames) && Intrinsics3.m34262b(this.internetOnCellularIsAllowed, persistentCustomFirewallRuleBundle_N93_3707ec4543.internetOnCellularIsAllowed) && Intrinsics3.m34262b(this.internetOnCellularIsAllowedWhenScreenTurnedOff, persistentCustomFirewallRuleBundle_N93_3707ec4543.internetOnCellularIsAllowedWhenScreenTurnedOff) && Intrinsics3.m34262b(this.internetOnWiFiIsAllowed, persistentCustomFirewallRuleBundle_N93_3707ec4543.internetOnWiFiIsAllowed) && Intrinsics3.m34262b(this.internetOnWiFiIsAllowedWhenScreenTurnedOff, persistentCustomFirewallRuleBundle_N93_3707ec4543.internetOnWiFiIsAllowedWhenScreenTurnedOff) && Intrinsics3.m34262b(this.internetRoamingState, persistentCustomFirewallRuleBundle_N93_3707ec4543.internetRoamingState);
    }

    public int hashCode() {
        int iHashCode = this.packageNames.hashCode() * 31;
        Boolean bool = this.internetOnCellularIsAllowed;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.internetOnCellularIsAllowedWhenScreenTurnedOff;
        int iHashCode3 = (iHashCode2 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Boolean bool3 = this.internetOnWiFiIsAllowed;
        int iHashCode4 = (iHashCode3 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        Boolean bool4 = this.internetOnWiFiIsAllowedWhenScreenTurnedOff;
        int iHashCode5 = (iHashCode4 + (bool4 == null ? 0 : bool4.hashCode())) * 31;
        Boolean bool5 = this.internetRoamingState;
        return iHashCode5 + (bool5 != null ? bool5.hashCode() : 0);
    }

    @Override // p234X3.JsonSerializable2
    public void serialize(SerializedJsonView view) {
        Intrinsics3.m34267g(view, "view");
        view.mo14007o("internetOnCellularIsAllowed", this.internetOnCellularIsAllowed);
        view.mo14007o("internetOnCellularIsAllowedWhenScreenTurnedOff", this.internetOnCellularIsAllowedWhenScreenTurnedOff);
        view.mo14007o("internetOnWiFiIsAllowed", this.internetOnWiFiIsAllowed);
        view.mo14007o("internetOnWiFiIsAllowedWhenScreenTurnedOff", this.internetOnWiFiIsAllowedWhenScreenTurnedOff);
        view.mo14007o("internetRoamingState", this.internetRoamingState);
        view.mo14000h("packageNames", this.packageNames, b.f6300e);
    }

    public String toString() {
        return "PersistentCustomFirewallRuleBundle_N93_3707ec4543(packageNames=" + this.packageNames + ", internetOnCellularIsAllowed=" + this.internetOnCellularIsAllowed + ", internetOnCellularIsAllowedWhenScreenTurnedOff=" + this.internetOnCellularIsAllowedWhenScreenTurnedOff + ", internetOnWiFiIsAllowed=" + this.internetOnWiFiIsAllowed + ", internetOnWiFiIsAllowedWhenScreenTurnedOff=" + this.internetOnWiFiIsAllowedWhenScreenTurnedOff + ", internetRoamingState=" + this.internetRoamingState + ")";
    }
}
