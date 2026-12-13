package p045F;

import java.util.List;
import p238a3.JsonDeserializable;
import p303f3.DeserializedJsonView;
import p303f3.SerializedJsonView;
import p391o1.PersistentCustomFirewallRuleBundle;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: F.u, reason: use source file name */
/* JADX INFO: compiled from: CustomFirewallRuleBundle.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \u001e2\u00020\u0001:\u0001\u001fB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005BQ\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\t\u0012\b\u0010\r\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u0004\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\t2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0096\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u0015¨\u0006 "}, m19802d2 = {"LF/u;", "Lo1/l;", "", "uid", "<init>", "(I)V", "", "", "packageNames", "", "internetOnCellularIsAllowed", "internetOnCellularIsAllowedWhenScreenTurnedOff", "internetOnWiFiIsAllowed", "internetOnWiFiIsAllowedWhenScreenTurnedOff", "internetRoamingState", "(ILjava/util/List;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;)V", "", "other", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "Lf3/b;", "view", "Lm6/E;", "serialize", "(Lf3/b;)V", "n", "I", "getUid", "o", "a", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class CustomFirewallRuleBundle extends PersistentCustomFirewallRuleBundle {

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public final int uid;

    /* JADX INFO: renamed from: F.u$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: CustomFirewallRuleBundle.kt */
    @Metadata(m19801d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m19802d2 = {"LF/u$a;", "La3/a;", "LF/u;", "<init>", "()V", "Lf3/a;", "view", "b", "(Lf3/a;)LF/u;", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class Companion implements JsonDeserializable<CustomFirewallRuleBundle> {
        public Companion() {
        }

        @Override // p238a3.JsonDeserializable
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public CustomFirewallRuleBundle mo7a(DeserializedJsonView view) {
            Intrinsics.m19859f(view, "view");
            PersistentCustomFirewallRuleBundle persistentCustomFirewallRuleBundleMo7a = new PersistentCustomFirewallRuleBundle(null, null, null, null, null, null, 63, null).mo7a(view);
            Integer numMo10208b = view.mo10208b("uid");
            return new CustomFirewallRuleBundle(numMo10208b != null ? numMo10208b.intValue() : -1, persistentCustomFirewallRuleBundleMo7a.m22487h(), persistentCustomFirewallRuleBundleMo7a.getInternetOnCellularIsAllowed(), persistentCustomFirewallRuleBundleMo7a.getInternetOnCellularIsAllowedWhenScreenTurnedOff(), persistentCustomFirewallRuleBundleMo7a.getInternetOnWiFiIsAllowed(), persistentCustomFirewallRuleBundleMo7a.getInternetOnWiFiIsAllowedWhenScreenTurnedOff(), persistentCustomFirewallRuleBundleMo7a.getInternetRoamingState());
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public CustomFirewallRuleBundle(int i9) {
        super(null, null, null, null, null, null, 63, null);
        this.uid = i9;
    }

    @Override // p391o1.PersistentCustomFirewallRuleBundle
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof CustomFirewallRuleBundle) && super.equals(other) && this.uid == ((CustomFirewallRuleBundle) other).uid;
    }

    @Override // p391o1.PersistentCustomFirewallRuleBundle
    public int hashCode() {
        return (super.hashCode() * 31) + this.uid;
    }

    @Override // p391o1.PersistentCustomFirewallRuleBundle, p238a3.JsonSerializable2
    public void serialize(SerializedJsonView view) {
        Intrinsics.m19859f(view, "view");
        super.serialize(view);
        view.mo10241g("uid", Integer.valueOf(this.uid));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CustomFirewallRuleBundle(int i9, List<String> packageNames, Boolean bool, Boolean bool2, Boolean bool3, Boolean bool4, Boolean bool5) {
        this(i9);
        Intrinsics.m19859f(packageNames, "packageNames");
        m22493n(packageNames);
        m22488i(bool);
        m22489j(bool2);
        m22490k(bool3);
        m22491l(bool4);
        m22492m(bool5);
    }
}
