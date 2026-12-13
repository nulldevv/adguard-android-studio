package p131N0;

import p101K0.PlusManager;
import p121M0.PlusStateExtensions;
import p323e7.NoWhenBranchMatchedException;
import p516w2.ActivationStrategy;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: N0.e, reason: use source file name */
/* JADX INFO: compiled from: LicenseActivationAssistant.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m34209d2 = {"LN0/e;", "", "<init>", "()V", "LK0/a;", "plusManager", "Lw2/b;", "activationStrategy", "LN0/c;", "a", "(LK0/a;Lw2/b;)LN0/c;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class LicenseActivationAssistant {

    /* JADX INFO: renamed from: a */
    public static final LicenseActivationAssistant f7126a = new LicenseActivationAssistant();

    /* JADX INFO: renamed from: N0.e$a */
    /* JADX INFO: compiled from: LicenseActivationAssistant.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f7127a;

        static {
            int[] iArr = new int[ActivationStrategy.values().length];
            try {
                iArr[ActivationStrategy.Trial.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ActivationStrategy.License.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f7127a = iArr;
        }
    }

    /* JADX INFO: renamed from: a */
    public final CheckLicenseActivationState m8270a(PlusManager plusManager, ActivationStrategy activationStrategy) {
        Intrinsics3.m34267g(plusManager, "plusManager");
        Intrinsics3.m34267g(activationStrategy, "activationStrategy");
        boolean z9 = !PlusStateExtensions.m7809d(plusManager.mo7015cb());
        PlusState plusStateM7019a = PlusManager.b.m7019a(plusManager, PlusManager.a.b.C10939a.f5927a, null, 2, null);
        boolean zM7808c = PlusStateExtensions.m7808c(plusStateM7019a);
        boolean zM7809d = PlusStateExtensions.m7809d(plusStateM7019a);
        int i10 = a.f7127a[activationStrategy.ordinal()];
        if (i10 == 1) {
            return zM7809d ? new CheckLicenseActivationState.Success(activationStrategy) : CheckLicenseActivationState.a.f7122a;
        }
        if (i10 != 2) {
            throw new NoWhenBranchMatchedException();
        }
        if (zM7808c) {
            return new CheckLicenseActivationState.Success(activationStrategy);
        }
        return (z9 && zM7809d) ? new CheckLicenseActivationState.Success(ActivationStrategy.Trial) : CheckLicenseActivationState.a.f7122a;
    }
}
