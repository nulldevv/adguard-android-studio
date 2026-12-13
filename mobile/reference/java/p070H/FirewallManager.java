package p070H;

import java.util.List;
import java.util.Map;
import p230X.FirewallSettingsImpexParamsApplier;
import p230X.FirewallSettingsImpexParamsProvider;
import p334f7.Collections4;
import p407m3.Future;
import p546z1.PersistentCustomFirewallRuleBundle;
import p568kotlin.Metadata;

/* JADX INFO: renamed from: H.x, reason: use source file name */
/* JADX INFO: compiled from: FirewallManager.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b4\bf\u0018\u00002\u00020\u00012\u00020\u0002:\u0003XYZJ\u000f\u0010\u0004\u001a\u00020\u0003H&¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006H&¢\u0006\u0004\b\t\u0010\nJ\u001b\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u000b0\u0006H&¢\u0006\u0004\b\f\u0010\nJ#\u0010\u0011\u001a\u0006\u0012\u0002\b\u00030\u00102\u0006\u0010\r\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u000eH&¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0013\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u000eH&¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\u00032\u0006\u0010\u0015\u001a\u00020\u0007H&¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u001a\u001a\u00020\u00032\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\r\u001a\u00020\u0007H&¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001c\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u0007H&¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001e\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u0007H&¢\u0006\u0004\b\u001e\u0010\u001dJ\u001b\u0010!\u001a\u000e\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020 0\u0006H&¢\u0006\u0004\b!\u0010\nJ\u000f\u0010\"\u001a\u00020\u0003H&¢\u0006\u0004\b\"\u0010\u0005J\u0019\u0010$\u001a\u0004\u0018\u00010#2\u0006\u0010\r\u001a\u00020\u0007H&¢\u0006\u0004\b$\u0010%J\u001f\u0010(\u001a\u00020'2\u0006\u0010\r\u001a\u00020\u00072\u0006\u0010&\u001a\u00020\bH&¢\u0006\u0004\b(\u0010)J\u0019\u0010*\u001a\u0004\u0018\u00010\b2\u0006\u0010\r\u001a\u00020\u0007H&¢\u0006\u0004\b*\u0010+J\u000f\u0010,\u001a\u00020'H&¢\u0006\u0004\b,\u0010-J%\u0010/\u001a\u0006\u0012\u0002\b\u00030\u00102\u0006\u0010\r\u001a\u00020\u00072\b\u0010.\u001a\u0004\u0018\u00010\u000eH&¢\u0006\u0004\b/\u00100J%\u00101\u001a\u0006\u0012\u0002\b\u00030\u00102\u0006\u0010\r\u001a\u00020\u00072\b\u0010.\u001a\u0004\u0018\u00010\u000eH&¢\u0006\u0004\b1\u00100J%\u00102\u001a\u0006\u0012\u0002\b\u00030\u00102\u0006\u0010\r\u001a\u00020\u00072\b\u0010.\u001a\u0004\u0018\u00010\u000eH&¢\u0006\u0004\b2\u00100J%\u00103\u001a\u0006\u0012\u0002\b\u00030\u00102\u0006\u0010\r\u001a\u00020\u00072\b\u0010.\u001a\u0004\u0018\u00010\u000eH&¢\u0006\u0004\b3\u00100J%\u00105\u001a\u0006\u0012\u0002\b\u00030\u00102\u0006\u0010\r\u001a\u00020\u00072\b\u00104\u001a\u0004\u0018\u00010\u000eH&¢\u0006\u0004\b5\u00100J\u0017\u00106\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u0007H&¢\u0006\u0004\b6\u0010\u001dJ\u0017\u00107\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u0007H&¢\u0006\u0004\b7\u0010\u001dJ\u0017\u00108\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u0007H&¢\u0006\u0004\b8\u0010\u001dJ\u0017\u00109\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u0007H&¢\u0006\u0004\b9\u0010\u001dJ\u0017\u0010:\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u0007H&¢\u0006\u0004\b:\u0010\u001dJ\u0017\u0010;\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u0007H&¢\u0006\u0004\b;\u0010\u0017R\u001c\u0010\u000f\u001a\u00020\u000e8&@&X¦\u000e¢\u0006\f\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?R\u001c\u0010B\u001a\u00020\u000e8&@&X¦\u000e¢\u0006\f\u001a\u0004\b@\u0010=\"\u0004\bA\u0010?R\u001c\u0010E\u001a\u00020\u000e8&@&X¦\u000e¢\u0006\f\u001a\u0004\bC\u0010=\"\u0004\bD\u0010?R\u001c\u0010H\u001a\u00020\u000e8&@&X¦\u000e¢\u0006\f\u001a\u0004\bF\u0010=\"\u0004\bG\u0010?R\u001c\u0010K\u001a\u00020\u000e8&@&X¦\u000e¢\u0006\f\u001a\u0004\bI\u0010=\"\u0004\bJ\u0010?R\u001c\u0010N\u001a\u00020\u000e8&@&X¦\u000e¢\u0006\f\u001a\u0004\bL\u0010=\"\u0004\bM\u0010?R\u001c\u0010Q\u001a\u00020\u000e8&@&X¦\u000e¢\u0006\f\u001a\u0004\bO\u0010=\"\u0004\bP\u0010?R\u001c\u0010T\u001a\u00020\u000e8&@&X¦\u000e¢\u0006\f\u001a\u0004\bR\u0010=\"\u0004\bS\u0010?R\u001c\u0010W\u001a\u00020\u000e8&@&X¦\u000e¢\u0006\f\u001a\u0004\bU\u0010=\"\u0004\bV\u0010?¨\u0006["}, m34209d2 = {"LH/x;", "LX/c;", "LX/b;", "Le7/E;", "a5", "()V", "", "", "LH/u;", "z8", "()Ljava/util/Map;", "LH/z;", "H6", "uid", "", "enabled", "Lm3/s;", "M6", "(IZ)Lm3/s;", "n7", "(IZ)V", "notificationId", "Ta", "(I)V", "", "packageName", "D5", "(Ljava/lang/String;I)V", "m7", "(I)Z", "y8", "LH/C;", "", "F8", "L5", "LH/A;", "Z6", "(I)LH/A;", "firewallRule", "", "y6", "(ILH/u;)Ljava/lang/Object;", "l5", "(I)LH/u;", "V9", "()Ljava/lang/Object;", "allowed", "U6", "(ILjava/lang/Boolean;)Lm3/s;", "e5", "T7", "k7", "state", "Z5", "J8", "N4", "gb", "R6", "Z4", "P7", "G2", "()Z", "setEnabled", "(Z)V", "O1", "e8", "globalRuleEnabled", "Y2", "ua", "customRulesEnabled", "D2", "pa", "notificationsEnabled", "R5", "W8", "wifiInternetAccessAllowed", "lb", "da", "cellularInternetAccessAllowed", "z4", "U3", "wifiInternetAccessAllowedWhenDeviceScreenTurnedOff", "D9", "U5", "cellularInternetAccessAllowedWhenDeviceScreenTurnedOff", "u5", "N5", "roamingInternetState", "a", "b", "c", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public interface FirewallManager extends FirewallSettingsImpexParamsProvider, FirewallSettingsImpexParamsApplier {

    /* JADX INFO: renamed from: H.x$a */
    /* JADX INFO: compiled from: FirewallManager.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m34209d2 = {"LH/x$a;", "", "<init>", "()V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class a {

        /* JADX INFO: renamed from: a */
        public static final a f2879a = new a();
    }

    /* JADX INFO: renamed from: H.x$b */
    /* JADX INFO: compiled from: FirewallManager.kt */
    @Metadata(m34208d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tR\u001d\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00048\u0006¢\u0006\f\n\u0004\b\f\u0010\u0007\u001a\u0004\b\u0006\u0010\tR\u0011\u0010\u0010\u001a\u00020\u000e8F¢\u0006\u0006\u001a\u0004\b\f\u0010\u000f¨\u0006\u0011"}, m34209d2 = {"LH/x$b;", "", "<init>", "()V", "", "Lz1/l;", "b", "Ljava/util/List;", "a", "()Ljava/util/List;", "defaultCustomRules", "LH/z;", "c", "defaultFirewallNotificationRules", "LH/B;", "()LH/B;", "defaultGlobalRule", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class b {

        /* JADX INFO: renamed from: a */
        public static final b f2880a = new b();

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public static final List<PersistentCustomFirewallRuleBundle> defaultCustomRules = Collections4.m28624m();

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public static final List<FirewallNotificationRule> defaultFirewallNotificationRules = Collections4.m28624m();

        /* JADX INFO: renamed from: a */
        public final List<PersistentCustomFirewallRuleBundle> m4127a() {
            return defaultCustomRules;
        }

        /* JADX INFO: renamed from: b */
        public final List<FirewallNotificationRule> m4128b() {
            return defaultFirewallNotificationRules;
        }

        /* JADX INFO: renamed from: c */
        public final GlobalFirewallRule m4129c() {
            return new GlobalFirewallRule(true, true, true, true, true);
        }
    }

    /* JADX INFO: renamed from: H.x$c */
    /* JADX INFO: compiled from: FirewallManager.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m34209d2 = {"LH/x$c;", "", "<init>", "()V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class c {

        /* JADX INFO: renamed from: a */
        public static final c f2883a = new c();
    }

    /* JADX INFO: renamed from: D2 */
    boolean mo4084D2();

    /* JADX INFO: renamed from: D5 */
    void mo4085D5(String packageName, int uid);

    /* JADX INFO: renamed from: D9 */
    boolean mo4086D9();

    /* JADX INFO: renamed from: F8 */
    Map<NetworkActivityEvent, Long> mo4087F8();

    /* JADX INFO: renamed from: G2 */
    boolean mo4088G2();

    /* JADX INFO: renamed from: H6 */
    Map<Integer, FirewallNotificationRule> mo4089H6();

    /* JADX INFO: renamed from: J8 */
    boolean mo4090J8(int uid);

    /* JADX INFO: renamed from: L5 */
    void mo4091L5();

    /* JADX INFO: renamed from: M6 */
    Future<?> mo4092M6(int uid, boolean enabled);

    /* JADX INFO: renamed from: N4 */
    boolean mo4093N4(int uid);

    /* JADX INFO: renamed from: N5 */
    void mo4094N5(boolean z9);

    /* JADX INFO: renamed from: O1 */
    boolean mo4095O1();

    /* JADX INFO: renamed from: P7 */
    void mo4096P7(int uid);

    /* JADX INFO: renamed from: R5 */
    boolean mo4097R5();

    /* JADX INFO: renamed from: R6 */
    boolean mo4098R6(int uid);

    /* JADX INFO: renamed from: T7 */
    Future<?> mo4099T7(int uid, Boolean allowed);

    /* JADX INFO: renamed from: Ta */
    void mo4100Ta(int notificationId);

    /* JADX INFO: renamed from: U3 */
    void mo4101U3(boolean z9);

    /* JADX INFO: renamed from: U5 */
    void mo4102U5(boolean z9);

    /* JADX INFO: renamed from: U6 */
    Future<?> mo4103U6(int uid, Boolean allowed);

    /* JADX INFO: renamed from: V9 */
    Object mo4104V9();

    /* JADX INFO: renamed from: W8 */
    void mo4105W8(boolean z9);

    /* JADX INFO: renamed from: Y2 */
    boolean mo4106Y2();

    /* JADX INFO: renamed from: Z4 */
    boolean mo4107Z4(int uid);

    /* JADX INFO: renamed from: Z5 */
    Future<?> mo4108Z5(int uid, Boolean state);

    /* JADX INFO: renamed from: Z6 */
    AbstractC0687A mo4109Z6(int uid);

    /* JADX INFO: renamed from: a5 */
    void mo4110a5();

    /* JADX INFO: renamed from: da */
    void mo4111da(boolean z9);

    /* JADX INFO: renamed from: e5 */
    Future<?> mo4112e5(int uid, Boolean allowed);

    /* JADX INFO: renamed from: e8 */
    void mo4113e8(boolean z9);

    /* JADX INFO: renamed from: gb */
    boolean mo4114gb(int uid);

    /* JADX INFO: renamed from: k7 */
    Future<?> mo4115k7(int uid, Boolean allowed);

    /* JADX INFO: renamed from: l5 */
    CustomFirewallRuleBundle mo4116l5(int uid);

    /* JADX INFO: renamed from: lb */
    boolean mo4117lb();

    /* JADX INFO: renamed from: m7 */
    boolean mo4118m7(int uid);

    /* JADX INFO: renamed from: n7 */
    void mo4119n7(int uid, boolean enabled);

    /* JADX INFO: renamed from: pa */
    void mo4120pa(boolean z9);

    void setEnabled(boolean z9);

    /* JADX INFO: renamed from: u5 */
    boolean mo4121u5();

    /* JADX INFO: renamed from: ua */
    void mo4122ua(boolean z9);

    /* JADX INFO: renamed from: y6 */
    Object mo4123y6(int uid, CustomFirewallRuleBundle firewallRule);

    /* JADX INFO: renamed from: y8 */
    boolean mo4124y8(int uid);

    /* JADX INFO: renamed from: z4 */
    boolean mo4125z4();

    /* JADX INFO: renamed from: z8 */
    Map<Integer, CustomFirewallRuleBundle> mo4126z8();
}
