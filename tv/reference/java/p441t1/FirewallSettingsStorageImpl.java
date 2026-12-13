package p441t1;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.util.List;
import p045F.GlobalFirewallRule;
import p238a3.JsonSerializer2;
import p283d3.ListDeserializer;
import p283d3.ListSerializer;
import p391o1.PersistedFirewallNotificationRule;
import p391o1.PersistentCustomFirewallRuleBundle;
import p391o1.StorageKey2;
import p423r3.PreferencesAdapter;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: t1.w, reason: use source file name */
/* JADX INFO: compiled from: FirewallSettingsStorageImpl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000bR.\u0010\u0014\u001a\u0004\u0018\u00010\f2\b\u0010\r\u001a\u0004\u0018\u00010\f8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R.\u0010\u0018\u001a\u0004\u0018\u00010\f2\b\u0010\r\u001a\u0004\u0018\u00010\f8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u000f\u001a\u0004\b\u0016\u0010\u0011\"\u0004\b\u0017\u0010\u0013R.\u0010\u001b\u001a\u0004\u0018\u00010\f2\b\u0010\r\u001a\u0004\u0018\u00010\f8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u000f\u001a\u0004\b\u0019\u0010\u0011\"\u0004\b\u001a\u0010\u0013R.\u0010\"\u001a\u0004\u0018\u00010\u001c2\b\u0010\r\u001a\u0004\u0018\u00010\u001c8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001d\u0010\u001f\"\u0004\b \u0010!R:\u0010)\u001a\n\u0012\u0004\u0012\u00020$\u0018\u00010#2\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020$\u0018\u00010#8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b%\u0010&\u001a\u0004\b\u0015\u0010'\"\u0004\b\u000e\u0010(R.\u0010+\u001a\u0004\u0018\u00010\f2\b\u0010\r\u001a\u0004\u0018\u00010\f8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u000f\u001a\u0004\b%\u0010\u0011\"\u0004\b*\u0010\u0013R:\u0010-\u001a\n\u0012\u0004\u0012\u00020,\u0018\u00010#2\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020,\u0018\u00010#8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010&\u001a\u0004\b\b\u0010'\"\u0004\b\n\u0010(¨\u0006."}, m19802d2 = {"Lt1/w;", "Lt1/v;", "Lr3/b;", "prefsAdapter", "La3/c;", "jsonSerializer", "<init>", "(Lr3/b;La3/c;)V", "a", "Lr3/b;", "b", "La3/c;", "", "value", "c", "Ljava/lang/Boolean;", "h", "()Ljava/lang/Boolean;", "setEnabled", "(Ljava/lang/Boolean;)V", "enabled", DateTokenConverter.CONVERTER_KEY, "e", "setGlobalRuleEnabled", "globalRuleEnabled", IntegerTokenConverter.CONVERTER_KEY, "setCustomRulesEnabled", "customRulesEnabled", "LF/B;", "f", "LF/B;", "()LF/B;", "setGlobalRule", "(LF/B;)V", "globalRule", "", "Lo1/l;", "g", "Ljava/util/List;", "()Ljava/util/List;", "(Ljava/util/List;)V", "customFirewallRules", "setNotificationsEnabled", "notificationsEnabled", "Lo1/k;", "firewallNotificationRules", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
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

    /* JADX INFO: renamed from: t1.w$a */
    /* JADX INFO: compiled from: FirewallSettingsStorageImpl.kt */
    @Metadata(m19801d1 = {"\u0000\u0012\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m19802d2 = {"", "it", "", "Lo1/l;", "a", "(Ljava/lang/String;)Ljava/util/List;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class a extends Lambda implements Function1<String, List<? extends PersistentCustomFirewallRuleBundle>> {
        public a() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final List<PersistentCustomFirewallRuleBundle> invoke(String it) {
            Intrinsics.m19859f(it, "it");
            return (List) FirewallSettingsStorageImpl.this.jsonSerializer.mo8706a(it, new ListDeserializer(new PersistentCustomFirewallRuleBundle(null, null, null, null, null, null, 63, null)));
        }
    }

    /* JADX INFO: renamed from: t1.w$b */
    /* JADX INFO: compiled from: FirewallSettingsStorageImpl.kt */
    @Metadata(m19801d1 = {"\u0000\u0012\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m19802d2 = {"", "Lo1/l;", "items", "", "a", "(Ljava/util/List;)Ljava/lang/String;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class b extends Lambda implements Function1<List<? extends PersistentCustomFirewallRuleBundle>, String> {
        public b() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke(List<? extends PersistentCustomFirewallRuleBundle> items) {
            Intrinsics.m19859f(items, "items");
            return FirewallSettingsStorageImpl.this.jsonSerializer.mo8708c(new ListSerializer(items));
        }
    }

    /* JADX INFO: renamed from: t1.w$c */
    /* JADX INFO: compiled from: FirewallSettingsStorageImpl.kt */
    @Metadata(m19801d1 = {"\u0000\u0012\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m19802d2 = {"", "it", "", "Lo1/k;", "a", "(Ljava/lang/String;)Ljava/util/List;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class c extends Lambda implements Function1<String, List<? extends PersistedFirewallNotificationRule>> {
        public c() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final List<PersistedFirewallNotificationRule> invoke(String it) {
            Intrinsics.m19859f(it, "it");
            return (List) FirewallSettingsStorageImpl.this.jsonSerializer.mo8706a(it, new ListDeserializer(new PersistedFirewallNotificationRule(null, false, 3, null)));
        }
    }

    /* JADX INFO: renamed from: t1.w$d */
    /* JADX INFO: compiled from: FirewallSettingsStorageImpl.kt */
    @Metadata(m19801d1 = {"\u0000\u0012\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m19802d2 = {"", "Lo1/k;", "items", "", "a", "(Ljava/util/List;)Ljava/lang/String;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class d extends Lambda implements Function1<List<? extends PersistedFirewallNotificationRule>, String> {
        public d() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke(List<? extends PersistedFirewallNotificationRule> items) {
            Intrinsics.m19859f(items, "items");
            return FirewallSettingsStorageImpl.this.jsonSerializer.mo8708c(new ListSerializer(items));
        }
    }

    /* JADX INFO: renamed from: t1.w$e */
    /* JADX INFO: compiled from: FirewallSettingsStorageImpl.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"", "it", "LF/B;", "a", "(Ljava/lang/String;)LF/B;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class e extends Lambda implements Function1<String, GlobalFirewallRule> {
        public e() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final GlobalFirewallRule invoke(String it) {
            Intrinsics.m19859f(it, "it");
            return (GlobalFirewallRule) FirewallSettingsStorageImpl.this.jsonSerializer.mo8706a(it, GlobalFirewallRule.INSTANCE);
        }
    }

    public FirewallSettingsStorageImpl(PreferencesAdapter prefsAdapter, JsonSerializer2 jsonSerializer) {
        Intrinsics.m19859f(prefsAdapter, "prefsAdapter");
        Intrinsics.m19859f(jsonSerializer, "jsonSerializer");
        this.prefsAdapter = prefsAdapter;
        this.jsonSerializer = jsonSerializer;
    }

    @Override // p441t1.FirewallSettingsStorage
    /* JADX INFO: renamed from: a */
    public List<PersistedFirewallNotificationRule> mo24633a() {
        return (List) this.prefsAdapter.mo18794o(StorageKey2.FirewallNotificationRules, this.firewallNotificationRules, new c());
    }

    @Override // p441t1.FirewallSettingsStorage
    /* JADX INFO: renamed from: b */
    public void mo24634b(List<? extends PersistedFirewallNotificationRule> list) {
        this.prefsAdapter.mo18798s(StorageKey2.FirewallNotificationRules, list, new d());
    }

    @Override // p441t1.FirewallSettingsStorage
    /* JADX INFO: renamed from: c */
    public void mo24635c(List<? extends PersistentCustomFirewallRuleBundle> list) {
        this.prefsAdapter.mo18798s(StorageKey2.FirewallCustomRules, list, new b());
    }

    @Override // p441t1.FirewallSettingsStorage
    /* JADX INFO: renamed from: d */
    public List<PersistentCustomFirewallRuleBundle> mo24636d() {
        return (List) this.prefsAdapter.mo18794o(StorageKey2.FirewallCustomRules, this.customFirewallRules, new a());
    }

    @Override // p441t1.FirewallSettingsStorage
    /* JADX INFO: renamed from: e */
    public Boolean mo24637e() {
        return this.prefsAdapter.mo18780a(StorageKey2.FirewallGlobalRuleEnabled, this.globalRuleEnabled);
    }

    @Override // p441t1.FirewallSettingsStorage
    /* JADX INFO: renamed from: f */
    public GlobalFirewallRule mo24638f() {
        return (GlobalFirewallRule) this.prefsAdapter.mo18794o(StorageKey2.FirewallGlobalRule, this.globalRule, new e());
    }

    @Override // p441t1.FirewallSettingsStorage
    /* JADX INFO: renamed from: g */
    public Boolean mo24639g() {
        return this.prefsAdapter.mo18780a(StorageKey2.FirewallNotificationsEnabled, this.notificationsEnabled);
    }

    @Override // p441t1.FirewallSettingsStorage
    /* JADX INFO: renamed from: h */
    public Boolean mo24640h() {
        return this.prefsAdapter.mo18780a(StorageKey2.FirewallEnabled, this.enabled);
    }

    @Override // p441t1.FirewallSettingsStorage
    /* JADX INFO: renamed from: i */
    public Boolean mo24641i() {
        return this.prefsAdapter.mo18780a(StorageKey2.FirewallCustomRulesEnabled, this.customRulesEnabled);
    }
}
