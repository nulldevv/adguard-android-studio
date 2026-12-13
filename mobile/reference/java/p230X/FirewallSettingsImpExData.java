package p230X;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.util.List;
import p070H.GlobalFirewallRule;
import p110L.DataKey;
import p234X3.JsonDeserializable;
import p234X3.JsonSerializable2;
import p291c4.DeserializedJsonView;
import p291c4.SerializedJsonView;
import p334f7._Collections;
import p546z1.PersistedFirewallNotificationRule;
import p546z1.PersistentCustomFirewallRuleBundle;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: X.a, reason: use source file name and from toString */
/* JADX INFO: compiled from: FirewallSettingsImpExData.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0018\b\u0086\b\u0018\u0000 42\u00020\u0001:\u0001\u0015BY\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u0012\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\b¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014Jp\u0010\u0015\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00022\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\bHÆ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001b\u001a\u00020\u001aHÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u001a\u0010\u001f\u001a\u00020\u00022\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dHÖ\u0003¢\u0006\u0004\b\u001f\u0010 R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b%\u0010\"\u001a\u0004\b&\u0010$R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b'\u0010\"\u001a\u0004\b(\u0010$R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,R\u001f\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b/\u00100R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b1\u0010\"\u001a\u0004\b2\u0010$R\u001f\u0010\r\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b3\u0010.\u001a\u0004\b!\u00100¨\u00065"}, m34209d2 = {"LX/a;", "LX3/b;", "", "enabled", "globalRuleEnabled", "customRulesEnabled", "LH/B;", "globalRule", "", "Lz1/l;", "customRules", "notificationsEnabled", "Lz1/k;", "firewallNotificationRules", "<init>", "(Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;LH/B;Ljava/util/List;Ljava/lang/Boolean;Ljava/util/List;)V", "Lc4/b;", "view", "Le7/E;", "serialize", "(Lc4/b;)V", "a", "(Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;LH/B;Ljava/util/List;Ljava/lang/Boolean;Ljava/util/List;)LX/a;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "e", "Ljava/lang/Boolean;", DateTokenConverter.CONVERTER_KEY, "()Ljava/lang/Boolean;", IntegerTokenConverter.CONVERTER_KEY, "g", "j", "c", "k", "LH/B;", "f", "()LH/B;", "l", "Ljava/util/List;", "b", "()Ljava/util/List;", "m", "h", "n", "o", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final /* data */ class FirewallSettingsImpExData implements JsonSerializable2 {

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    public final Boolean enabled;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
    public final Boolean globalRuleEnabled;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata and from toString */
    public final Boolean customRulesEnabled;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata and from toString */
    public final GlobalFirewallRule globalRule;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata and from toString */
    public final List<PersistentCustomFirewallRuleBundle> customRules;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata and from toString */
    public final Boolean notificationsEnabled;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata and from toString */
    public final List<PersistedFirewallNotificationRule> firewallNotificationRules;

    /* JADX INFO: renamed from: X.a$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: FirewallSettingsImpExData.kt */
    @Metadata(m34208d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\r\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m34209d2 = {"LX/a$a;", "LX3/a;", "LX/a;", "<init>", "()V", "c", "()LX/a;", "Lc4/a;", "view", "b", "(Lc4/a;)LX/a;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class Companion implements JsonDeserializable<FirewallSettingsImpExData> {

        /* JADX INFO: renamed from: X.a$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: FirewallSettingsImpExData.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/a;", "arrayView", "Lz1/l;", "a", "(Lc4/a;)Lz1/l;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class C11009a extends Lambda implements Function1<DeserializedJsonView, PersistentCustomFirewallRuleBundle> {

            /* JADX INFO: renamed from: e */
            public static final C11009a f12030e = new C11009a();

            public C11009a() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final PersistentCustomFirewallRuleBundle invoke(DeserializedJsonView arrayView) {
                Intrinsics3.m34267g(arrayView, "arrayView");
                return (PersistentCustomFirewallRuleBundle) arrayView.mo13977o(new PersistentCustomFirewallRuleBundle(null, null, null, null, null, null, 63, null));
            }
        }

        /* JADX INFO: renamed from: X.a$a$b */
        /* JADX INFO: compiled from: FirewallSettingsImpExData.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/a;", "arrayView", "Lz1/k;", "a", "(Lc4/a;)Lz1/k;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<DeserializedJsonView, PersistedFirewallNotificationRule> {

            /* JADX INFO: renamed from: e */
            public static final b f12031e = new b();

            public b() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final PersistedFirewallNotificationRule invoke(DeserializedJsonView arrayView) {
                Intrinsics3.m34267g(arrayView, "arrayView");
                return (PersistedFirewallNotificationRule) arrayView.mo13977o(new PersistedFirewallNotificationRule(null, false, 3, null));
            }
        }

        public Companion() {
        }

        @Override // p234X3.JsonDeserializable
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public FirewallSettingsImpExData mo0a(DeserializedJsonView view) {
            Intrinsics3.m34267g(view, "view");
            Boolean boolMo13969g = view.mo13969g(DataKey.FirewallEnabled.getIdentifier());
            Boolean boolMo13969g2 = view.mo13969g(DataKey.FirewallGlobalRuleEnabled.getIdentifier());
            Boolean boolMo13969g3 = view.mo13969g(DataKey.FirewallCustomRuleEnabled.getIdentifier());
            GlobalFirewallRule globalFirewallRule = (GlobalFirewallRule) view.mo13979q(DataKey.FirewallGlobalRule.getIdentifier(), GlobalFirewallRule.INSTANCE);
            List listMo13975m = view.mo13975m(DataKey.FirewallCustomRules.getIdentifier(), C11009a.f12030e);
            List listM28211i0 = listMo13975m != null ? _Collections.m28211i0(listMo13975m) : null;
            Boolean boolMo13969g4 = view.mo13969g(DataKey.FirewallNotificationsEnabled.getIdentifier());
            List listMo13975m2 = view.mo13975m(DataKey.FirewallNotificationRules.getIdentifier(), b.f12031e);
            return new FirewallSettingsImpExData(boolMo13969g, boolMo13969g2, boolMo13969g3, globalFirewallRule, listM28211i0, boolMo13969g4, listMo13975m2 != null ? _Collections.m28211i0(listMo13975m2) : null);
        }

        /* JADX INFO: renamed from: c */
        public final FirewallSettingsImpExData m13392c() {
            return new FirewallSettingsImpExData(null, null, null, null, null, null, null);
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public FirewallSettingsImpExData(Boolean bool, Boolean bool2, Boolean bool3, GlobalFirewallRule globalFirewallRule, List<? extends PersistentCustomFirewallRuleBundle> list, Boolean bool4, List<? extends PersistedFirewallNotificationRule> list2) {
        this.enabled = bool;
        this.globalRuleEnabled = bool2;
        this.customRulesEnabled = bool3;
        this.globalRule = globalFirewallRule;
        this.customRules = list;
        this.notificationsEnabled = bool4;
        this.firewallNotificationRules = list2;
    }

    /* JADX INFO: renamed from: a */
    public final FirewallSettingsImpExData m13383a(Boolean enabled, Boolean globalRuleEnabled, Boolean customRulesEnabled, GlobalFirewallRule globalRule, List<? extends PersistentCustomFirewallRuleBundle> customRules, Boolean notificationsEnabled, List<? extends PersistedFirewallNotificationRule> firewallNotificationRules) {
        return new FirewallSettingsImpExData(enabled, globalRuleEnabled, customRulesEnabled, globalRule, customRules, notificationsEnabled, firewallNotificationRules);
    }

    /* JADX INFO: renamed from: b */
    public final List<PersistentCustomFirewallRuleBundle> m13384b() {
        return this.customRules;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final Boolean getCustomRulesEnabled() {
        return this.customRulesEnabled;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final Boolean getEnabled() {
        return this.enabled;
    }

    /* JADX INFO: renamed from: e */
    public final List<PersistedFirewallNotificationRule> m13387e() {
        return this.firewallNotificationRules;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FirewallSettingsImpExData)) {
            return false;
        }
        FirewallSettingsImpExData firewallSettingsImpExData = (FirewallSettingsImpExData) other;
        return Intrinsics3.m34262b(this.enabled, firewallSettingsImpExData.enabled) && Intrinsics3.m34262b(this.globalRuleEnabled, firewallSettingsImpExData.globalRuleEnabled) && Intrinsics3.m34262b(this.customRulesEnabled, firewallSettingsImpExData.customRulesEnabled) && Intrinsics3.m34262b(this.globalRule, firewallSettingsImpExData.globalRule) && Intrinsics3.m34262b(this.customRules, firewallSettingsImpExData.customRules) && Intrinsics3.m34262b(this.notificationsEnabled, firewallSettingsImpExData.notificationsEnabled) && Intrinsics3.m34262b(this.firewallNotificationRules, firewallSettingsImpExData.firewallNotificationRules);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final GlobalFirewallRule getGlobalRule() {
        return this.globalRule;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final Boolean getGlobalRuleEnabled() {
        return this.globalRuleEnabled;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final Boolean getNotificationsEnabled() {
        return this.notificationsEnabled;
    }

    public int hashCode() {
        Boolean bool = this.enabled;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Boolean bool2 = this.globalRuleEnabled;
        int iHashCode2 = (iHashCode + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Boolean bool3 = this.customRulesEnabled;
        int iHashCode3 = (iHashCode2 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        GlobalFirewallRule globalFirewallRule = this.globalRule;
        int iHashCode4 = (iHashCode3 + (globalFirewallRule == null ? 0 : globalFirewallRule.hashCode())) * 31;
        List<PersistentCustomFirewallRuleBundle> list = this.customRules;
        int iHashCode5 = (iHashCode4 + (list == null ? 0 : list.hashCode())) * 31;
        Boolean bool4 = this.notificationsEnabled;
        int iHashCode6 = (iHashCode5 + (bool4 == null ? 0 : bool4.hashCode())) * 31;
        List<PersistedFirewallNotificationRule> list2 = this.firewallNotificationRules;
        return iHashCode6 + (list2 != null ? list2.hashCode() : 0);
    }

    @Override // p234X3.JsonSerializable2
    public void serialize(SerializedJsonView view) {
        Intrinsics3.m34267g(view, "view");
        view.mo14007o(DataKey.FirewallEnabled.getIdentifier(), this.enabled);
        view.mo14007o(DataKey.FirewallGlobalRuleEnabled.getIdentifier(), this.globalRuleEnabled);
        view.mo14007o(DataKey.FirewallCustomRuleEnabled.getIdentifier(), this.customRulesEnabled);
        view.mo14007o(DataKey.FirewallNotificationsEnabled.getIdentifier(), this.notificationsEnabled);
        GlobalFirewallRule globalFirewallRule = this.globalRule;
        if (globalFirewallRule != null) {
            view.mo13995c(DataKey.FirewallGlobalRule.getIdentifier(), globalFirewallRule);
        }
        List<PersistedFirewallNotificationRule> list = this.firewallNotificationRules;
        if (list != null) {
            view.mo14008p(DataKey.FirewallNotificationRules.getIdentifier(), list);
        }
        List<PersistentCustomFirewallRuleBundle> list2 = this.customRules;
        if (list2 != null) {
            view.mo14008p(DataKey.FirewallCustomRules.getIdentifier(), list2);
        }
    }

    public String toString() {
        return "FirewallSettingsImpExData(enabled=" + this.enabled + ", globalRuleEnabled=" + this.globalRuleEnabled + ", customRulesEnabled=" + this.customRulesEnabled + ", globalRule=" + this.globalRule + ", customRules=" + this.customRules + ", notificationsEnabled=" + this.notificationsEnabled + ", firewallNotificationRules=" + this.firewallNotificationRules + ")";
    }
}
