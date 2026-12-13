package p554I2;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import java.util.Date;
import kotlin.Logger2;
import kotlin.LoggerFactory;
import p056F5.Localization;
import p094J3.EventsManager;
import p101K0.PlusManager;
import p126M5.TelemetryViewModel;
import p131N0.PlusState;
import p264a3.DateFormatStrategy;
import p264a3.DateFormatter;
import p323e7.Unit;
import p343g5.RealTimeLiveData;
import p407m3.SerialWorkExecutor;
import p407m3.Threading;
import p488t7.InterfaceC10177a;
import p516w2.ActivationStrategy;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: I2.N, reason: use source file name */
/* JADX INFO: compiled from: LicenseOrTrialSuccessActivationViewModel.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u00192\u00020\u0001:\u0002 \u0011B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u001d\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00160\u00158\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001f\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001e¨\u0006!"}, m34209d2 = {"LI2/N;", "LM5/a;", "LK0/a;", "plusManager", "LF5/f;", "localization", "LJ3/t;", "eventsManager", "Lm3/N;", "threading", "<init>", "(LK0/a;LF5/f;LJ3/t;Lm3/N;)V", "Lw2/b;", "strategy", "Le7/E;", "g", "(Lw2/b;)V", "b", "LK0/a;", "c", "LF5/f;", "Lg5/l;", "LI2/N$b;", DateTokenConverter.CONVERTER_KEY, "Lg5/l;", "f", "()Lg5/l;", "configurationLiveData", "Lm3/L;", "e", "Lm3/L;", "singleThread", "a", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class LicenseOrTrialSuccessActivationViewModel extends TelemetryViewModel {

    /* JADX INFO: renamed from: g */
    public static final Logger2 f4012g = LoggerFactory.f756a.m1215b(Reflection.m34216b(LicenseOrTrialSuccessActivationViewModel.class));

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final PlusManager plusManager;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final Localization localization;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final RealTimeLiveData<b> configurationLiveData;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final SerialWorkExecutor singleThread;

    /* JADX INFO: renamed from: I2.N$b */
    /* JADX INFO: compiled from: LicenseOrTrialSuccessActivationViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004\u0082\u0001\u0003\u0005\u0006\u0007¨\u0006\b"}, m34209d2 = {"LI2/N$b;", "", "a", "b", "c", "LI2/N$b$a;", "LI2/N$b$b;", "LI2/N$b$c;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public interface b {

        /* JADX INFO: renamed from: I2.N$b$a */
        /* JADX INFO: compiled from: LicenseOrTrialSuccessActivationViewModel.kt */
        @Metadata(m34208d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m34209d2 = {"LI2/N$b$a;", "LI2/N$b;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final /* data */ class a implements b {

            /* JADX INFO: renamed from: a */
            public static final a f4017a = new a();

            public boolean equals(Object other) {
                return this == other || (other instanceof a);
            }

            public int hashCode() {
                return 153792836;
            }

            public String toString() {
                return "License";
            }
        }

        /* JADX INFO: renamed from: I2.N$b$b, reason: collision with other inner class name and from toString */
        /* JADX INFO: compiled from: LicenseOrTrialSuccessActivationViewModel.kt */
        @Metadata(m34208d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0007¨\u0006\u0012"}, m34209d2 = {"LI2/N$b$b;", "LI2/N$b;", "", "expirationDate", "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final /* data */ class Trial implements b {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
            public final String expirationDate;

            public Trial(String str) {
                this.expirationDate = str;
            }

            /* JADX INFO: renamed from: a, reason: from getter */
            public final String getExpirationDate() {
                return this.expirationDate;
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Trial) && Intrinsics3.m34262b(this.expirationDate, ((Trial) other).expirationDate);
            }

            public int hashCode() {
                String str = this.expirationDate;
                if (str == null) {
                    return 0;
                }
                return str.hashCode();
            }

            public String toString() {
                return "Trial(expirationDate=" + this.expirationDate + ")";
            }
        }

        /* JADX INFO: renamed from: I2.N$b$c */
        /* JADX INFO: compiled from: LicenseOrTrialSuccessActivationViewModel.kt */
        @Metadata(m34208d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m34209d2 = {"LI2/N$b$c;", "LI2/N$b;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final /* data */ class c implements b {

            /* JADX INFO: renamed from: a */
            public static final c f4019a = new c();

            public boolean equals(Object other) {
                return this == other || (other instanceof c);
            }

            public int hashCode() {
                return -297805491;
            }

            public String toString() {
                return "Unknown";
            }
        }
    }

    /* JADX INFO: renamed from: I2.N$c */
    /* JADX INFO: compiled from: LicenseOrTrialSuccessActivationViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class c extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ ActivationStrategy f4021i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(ActivationStrategy activationStrategy) {
            super(0);
            this.f4021i = activationStrategy;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            b trial;
            b trial2;
            PlusState plusStateM7019a = PlusManager.b.m7019a(LicenseOrTrialSuccessActivationViewModel.this.plusManager, PlusManager.a.C10938a.f5926a, null, 2, null);
            if ((plusStateM7019a instanceof PlusState.CachedPaid) || (plusStateM7019a instanceof PlusState.PaidLicense) || (plusStateM7019a instanceof PlusState.PaidSubscription) || (plusStateM7019a instanceof PlusState.PastDueSubscription)) {
                LicenseOrTrialSuccessActivationViewModel.this.m5125f().postValue(this.f4021i == ActivationStrategy.License ? b.a.f4017a : b.c.f4019a);
                return;
            }
            if (plusStateM7019a instanceof PlusState.Trial) {
                RealTimeLiveData<b> realTimeLiveDataM5125f = LicenseOrTrialSuccessActivationViewModel.this.m5125f();
                if (this.f4021i == ActivationStrategy.Trial) {
                    Date expirationDate = ((PlusState.Trial) plusStateM7019a).getExpirationDate();
                    trial2 = new b.Trial(expirationDate != null ? DateFormatter.f12866a.m14343b(expirationDate, LicenseOrTrialSuccessActivationViewModel.f4012g, LicenseOrTrialSuccessActivationViewModel.this.localization, DateFormatStrategy.MonthAndDay) : null);
                } else {
                    trial2 = b.c.f4019a;
                }
                realTimeLiveDataM5125f.postValue(trial2);
                return;
            }
            if (plusStateM7019a instanceof PlusState.CachedTrial) {
                RealTimeLiveData<b> realTimeLiveDataM5125f2 = LicenseOrTrialSuccessActivationViewModel.this.m5125f();
                if (this.f4021i == ActivationStrategy.Trial) {
                    Date expirationDate2 = ((PlusState.CachedTrial) plusStateM7019a).getExpirationDate();
                    trial = new b.Trial(expirationDate2 != null ? DateFormatter.f12866a.m14343b(expirationDate2, LicenseOrTrialSuccessActivationViewModel.f4012g, LicenseOrTrialSuccessActivationViewModel.this.localization, DateFormatStrategy.MonthAndDay) : null);
                } else {
                    trial = b.c.f4019a;
                }
                realTimeLiveDataM5125f2.postValue(trial);
                return;
            }
            if (Intrinsics3.m34262b(plusStateM7019a, PlusState.a.f7200e) || (plusStateM7019a instanceof PlusState.BlockedLicense) || Intrinsics3.m34262b(plusStateM7019a, PlusState.d.f7213e) || (plusStateM7019a instanceof PlusState.ExpiredLicense) || (plusStateM7019a instanceof PlusState.ExpiredTrial) || (plusStateM7019a instanceof PlusState.BlockedTrial) || (plusStateM7019a instanceof PlusState.Free) || Intrinsics3.m34262b(plusStateM7019a, PlusState.t.f7274e)) {
                LicenseOrTrialSuccessActivationViewModel.this.m5125f().postValue(b.c.f4019a);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LicenseOrTrialSuccessActivationViewModel(PlusManager plusManager, Localization localization, EventsManager eventsManager, Threading threading) {
        super(eventsManager);
        Intrinsics3.m34267g(plusManager, "plusManager");
        Intrinsics3.m34267g(localization, "localization");
        Intrinsics3.m34267g(eventsManager, "eventsManager");
        Intrinsics3.m34267g(threading, "threading");
        this.plusManager = plusManager;
        this.localization = localization;
        this.configurationLiveData = new RealTimeLiveData<>();
        this.singleThread = threading.mo34954b("license-or-trial-success-activation-vm");
    }

    /* JADX INFO: renamed from: f */
    public final RealTimeLiveData<b> m5125f() {
        return this.configurationLiveData;
    }

    /* JADX INFO: renamed from: g */
    public final void m5126g(ActivationStrategy strategy) {
        Intrinsics3.m34267g(strategy, "strategy");
        this.singleThread.mo34931d(new c(strategy));
    }
}
