package p251b2;

import androidx.p516lifecycle.ViewModel;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import java.util.Date;
import p014B4.Localization;
import p016B6.InterfaceC0107a;
import p037E0.PlusManager;
import p064H0.PlusState;
import p137P1.ActivationStrategy;
import p263c4.RealTimeLiveData;
import p302f2.DateFormatStrategy;
import p302f2.DateFormatter;
import p376m6.Unit;
import p402p2.SerialWorkExecutor;
import p402p2.Threading;
import p509F2.Logger2;
import p509F2.LoggerFactory;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: b2.E, reason: use source file name */
/* JADX INFO: compiled from: TvSuccessLicenseOrTrialActivatedViewModel.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \r2\u00020\u0001:\u0002\u000f\u0011B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u001d\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00140\u00138\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001c\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u001b¨\u0006\u001d"}, m19802d2 = {"Lb2/E;", "Landroidx/lifecycle/ViewModel;", "LE0/a;", "plusManager", "LB4/f;", "localization", "Lp2/M;", "threading", "<init>", "(LE0/a;LB4/f;Lp2/M;)V", "LP1/a;", "strategy", "Lm6/E;", "e", "(LP1/a;)V", "a", "LE0/a;", "b", "LB4/f;", "Lc4/h;", "Lb2/E$b;", "c", "Lc4/h;", DateTokenConverter.CONVERTER_KEY, "()Lc4/h;", "configurationLiveData", "Lp2/K;", "Lp2/K;", "singleThread", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class TvSuccessLicenseOrTrialActivatedViewModel extends ViewModel {

    /* JADX INFO: renamed from: f */
    public static final Logger2 f7850f = LoggerFactory.f1319a.m1582b(Reflection.m19809b(TvSuccessLicenseOrTrialActivatedViewModel.class));

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final PlusManager plusManager;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Localization localization;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final RealTimeLiveData<b> configurationLiveData;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final SerialWorkExecutor singleThread;

    /* JADX INFO: renamed from: b2.E$b */
    /* JADX INFO: compiled from: TvSuccessLicenseOrTrialActivatedViewModel.kt */
    @Metadata(m19801d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004\u0082\u0001\u0003\u0005\u0006\u0007¨\u0006\b"}, m19802d2 = {"Lb2/E$b;", "", "a", "b", "c", "Lb2/E$b$a;", "Lb2/E$b$b;", "Lb2/E$b$c;", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public interface b {

        /* JADX INFO: renamed from: b2.E$b$a */
        /* JADX INFO: compiled from: TvSuccessLicenseOrTrialActivatedViewModel.kt */
        @Metadata(m19801d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m19802d2 = {"Lb2/E$b$a;", "Lb2/E$b;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
        public static final /* data */ class a implements b {

            /* JADX INFO: renamed from: a */
            public static final a f7855a = new a();

            public boolean equals(Object other) {
                return this == other || (other instanceof a);
            }

            public int hashCode() {
                return 346072769;
            }

            public String toString() {
                return "License";
            }
        }

        /* JADX INFO: renamed from: b2.E$b$b, reason: collision with other inner class name and from toString */
        /* JADX INFO: compiled from: TvSuccessLicenseOrTrialActivatedViewModel.kt */
        @Metadata(m19801d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0007¨\u0006\u0012"}, m19802d2 = {"Lb2/E$b$b;", "Lb2/E$b;", "", "expirationDate", "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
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
                return (other instanceof Trial) && Intrinsics.m19854a(this.expirationDate, ((Trial) other).expirationDate);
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

        /* JADX INFO: renamed from: b2.E$b$c */
        /* JADX INFO: compiled from: TvSuccessLicenseOrTrialActivatedViewModel.kt */
        @Metadata(m19801d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m19802d2 = {"Lb2/E$b$c;", "Lb2/E$b;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
        public static final /* data */ class c implements b {

            /* JADX INFO: renamed from: a */
            public static final c f7857a = new c();

            public boolean equals(Object other) {
                return this == other || (other instanceof c);
            }

            public int hashCode() {
                return -105525558;
            }

            public String toString() {
                return "Unknown";
            }
        }
    }

    /* JADX INFO: renamed from: b2.E$c */
    /* JADX INFO: compiled from: TvSuccessLicenseOrTrialActivatedViewModel.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class c extends Lambda implements InterfaceC0107a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ ActivationStrategy f7859i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(ActivationStrategy activationStrategy) {
            super(0);
            this.f7859i = activationStrategy;
        }

        @Override // p016B6.InterfaceC0107a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            b trial;
            b trial2;
            PlusState plusStateMo1109L1 = TvSuccessLicenseOrTrialActivatedViewModel.this.plusManager.mo1109L1();
            if ((plusStateMo1109L1 instanceof PlusState.CachedPaid) || (plusStateMo1109L1 instanceof PlusState.PaidLicense) || (plusStateMo1109L1 instanceof PlusState.PaidSubscription) || (plusStateMo1109L1 instanceof PlusState.PastDueSubscription)) {
                TvSuccessLicenseOrTrialActivatedViewModel.this.m9653d().postValue(this.f7859i == ActivationStrategy.License ? b.a.f7855a : b.c.f7857a);
                return;
            }
            if (plusStateMo1109L1 instanceof PlusState.Trial) {
                RealTimeLiveData<b> realTimeLiveDataM9653d = TvSuccessLicenseOrTrialActivatedViewModel.this.m9653d();
                if (this.f7859i == ActivationStrategy.Trial) {
                    Date expirationDate = ((PlusState.Trial) plusStateMo1109L1).getExpirationDate();
                    trial2 = new b.Trial(expirationDate != null ? DateFormatter.f13144a.m14818b(expirationDate, TvSuccessLicenseOrTrialActivatedViewModel.f7850f, TvSuccessLicenseOrTrialActivatedViewModel.this.localization, DateFormatStrategy.MonthAndDay) : null);
                } else {
                    trial2 = b.c.f7857a;
                }
                realTimeLiveDataM9653d.postValue(trial2);
                return;
            }
            if (plusStateMo1109L1 instanceof PlusState.CachedTrial) {
                RealTimeLiveData<b> realTimeLiveDataM9653d2 = TvSuccessLicenseOrTrialActivatedViewModel.this.m9653d();
                if (this.f7859i == ActivationStrategy.Trial) {
                    Date expirationDate2 = ((PlusState.CachedTrial) plusStateMo1109L1).getExpirationDate();
                    trial = new b.Trial(expirationDate2 != null ? DateFormatter.f13144a.m14818b(expirationDate2, TvSuccessLicenseOrTrialActivatedViewModel.f7850f, TvSuccessLicenseOrTrialActivatedViewModel.this.localization, DateFormatStrategy.MonthAndDay) : null);
                } else {
                    trial = b.c.f7857a;
                }
                realTimeLiveDataM9653d2.postValue(trial);
                return;
            }
            if (Intrinsics.m19854a(plusStateMo1109L1, PlusState.a.f1780e) || (plusStateMo1109L1 instanceof PlusState.BlockedLicense) || (plusStateMo1109L1 instanceof PlusState.BlockedTrial) || Intrinsics.m19854a(plusStateMo1109L1, PlusState.d.f1793e) || (plusStateMo1109L1 instanceof PlusState.ExpiredLicense) || (plusStateMo1109L1 instanceof PlusState.ExpiredTrial) || (plusStateMo1109L1 instanceof PlusState.Free) || Intrinsics.m19854a(plusStateMo1109L1, PlusState.t.f1854e)) {
                TvSuccessLicenseOrTrialActivatedViewModel.this.m9653d().postValue(b.c.f7857a);
            }
        }
    }

    public TvSuccessLicenseOrTrialActivatedViewModel(PlusManager plusManager, Localization localization, Threading threading) {
        Intrinsics.m19859f(plusManager, "plusManager");
        Intrinsics.m19859f(localization, "localization");
        Intrinsics.m19859f(threading, "threading");
        this.plusManager = plusManager;
        this.localization = localization;
        this.configurationLiveData = new RealTimeLiveData<>();
        this.singleThread = threading.mo22973b("tv-success-license-or-trial-activated-view-model");
    }

    /* JADX INFO: renamed from: d */
    public final RealTimeLiveData<b> m9653d() {
        return this.configurationLiveData;
    }

    /* JADX INFO: renamed from: e */
    public final void m9654e(ActivationStrategy strategy) {
        Intrinsics.m19859f(strategy, "strategy");
        this.singleThread.mo22949a(new c(strategy));
    }
}
