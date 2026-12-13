package p042E1;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.util.List;
import p070H.GlobalFirewallRule;
import p234X3.JsonSerializable2;
import p234X3.JsonSerializer2;
import p265a4.ListDeserializer;
import p265a4.ListSerializer;
import p430o4.PreferencesAdapter;
import p546z1.PersistedFirewallNotificationRule;
import p546z1.PersistentCustomFirewallRuleBundle;
import p546z1.StorageKey2;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.FunctionReferenceImpl;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: E1.w, reason: use source file name */
/* JADX INFO: compiled from: FirewallSettingsStorageImpl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000bR.\u0010\u0014\u001a\u0004\u0018\u00010\f2\b\u0010\r\u001a\u0004\u0018\u00010\f8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R.\u0010\u0018\u001a\u0004\u0018\u00010\f2\b\u0010\r\u001a\u0004\u0018\u00010\f8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u000f\u001a\u0004\b\u0016\u0010\u0011\"\u0004\b\u0017\u0010\u0013R.\u0010\u001c\u001a\u0004\u0018\u00010\f2\b\u0010\r\u001a\u0004\u0018\u00010\f8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u000f\u001a\u0004\b\u001a\u0010\u0011\"\u0004\b\u001b\u0010\u0013R.\u0010$\u001a\u0004\u0018\u00010\u001d2\b\u0010\r\u001a\u0004\u0018\u00010\u001d8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R:\u0010-\u001a\n\u0012\u0004\u0012\u00020&\u0018\u00010%2\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020&\u0018\u00010%8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R.\u00101\u001a\u0004\u0018\u00010\f2\b\u0010\r\u001a\u0004\u0018\u00010\f8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b.\u0010\u000f\u001a\u0004\b/\u0010\u0011\"\u0004\b0\u0010\u0013R:\u00106\u001a\n\u0012\u0004\u0012\u000202\u0018\u00010%2\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u000202\u0018\u00010%8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b3\u0010(\u001a\u0004\b4\u0010*\"\u0004\b5\u0010,¨\u00067"}, m34209d2 = {"LE1/w;", "LE1/v;", "Lo4/b;", "prefsAdapter", "LX3/c;", "jsonSerializer", "<init>", "(Lo4/b;LX3/c;)V", "a", "Lo4/b;", "b", "LX3/c;", "", "value", "c", "Ljava/lang/Boolean;", "G2", "()Ljava/lang/Boolean;", "i3", "(Ljava/lang/Boolean;)V", "enabled", DateTokenConverter.CONVERTER_KEY, "O1", "h3", "globalRuleEnabled", "e", "Y2", "f3", "customRulesEnabled", "LH/B;", "f", "LH/B;", "g3", "()LH/B;", "Z2", "(LH/B;)V", "globalRule", "", "Lz1/l;", "g", "Ljava/util/List;", "d3", "()Ljava/util/List;", "c3", "(Ljava/util/List;)V", "customFirewallRules", "h", "D2", "e3", "notificationsEnabled", "Lz1/k;", IntegerTokenConverter.CONVERTER_KEY, "a3", "b3", "firewallNotificationRules", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class FirewallSettingsStorageImpl implements FirewallSettingsStorage {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final PreferencesAdapter prefsAdapter;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final JsonSerializer2 jsonSerializer;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public Boolean enabled;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public Boolean globalRuleEnabled;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public Boolean customRulesEnabled;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public GlobalFirewallRule globalRule;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public List<? extends PersistentCustomFirewallRuleBundle> customFirewallRules;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public Boolean notificationsEnabled;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public List<? extends PersistedFirewallNotificationRule> firewallNotificationRules;

    /* JADX INFO: renamed from: E1.w$a */
    /* JADX INFO: compiled from: FirewallSettingsStorageImpl.kt */
    @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"", "it", "", "Lz1/l;", "a", "(Ljava/lang/String;)Ljava/util/List;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class a extends Lambda implements Function1<String, List<? extends PersistentCustomFirewallRuleBundle>> {
        public a() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final List<PersistentCustomFirewallRuleBundle> invoke(String it) {
            Intrinsics3.m34267g(it, "it");
            return (List) FirewallSettingsStorageImpl.this.jsonSerializer.mo13517b(it, new ListDeserializer(new PersistentCustomFirewallRuleBundle(null, null, null, null, null, null, 63, null)));
        }
    }

    /* JADX INFO: renamed from: E1.w$b */
    /* JADX INFO: compiled from: FirewallSettingsStorageImpl.kt */
    @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"", "Lz1/l;", "items", "", "a", "(Ljava/util/List;)Ljava/lang/String;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class b extends Lambda implements Function1<List<? extends PersistentCustomFirewallRuleBundle>, String> {
        public b() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke(List<? extends PersistentCustomFirewallRuleBundle> items) {
            Intrinsics3.m34267g(items, "items");
            return FirewallSettingsStorageImpl.this.jsonSerializer.mo13518c(new ListSerializer(items));
        }
    }

    /* JADX INFO: renamed from: E1.w$c */
    /* JADX INFO: compiled from: FirewallSettingsStorageImpl.kt */
    @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"", "it", "", "Lz1/k;", "a", "(Ljava/lang/String;)Ljava/util/List;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class c extends Lambda implements Function1<String, List<? extends PersistedFirewallNotificationRule>> {
        public c() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final List<PersistedFirewallNotificationRule> invoke(String it) {
            Intrinsics3.m34267g(it, "it");
            return (List) FirewallSettingsStorageImpl.this.jsonSerializer.mo13517b(it, new ListDeserializer(new PersistedFirewallNotificationRule(null, false, 3, null)));
        }
    }

    /* JADX INFO: renamed from: E1.w$d */
    /* JADX INFO: compiled from: FirewallSettingsStorageImpl.kt */
    @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"", "Lz1/k;", "items", "", "a", "(Ljava/util/List;)Ljava/lang/String;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class d extends Lambda implements Function1<List<? extends PersistedFirewallNotificationRule>, String> {
        public d() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke(List<? extends PersistedFirewallNotificationRule> items) {
            Intrinsics3.m34267g(items, "items");
            return FirewallSettingsStorageImpl.this.jsonSerializer.mo13518c(new ListSerializer(items));
        }
    }

    /* JADX INFO: renamed from: E1.w$e */
    /* JADX INFO: compiled from: FirewallSettingsStorageImpl.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "LH/B;", "a", "(Ljava/lang/String;)LH/B;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class e extends Lambda implements Function1<String, GlobalFirewallRule> {
        public e() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final GlobalFirewallRule invoke(String it) {
            Intrinsics3.m34267g(it, "it");
            return (GlobalFirewallRule) FirewallSettingsStorageImpl.this.jsonSerializer.mo13517b(it, GlobalFirewallRule.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: E1.w$f */
    /* JADX INFO: compiled from: FirewallSettingsStorageImpl.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class f extends FunctionReferenceImpl implements Function1<JsonSerializable2, String> {
        public f(Object obj) {
            super(1, obj, JsonSerializer2.class, "serialize", "serialize(Lcom/adguard/mobile/multikit/common/serialization/json/JsonSerializable;)Ljava/lang/String;", 0);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final String invoke(JsonSerializable2 p10) {
            Intrinsics3.m34267g(p10, "p0");
            return ((JsonSerializer2) this.receiver).mo13518c(p10);
        }
    }

    public FirewallSettingsStorageImpl(PreferencesAdapter prefsAdapter, JsonSerializer2 jsonSerializer) {
        Intrinsics3.m34267g(prefsAdapter, "prefsAdapter");
        Intrinsics3.m34267g(jsonSerializer, "jsonSerializer");
        this.prefsAdapter = prefsAdapter;
        this.jsonSerializer = jsonSerializer;
    }

    @Override // p042E1.FirewallSettingsStorage
    /* JADX INFO: renamed from: D2 */
    public Boolean mo2782D2() {
        return this.prefsAdapter.mo9397s(StorageKey2.FirewallNotificationsEnabled, this.notificationsEnabled);
    }

    @Override // p042E1.FirewallSettingsStorage
    /* JADX INFO: renamed from: G2 */
    public Boolean mo2783G2() {
        return this.prefsAdapter.mo9397s(StorageKey2.FirewallEnabled, this.enabled);
    }

    @Override // p042E1.FirewallSettingsStorage
    /* JADX INFO: renamed from: O1 */
    public Boolean mo2784O1() {
        return this.prefsAdapter.mo9397s(StorageKey2.FirewallGlobalRuleEnabled, this.globalRuleEnabled);
    }

    @Override // p042E1.FirewallSettingsStorage
    /* JADX INFO: renamed from: Y2 */
    public Boolean mo2785Y2() {
        return this.prefsAdapter.mo9397s(StorageKey2.FirewallCustomRulesEnabled, this.customRulesEnabled);
    }

    @Override // p042E1.FirewallSettingsStorage
    /* JADX INFO: renamed from: Z2 */
    public void mo2786Z2(GlobalFirewallRule globalFirewallRule) {
        this.prefsAdapter.mo9387i(StorageKey2.FirewallGlobalRule, globalFirewallRule, new f(this.jsonSerializer));
    }

    @Override // p042E1.FirewallSettingsStorage
    /* JADX INFO: renamed from: a3 */
    public List<PersistedFirewallNotificationRule> mo2787a3() {
        return (List) this.prefsAdapter.mo9381c(StorageKey2.FirewallNotificationRules, this.firewallNotificationRules, new c());
    }

    @Override // p042E1.FirewallSettingsStorage
    /* JADX INFO: renamed from: b3 */
    public void mo2788b3(List<? extends PersistedFirewallNotificationRule> list) {
        this.prefsAdapter.mo9387i(StorageKey2.FirewallNotificationRules, list, new d());
    }

    @Override // p042E1.FirewallSettingsStorage
    /* JADX INFO: renamed from: c3 */
    public void mo2789c3(List<? extends PersistentCustomFirewallRuleBundle> list) {
        this.prefsAdapter.mo9387i(StorageKey2.FirewallCustomRules, list, new b());
    }

    @Override // p042E1.FirewallSettingsStorage
    /* JADX INFO: renamed from: d3 */
    public List<PersistentCustomFirewallRuleBundle> mo2790d3() {
        return (List) this.prefsAdapter.mo9381c(StorageKey2.FirewallCustomRules, this.customFirewallRules, new a());
    }

    @Override // p042E1.FirewallSettingsStorage
    /* JADX INFO: renamed from: e3 */
    public void mo2791e3(Boolean bool) {
        this.prefsAdapter.mo9391m(StorageKey2.FirewallNotificationsEnabled, bool);
    }

    @Override // p042E1.FirewallSettingsStorage
    /* JADX INFO: renamed from: f3 */
    public void mo2792f3(Boolean bool) {
        this.prefsAdapter.mo9391m(StorageKey2.FirewallCustomRulesEnabled, bool);
    }

    @Override // p042E1.FirewallSettingsStorage
    /* JADX INFO: renamed from: g3 */
    public GlobalFirewallRule mo2793g3() {
        return (GlobalFirewallRule) this.prefsAdapter.mo9381c(StorageKey2.FirewallGlobalRule, this.globalRule, new e());
    }

    @Override // p042E1.FirewallSettingsStorage
    /* JADX INFO: renamed from: h3 */
    public void mo2794h3(Boolean bool) {
        this.prefsAdapter.mo9391m(StorageKey2.FirewallGlobalRuleEnabled, bool);
    }

    @Override // p042E1.FirewallSettingsStorage
    /* JADX INFO: renamed from: i3 */
    public void mo2795i3(Boolean bool) {
        this.prefsAdapter.mo9391m(StorageKey2.FirewallEnabled, bool);
    }
}
