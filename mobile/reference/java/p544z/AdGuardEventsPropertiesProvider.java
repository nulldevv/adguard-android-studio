package p544z;

import androidx.core.app.NotificationCompat;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import p042E1.GeneralSettingsStorage;
import p042E1.PlusSettingsStorage;
import p094J3.EventLicenseStatus;
import p094J3.EventPropertiesBundle;
import p094J3.EventPropertiesRecalculationType;
import p094J3.EventSubscriptionDuration;
import p094J3.EventsPropertiesProvider;
import p094J3.EventsRetentionCohortCalculator;
import p131N0.PlusState;
import p131N0.PlusStateChanged;
import p323e7.NoWhenBranchMatchedException;
import p323e7.Unit;
import p407m3.Bus;
import p530x5.BuildAuthenticity;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.FunctionReferenceImpl;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: z.b, reason: use source file name */
/* JADX INFO: compiled from: AdGuardEventsPropertiesProvider.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J#\u0010\u0016\u001a\u00020\u00142\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00140\u0012H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u001a\u001a\u00020\u00142\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0013\u0010\u001c\u001a\u00020\u0014*\u00020\fH\u0002¢\u0006\u0004\b\u001c\u0010\u001dR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u001eR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u001fR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010 R$\u0010#\u001a\u0010\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\"R\u0014\u0010'\u001a\u00020$8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b%\u0010&¨\u0006("}, m34209d2 = {"Lz/b;", "LJ3/v;", "Lx5/c;", "buildAuthenticity", "LE1/x;", "generalSettingsStorage", "LE1/L;", "plusSettingsStorage", "Lm3/e;", "bus", "<init>", "(Lx5/c;LE1/x;LE1/L;Lm3/e;)V", "LJ3/i;", "b", "()LJ3/i;", "current", "a", "(LJ3/i;)LJ3/i;", "Lkotlin/Function1;", "LJ3/j;", "Le7/E;", "callback", "c", "(Lkotlin/jvm/functions/Function1;)V", "LN0/l;", NotificationCompat.CATEGORY_EVENT, "f", "(LN0/l;)V", "g", "(LJ3/i;)V", "Lx5/c;", "LE1/x;", "LE1/L;", DateTokenConverter.CONVERTER_KEY, "Lkotlin/jvm/functions/Function1;", "recalculationCallback", "LN0/k;", "e", "()LN0/k;", "cachedPlusState", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class AdGuardEventsPropertiesProvider implements EventsPropertiesProvider {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final BuildAuthenticity buildAuthenticity;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final GeneralSettingsStorage generalSettingsStorage;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final PlusSettingsStorage plusSettingsStorage;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public Function1<? super EventPropertiesRecalculationType, Unit> recalculationCallback;

    /* JADX INFO: renamed from: z.b$a */
    /* JADX INFO: compiled from: AdGuardEventsPropertiesProvider.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class a extends FunctionReferenceImpl implements Function1<PlusStateChanged, Unit> {
        public a(Object obj) {
            super(1, obj, AdGuardEventsPropertiesProvider.class, "onActualAccountStateEvent", "onActualAccountStateEvent(Lcom/adguard/android/management/plus/support/PlusStateChanged;)V", 0);
        }

        /* JADX INFO: renamed from: b */
        public final void m40593b(PlusStateChanged p10) {
            Intrinsics3.m34267g(p10, "p0");
            ((AdGuardEventsPropertiesProvider) this.receiver).m40591f(p10);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(PlusStateChanged plusStateChanged) {
            m40593b(plusStateChanged);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: z.b$b */
    /* JADX INFO: compiled from: AdGuardEventsPropertiesProvider.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f42248a;

        static {
            int[] iArr = new int[PlusState.q.values().length];
            try {
                iArr[PlusState.q.Monthly.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PlusState.q.Yearly.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f42248a = iArr;
        }
    }

    public AdGuardEventsPropertiesProvider(BuildAuthenticity buildAuthenticity, GeneralSettingsStorage generalSettingsStorage, PlusSettingsStorage plusSettingsStorage, Bus bus) {
        Intrinsics3.m34267g(buildAuthenticity, "buildAuthenticity");
        Intrinsics3.m34267g(generalSettingsStorage, "generalSettingsStorage");
        Intrinsics3.m34267g(plusSettingsStorage, "plusSettingsStorage");
        Intrinsics3.m34267g(bus, "bus");
        this.buildAuthenticity = buildAuthenticity;
        this.generalSettingsStorage = generalSettingsStorage;
        this.plusSettingsStorage = plusSettingsStorage;
        bus.mo35002b(Reflection.m34216b(PlusStateChanged.class), false, false, true, new a(this));
    }

    @Override // p094J3.EventsPropertiesProvider
    /* JADX INFO: renamed from: a */
    public EventPropertiesBundle mo6821a(EventPropertiesBundle current) {
        Intrinsics3.m34267g(current, "current");
        current.m6773j(EventsRetentionCohortCalculator.f5799a.m6824a(this.generalSettingsStorage.mo2816N3()));
        m40592g(current);
        return current;
    }

    @Override // p094J3.EventsPropertiesProvider
    /* JADX INFO: renamed from: b */
    public EventPropertiesBundle mo6822b() {
        EventPropertiesBundle eventPropertiesBundle = new EventPropertiesBundle(null, null, null, null, null, null, null, null, null, null, null, 2047, null);
        eventPropertiesBundle.m6773j(EventsRetentionCohortCalculator.f5799a.m6824a(this.generalSettingsStorage.mo2816N3()));
        m40592g(eventPropertiesBundle);
        return eventPropertiesBundle;
    }

    @Override // p094J3.EventsPropertiesProvider
    /* JADX INFO: renamed from: c */
    public void mo6823c(Function1<? super EventPropertiesRecalculationType, Unit> callback) {
        Intrinsics3.m34267g(callback, "callback");
        this.recalculationCallback = callback;
    }

    /* JADX INFO: renamed from: e */
    public final PlusState m40590e() {
        PlusState plusStateMo2339b = this.plusSettingsStorage.mo2339b();
        return plusStateMo2339b == null ? PlusState.t.f7274e : plusStateMo2339b;
    }

    /* JADX INFO: renamed from: f */
    public final void m40591f(PlusStateChanged event) {
        Function1<? super EventPropertiesRecalculationType, Unit> function1 = this.recalculationCallback;
        if (function1 != null) {
            function1.invoke(EventPropertiesRecalculationType.Licensing);
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m40592g(EventPropertiesBundle eventPropertiesBundle) {
        EventSubscriptionDuration eventSubscriptionDuration;
        EventLicenseStatus eventLicenseStatus;
        PlusState plusStateM40590e = m40590e();
        if (plusStateM40590e instanceof PlusState.PaidLicense) {
            PlusState.l licenseDuration = ((PlusState.PaidLicense) plusStateM40590e).getLicenseDuration();
            if (Intrinsics3.m34262b(licenseDuration, PlusState.l.a.f7238e)) {
                eventSubscriptionDuration = EventSubscriptionDuration.Lifetime;
            } else {
                if (!Intrinsics3.m34262b(licenseDuration, PlusState.l.b.f7240e) && !(licenseDuration instanceof PlusState.l.WithExpirationDate) && !(licenseDuration instanceof PlusState.l.WithNextBillingDate)) {
                    throw new NoWhenBranchMatchedException();
                }
                eventSubscriptionDuration = EventSubscriptionDuration.Other;
            }
        } else if (plusStateM40590e instanceof PlusState.PaidSubscription) {
            int i10 = b.f42248a[((PlusState.PaidSubscription) plusStateM40590e).getSubscriptionDuration().ordinal()];
            if (i10 == 1) {
                eventSubscriptionDuration = EventSubscriptionDuration.Monthly;
            } else {
                if (i10 != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                eventSubscriptionDuration = EventSubscriptionDuration.Annual;
            }
        } else if (plusStateM40590e instanceof PlusState.PastDueSubscription) {
            int i11 = b.f42248a[((PlusState.PastDueSubscription) plusStateM40590e).getSubscriptionDuration().ordinal()];
            if (i11 == 1) {
                eventSubscriptionDuration = EventSubscriptionDuration.Monthly;
            } else {
                if (i11 != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                eventSubscriptionDuration = EventSubscriptionDuration.Annual;
            }
        } else {
            if (!Intrinsics3.m34262b(plusStateM40590e, PlusState.d.f7213e) && !Intrinsics3.m34262b(plusStateM40590e, PlusState.a.f7200e) && !Intrinsics3.m34262b(plusStateM40590e, PlusState.t.f7274e) && !(plusStateM40590e instanceof PlusState.ExpiredTrial) && !(plusStateM40590e instanceof PlusState.BlockedTrial) && !(plusStateM40590e instanceof PlusState.Free) && !(plusStateM40590e instanceof PlusState.ExpiredLicense) && !(plusStateM40590e instanceof PlusState.BlockedLicense) && !(plusStateM40590e instanceof PlusState.CachedPaid) && !(plusStateM40590e instanceof PlusState.Trial) && !(plusStateM40590e instanceof PlusState.CachedTrial)) {
                throw new NoWhenBranchMatchedException();
            }
            eventSubscriptionDuration = EventSubscriptionDuration.Other;
        }
        eventPropertiesBundle.m6774k(eventSubscriptionDuration);
        if (Intrinsics3.m34262b(this.buildAuthenticity.mo39882a(), Boolean.FALSE)) {
            eventLicenseStatus = EventLicenseStatus.Mod;
        } else {
            PlusState plusStateM40590e2 = m40590e();
            if (Intrinsics3.m34262b(plusStateM40590e2, PlusState.t.f7274e) || (plusStateM40590e2 instanceof PlusState.BlockedLicense) || Intrinsics3.m34262b(plusStateM40590e2, PlusState.d.f7213e) || Intrinsics3.m34262b(plusStateM40590e2, PlusState.a.f7200e) || (plusStateM40590e2 instanceof PlusState.ExpiredLicense) || (plusStateM40590e2 instanceof PlusState.ExpiredTrial) || (plusStateM40590e2 instanceof PlusState.BlockedTrial) || (plusStateM40590e2 instanceof PlusState.Free)) {
                eventLicenseStatus = EventLicenseStatus.Free;
            } else if ((plusStateM40590e2 instanceof PlusState.CachedTrial) || (plusStateM40590e2 instanceof PlusState.Trial)) {
                eventLicenseStatus = EventLicenseStatus.Trial;
            } else {
                if (!(plusStateM40590e2 instanceof PlusState.PaidLicense) && !(plusStateM40590e2 instanceof PlusState.PaidSubscription) && !(plusStateM40590e2 instanceof PlusState.PastDueSubscription) && !(plusStateM40590e2 instanceof PlusState.CachedPaid)) {
                    throw new NoWhenBranchMatchedException();
                }
                eventLicenseStatus = EventLicenseStatus.Premium;
            }
        }
        eventPropertiesBundle.m6772i(eventLicenseStatus);
    }
}
