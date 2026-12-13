package p251Z0;

import java.util.Set;
import p327f0.SamsungPaySettingsImpexParamsApplier;
import p327f0.SamsungPaySettingsImpexParamsProvider;
import p334f7.Sets2;
import p469s.SuspiciousApp;
import p568kotlin.Metadata;

/* JADX INFO: renamed from: Z0.a, reason: use source file name */
/* JADX INFO: compiled from: SamsungPayManager.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\bf\u0018\u0000 \r2\u00020\u00012\u00020\u0002:\u0001\rJ\u000f\u0010\u0004\u001a\u00020\u0003H&¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H&¢\u0006\u0004\b\u0007\u0010\bR\u001c\u0010\f\u001a\u00020\u00038&@&X¦\u000e¢\u0006\f\u001a\u0004\b\t\u0010\u0005\"\u0004\b\n\u0010\u000b¨\u0006\u000e"}, m34209d2 = {"LZ0/a;", "Lf0/c;", "Lf0/b;", "", "Y7", "()Z", "Le7/E;", "S5", "()V", "B0", "A9", "(Z)V", "enableSamsungPayDetection", "a", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public interface SamsungPayManager extends SamsungPaySettingsImpexParamsProvider, SamsungPaySettingsImpexParamsApplier {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.f12538a;

    /* JADX INFO: renamed from: Z0.a$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: SamsungPayManager.kt */
    @Metadata(m34208d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\u000b"}, m34209d2 = {"LZ0/a$a;", "", "<init>", "()V", "", "", "b", "Ljava/util/Set;", "a", "()Ljava/util/Set;", "SAMSUNG_PAY_PACKAGE_NAMES", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class Companion {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ Companion f12538a = new Companion();

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public static final Set<String> SAMSUNG_PAY_PACKAGE_NAMES = Sets2.m28326i(SuspiciousApp.h.f39650b.getPackageName(), SuspiciousApp.j.f39652b.getPackageName(), SuspiciousApp.i.f39651b.getPackageName());

        /* JADX INFO: renamed from: a */
        public final Set<String> m13952a() {
            return SAMSUNG_PAY_PACKAGE_NAMES;
        }
    }

    /* JADX INFO: renamed from: A9 */
    void mo13948A9(boolean z9);

    /* JADX INFO: renamed from: B0 */
    boolean mo13949B0();

    /* JADX INFO: renamed from: S5 */
    void mo13950S5();

    /* JADX INFO: renamed from: Y7 */
    boolean mo13951Y7();
}
