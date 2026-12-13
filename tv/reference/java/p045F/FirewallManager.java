package p045F;

import java.util.List;
import p171T.FirewallSettingsImpexParamsProvider;
import p386n6.Collections5;
import p391o1.PersistentCustomFirewallRuleBundle;
import p522kotlin.Metadata;

/* JADX INFO: renamed from: F.x, reason: use source file name */
/* JADX INFO: compiled from: FirewallManager.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\bf\u0018\u00002\u00020\u00012\u00020\u0002:\u0003\u0017\u0018\u0019J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H&¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\u000b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u0003H&¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0004\u001a\u00020\u0003H&¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H&¢\u0006\u0004\b\u0011\u0010\u0012J\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0004\u001a\u00020\u0003H&¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u0003H&¢\u0006\u0004\b\u0016\u0010\f¨\u0006\u001a"}, m19802d2 = {"LF/x;", "LT/b;", "", "", "uid", "", "enabled", "Lm6/E;", "d1", "(IZ)V", "notificationId", "I1", "(I)V", "", "packageName", "J0", "(Ljava/lang/String;I)V", "c1", "(I)Z", "LF/A;", "a1", "(I)LF/A;", "l1", "a", "b", "c", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public interface FirewallManager extends FirewallSettingsImpexParamsProvider {

    /* JADX INFO: renamed from: F.x$a */
    /* JADX INFO: compiled from: FirewallManager.kt */
    @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m19802d2 = {"LF/x$a;", "", "<init>", "()V", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class a {

        /* JADX INFO: renamed from: a */
        public static final a f1163a = new a();
    }

    /* JADX INFO: renamed from: F.x$b */
    /* JADX INFO: compiled from: FirewallManager.kt */
    @Metadata(m19801d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tR\u001d\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00048\u0006¢\u0006\f\n\u0004\b\f\u0010\u0007\u001a\u0004\b\u0006\u0010\tR\u0011\u0010\u0010\u001a\u00020\u000e8F¢\u0006\u0006\u001a\u0004\b\f\u0010\u000f¨\u0006\u0011"}, m19802d2 = {"LF/x$b;", "", "<init>", "()V", "", "Lo1/l;", "b", "Ljava/util/List;", "a", "()Ljava/util/List;", "defaultCustomRules", "LF/z;", "c", "defaultFirewallNotificationRules", "LF/B;", "()LF/B;", "defaultGlobalRule", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class b {

        /* JADX INFO: renamed from: a */
        public static final b f1164a = new b();

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public static final List<PersistentCustomFirewallRuleBundle> defaultCustomRules = Collections5.m22325m();

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public static final List<FirewallNotificationRule> defaultFirewallNotificationRules = Collections5.m22325m();

        /* JADX INFO: renamed from: a */
        public final List<PersistentCustomFirewallRuleBundle> m1390a() {
            return defaultCustomRules;
        }

        /* JADX INFO: renamed from: b */
        public final List<FirewallNotificationRule> m1391b() {
            return defaultFirewallNotificationRules;
        }

        /* JADX INFO: renamed from: c */
        public final GlobalFirewallRule m1392c() {
            return new GlobalFirewallRule(true, true, true, true, true);
        }
    }

    /* JADX INFO: renamed from: F.x$c */
    /* JADX INFO: compiled from: FirewallManager.kt */
    @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m19802d2 = {"LF/x$c;", "", "<init>", "()V", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class c {

        /* JADX INFO: renamed from: a */
        public static final c f1167a = new c();
    }

    /* JADX INFO: renamed from: I1 */
    void mo1384I1(int notificationId);

    /* JADX INFO: renamed from: J0 */
    void mo1385J0(String packageName, int uid);

    /* JADX INFO: renamed from: a1 */
    AbstractC0313A mo1386a1(int uid);

    /* JADX INFO: renamed from: c1 */
    boolean mo1387c1(int uid);

    /* JADX INFO: renamed from: d1 */
    void mo1388d1(int uid, boolean enabled);

    /* JADX INFO: renamed from: l1 */
    void mo1389l1(int uid);
}
