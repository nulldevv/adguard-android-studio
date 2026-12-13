package p251b2;

import android.content.Context;
import androidx.p516lifecycle.ViewModel;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import p012B2.StringExtensions2;
import p016B6.InterfaceC0107a;
import p263c4.RealTimeLiveData;
import p289e.C5314i;
import p376m6.Unit;
import p402p2.SerialWorkExecutor;
import p402p2.Threading;
import p509F2.Logger2;
import p509F2.LoggerFactory;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: b2.B, reason: use source file name */
/* JADX INFO: compiled from: TvOnboardingPrivacyPolicyViewModel.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \t2\u00020\u0001:\u0001\u000bB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u001f\u0010\u0013\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\r8\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0016\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0015¨\u0006\u0017"}, m19802d2 = {"Lb2/B;", "Landroidx/lifecycle/ViewModel;", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Lp2/M;", "threading", "<init>", "(Landroid/content/Context;Lp2/M;)V", "Lm6/E;", DateTokenConverter.CONVERTER_KEY, "()V", "a", "Landroid/content/Context;", "Lc4/h;", "", "b", "Lc4/h;", "c", "()Lc4/h;", "liveData", "Lp2/K;", "Lp2/K;", "singleThread", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class TvOnboardingPrivacyPolicyViewModel extends ViewModel {

    /* JADX INFO: renamed from: e */
    public static final Logger2 f7826e = LoggerFactory.f1319a.m1582b(Reflection.m19809b(TvOnboardingPrivacyPolicyViewModel.class));

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Context context;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final RealTimeLiveData<String> liveData;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final SerialWorkExecutor singleThread;

    /* JADX INFO: renamed from: b2.B$b */
    /* JADX INFO: compiled from: TvOnboardingPrivacyPolicyViewModel.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class b extends Lambda implements InterfaceC0107a<Unit> {
        public b() {
            super(0);
        }

        @Override // p016B6.InterfaceC0107a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            String strM294c;
            try {
                strM294c = StringExtensions2.m294c(TvOnboardingPrivacyPolicyViewModel.this.context, C5314i.f12509c);
            } catch (Throwable th) {
                TvOnboardingPrivacyPolicyViewModel.f7826e.error("Error reading privacy policy:", th);
                strM294c = null;
            }
            TvOnboardingPrivacyPolicyViewModel.this.m9635c().postValue(strM294c);
        }
    }

    public TvOnboardingPrivacyPolicyViewModel(Context context, Threading threading) {
        Intrinsics.m19859f(context, "context");
        Intrinsics.m19859f(threading, "threading");
        this.context = context;
        this.liveData = new RealTimeLiveData<>();
        this.singleThread = threading.mo22973b("tv-onboarding-privacy-policy-vm");
    }

    /* JADX INFO: renamed from: c */
    public final RealTimeLiveData<String> m9635c() {
        return this.liveData;
    }

    /* JADX INFO: renamed from: d */
    public final void m9636d() {
        this.singleThread.mo22949a(new b());
    }
}
