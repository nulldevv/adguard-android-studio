package p070H;

import java.util.List;
import p234X3.JsonDeserializable;
import p291c4.DeserializedJsonView;
import p291c4.SerializedJsonView;
import p546z1.PersistentCustomFirewallRuleBundle;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: H.u, reason: use source file name */
/* JADX INFO: compiled from: CustomFirewallRuleBundle.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \u001e2\u00020\u0001:\u0001\u001fB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005BQ\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\t\u0012\b\u0010\r\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u0004\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\t2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0096\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u0015¨\u0006 "}, m34209d2 = {"LH/u;", "Lz1/l;", "", "uid", "<init>", "(I)V", "", "", "packageNames", "", "internetOnCellularIsAllowed", "internetOnCellularIsAllowedWhenScreenTurnedOff", "internetOnWiFiIsAllowed", "internetOnWiFiIsAllowedWhenScreenTurnedOff", "internetRoamingState", "(ILjava/util/List;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;)V", "", "other", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "Lc4/b;", "view", "Le7/E;", "serialize", "(Lc4/b;)V", "n", "I", "getUid", "o", "a", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class CustomFirewallRuleBundle extends PersistentCustomFirewallRuleBundle {

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public final int uid;

    /* JADX INFO: renamed from: H.u$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: CustomFirewallRuleBundle.kt */
    @Metadata(m34208d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m34209d2 = {"LH/u$a;", "LX3/a;", "LH/u;", "<init>", "()V", "Lc4/a;", "view", "b", "(Lc4/a;)LH/u;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class Companion implements JsonDeserializable<CustomFirewallRuleBundle> {
        public Companion() {
        }

        @Override // p234X3.JsonDeserializable
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public CustomFirewallRuleBundle mo0a(DeserializedJsonView view) {
            Intrinsics3.m34267g(view, "view");
            PersistentCustomFirewallRuleBundle persistentCustomFirewallRuleBundleMo0a = new PersistentCustomFirewallRuleBundle(null, null, null, null, null, null, 63, null).mo0a(view);
            Integer numMo13964b = view.mo13964b("uid");
            return new CustomFirewallRuleBundle(numMo13964b != null ? numMo13964b.intValue() : -1, persistentCustomFirewallRuleBundleMo0a.m40661h(), persistentCustomFirewallRuleBundleMo0a.getInternetOnCellularIsAllowed(), persistentCustomFirewallRuleBundleMo0a.getInternetOnCellularIsAllowedWhenScreenTurnedOff(), persistentCustomFirewallRuleBundleMo0a.getInternetOnWiFiIsAllowed(), persistentCustomFirewallRuleBundleMo0a.getInternetOnWiFiIsAllowedWhenScreenTurnedOff(), persistentCustomFirewallRuleBundleMo0a.getInternetRoamingState());
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public CustomFirewallRuleBundle(int i10) {
        super(null, null, null, null, null, null, 63, null);
        this.uid = i10;
    }

    @Override // p546z1.PersistentCustomFirewallRuleBundle
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof CustomFirewallRuleBundle) && super.equals(other) && this.uid == ((CustomFirewallRuleBundle) other).uid;
    }

    @Override // p546z1.PersistentCustomFirewallRuleBundle
    public int hashCode() {
        return (super.hashCode() * 31) + this.uid;
    }

    @Override // p546z1.PersistentCustomFirewallRuleBundle, p234X3.JsonSerializable2
    public void serialize(SerializedJsonView view) {
        Intrinsics3.m34267g(view, "view");
        super.serialize(view);
        view.mo14002j("uid", Integer.valueOf(this.uid));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CustomFirewallRuleBundle(int i10, List<String> packageNames, Boolean bool, Boolean bool2, Boolean bool3, Boolean bool4, Boolean bool5) {
        this(i10);
        Intrinsics3.m34267g(packageNames, "packageNames");
        m40667n(packageNames);
        m40662i(bool);
        m40663j(bool2);
        m40664k(bool3);
        m40665l(bool4);
        m40666m(bool5);
    }
}
