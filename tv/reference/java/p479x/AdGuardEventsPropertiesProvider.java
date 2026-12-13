package p479x;

import androidx.core.app.NotificationCompat;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import p064H0.PlusState;
import p064H0.PlusStateChanged;
import p111M2.EventLicenseStatus;
import p111M2.EventPropertiesBundle;
import p111M2.EventPropertiesRecalculationType;
import p111M2.EventSubscriptionDuration;
import p111M2.EventsPropertiesProvider;
import p111M2.EventsRetentionCohortCalculator;
import p376m6.NoWhenBranchMatchedException;
import p376m6.Unit;
import p402p2.Bus;
import p441t1.GeneralSettingsStorage;
import p441t1.PlusSettingsStorage;
import p444t4.BuildAuthenticity;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.FunctionReferenceImpl;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: x.b, reason: use source file name */
/* JADX INFO: compiled from: AdGuardEventsPropertiesProvider.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J#\u0010\u0016\u001a\u00020\u00142\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00140\u0012H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u001a\u001a\u00020\u00142\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0013\u0010\u001c\u001a\u00020\u0014*\u00020\fH\u0002¢\u0006\u0004\b\u001c\u0010\u001dR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u001eR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u001fR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010 R$\u0010#\u001a\u0010\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\"R\u0014\u0010'\u001a\u00020$8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b%\u0010&¨\u0006("}, m19802d2 = {"Lx/b;", "LM2/u;", "Lt4/c;", "buildAuthenticity", "Lt1/x;", "generalSettingsStorage", "Lt1/L;", "plusSettingsStorage", "Lp2/e;", "bus", "<init>", "(Lt4/c;Lt1/x;Lt1/L;Lp2/e;)V", "LM2/h;", "a", "()LM2/h;", "current", "b", "(LM2/h;)LM2/h;", "Lkotlin/Function1;", "LM2/i;", "Lm6/E;", "callback", "c", "(Lkotlin/jvm/functions/Function1;)V", "LH0/j;", NotificationCompat.CATEGORY_EVENT, "f", "(LH0/j;)V", "g", "(LM2/h;)V", "Lt4/c;", "Lt1/x;", "Lt1/L;", DateTokenConverter.CONVERTER_KEY, "Lkotlin/jvm/functions/Function1;", "recalculationCallback", "LH0/i;", "e", "()LH0/i;", "cachedPlusState", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class AdGuardEventsPropertiesProvider implements EventsPropertiesProvider {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final BuildAuthenticity buildAuthenticity;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final GeneralSettingsStorage generalSettingsStorage;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final PlusSettingsStorage plusSettingsStorage;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public Function1<? super EventPropertiesRecalculationType, Unit> recalculationCallback;

    /* JADX INFO: renamed from: x.b$a */
    /* JADX INFO: compiled from: AdGuardEventsPropertiesProvider.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public /* synthetic */ class a extends FunctionReferenceImpl implements Function1<PlusStateChanged, Unit> {
        public a(Object obj) {
            super(1, obj, AdGuardEventsPropertiesProvider.class, "onActualAccountStateEvent", "onActualAccountStateEvent(Lcom/adguard/android/management/plus/support/PlusStateChanged;)V", 0);
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(PlusStateChanged plusStateChanged) {
            m25702t(plusStateChanged);
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: t */
        public final void m25702t(PlusStateChanged p9) {
            Intrinsics.m19859f(p9, "p0");
            ((AdGuardEventsPropertiesProvider) this.receiver).m25700f(p9);
        }
    }

    /* JADX INFO: renamed from: x.b$b */
    /* JADX INFO: compiled from: AdGuardEventsPropertiesProvider.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f21329a;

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
            f21329a = iArr;
        }
    }

    public AdGuardEventsPropertiesProvider(BuildAuthenticity buildAuthenticity, GeneralSettingsStorage generalSettingsStorage, PlusSettingsStorage plusSettingsStorage, Bus bus) {
        Intrinsics.m19859f(buildAuthenticity, "buildAuthenticity");
        Intrinsics.m19859f(generalSettingsStorage, "generalSettingsStorage");
        Intrinsics.m19859f(plusSettingsStorage, "plusSettingsStorage");
        Intrinsics.m19859f(bus, "bus");
        this.buildAuthenticity = buildAuthenticity;
        this.generalSettingsStorage = generalSettingsStorage;
        this.plusSettingsStorage = plusSettingsStorage;
        bus.mo23021c(Reflection.m19809b(PlusStateChanged.class), false, false, true, new a(this));
    }

    @Override // p111M2.EventsPropertiesProvider
    /* JADX INFO: renamed from: a */
    public EventPropertiesBundle mo4069a() {
        EventPropertiesBundle eventPropertiesBundle = new EventPropertiesBundle(null, null, null, null, null, null, null, null, null, null, null, 2047, null);
        eventPropertiesBundle.m4022j(EventsRetentionCohortCalculator.f3359a.m4072a(this.generalSettingsStorage.mo24662b()));
        m25701g(eventPropertiesBundle);
        return eventPropertiesBundle;
    }

    @Override // p111M2.EventsPropertiesProvider
    /* JADX INFO: renamed from: b */
    public EventPropertiesBundle mo4070b(EventPropertiesBundle current) {
        Intrinsics.m19859f(current, "current");
        current.m4022j(EventsRetentionCohortCalculator.f3359a.m4072a(this.generalSettingsStorage.mo24662b()));
        m25701g(current);
        return current;
    }

    @Override // p111M2.EventsPropertiesProvider
    /* JADX INFO: renamed from: c */
    public void mo4071c(Function1<? super EventPropertiesRecalculationType, Unit> callback) {
        Intrinsics.m19859f(callback, "callback");
        this.recalculationCallback = callback;
    }

    /* JADX INFO: renamed from: e */
    public final PlusState m25699e() {
        PlusState plusStateMo24366b = this.plusSettingsStorage.mo24366b();
        return plusStateMo24366b == null ? PlusState.t.f1854e : plusStateMo24366b;
    }

    /* JADX INFO: renamed from: f */
    public final void m25700f(PlusStateChanged event) {
        Function1<? super EventPropertiesRecalculationType, Unit> function1 = this.recalculationCallback;
        if (function1 != null) {
            function1.invoke(EventPropertiesRecalculationType.Licensing);
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m25701g(EventPropertiesBundle eventPropertiesBundle) {
        EventSubscriptionDuration eventSubscriptionDuration;
        EventLicenseStatus eventLicenseStatus;
        PlusState plusStateM25699e = m25699e();
        if (plusStateM25699e instanceof PlusState.PaidLicense) {
            PlusState.l licenseDuration = ((PlusState.PaidLicense) plusStateM25699e).getLicenseDuration();
            if (Intrinsics.m19854a(licenseDuration, PlusState.l.a.f1818e)) {
                eventSubscriptionDuration = EventSubscriptionDuration.Lifetime;
            } else {
                if (!Intrinsics.m19854a(licenseDuration, PlusState.l.b.f1820e) && !(licenseDuration instanceof PlusState.l.WithExpirationDate) && !(licenseDuration instanceof PlusState.l.WithNextBillingDate)) {
                    throw new NoWhenBranchMatchedException();
                }
                eventSubscriptionDuration = EventSubscriptionDuration.Other;
            }
        } else if (plusStateM25699e instanceof PlusState.PaidSubscription) {
            int i9 = b.f21329a[((PlusState.PaidSubscription) plusStateM25699e).getSubscriptionDuration().ordinal()];
            if (i9 == 1) {
                eventSubscriptionDuration = EventSubscriptionDuration.Monthly;
            } else {
                if (i9 != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                eventSubscriptionDuration = EventSubscriptionDuration.Annual;
            }
        } else if (plusStateM25699e instanceof PlusState.PastDueSubscription) {
            int i10 = b.f21329a[((PlusState.PastDueSubscription) plusStateM25699e).getSubscriptionDuration().ordinal()];
            if (i10 == 1) {
                eventSubscriptionDuration = EventSubscriptionDuration.Monthly;
            } else {
                if (i10 != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                eventSubscriptionDuration = EventSubscriptionDuration.Annual;
            }
        } else {
            if (!Intrinsics.m19854a(plusStateM25699e, PlusState.d.f1793e) && !Intrinsics.m19854a(plusStateM25699e, PlusState.a.f1780e) && !Intrinsics.m19854a(plusStateM25699e, PlusState.t.f1854e) && !(plusStateM25699e instanceof PlusState.ExpiredTrial) && !(plusStateM25699e instanceof PlusState.BlockedTrial) && !(plusStateM25699e instanceof PlusState.Free) && !(plusStateM25699e instanceof PlusState.ExpiredLicense) && !(plusStateM25699e instanceof PlusState.BlockedLicense) && !(plusStateM25699e instanceof PlusState.CachedPaid) && !(plusStateM25699e instanceof PlusState.Trial) && !(plusStateM25699e instanceof PlusState.CachedTrial)) {
                throw new NoWhenBranchMatchedException();
            }
            eventSubscriptionDuration = EventSubscriptionDuration.Other;
        }
        eventPropertiesBundle.m4023k(eventSubscriptionDuration);
        if (Intrinsics.m19854a(this.buildAuthenticity.mo24706a(), Boolean.FALSE)) {
            eventLicenseStatus = EventLicenseStatus.Mod;
        } else {
            PlusState plusStateM25699e2 = m25699e();
            if (Intrinsics.m19854a(plusStateM25699e2, PlusState.t.f1854e) || (plusStateM25699e2 instanceof PlusState.BlockedLicense) || Intrinsics.m19854a(plusStateM25699e2, PlusState.d.f1793e) || Intrinsics.m19854a(plusStateM25699e2, PlusState.a.f1780e) || (plusStateM25699e2 instanceof PlusState.ExpiredLicense) || (plusStateM25699e2 instanceof PlusState.ExpiredTrial) || (plusStateM25699e2 instanceof PlusState.BlockedTrial) || (plusStateM25699e2 instanceof PlusState.Free)) {
                eventLicenseStatus = EventLicenseStatus.Free;
            } else if ((plusStateM25699e2 instanceof PlusState.CachedTrial) || (plusStateM25699e2 instanceof PlusState.Trial)) {
                eventLicenseStatus = EventLicenseStatus.Trial;
            } else {
                if (!(plusStateM25699e2 instanceof PlusState.PaidLicense) && !(plusStateM25699e2 instanceof PlusState.PaidSubscription) && !(plusStateM25699e2 instanceof PlusState.PastDueSubscription) && !(plusStateM25699e2 instanceof PlusState.CachedPaid)) {
                    throw new NoWhenBranchMatchedException();
                }
                eventLicenseStatus = EventLicenseStatus.Premium;
            }
        }
        eventPropertiesBundle.m4021i(eventLicenseStatus);
    }
}
