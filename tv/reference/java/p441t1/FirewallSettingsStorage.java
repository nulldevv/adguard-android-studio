package p441t1;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.util.List;
import p045F.GlobalFirewallRule;
import p391o1.PersistedFirewallNotificationRule;
import p391o1.PersistentCustomFirewallRuleBundle;
import p522kotlin.Metadata;

/* JADX INFO: renamed from: t1.v, reason: use source file name */
/* JADX INFO: compiled from: FirewallSettingsStorage.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001R\u001e\u0010\u0007\u001a\u0004\u0018\u00010\u00028&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u0003\u0010\u0004\"\u0004\b\u0005\u0010\u0006R\u001e\u0010\n\u001a\u0004\u0018\u00010\u00028&@&X¦\u000e¢\u0006\f\u001a\u0004\b\b\u0010\u0004\"\u0004\b\t\u0010\u0006R\u001e\u0010\r\u001a\u0004\u0018\u00010\u00028&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u000b\u0010\u0004\"\u0004\b\f\u0010\u0006R\u001e\u0010\u0013\u001a\u0004\u0018\u00010\u000e8&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R$\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u00148&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u001e\u0010\u001d\u001a\u0004\u0018\u00010\u00028&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u001b\u0010\u0004\"\u0004\b\u001c\u0010\u0006R$\u0010!\u001a\n\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u00148&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u001f\u0010\u0017\"\u0004\b \u0010\u0019¨\u0006\""}, m19802d2 = {"Lt1/v;", "", "", "h", "()Ljava/lang/Boolean;", "setEnabled", "(Ljava/lang/Boolean;)V", "enabled", "e", "setGlobalRuleEnabled", "globalRuleEnabled", IntegerTokenConverter.CONVERTER_KEY, "setCustomRulesEnabled", "customRulesEnabled", "LF/B;", "f", "()LF/B;", "setGlobalRule", "(LF/B;)V", "globalRule", "", "Lo1/l;", DateTokenConverter.CONVERTER_KEY, "()Ljava/util/List;", "c", "(Ljava/util/List;)V", "customFirewallRules", "g", "setNotificationsEnabled", "notificationsEnabled", "Lo1/k;", "a", "b", "firewallNotificationRules", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public interface FirewallSettingsStorage {
    /* JADX INFO: renamed from: a */
    List<PersistedFirewallNotificationRule> mo24633a();

    /* JADX INFO: renamed from: b */
    void mo24634b(List<? extends PersistedFirewallNotificationRule> list);

    /* JADX INFO: renamed from: c */
    void mo24635c(List<? extends PersistentCustomFirewallRuleBundle> list);

    /* JADX INFO: renamed from: d */
    List<PersistentCustomFirewallRuleBundle> mo24636d();

    /* JADX INFO: renamed from: e */
    Boolean mo24637e();

    /* JADX INFO: renamed from: f */
    GlobalFirewallRule mo24638f();

    /* JADX INFO: renamed from: g */
    Boolean mo24639g();

    /* JADX INFO: renamed from: h */
    Boolean mo24640h();

    /* JADX INFO: renamed from: i */
    Boolean mo24641i();
}
