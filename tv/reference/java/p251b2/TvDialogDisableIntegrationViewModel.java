package p251b2;

import androidx.p516lifecycle.ViewModel;
import p016B6.InterfaceC0107a;
import p330i0.IntegrationManager;
import p376m6.Unit;
import p402p2.SerialWorkExecutor;
import p402p2.Threading;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: b2.n, reason: use source file name */
/* JADX INFO: compiled from: TvDialogDisableIntegrationViewModel.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0014\u0010\u000f\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u000e¨\u0006\u0010"}, m19802d2 = {"Lb2/n;", "Landroidx/lifecycle/ViewModel;", "Li0/c;", "integrationManager", "Lp2/M;", "threading", "<init>", "(Li0/c;Lp2/M;)V", "Lm6/E;", "b", "()V", "a", "Li0/c;", "Lp2/K;", "Lp2/K;", "singleThread", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class TvDialogDisableIntegrationViewModel extends ViewModel {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final IntegrationManager integrationManager;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final SerialWorkExecutor singleThread;

    /* JADX INFO: renamed from: b2.n$a */
    /* JADX INFO: compiled from: TvDialogDisableIntegrationViewModel.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class a extends Lambda implements InterfaceC0107a<Unit> {
        public a() {
            super(0);
        }

        @Override // p016B6.InterfaceC0107a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            TvDialogDisableIntegrationViewModel.this.integrationManager.mo15578y0(false);
        }
    }

    public TvDialogDisableIntegrationViewModel(IntegrationManager integrationManager, Threading threading) {
        Intrinsics.m19859f(integrationManager, "integrationManager");
        Intrinsics.m19859f(threading, "threading");
        this.integrationManager = integrationManager;
        this.singleThread = threading.mo22973b("tv-disable-integration-dialog-vm");
    }

    /* JADX INFO: renamed from: b */
    public final void m9835b() {
        this.singleThread.mo22949a(new a());
    }
}
