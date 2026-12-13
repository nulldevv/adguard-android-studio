package p554I2;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import p094J3.EventsManager;
import p126M5.TelemetryViewModel;
import p323e7.Unit;
import p343g5.RealTimeLiveData;
import p407m3.ScheduledWork;
import p407m3.Threading;
import p425o.AndroidPermissionManager;
import p488t7.InterfaceC10177a;
import p544z.EventName2;
import p544z.EventRefererPage;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: I2.n, reason: use source file name */
/* JADX INFO: compiled from: BackgroundWorkStoryViewModel.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\r\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\r\u001a\u00020\n¢\u0006\u0004\b\r\u0010\fJ\u0017\u0010\u0010\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u001d\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00170\u00168\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001c"}, m34209d2 = {"LI2/n;", "LM5/a;", "Lo/a;", "androidPermissionManager", "LJ3/t;", "eventsManager", "Lm3/N;", "threading", "<init>", "(Lo/a;LJ3/t;Lm3/N;)V", "Lm3/H;", "f", "()Lm3/H;", "g", "", "reportOutcome", DateTokenConverter.CONVERTER_KEY, "(Z)Lm3/H;", "b", "Lo/a;", "c", "Lm3/N;", "Lg5/l;", "Le7/E;", "Lg5/l;", "e", "()Lg5/l;", "closeRequest", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class BackgroundWorkStoryViewModel extends TelemetryViewModel {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final AndroidPermissionManager androidPermissionManager;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final Threading threading;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final RealTimeLiveData<Unit> closeRequest;

    /* JADX INFO: renamed from: I2.n$a */
    /* JADX INFO: compiled from: BackgroundWorkStoryViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class a extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ boolean f4991i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(boolean z9) {
            super(0);
            this.f4991i = z9;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            if (BackgroundWorkStoryViewModel.this.androidPermissionManager.mo35462b()) {
                if (this.f4991i) {
                    BackgroundWorkStoryViewModel.this.m7880a(EventName2.BackgroundServiceAllowed, EventRefererPage.StayAlwaysProtectedStory);
                }
                BackgroundWorkStoryViewModel.this.m6009e().postValue(Unit.f31232a);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BackgroundWorkStoryViewModel(AndroidPermissionManager androidPermissionManager, EventsManager eventsManager, Threading threading) {
        super(eventsManager);
        Intrinsics3.m34267g(androidPermissionManager, "androidPermissionManager");
        Intrinsics3.m34267g(eventsManager, "eventsManager");
        Intrinsics3.m34267g(threading, "threading");
        this.androidPermissionManager = androidPermissionManager;
        this.threading = threading;
        this.closeRequest = new RealTimeLiveData<>();
    }

    /* JADX INFO: renamed from: d */
    public final ScheduledWork m6008d(boolean reportOutcome) {
        return this.threading.getBackground().mo34930a(0L, new a(reportOutcome));
    }

    /* JADX INFO: renamed from: e */
    public final RealTimeLiveData<Unit> m6009e() {
        return this.closeRequest;
    }

    /* JADX INFO: renamed from: f */
    public final ScheduledWork m6010f() {
        return m6008d(true);
    }

    /* JADX INFO: renamed from: g */
    public final ScheduledWork m6011g() {
        return m6008d(false);
    }
}
