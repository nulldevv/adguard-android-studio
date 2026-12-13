package p042E1;

import java.util.List;
import p070H.GlobalFirewallRule;
import p546z1.PersistedFirewallNotificationRule;
import p546z1.PersistentCustomFirewallRuleBundle;
import p568kotlin.Metadata;

/* JADX INFO: renamed from: E1.v, reason: use source file name */
/* JADX INFO: compiled from: FirewallSettingsStorage.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001R\u001e\u0010\u0007\u001a\u0004\u0018\u00010\u00028&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u0003\u0010\u0004\"\u0004\b\u0005\u0010\u0006R\u001e\u0010\n\u001a\u0004\u0018\u00010\u00028&@&X¦\u000e¢\u0006\f\u001a\u0004\b\b\u0010\u0004\"\u0004\b\t\u0010\u0006R\u001e\u0010\r\u001a\u0004\u0018\u00010\u00028&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u000b\u0010\u0004\"\u0004\b\f\u0010\u0006R\u001e\u0010\u0013\u001a\u0004\u0018\u00010\u000e8&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R$\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u00148&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u001e\u0010\u001d\u001a\u0004\u0018\u00010\u00028&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u001b\u0010\u0004\"\u0004\b\u001c\u0010\u0006R$\u0010!\u001a\n\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u00148&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u001f\u0010\u0017\"\u0004\b \u0010\u0019¨\u0006\""}, m34209d2 = {"LE1/v;", "", "", "G2", "()Ljava/lang/Boolean;", "i3", "(Ljava/lang/Boolean;)V", "enabled", "O1", "h3", "globalRuleEnabled", "Y2", "f3", "customRulesEnabled", "LH/B;", "g3", "()LH/B;", "Z2", "(LH/B;)V", "globalRule", "", "Lz1/l;", "d3", "()Ljava/util/List;", "c3", "(Ljava/util/List;)V", "customFirewallRules", "D2", "e3", "notificationsEnabled", "Lz1/k;", "a3", "b3", "firewallNotificationRules", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public interface FirewallSettingsStorage {
    /* JADX INFO: renamed from: D2 */
    Boolean mo2782D2();

    /* JADX INFO: renamed from: G2 */
    Boolean mo2783G2();

    /* JADX INFO: renamed from: O1 */
    Boolean mo2784O1();

    /* JADX INFO: renamed from: Y2 */
    Boolean mo2785Y2();

    /* JADX INFO: renamed from: Z2 */
    void mo2786Z2(GlobalFirewallRule globalFirewallRule);

    /* JADX INFO: renamed from: a3 */
    List<PersistedFirewallNotificationRule> mo2787a3();

    /* JADX INFO: renamed from: b3 */
    void mo2788b3(List<? extends PersistedFirewallNotificationRule> list);

    /* JADX INFO: renamed from: c3 */
    void mo2789c3(List<? extends PersistentCustomFirewallRuleBundle> list);

    /* JADX INFO: renamed from: d3 */
    List<PersistentCustomFirewallRuleBundle> mo2790d3();

    /* JADX INFO: renamed from: e3 */
    void mo2791e3(Boolean bool);

    /* JADX INFO: renamed from: f3 */
    void mo2792f3(Boolean bool);

    /* JADX INFO: renamed from: g3 */
    GlobalFirewallRule mo2793g3();

    /* JADX INFO: renamed from: h3 */
    void mo2794h3(Boolean bool);

    /* JADX INFO: renamed from: i3 */
    void mo2795i3(Boolean bool);
}
