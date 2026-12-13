package p172T0;

import java.util.Set;
import p249b0.SamsungPaySettingsImpexParamsProvider;
import p386n6.Sets2;
import p409q.SuspiciousApp;
import p522kotlin.Metadata;

/* JADX INFO: renamed from: T0.a, reason: use source file name */
/* JADX INFO: compiled from: SamsungPayManager.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\b\bf\u0018\u0000 \n2\u00020\u00012\u00020\u0002:\u0001\nJ\u000f\u0010\u0004\u001a\u00020\u0003H&¢\u0006\u0004\b\u0004\u0010\u0005R\u001c\u0010\t\u001a\u00020\u00038&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u0006\u0010\u0005\"\u0004\b\u0007\u0010\b¨\u0006\u000b"}, m19802d2 = {"LT0/a;", "Lb0/b;", "", "", "n1", "()Z", "w", "setEnableSamsungPayDetection", "(Z)V", "enableSamsungPayDetection", "a", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public interface SamsungPayManager extends SamsungPaySettingsImpexParamsProvider {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.f5398a;

    /* JADX INFO: renamed from: T0.a$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: SamsungPayManager.kt */
    @Metadata(m19801d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\u000b"}, m19802d2 = {"LT0/a$a;", "", "<init>", "()V", "", "", "b", "Ljava/util/Set;", "a", "()Ljava/util/Set;", "SAMSUNG_PAY_PACKAGE_NAMES", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class Companion {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ Companion f5398a = new Companion();

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public static final Set<String> SAMSUNG_PAY_PACKAGE_NAMES = Sets2.m22034i(SuspiciousApp.h.f19578b.getPackageName(), SuspiciousApp.j.f19580b.getPackageName(), SuspiciousApp.i.f19579b.getPackageName());

        /* JADX INFO: renamed from: a */
        public final Set<String> m6216a() {
            return SAMSUNG_PAY_PACKAGE_NAMES;
        }
    }

    /* JADX INFO: renamed from: n1 */
    boolean mo6214n1();

    /* JADX INFO: renamed from: w */
    boolean mo6215w();
}
