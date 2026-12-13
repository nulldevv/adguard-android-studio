package p251b2;

import android.content.Context;
import androidx.annotation.RawRes;
import androidx.p516lifecycle.ViewModel;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import p012B2.StringExtensions2;
import p016B6.InterfaceC0107a;
import p263c4.RealTimeLiveData;
import p376m6.Unit;
import p402p2.SerialWorkExecutor;
import p402p2.Threading;
import p509F2.Logger2;
import p509F2.LoggerFactory;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: b2.f, reason: use source file name */
/* JADX INFO: compiled from: TvDialogAboutViewModel.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u000b2\u00020\u0001:\u0001\rB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\b\b\u0001\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u001f\u0010\u0015\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00100\u000f8\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0018\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0017¨\u0006\u0019"}, m19802d2 = {"Lb2/f;", "Landroidx/lifecycle/ViewModel;", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Lp2/M;", "threading", "<init>", "(Landroid/content/Context;Lp2/M;)V", "", "rawResId", "Lm6/E;", DateTokenConverter.CONVERTER_KEY, "(I)V", "a", "Landroid/content/Context;", "Lc4/h;", "", "b", "Lc4/h;", "c", "()Lc4/h;", "liveData", "Lp2/K;", "Lp2/K;", "singleThread", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class TvDialogAboutViewModel extends ViewModel {

    /* JADX INFO: renamed from: e */
    public static final Logger2 f8005e = LoggerFactory.f1319a.m1582b(Reflection.m19809b(TvDialogAboutViewModel.class));

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Context context;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final RealTimeLiveData<String> liveData;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final SerialWorkExecutor singleThread;

    /* JADX INFO: renamed from: b2.f$b */
    /* JADX INFO: compiled from: TvDialogAboutViewModel.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class b extends Lambda implements InterfaceC0107a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ int f8010i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(int i9) {
            super(0);
            this.f8010i = i9;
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
                strM294c = StringExtensions2.m294c(TvDialogAboutViewModel.this.context, this.f8010i);
            } catch (Throwable th) {
                TvDialogAboutViewModel.f8005e.error("Error reading raw resource:", th);
                strM294c = null;
            }
            TvDialogAboutViewModel.this.m9785c().postValue(strM294c);
        }
    }

    public TvDialogAboutViewModel(Context context, Threading threading) {
        Intrinsics.m19859f(context, "context");
        Intrinsics.m19859f(threading, "threading");
        this.context = context;
        this.liveData = new RealTimeLiveData<>();
        this.singleThread = threading.mo22973b("tv-dialog-about-vm");
    }

    /* JADX INFO: renamed from: c */
    public final RealTimeLiveData<String> m9785c() {
        return this.liveData;
    }

    /* JADX INFO: renamed from: d */
    public final void m9786d(@RawRes int rawResId) {
        this.singleThread.mo22949a(new b(rawResId));
    }
}
