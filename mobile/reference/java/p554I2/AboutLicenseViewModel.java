package p554I2;

import androidx.core.app.NotificationCompat;
import androidx.p562lifecycle.MutableLiveData;
import ch.qos.logback.core.joran.action.Action;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.util.ArrayList;
import java.util.Date;
import kotlin.Logger2;
import kotlin.LoggerFactory;
import p032D1.Links;
import p094J3.EventsManager;
import p101K0.PlusManager;
import p111L0.ExtTrialInfo;
import p121M0.PlusStateExtensions;
import p126M5.TelemetryViewModel;
import p131N0.CheckLicenseActivationState;
import p131N0.LicenseActivationAssistant;
import p131N0.LicenseActivationState;
import p131N0.PlusState;
import p131N0.PlusStateChanged;
import p262a1.SettingsManager;
import p323e7.NoWhenBranchMatchedException;
import p323e7.Unit;
import p337g.PlusStateExtensions2;
import p343g5.RealTimeLiveData;
import p407m3.Bus;
import p407m3.SerialWorkExecutor;
import p407m3.Threading;
import p440p3.Subscription2;
import p488t7.InterfaceC10177a;
import p516w2.ActivationStrategy;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.FunctionReferenceImpl;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: I2.b, reason: use source file name */
/* JADX INFO: compiled from: AboutLicenseViewModel.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000¢\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \"2\u00020\u0001:\u00028:B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0014¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u00102\b\b\u0002\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\r\u0010\u0017\u001a\u00020\u0010¢\u0006\u0004\b\u0017\u0010\u0012J\r\u0010\u0018\u001a\u00020\u0010¢\u0006\u0004\b\u0018\u0010\u0012J\r\u0010\u0019\u001a\u00020\u0010¢\u0006\u0004\b\u0019\u0010\u0012J\u0015\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001d\u0010\u001eJ\u0015\u0010\"\u001a\u00020!2\u0006\u0010 \u001a\u00020\u001f¢\u0006\u0004\b\"\u0010#J\u0017\u0010&\u001a\u00020\u00102\u0006\u0010%\u001a\u00020$H\u0002¢\u0006\u0004\b&\u0010'J\u0017\u0010)\u001a\u00020\u00102\u0006\u0010%\u001a\u00020(H\u0002¢\u0006\u0004\b)\u0010*J\u001f\u0010.\u001a\u00020\u00132\u0006\u0010,\u001a\u00020+2\u0006\u0010-\u001a\u00020+H\u0002¢\u0006\u0004\b.\u0010/J\u0013\u00100\u001a\u00020\u001a*\u00020\u001cH\u0002¢\u0006\u0004\b0\u00101J\u0019\u00104\u001a\u0002032\b\u00102\u001a\u0004\u0018\u00010+H\u0002¢\u0006\u0004\b4\u00105R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00107R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u00109R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u0010;R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010=R\u001d\u0010C\u001a\b\u0012\u0004\u0012\u0002030>8\u0006¢\u0006\f\n\u0004\b?\u0010@\u001a\u0004\bA\u0010BR\u001d\u0010I\u001a\b\u0012\u0004\u0012\u00020\u00100D8\u0006¢\u0006\f\n\u0004\bE\u0010F\u001a\u0004\bG\u0010HR\u0014\u0010M\u001a\u00020J8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bK\u0010LR$\u0010S\u001a\u0012\u0012\u0004\u0012\u00020O0Nj\b\u0012\u0004\u0012\u00020O`P8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bQ\u0010RR\u0016\u0010U\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010T¨\u0006V"}, m34209d2 = {"LI2/b;", "LM5/a;", "LD1/h;", "links", "La1/a;", "settingsManager", "LK0/a;", "plusManager", "Lm3/e;", "bus", "LJ3/t;", "eventsManager", "Lm3/N;", "threading", "<init>", "(LD1/h;La1/a;LK0/a;Lm3/e;LJ3/t;Lm3/N;)V", "Le7/E;", "onCleared", "()V", "", "resetCache", "s", "(Z)V", "v", "u", "t", "", Action.KEY_ATTRIBUTE, "LN0/f;", "j", "(Ljava/lang/String;)LN0/f;", "Lw2/b;", "strategy", "LN0/c;", "k", "(Lw2/b;)LN0/c;", "LK0/a$c;", NotificationCompat.CATEGORY_EVENT, "q", "(LK0/a$c;)V", "LN0/l;", "r", "(LN0/l;)V", "LN0/k;", "old", "new", "o", "(LN0/k;LN0/k;)Z", "p", "(LN0/f;)Ljava/lang/String;", "state", "LI2/b$d;", "n", "(LN0/k;)LI2/b$d;", "b", "LD1/h;", "c", "La1/a;", DateTokenConverter.CONVERTER_KEY, "LK0/a;", "e", "Lm3/e;", "Landroidx/lifecycle/MutableLiveData;", "f", "Landroidx/lifecycle/MutableLiveData;", "l", "()Landroidx/lifecycle/MutableLiveData;", "configurationLiveData", "Lg5/l;", "g", "Lg5/l;", "m", "()Lg5/l;", "reactivationLiveData", "Lm3/L;", "h", "Lm3/L;", "singleThread", "Ljava/util/ArrayList;", "Lp3/a;", "Lkotlin/collections/ArrayList;", IntegerTokenConverter.CONVERTER_KEY, "Ljava/util/ArrayList;", "subscriptions", "Z", "needShowCheckLicenseDialog", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class AboutLicenseViewModel extends TelemetryViewModel {

    /* JADX INFO: renamed from: l */
    public static final Logger2 f4308l = LoggerFactory.f756a.m1215b(Reflection.m34216b(AboutLicenseViewModel.class));

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Links links;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final SettingsManager settingsManager;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final PlusManager plusManager;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final Bus bus;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final MutableLiveData<d> configurationLiveData;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final RealTimeLiveData<Unit> reactivationLiveData;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public final SerialWorkExecutor singleThread;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final ArrayList<Subscription2> subscriptions;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public boolean needShowCheckLicenseDialog;

    /* JADX INFO: renamed from: I2.b$a */
    /* JADX INFO: compiled from: AboutLicenseViewModel.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class a extends FunctionReferenceImpl implements Function1<PlusStateChanged, Unit> {
        public a(Object obj) {
            super(1, obj, AboutLicenseViewModel.class, "onPlusStateChanged", "onPlusStateChanged(Lcom/adguard/android/management/plus/support/PlusStateChanged;)V", 0);
        }

        /* JADX INFO: renamed from: b */
        public final void m5418b(PlusStateChanged p10) {
            Intrinsics3.m34267g(p10, "p0");
            ((AboutLicenseViewModel) this.receiver).m5413r(p10);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(PlusStateChanged plusStateChanged) {
            m5418b(plusStateChanged);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: I2.b$b */
    /* JADX INFO: compiled from: AboutLicenseViewModel.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class b extends FunctionReferenceImpl implements Function1<PlusManager.c, Unit> {
        public b(Object obj) {
            super(1, obj, AboutLicenseViewModel.class, "onFailedResetLicenseEvent", "onFailedResetLicenseEvent(Lcom/adguard/android/management/plus/PlusManager$FailedResetLicenseEvent;)V", 0);
        }

        /* JADX INFO: renamed from: b */
        public final void m5419b(PlusManager.c p10) {
            Intrinsics3.m34267g(p10, "p0");
            ((AboutLicenseViewModel) this.receiver).m5412q(p10);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(PlusManager.c cVar) {
            m5419b(cVar);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: I2.b$d */
    /* JADX INFO: compiled from: AboutLicenseViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0005\u0002\u0003\u0004\u0005\u0006\u0082\u0001\u0005\u0007\b\t\n\u000b¨\u0006\f"}, m34209d2 = {"LI2/b$d;", "", "a", "b", "c", DateTokenConverter.CONVERTER_KEY, "e", "LI2/b$d$a;", "LI2/b$d$b;", "LI2/b$d$c;", "LI2/b$d$d;", "LI2/b$d$e;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public interface d {

        /* JADX INFO: renamed from: I2.b$d$a */
        /* JADX INFO: compiled from: AboutLicenseViewModel.kt */
        @Metadata(m34208d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m34209d2 = {"LI2/b$d$a;", "LI2/b$d;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final /* data */ class a implements d {

            /* JADX INFO: renamed from: a */
            public static final a f4318a = new a();

            public boolean equals(Object other) {
                return this == other || (other instanceof a);
            }

            public int hashCode() {
                return -740287184;
            }

            public String toString() {
                return "DialogCheckInProgress";
            }
        }

        /* JADX INFO: renamed from: I2.b$d$b */
        /* JADX INFO: compiled from: AboutLicenseViewModel.kt */
        @Metadata(m34208d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m34209d2 = {"LI2/b$d$b;", "LI2/b$d;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final /* data */ class b implements d {

            /* JADX INFO: renamed from: a */
            public static final b f4319a = new b();

            public boolean equals(Object other) {
                return this == other || (other instanceof b);
            }

            public int hashCode() {
                return 1673418641;
            }

            public String toString() {
                return "FailedResetLicense";
            }
        }

        /* JADX INFO: renamed from: I2.b$d$c */
        /* JADX INFO: compiled from: AboutLicenseViewModel.kt */
        @Metadata(m34208d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m34209d2 = {"LI2/b$d$c;", "LI2/b$d;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final /* data */ class c implements d {

            /* JADX INFO: renamed from: a */
            public static final c f4320a = new c();

            public boolean equals(Object other) {
                return this == other || (other instanceof c);
            }

            public int hashCode() {
                return 1967104430;
            }

            public String toString() {
                return "SnackCheckInProgress";
            }
        }

        /* JADX INFO: renamed from: I2.b$d$d, reason: collision with other inner class name */
        /* JADX INFO: compiled from: AboutLicenseViewModel.kt */
        @Metadata(m34208d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\r\u0002\u0003\u0004\u0005\u0006\u0007\b\t\n\u000b\f\r\u000e\u0082\u0001\n\u000f\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0018¨\u0006\u0019"}, m34209d2 = {"LI2/b$d$d;", "LI2/b$d;", "a", "b", "c", DateTokenConverter.CONVERTER_KEY, "e", "f", "g", "h", IntegerTokenConverter.CONVERTER_KEY, "j", "k", "l", "m", "LI2/b$d$d$a;", "LI2/b$d$d$b;", "LI2/b$d$d$c;", "LI2/b$d$d$e;", "LI2/b$d$d$f;", "LI2/b$d$d$g;", "LI2/b$d$d$i;", "LI2/b$d$d$j;", "LI2/b$d$d$k;", "LI2/b$d$d$l;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public interface InterfaceC10918d extends d {

            /* JADX INFO: renamed from: I2.b$d$d$a */
            /* JADX INFO: compiled from: AboutLicenseViewModel.kt */
            @Metadata(m34208d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0015\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003BI\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\u0006\u0012\u0006\u0010\f\u001a\u00020\u0006\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001a\u0010\t\u001a\u00020\b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u0016\u0010\u001cR\u001a\u0010\n\u001a\u00020\b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001d\u0010\u001b\u001a\u0004\b\u001d\u0010\u001cR\u0017\u0010\u000b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u0017\u001a\u0004\b\u001e\u0010\u0019R\u0017\u0010\f\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0017\u001a\u0004\b\u001f\u0010\u0019R\u001a\u0010\u000e\u001a\u00020\r8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0014\u0010 \u001a\u0004\b\u001a\u0010!R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001f\u0010\u0017\u001a\u0004\b\u0012\u0010\u0019¨\u0006\""}, m34209d2 = {"LI2/b$d$d$a;", "LI2/b$d$d;", "LI2/b$d$d$d;", "LI2/b$d$d$h;", "LN0/k$m;", "licenseType", "", "licenseKey", "", "licenseDeviceCount", "licenseMaxDeviceCount", "accountUrl", "renewUrl", "LN0/k$l;", "licenseDuration", "licenseKeyOwner", "<init>", "(LN0/k$m;Ljava/lang/String;IILjava/lang/String;Ljava/lang/String;LN0/k$l;Ljava/lang/String;)V", "a", "LN0/k$m;", "g", "()LN0/k$m;", "b", "Ljava/lang/String;", "f", "()Ljava/lang/String;", "c", "I", "()Ljava/lang/Integer;", DateTokenConverter.CONVERTER_KEY, "e", "h", "LN0/k$l;", "()LN0/k$l;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
            public static final class a implements InterfaceC10918d, InterfaceC10919d, h {

                /* JADX INFO: renamed from: a, reason: from kotlin metadata */
                public final PlusState.m licenseType;

                /* JADX INFO: renamed from: b, reason: from kotlin metadata */
                public final String licenseKey;

                /* JADX INFO: renamed from: c, reason: from kotlin metadata */
                public final int licenseDeviceCount;

                /* JADX INFO: renamed from: d, reason: from kotlin metadata */
                public final int licenseMaxDeviceCount;

                /* JADX INFO: renamed from: e, reason: from kotlin metadata */
                public final String accountUrl;

                /* JADX INFO: renamed from: f, reason: from kotlin metadata */
                public final String renewUrl;

                /* JADX INFO: renamed from: g, reason: from kotlin metadata */
                public final PlusState.l licenseDuration;

                /* JADX INFO: renamed from: h, reason: from kotlin metadata */
                public final String licenseKeyOwner;

                public a(PlusState.m licenseType, String licenseKey, int i10, int i11, String accountUrl, String renewUrl, PlusState.l licenseDuration, String str) {
                    Intrinsics3.m34267g(licenseType, "licenseType");
                    Intrinsics3.m34267g(licenseKey, "licenseKey");
                    Intrinsics3.m34267g(accountUrl, "accountUrl");
                    Intrinsics3.m34267g(renewUrl, "renewUrl");
                    Intrinsics3.m34267g(licenseDuration, "licenseDuration");
                    this.licenseType = licenseType;
                    this.licenseKey = licenseKey;
                    this.licenseDeviceCount = i10;
                    this.licenseMaxDeviceCount = i11;
                    this.accountUrl = accountUrl;
                    this.renewUrl = renewUrl;
                    this.licenseDuration = licenseDuration;
                    this.licenseKeyOwner = str;
                }

                @Override // p554I2.AboutLicenseViewModel.d.InterfaceC10918d.h
                /* JADX INFO: renamed from: a, reason: from getter */
                public String getLicenseKeyOwner() {
                    return this.licenseKeyOwner;
                }

                @Override // p554I2.AboutLicenseViewModel.d.InterfaceC10918d.h
                /* JADX INFO: renamed from: b */
                public Integer getLicenseDeviceCount() {
                    return Integer.valueOf(this.licenseDeviceCount);
                }

                @Override // p554I2.AboutLicenseViewModel.d.InterfaceC10918d.InterfaceC10919d
                /* JADX INFO: renamed from: c, reason: from getter */
                public PlusState.l getLicenseDuration() {
                    return this.licenseDuration;
                }

                @Override // p554I2.AboutLicenseViewModel.d.InterfaceC10918d.h
                /* JADX INFO: renamed from: d */
                public Integer getLicenseMaxDeviceCount() {
                    return Integer.valueOf(this.licenseMaxDeviceCount);
                }

                /* JADX INFO: renamed from: e, reason: from getter */
                public final String getAccountUrl() {
                    return this.accountUrl;
                }

                /* JADX INFO: renamed from: f, reason: from getter */
                public final String getLicenseKey() {
                    return this.licenseKey;
                }

                /* JADX INFO: renamed from: g, reason: from getter */
                public final PlusState.m getLicenseType() {
                    return this.licenseType;
                }

                /* JADX INFO: renamed from: h, reason: from getter */
                public final String getRenewUrl() {
                    return this.renewUrl;
                }
            }

            /* JADX INFO: renamed from: I2.b$d$d$b */
            /* JADX INFO: compiled from: AboutLicenseViewModel.kt */
            @Metadata(m34208d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0015\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003Ba\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\b\u001a\u00020\u0004\u0012\u0006\u0010\t\u001a\u00020\u0004\u0012\u0006\u0010\n\u001a\u00020\u0004\u0012\u0006\u0010\u000b\u001a\u00020\u0004\u0012\u0006\u0010\f\u001a\u00020\u0004\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0011\u0010\u0012R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0014\u001a\u0004\b\u001b\u0010\u0016R\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0014\u001a\u0004\b\u001d\u0010\u0016R\u0017\u0010\n\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u0014\u001a\u0004\b\u001e\u0010\u0016R\u0017\u0010\u000b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u0014\u001a\u0004\b\u001f\u0010\u0016R\u0017\u0010\f\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b \u0010\u0014\u001a\u0004\b \u0010\u0016R\u001c\u0010\r\u001a\u0004\u0018\u00010\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u0014\u001a\u0004\b\u0013\u0010\u0016R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0015\u0010!\u001a\u0004\b\u0017\u0010\"R\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u000e8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001f\u0010!\u001a\u0004\b\u001c\u0010\"¨\u0006#"}, m34209d2 = {"LI2/b$d$d$b;", "LI2/b$d$d;", "LI2/b$d$d$h;", "LI2/b$d$d$m;", "", "licenseKey", "Ljava/util/Date;", "expirationDate", "buyLicenseUrl", "accountUrl", "activateLicenseUrl", "licenseUrl", "adBlockerUrl", "licenseKeyOwner", "", "licenseDeviceCount", "licenseMaxDeviceCount", "<init>", "(Ljava/lang/String;Ljava/util/Date;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;)V", "a", "Ljava/lang/String;", IntegerTokenConverter.CONVERTER_KEY, "()Ljava/lang/String;", "b", "Ljava/util/Date;", "c", "()Ljava/util/Date;", "h", DateTokenConverter.CONVERTER_KEY, "e", "f", "j", "g", "Ljava/lang/Integer;", "()Ljava/lang/Integer;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
            public static final class b implements InterfaceC10918d, h, m {

                /* JADX INFO: renamed from: a, reason: from kotlin metadata */
                public final String licenseKey;

                /* JADX INFO: renamed from: b, reason: from kotlin metadata */
                public final Date expirationDate;

                /* JADX INFO: renamed from: c, reason: from kotlin metadata */
                public final String buyLicenseUrl;

                /* JADX INFO: renamed from: d, reason: from kotlin metadata */
                public final String accountUrl;

                /* JADX INFO: renamed from: e, reason: from kotlin metadata */
                public final String activateLicenseUrl;

                /* JADX INFO: renamed from: f, reason: from kotlin metadata */
                public final String licenseUrl;

                /* JADX INFO: renamed from: g, reason: from kotlin metadata */
                public final String adBlockerUrl;

                /* JADX INFO: renamed from: h, reason: from kotlin metadata */
                public final String licenseKeyOwner;

                /* JADX INFO: renamed from: i, reason: from kotlin metadata */
                public final Integer licenseDeviceCount;

                /* JADX INFO: renamed from: j, reason: from kotlin metadata */
                public final Integer licenseMaxDeviceCount;

                public b(String str, Date date, String buyLicenseUrl, String accountUrl, String activateLicenseUrl, String licenseUrl, String adBlockerUrl, String str2, Integer num, Integer num2) {
                    Intrinsics3.m34267g(buyLicenseUrl, "buyLicenseUrl");
                    Intrinsics3.m34267g(accountUrl, "accountUrl");
                    Intrinsics3.m34267g(activateLicenseUrl, "activateLicenseUrl");
                    Intrinsics3.m34267g(licenseUrl, "licenseUrl");
                    Intrinsics3.m34267g(adBlockerUrl, "adBlockerUrl");
                    this.licenseKey = str;
                    this.expirationDate = date;
                    this.buyLicenseUrl = buyLicenseUrl;
                    this.accountUrl = accountUrl;
                    this.activateLicenseUrl = activateLicenseUrl;
                    this.licenseUrl = licenseUrl;
                    this.adBlockerUrl = adBlockerUrl;
                    this.licenseKeyOwner = str2;
                    this.licenseDeviceCount = num;
                    this.licenseMaxDeviceCount = num2;
                }

                @Override // p554I2.AboutLicenseViewModel.d.InterfaceC10918d.h
                /* JADX INFO: renamed from: a, reason: from getter */
                public String getLicenseKeyOwner() {
                    return this.licenseKeyOwner;
                }

                @Override // p554I2.AboutLicenseViewModel.d.InterfaceC10918d.h
                /* JADX INFO: renamed from: b, reason: from getter */
                public Integer getLicenseDeviceCount() {
                    return this.licenseDeviceCount;
                }

                @Override // p554I2.AboutLicenseViewModel.d.InterfaceC10918d.m
                /* JADX INFO: renamed from: c, reason: from getter */
                public Date getExpirationDate() {
                    return this.expirationDate;
                }

                @Override // p554I2.AboutLicenseViewModel.d.InterfaceC10918d.h
                /* JADX INFO: renamed from: d, reason: from getter */
                public Integer getLicenseMaxDeviceCount() {
                    return this.licenseMaxDeviceCount;
                }

                /* JADX INFO: renamed from: e, reason: from getter */
                public final String getAccountUrl() {
                    return this.accountUrl;
                }

                /* JADX INFO: renamed from: f, reason: from getter */
                public final String getActivateLicenseUrl() {
                    return this.activateLicenseUrl;
                }

                /* JADX INFO: renamed from: g, reason: from getter */
                public final String getAdBlockerUrl() {
                    return this.adBlockerUrl;
                }

                /* JADX INFO: renamed from: h, reason: from getter */
                public final String getBuyLicenseUrl() {
                    return this.buyLicenseUrl;
                }

                /* JADX INFO: renamed from: i, reason: from getter */
                public final String getLicenseKey() {
                    return this.licenseKey;
                }

                /* JADX INFO: renamed from: j, reason: from getter */
                public final String getLicenseUrl() {
                    return this.licenseUrl;
                }
            }

            /* JADX INFO: renamed from: I2.b$d$d$c */
            /* JADX INFO: compiled from: AboutLicenseViewModel.kt */
            @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\t\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\b\u001a\u0004\b\u0007\u0010\n¨\u0006\u000b"}, m34209d2 = {"LI2/b$d$d$c;", "LI2/b$d$d;", "", "licenseKey", "accountUrl", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "a", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
            public static final class c implements InterfaceC10918d {

                /* JADX INFO: renamed from: a, reason: from kotlin metadata */
                public final String licenseKey;

                /* JADX INFO: renamed from: b, reason: from kotlin metadata */
                public final String accountUrl;

                public c(String licenseKey, String accountUrl) {
                    Intrinsics3.m34267g(licenseKey, "licenseKey");
                    Intrinsics3.m34267g(accountUrl, "accountUrl");
                    this.licenseKey = licenseKey;
                    this.accountUrl = accountUrl;
                }

                /* JADX INFO: renamed from: a, reason: from getter */
                public final String getAccountUrl() {
                    return this.accountUrl;
                }

                /* JADX INFO: renamed from: b, reason: from getter */
                public final String getLicenseKey() {
                    return this.licenseKey;
                }
            }

            /* JADX INFO: renamed from: I2.b$d$d$d, reason: collision with other inner class name */
            /* JADX INFO: compiled from: AboutLicenseViewModel.kt */
            @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001R\u0014\u0010\u0005\u001a\u00020\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004¨\u0006\u0006"}, m34209d2 = {"LI2/b$d$d$d;", "", "LN0/k$l;", "c", "()LN0/k$l;", "licenseDuration", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
            public interface InterfaceC10919d {
                /* JADX INFO: renamed from: c */
                PlusState.l getLicenseDuration();
            }

            /* JADX INFO: renamed from: I2.b$d$d$e */
            /* JADX INFO: compiled from: AboutLicenseViewModel.kt */
            @Metadata(m34208d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0016\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003BS\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\f\u001a\u00020\u0007\u0012\u0006\u0010\r\u001a\u00020\u0007\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0006\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0014\u001a\u0004\b\u0017\u0010\u0016R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u0019\u001a\u0004\b \u0010\u001bR\u0017\u0010\f\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b \u0010\u0019\u001a\u0004\b\u001f\u0010\u001bR\u0017\u0010\r\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0019\u001a\u0004\b!\u0010\u001bR\u001a\u0010\u000f\u001a\u00020\u000e8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001d\u0010\"\u001a\u0004\b\u0018\u0010#R\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u00078\u0016X\u0096\u0004¢\u0006\f\n\u0004\b!\u0010\u0019\u001a\u0004\b\u0013\u0010\u001b¨\u0006$"}, m34209d2 = {"LI2/b$d$d$e;", "LI2/b$d$d;", "LI2/b$d$d$d;", "LI2/b$d$d$h;", "", "licenseDeviceCount", "licenseMaxDeviceCount", "", "licenseKey", "LN0/k$m;", "licenseType", "bindLicenseUrl", "accountUrl", "renewUrl", "LN0/k$l;", "licenseDuration", "licenseKeyOwner", "<init>", "(IILjava/lang/String;LN0/k$m;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LN0/k$l;Ljava/lang/String;)V", "a", "I", "b", "()Ljava/lang/Integer;", DateTokenConverter.CONVERTER_KEY, "c", "Ljava/lang/String;", "g", "()Ljava/lang/String;", "LN0/k$m;", "h", "()LN0/k$m;", "e", "f", IntegerTokenConverter.CONVERTER_KEY, "LN0/k$l;", "()LN0/k$l;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
            public static final class e implements InterfaceC10918d, InterfaceC10919d, h {

                /* JADX INFO: renamed from: a, reason: from kotlin metadata */
                public final int licenseDeviceCount;

                /* JADX INFO: renamed from: b, reason: from kotlin metadata */
                public final int licenseMaxDeviceCount;

                /* JADX INFO: renamed from: c, reason: from kotlin metadata */
                public final String licenseKey;

                /* JADX INFO: renamed from: d, reason: from kotlin metadata */
                public final PlusState.m licenseType;

                /* JADX INFO: renamed from: e, reason: from kotlin metadata */
                public final String bindLicenseUrl;

                /* JADX INFO: renamed from: f, reason: from kotlin metadata */
                public final String accountUrl;

                /* JADX INFO: renamed from: g, reason: from kotlin metadata */
                public final String renewUrl;

                /* JADX INFO: renamed from: h, reason: from kotlin metadata */
                public final PlusState.l licenseDuration;

                /* JADX INFO: renamed from: i, reason: from kotlin metadata */
                public final String licenseKeyOwner;

                public e(int i10, int i11, String licenseKey, PlusState.m licenseType, String str, String accountUrl, String renewUrl, PlusState.l licenseDuration, String str2) {
                    Intrinsics3.m34267g(licenseKey, "licenseKey");
                    Intrinsics3.m34267g(licenseType, "licenseType");
                    Intrinsics3.m34267g(accountUrl, "accountUrl");
                    Intrinsics3.m34267g(renewUrl, "renewUrl");
                    Intrinsics3.m34267g(licenseDuration, "licenseDuration");
                    this.licenseDeviceCount = i10;
                    this.licenseMaxDeviceCount = i11;
                    this.licenseKey = licenseKey;
                    this.licenseType = licenseType;
                    this.bindLicenseUrl = str;
                    this.accountUrl = accountUrl;
                    this.renewUrl = renewUrl;
                    this.licenseDuration = licenseDuration;
                    this.licenseKeyOwner = str2;
                }

                @Override // p554I2.AboutLicenseViewModel.d.InterfaceC10918d.h
                /* JADX INFO: renamed from: a, reason: from getter */
                public String getLicenseKeyOwner() {
                    return this.licenseKeyOwner;
                }

                @Override // p554I2.AboutLicenseViewModel.d.InterfaceC10918d.h
                /* JADX INFO: renamed from: b */
                public Integer getLicenseDeviceCount() {
                    return Integer.valueOf(this.licenseDeviceCount);
                }

                @Override // p554I2.AboutLicenseViewModel.d.InterfaceC10918d.InterfaceC10919d
                /* JADX INFO: renamed from: c, reason: from getter */
                public PlusState.l getLicenseDuration() {
                    return this.licenseDuration;
                }

                @Override // p554I2.AboutLicenseViewModel.d.InterfaceC10918d.h
                /* JADX INFO: renamed from: d */
                public Integer getLicenseMaxDeviceCount() {
                    return Integer.valueOf(this.licenseMaxDeviceCount);
                }

                /* JADX INFO: renamed from: e, reason: from getter */
                public final String getAccountUrl() {
                    return this.accountUrl;
                }

                /* JADX INFO: renamed from: f, reason: from getter */
                public final String getBindLicenseUrl() {
                    return this.bindLicenseUrl;
                }

                /* JADX INFO: renamed from: g, reason: from getter */
                public final String getLicenseKey() {
                    return this.licenseKey;
                }

                /* JADX INFO: renamed from: h, reason: from getter */
                public final PlusState.m getLicenseType() {
                    return this.licenseType;
                }

                /* JADX INFO: renamed from: i, reason: from getter */
                public final String getRenewUrl() {
                    return this.renewUrl;
                }
            }

            /* JADX INFO: renamed from: I2.b$d$d$f */
            /* JADX INFO: compiled from: AboutLicenseViewModel.kt */
            @Metadata(m34208d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0015\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003Ba\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\b\u001a\u00020\u0004\u0012\u0006\u0010\t\u001a\u00020\u0004\u0012\u0006\u0010\n\u001a\u00020\u0004\u0012\u0006\u0010\u000b\u001a\u00020\u0004\u0012\u0006\u0010\f\u001a\u00020\u0004\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0011\u0010\u0012R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0014\u001a\u0004\b\u001b\u0010\u0016R\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0014\u001a\u0004\b\u001d\u0010\u0016R\u0017\u0010\n\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u0014\u001a\u0004\b\u001e\u0010\u0016R\u0017\u0010\u000b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u0014\u001a\u0004\b\u001f\u0010\u0016R\u0017\u0010\f\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b \u0010\u0014\u001a\u0004\b \u0010\u0016R\u001c\u0010\r\u001a\u0004\u0018\u00010\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u0014\u001a\u0004\b\u0013\u0010\u0016R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0015\u0010!\u001a\u0004\b\u0017\u0010\"R\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u000e8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001f\u0010!\u001a\u0004\b\u001c\u0010\"¨\u0006#"}, m34209d2 = {"LI2/b$d$d$f;", "LI2/b$d$d;", "LI2/b$d$d$h;", "LI2/b$d$d$m;", "", "licenseKey", "Ljava/util/Date;", "expirationDate", "buyLicenseUrl", "accountUrl", "activateLicenseUrl", "licenseUrl", "adBlockerUrl", "licenseKeyOwner", "", "licenseDeviceCount", "licenseMaxDeviceCount", "<init>", "(Ljava/lang/String;Ljava/util/Date;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;)V", "a", "Ljava/lang/String;", IntegerTokenConverter.CONVERTER_KEY, "()Ljava/lang/String;", "b", "Ljava/util/Date;", "c", "()Ljava/util/Date;", "h", DateTokenConverter.CONVERTER_KEY, "e", "f", "j", "g", "Ljava/lang/Integer;", "()Ljava/lang/Integer;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
            public static final class f implements InterfaceC10918d, h, m {

                /* JADX INFO: renamed from: a, reason: from kotlin metadata */
                public final String licenseKey;

                /* JADX INFO: renamed from: b, reason: from kotlin metadata */
                public final Date expirationDate;

                /* JADX INFO: renamed from: c, reason: from kotlin metadata */
                public final String buyLicenseUrl;

                /* JADX INFO: renamed from: d, reason: from kotlin metadata */
                public final String accountUrl;

                /* JADX INFO: renamed from: e, reason: from kotlin metadata */
                public final String activateLicenseUrl;

                /* JADX INFO: renamed from: f, reason: from kotlin metadata */
                public final String licenseUrl;

                /* JADX INFO: renamed from: g, reason: from kotlin metadata */
                public final String adBlockerUrl;

                /* JADX INFO: renamed from: h, reason: from kotlin metadata */
                public final String licenseKeyOwner;

                /* JADX INFO: renamed from: i, reason: from kotlin metadata */
                public final Integer licenseDeviceCount;

                /* JADX INFO: renamed from: j, reason: from kotlin metadata */
                public final Integer licenseMaxDeviceCount;

                public f(String str, Date date, String buyLicenseUrl, String accountUrl, String activateLicenseUrl, String licenseUrl, String adBlockerUrl, String str2, Integer num, Integer num2) {
                    Intrinsics3.m34267g(buyLicenseUrl, "buyLicenseUrl");
                    Intrinsics3.m34267g(accountUrl, "accountUrl");
                    Intrinsics3.m34267g(activateLicenseUrl, "activateLicenseUrl");
                    Intrinsics3.m34267g(licenseUrl, "licenseUrl");
                    Intrinsics3.m34267g(adBlockerUrl, "adBlockerUrl");
                    this.licenseKey = str;
                    this.expirationDate = date;
                    this.buyLicenseUrl = buyLicenseUrl;
                    this.accountUrl = accountUrl;
                    this.activateLicenseUrl = activateLicenseUrl;
                    this.licenseUrl = licenseUrl;
                    this.adBlockerUrl = adBlockerUrl;
                    this.licenseKeyOwner = str2;
                    this.licenseDeviceCount = num;
                    this.licenseMaxDeviceCount = num2;
                }

                @Override // p554I2.AboutLicenseViewModel.d.InterfaceC10918d.h
                /* JADX INFO: renamed from: a, reason: from getter */
                public String getLicenseKeyOwner() {
                    return this.licenseKeyOwner;
                }

                @Override // p554I2.AboutLicenseViewModel.d.InterfaceC10918d.h
                /* JADX INFO: renamed from: b, reason: from getter */
                public Integer getLicenseDeviceCount() {
                    return this.licenseDeviceCount;
                }

                @Override // p554I2.AboutLicenseViewModel.d.InterfaceC10918d.m
                /* JADX INFO: renamed from: c, reason: from getter */
                public Date getExpirationDate() {
                    return this.expirationDate;
                }

                @Override // p554I2.AboutLicenseViewModel.d.InterfaceC10918d.h
                /* JADX INFO: renamed from: d, reason: from getter */
                public Integer getLicenseMaxDeviceCount() {
                    return this.licenseMaxDeviceCount;
                }

                /* JADX INFO: renamed from: e, reason: from getter */
                public final String getAccountUrl() {
                    return this.accountUrl;
                }

                /* JADX INFO: renamed from: f, reason: from getter */
                public final String getActivateLicenseUrl() {
                    return this.activateLicenseUrl;
                }

                /* JADX INFO: renamed from: g, reason: from getter */
                public final String getAdBlockerUrl() {
                    return this.adBlockerUrl;
                }

                /* JADX INFO: renamed from: h, reason: from getter */
                public final String getBuyLicenseUrl() {
                    return this.buyLicenseUrl;
                }

                /* JADX INFO: renamed from: i, reason: from getter */
                public final String getLicenseKey() {
                    return this.licenseKey;
                }

                /* JADX INFO: renamed from: j, reason: from getter */
                public final String getLicenseUrl() {
                    return this.licenseUrl;
                }
            }

            /* JADX INFO: renamed from: I2.b$d$d$g */
            /* JADX INFO: compiled from: AboutLicenseViewModel.kt */
            @Metadata(m34208d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000f\u0018\u00002\u00020\u0001BA\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u000e\u001a\u0004\b\r\u0010\u0010R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u000e\u001a\u0004\b\u0011\u0010\u0010R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u000e\u001a\u0004\b\u0012\u0010\u0010R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u000e\u001a\u0004\b\u0014\u0010\u0010R\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u000e\u001a\u0004\b\u0013\u0010\u0010R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017¨\u0006\u0018"}, m34209d2 = {"LI2/b$d$d$g;", "LI2/b$d$d;", "", "buyLicenseUrl", "accountUrl", "activateLicenseUrl", "activateTrialUrl", "licenseUrl", "adBlockerUrl", "LL0/a;", "extTrialInfo", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LL0/a;)V", "a", "Ljava/lang/String;", "e", "()Ljava/lang/String;", "b", "c", DateTokenConverter.CONVERTER_KEY, "g", "f", "LL0/a;", "()LL0/a;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
            public static final class g implements InterfaceC10918d {

                /* JADX INFO: renamed from: a, reason: from kotlin metadata */
                public final String buyLicenseUrl;

                /* JADX INFO: renamed from: b, reason: from kotlin metadata */
                public final String accountUrl;

                /* JADX INFO: renamed from: c, reason: from kotlin metadata */
                public final String activateLicenseUrl;

                /* JADX INFO: renamed from: d, reason: from kotlin metadata */
                public final String activateTrialUrl;

                /* JADX INFO: renamed from: e, reason: from kotlin metadata */
                public final String licenseUrl;

                /* JADX INFO: renamed from: f, reason: from kotlin metadata */
                public final String adBlockerUrl;

                /* JADX INFO: renamed from: g, reason: from kotlin metadata */
                public final ExtTrialInfo extTrialInfo;

                public g(String buyLicenseUrl, String accountUrl, String activateLicenseUrl, String activateTrialUrl, String licenseUrl, String adBlockerUrl, ExtTrialInfo extTrialInfo) {
                    Intrinsics3.m34267g(buyLicenseUrl, "buyLicenseUrl");
                    Intrinsics3.m34267g(accountUrl, "accountUrl");
                    Intrinsics3.m34267g(activateLicenseUrl, "activateLicenseUrl");
                    Intrinsics3.m34267g(activateTrialUrl, "activateTrialUrl");
                    Intrinsics3.m34267g(licenseUrl, "licenseUrl");
                    Intrinsics3.m34267g(adBlockerUrl, "adBlockerUrl");
                    this.buyLicenseUrl = buyLicenseUrl;
                    this.accountUrl = accountUrl;
                    this.activateLicenseUrl = activateLicenseUrl;
                    this.activateTrialUrl = activateTrialUrl;
                    this.licenseUrl = licenseUrl;
                    this.adBlockerUrl = adBlockerUrl;
                    this.extTrialInfo = extTrialInfo;
                }

                /* JADX INFO: renamed from: a, reason: from getter */
                public final String getAccountUrl() {
                    return this.accountUrl;
                }

                /* JADX INFO: renamed from: b, reason: from getter */
                public final String getActivateLicenseUrl() {
                    return this.activateLicenseUrl;
                }

                /* JADX INFO: renamed from: c, reason: from getter */
                public final String getActivateTrialUrl() {
                    return this.activateTrialUrl;
                }

                /* JADX INFO: renamed from: d, reason: from getter */
                public final String getAdBlockerUrl() {
                    return this.adBlockerUrl;
                }

                /* JADX INFO: renamed from: e, reason: from getter */
                public final String getBuyLicenseUrl() {
                    return this.buyLicenseUrl;
                }

                /* JADX INFO: renamed from: f, reason: from getter */
                public final ExtTrialInfo getExtTrialInfo() {
                    return this.extTrialInfo;
                }

                /* JADX INFO: renamed from: g, reason: from getter */
                public final String getLicenseUrl() {
                    return this.licenseUrl;
                }
            }

            /* JADX INFO: renamed from: I2.b$d$d$h */
            /* JADX INFO: compiled from: AboutLicenseViewModel.kt */
            @Metadata(m34208d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001R\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004R\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0004R\u0016\u0010\u000b\u001a\u0004\u0018\u00010\b8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\n¨\u0006\f"}, m34209d2 = {"LI2/b$d$d$h;", "", "", "b", "()Ljava/lang/Integer;", "licenseDeviceCount", DateTokenConverter.CONVERTER_KEY, "licenseMaxDeviceCount", "", "a", "()Ljava/lang/String;", "licenseKeyOwner", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
            public interface h {
                /* JADX INFO: renamed from: a */
                String getLicenseKeyOwner();

                /* JADX INFO: renamed from: b */
                Integer getLicenseDeviceCount();

                /* JADX INFO: renamed from: d */
                Integer getLicenseMaxDeviceCount();
            }

            /* JADX INFO: renamed from: I2.b$d$d$i */
            /* JADX INFO: compiled from: AboutLicenseViewModel.kt */
            @Metadata(m34208d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0018\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B[\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\b\u0010\r\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\u000e\u001a\u00020\t\u0012\u0006\u0010\u000f\u001a\u00020\t\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0007\u001a\u00020\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0019\u0010\u001bR\u001a\u0010\b\u001a\u00020\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u001a\u001a\u0004\b\u001c\u0010\u001bR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u0019\u0010\r\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b$\u0010\u001d\u001a\u0004\b$\u0010\u001fR\u0017\u0010\u000e\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001d\u001a\u0004\b \u0010\u001fR\u0017\u0010\u000f\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\"\u0010\u001d\u001a\u0004\b%\u0010\u001fR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\t8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b&\u0010\u001d\u001a\u0004\b\u0015\u0010\u001fR\u0017\u0010\u0012\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\b%\u0010'\u001a\u0004\b&\u0010(¨\u0006)"}, m34209d2 = {"LI2/b$d$d$i;", "LI2/b$d$d;", "LI2/b$d$d$d;", "LI2/b$d$d$h;", "LN0/k$l;", "licenseDuration", "", "licenseDeviceCount", "licenseMaxDeviceCount", "", "licenseKey", "LN0/k$m;", "licenseType", "bindLicenseUrl", "accountUrl", "renewUrl", "licenseKeyOwner", "", "needHidePositiveButton", "<init>", "(LN0/k$l;IILjava/lang/String;LN0/k$m;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V", "a", "LN0/k$l;", "c", "()LN0/k$l;", "b", "I", "()Ljava/lang/Integer;", DateTokenConverter.CONVERTER_KEY, "Ljava/lang/String;", "g", "()Ljava/lang/String;", "e", "LN0/k$m;", "h", "()LN0/k$m;", "f", "j", IntegerTokenConverter.CONVERTER_KEY, "Z", "()Z", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
            public static final class i implements InterfaceC10918d, InterfaceC10919d, h {

                /* JADX INFO: renamed from: a, reason: from kotlin metadata */
                public final PlusState.l licenseDuration;

                /* JADX INFO: renamed from: b, reason: from kotlin metadata */
                public final int licenseDeviceCount;

                /* JADX INFO: renamed from: c, reason: from kotlin metadata */
                public final int licenseMaxDeviceCount;

                /* JADX INFO: renamed from: d, reason: from kotlin metadata */
                public final String licenseKey;

                /* JADX INFO: renamed from: e, reason: from kotlin metadata */
                public final PlusState.m licenseType;

                /* JADX INFO: renamed from: f, reason: from kotlin metadata */
                public final String bindLicenseUrl;

                /* JADX INFO: renamed from: g, reason: from kotlin metadata */
                public final String accountUrl;

                /* JADX INFO: renamed from: h, reason: from kotlin metadata */
                public final String renewUrl;

                /* JADX INFO: renamed from: i, reason: from kotlin metadata */
                public final String licenseKeyOwner;

                /* JADX INFO: renamed from: j, reason: from kotlin metadata */
                public final boolean needHidePositiveButton;

                public i(PlusState.l licenseDuration, int i10, int i11, String licenseKey, PlusState.m licenseType, String str, String accountUrl, String renewUrl, String str2, boolean z9) {
                    Intrinsics3.m34267g(licenseDuration, "licenseDuration");
                    Intrinsics3.m34267g(licenseKey, "licenseKey");
                    Intrinsics3.m34267g(licenseType, "licenseType");
                    Intrinsics3.m34267g(accountUrl, "accountUrl");
                    Intrinsics3.m34267g(renewUrl, "renewUrl");
                    this.licenseDuration = licenseDuration;
                    this.licenseDeviceCount = i10;
                    this.licenseMaxDeviceCount = i11;
                    this.licenseKey = licenseKey;
                    this.licenseType = licenseType;
                    this.bindLicenseUrl = str;
                    this.accountUrl = accountUrl;
                    this.renewUrl = renewUrl;
                    this.licenseKeyOwner = str2;
                    this.needHidePositiveButton = z9;
                }

                @Override // p554I2.AboutLicenseViewModel.d.InterfaceC10918d.h
                /* JADX INFO: renamed from: a, reason: from getter */
                public String getLicenseKeyOwner() {
                    return this.licenseKeyOwner;
                }

                @Override // p554I2.AboutLicenseViewModel.d.InterfaceC10918d.h
                /* JADX INFO: renamed from: b */
                public Integer getLicenseDeviceCount() {
                    return Integer.valueOf(this.licenseDeviceCount);
                }

                @Override // p554I2.AboutLicenseViewModel.d.InterfaceC10918d.InterfaceC10919d
                /* JADX INFO: renamed from: c, reason: from getter */
                public PlusState.l getLicenseDuration() {
                    return this.licenseDuration;
                }

                @Override // p554I2.AboutLicenseViewModel.d.InterfaceC10918d.h
                /* JADX INFO: renamed from: d */
                public Integer getLicenseMaxDeviceCount() {
                    return Integer.valueOf(this.licenseMaxDeviceCount);
                }

                /* JADX INFO: renamed from: e, reason: from getter */
                public final String getAccountUrl() {
                    return this.accountUrl;
                }

                /* JADX INFO: renamed from: f, reason: from getter */
                public final String getBindLicenseUrl() {
                    return this.bindLicenseUrl;
                }

                /* JADX INFO: renamed from: g, reason: from getter */
                public final String getLicenseKey() {
                    return this.licenseKey;
                }

                /* JADX INFO: renamed from: h, reason: from getter */
                public final PlusState.m getLicenseType() {
                    return this.licenseType;
                }

                /* JADX INFO: renamed from: i, reason: from getter */
                public final boolean getNeedHidePositiveButton() {
                    return this.needHidePositiveButton;
                }

                /* JADX INFO: renamed from: j, reason: from getter */
                public final String getRenewUrl() {
                    return this.renewUrl;
                }
            }

            /* JADX INFO: renamed from: I2.b$d$d$j */
            /* JADX INFO: compiled from: AboutLicenseViewModel.kt */
            @Metadata(m34208d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0019\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003BS\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\b\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000b\u0012\u0006\u0010\u000e\u001a\u00020\u000b\u0012\u0006\u0010\u000f\u001a\u00020\u000b\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0007\u001a\u00020\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u001a\u0010\t\u001a\u00020\b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u001b\u001a\u0004\b\u0017\u0010\u001cR\u001a\u0010\n\u001a\u00020\b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001d\u0010\u001b\u001a\u0004\b\u001d\u0010\u001cR\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u0019\u0010\r\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b\"\u0010\u001f\u001a\u0004\b\"\u0010!R\u0017\u0010\u000e\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b \u0010\u001f\u001a\u0004\b\u001e\u0010!R\u0017\u0010\u000f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b#\u0010\u001f\u001a\u0004\b#\u0010!R\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u000b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u001f\u001a\u0004\b\u0013\u0010!¨\u0006$"}, m34209d2 = {"LI2/b$d$d$j;", "LI2/b$d$d;", "LI2/b$d$d$d;", "LI2/b$d$d$h;", "LN0/k$r;", "subscriptionType", "LN0/k$l;", "licenseDuration", "", "licenseDeviceCount", "licenseMaxDeviceCount", "", "licenseKey", "bindLicenseUrl", "accountUrl", "renewUrl", "licenseKeyOwner", "<init>", "(LN0/k$r;LN0/k$l;IILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "a", "LN0/k$r;", IntegerTokenConverter.CONVERTER_KEY, "()LN0/k$r;", "b", "LN0/k$l;", "c", "()LN0/k$l;", "I", "()Ljava/lang/Integer;", DateTokenConverter.CONVERTER_KEY, "e", "Ljava/lang/String;", "g", "()Ljava/lang/String;", "f", "h", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
            public static final class j implements InterfaceC10918d, InterfaceC10919d, h {

                /* JADX INFO: renamed from: a, reason: from kotlin metadata */
                public final PlusState.r subscriptionType;

                /* JADX INFO: renamed from: b, reason: from kotlin metadata */
                public final PlusState.l licenseDuration;

                /* JADX INFO: renamed from: c, reason: from kotlin metadata */
                public final int licenseDeviceCount;

                /* JADX INFO: renamed from: d, reason: from kotlin metadata */
                public final int licenseMaxDeviceCount;

                /* JADX INFO: renamed from: e, reason: from kotlin metadata */
                public final String licenseKey;

                /* JADX INFO: renamed from: f, reason: from kotlin metadata */
                public final String bindLicenseUrl;

                /* JADX INFO: renamed from: g, reason: from kotlin metadata */
                public final String accountUrl;

                /* JADX INFO: renamed from: h, reason: from kotlin metadata */
                public final String renewUrl;

                /* JADX INFO: renamed from: i, reason: from kotlin metadata */
                public final String licenseKeyOwner;

                public j(PlusState.r subscriptionType, PlusState.l licenseDuration, int i10, int i11, String licenseKey, String str, String accountUrl, String renewUrl, String str2) {
                    Intrinsics3.m34267g(subscriptionType, "subscriptionType");
                    Intrinsics3.m34267g(licenseDuration, "licenseDuration");
                    Intrinsics3.m34267g(licenseKey, "licenseKey");
                    Intrinsics3.m34267g(accountUrl, "accountUrl");
                    Intrinsics3.m34267g(renewUrl, "renewUrl");
                    this.subscriptionType = subscriptionType;
                    this.licenseDuration = licenseDuration;
                    this.licenseDeviceCount = i10;
                    this.licenseMaxDeviceCount = i11;
                    this.licenseKey = licenseKey;
                    this.bindLicenseUrl = str;
                    this.accountUrl = accountUrl;
                    this.renewUrl = renewUrl;
                    this.licenseKeyOwner = str2;
                }

                @Override // p554I2.AboutLicenseViewModel.d.InterfaceC10918d.h
                /* JADX INFO: renamed from: a, reason: from getter */
                public String getLicenseKeyOwner() {
                    return this.licenseKeyOwner;
                }

                @Override // p554I2.AboutLicenseViewModel.d.InterfaceC10918d.h
                /* JADX INFO: renamed from: b */
                public Integer getLicenseDeviceCount() {
                    return Integer.valueOf(this.licenseDeviceCount);
                }

                @Override // p554I2.AboutLicenseViewModel.d.InterfaceC10918d.InterfaceC10919d
                /* JADX INFO: renamed from: c, reason: from getter */
                public PlusState.l getLicenseDuration() {
                    return this.licenseDuration;
                }

                @Override // p554I2.AboutLicenseViewModel.d.InterfaceC10918d.h
                /* JADX INFO: renamed from: d */
                public Integer getLicenseMaxDeviceCount() {
                    return Integer.valueOf(this.licenseMaxDeviceCount);
                }

                /* JADX INFO: renamed from: e, reason: from getter */
                public final String getAccountUrl() {
                    return this.accountUrl;
                }

                /* JADX INFO: renamed from: f, reason: from getter */
                public final String getBindLicenseUrl() {
                    return this.bindLicenseUrl;
                }

                /* JADX INFO: renamed from: g, reason: from getter */
                public final String getLicenseKey() {
                    return this.licenseKey;
                }

                /* JADX INFO: renamed from: h, reason: from getter */
                public final String getRenewUrl() {
                    return this.renewUrl;
                }

                /* JADX INFO: renamed from: i, reason: from getter */
                public final PlusState.r getSubscriptionType() {
                    return this.subscriptionType;
                }
            }

            /* JADX INFO: renamed from: I2.b$d$d$k */
            /* JADX INFO: compiled from: AboutLicenseViewModel.kt */
            @Metadata(m34208d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u001a\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B[\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\u000e\u001a\u00020\u0007\u0012\u0006\u0010\u000f\u001a\u00020\u0007\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0006\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0016\u001a\u0004\b\u0019\u0010\u0018R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u0019\u0010\r\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b%\u0010\u001b\u001a\u0004\b%\u0010\u001dR\u0017\u0010\u000e\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001b\u001a\u0004\b!\u0010\u001dR\u0017\u0010\u000f\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b&\u0010\u001b\u001a\u0004\b&\u0010\u001dR\u001a\u0010\u0011\u001a\u00020\u00108\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001f\u0010'\u001a\u0004\b\u001a\u0010(R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u00078\u0016X\u0096\u0004¢\u0006\f\n\u0004\b)\u0010\u001b\u001a\u0004\b\u0015\u0010\u001d¨\u0006*"}, m34209d2 = {"LI2/b$d$d$k;", "LI2/b$d$d;", "LI2/b$d$d$d;", "LI2/b$d$d$h;", "", "licenseDeviceCount", "licenseMaxDeviceCount", "", "licenseKey", "LN0/k$r;", "subscriptionType", "LN0/k$q;", "duration", "bindLicenseUrl", "accountUrl", "renewUrl", "LN0/k$l;", "licenseDuration", "licenseKeyOwner", "<init>", "(IILjava/lang/String;LN0/k$r;LN0/k$q;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LN0/k$l;Ljava/lang/String;)V", "a", "I", "b", "()Ljava/lang/Integer;", DateTokenConverter.CONVERTER_KEY, "c", "Ljava/lang/String;", "g", "()Ljava/lang/String;", "LN0/k$r;", IntegerTokenConverter.CONVERTER_KEY, "()LN0/k$r;", "e", "LN0/k$q;", "getDuration", "()LN0/k$q;", "f", "h", "LN0/k$l;", "()LN0/k$l;", "j", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
            public static final class k implements InterfaceC10918d, InterfaceC10919d, h {

                /* JADX INFO: renamed from: a, reason: from kotlin metadata */
                public final int licenseDeviceCount;

                /* JADX INFO: renamed from: b, reason: from kotlin metadata */
                public final int licenseMaxDeviceCount;

                /* JADX INFO: renamed from: c, reason: from kotlin metadata */
                public final String licenseKey;

                /* JADX INFO: renamed from: d, reason: from kotlin metadata */
                public final PlusState.r subscriptionType;

                /* JADX INFO: renamed from: e, reason: from kotlin metadata */
                public final PlusState.q duration;

                /* JADX INFO: renamed from: f, reason: from kotlin metadata */
                public final String bindLicenseUrl;

                /* JADX INFO: renamed from: g, reason: from kotlin metadata */
                public final String accountUrl;

                /* JADX INFO: renamed from: h, reason: from kotlin metadata */
                public final String renewUrl;

                /* JADX INFO: renamed from: i, reason: from kotlin metadata */
                public final PlusState.l licenseDuration;

                /* JADX INFO: renamed from: j, reason: from kotlin metadata */
                public final String licenseKeyOwner;

                public k(int i10, int i11, String licenseKey, PlusState.r subscriptionType, PlusState.q duration, String str, String accountUrl, String renewUrl, PlusState.l licenseDuration, String str2) {
                    Intrinsics3.m34267g(licenseKey, "licenseKey");
                    Intrinsics3.m34267g(subscriptionType, "subscriptionType");
                    Intrinsics3.m34267g(duration, "duration");
                    Intrinsics3.m34267g(accountUrl, "accountUrl");
                    Intrinsics3.m34267g(renewUrl, "renewUrl");
                    Intrinsics3.m34267g(licenseDuration, "licenseDuration");
                    this.licenseDeviceCount = i10;
                    this.licenseMaxDeviceCount = i11;
                    this.licenseKey = licenseKey;
                    this.subscriptionType = subscriptionType;
                    this.duration = duration;
                    this.bindLicenseUrl = str;
                    this.accountUrl = accountUrl;
                    this.renewUrl = renewUrl;
                    this.licenseDuration = licenseDuration;
                    this.licenseKeyOwner = str2;
                }

                @Override // p554I2.AboutLicenseViewModel.d.InterfaceC10918d.h
                /* JADX INFO: renamed from: a, reason: from getter */
                public String getLicenseKeyOwner() {
                    return this.licenseKeyOwner;
                }

                @Override // p554I2.AboutLicenseViewModel.d.InterfaceC10918d.h
                /* JADX INFO: renamed from: b */
                public Integer getLicenseDeviceCount() {
                    return Integer.valueOf(this.licenseDeviceCount);
                }

                @Override // p554I2.AboutLicenseViewModel.d.InterfaceC10918d.InterfaceC10919d
                /* JADX INFO: renamed from: c, reason: from getter */
                public PlusState.l getLicenseDuration() {
                    return this.licenseDuration;
                }

                @Override // p554I2.AboutLicenseViewModel.d.InterfaceC10918d.h
                /* JADX INFO: renamed from: d */
                public Integer getLicenseMaxDeviceCount() {
                    return Integer.valueOf(this.licenseMaxDeviceCount);
                }

                /* JADX INFO: renamed from: e, reason: from getter */
                public final String getAccountUrl() {
                    return this.accountUrl;
                }

                /* JADX INFO: renamed from: f, reason: from getter */
                public final String getBindLicenseUrl() {
                    return this.bindLicenseUrl;
                }

                /* JADX INFO: renamed from: g, reason: from getter */
                public final String getLicenseKey() {
                    return this.licenseKey;
                }

                /* JADX INFO: renamed from: h, reason: from getter */
                public final String getRenewUrl() {
                    return this.renewUrl;
                }

                /* JADX INFO: renamed from: i, reason: from getter */
                public final PlusState.r getSubscriptionType() {
                    return this.subscriptionType;
                }
            }

            /* JADX INFO: renamed from: I2.b$d$d$l */
            /* JADX INFO: compiled from: AboutLicenseViewModel.kt */
            @Metadata(m34208d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0015\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003Ba\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\b\u001a\u00020\u0004\u0012\u0006\u0010\t\u001a\u00020\u0004\u0012\u0006\u0010\n\u001a\u00020\u0004\u0012\u0006\u0010\u000b\u001a\u00020\u0004\u0012\u0006\u0010\f\u001a\u00020\u0004\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0011\u0010\u0012R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0014\u001a\u0004\b\u001b\u0010\u0016R\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0014\u001a\u0004\b\u001d\u0010\u0016R\u0017\u0010\n\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u0014\u001a\u0004\b\u001e\u0010\u0016R\u0017\u0010\u000b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u0014\u001a\u0004\b\u001f\u0010\u0016R\u0017\u0010\f\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b \u0010\u0014\u001a\u0004\b \u0010\u0016R\u001c\u0010\r\u001a\u0004\u0018\u00010\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u0014\u001a\u0004\b\u0013\u0010\u0016R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0015\u0010!\u001a\u0004\b\u0017\u0010\"R\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u000e8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001f\u0010!\u001a\u0004\b\u001c\u0010\"¨\u0006#"}, m34209d2 = {"LI2/b$d$d$l;", "LI2/b$d$d;", "LI2/b$d$d$h;", "LI2/b$d$d$m;", "", "licenseKey", "Ljava/util/Date;", "expirationDate", "buyLicenseUrl", "accountUrl", "activateLicenseUrl", "licenseUrl", "adBlockerUrl", "licenseKeyOwner", "", "licenseDeviceCount", "licenseMaxDeviceCount", "<init>", "(Ljava/lang/String;Ljava/util/Date;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;)V", "a", "Ljava/lang/String;", IntegerTokenConverter.CONVERTER_KEY, "()Ljava/lang/String;", "b", "Ljava/util/Date;", "c", "()Ljava/util/Date;", "h", DateTokenConverter.CONVERTER_KEY, "e", "f", "j", "g", "Ljava/lang/Integer;", "()Ljava/lang/Integer;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
            public static final class l implements InterfaceC10918d, h, m {

                /* JADX INFO: renamed from: a, reason: from kotlin metadata */
                public final String licenseKey;

                /* JADX INFO: renamed from: b, reason: from kotlin metadata */
                public final Date expirationDate;

                /* JADX INFO: renamed from: c, reason: from kotlin metadata */
                public final String buyLicenseUrl;

                /* JADX INFO: renamed from: d, reason: from kotlin metadata */
                public final String accountUrl;

                /* JADX INFO: renamed from: e, reason: from kotlin metadata */
                public final String activateLicenseUrl;

                /* JADX INFO: renamed from: f, reason: from kotlin metadata */
                public final String licenseUrl;

                /* JADX INFO: renamed from: g, reason: from kotlin metadata */
                public final String adBlockerUrl;

                /* JADX INFO: renamed from: h, reason: from kotlin metadata */
                public final String licenseKeyOwner;

                /* JADX INFO: renamed from: i, reason: from kotlin metadata */
                public final Integer licenseDeviceCount;

                /* JADX INFO: renamed from: j, reason: from kotlin metadata */
                public final Integer licenseMaxDeviceCount;

                public l(String str, Date date, String buyLicenseUrl, String accountUrl, String activateLicenseUrl, String licenseUrl, String adBlockerUrl, String str2, Integer num, Integer num2) {
                    Intrinsics3.m34267g(buyLicenseUrl, "buyLicenseUrl");
                    Intrinsics3.m34267g(accountUrl, "accountUrl");
                    Intrinsics3.m34267g(activateLicenseUrl, "activateLicenseUrl");
                    Intrinsics3.m34267g(licenseUrl, "licenseUrl");
                    Intrinsics3.m34267g(adBlockerUrl, "adBlockerUrl");
                    this.licenseKey = str;
                    this.expirationDate = date;
                    this.buyLicenseUrl = buyLicenseUrl;
                    this.accountUrl = accountUrl;
                    this.activateLicenseUrl = activateLicenseUrl;
                    this.licenseUrl = licenseUrl;
                    this.adBlockerUrl = adBlockerUrl;
                    this.licenseKeyOwner = str2;
                    this.licenseDeviceCount = num;
                    this.licenseMaxDeviceCount = num2;
                }

                @Override // p554I2.AboutLicenseViewModel.d.InterfaceC10918d.h
                /* JADX INFO: renamed from: a, reason: from getter */
                public String getLicenseKeyOwner() {
                    return this.licenseKeyOwner;
                }

                @Override // p554I2.AboutLicenseViewModel.d.InterfaceC10918d.h
                /* JADX INFO: renamed from: b, reason: from getter */
                public Integer getLicenseDeviceCount() {
                    return this.licenseDeviceCount;
                }

                @Override // p554I2.AboutLicenseViewModel.d.InterfaceC10918d.m
                /* JADX INFO: renamed from: c, reason: from getter */
                public Date getExpirationDate() {
                    return this.expirationDate;
                }

                @Override // p554I2.AboutLicenseViewModel.d.InterfaceC10918d.h
                /* JADX INFO: renamed from: d, reason: from getter */
                public Integer getLicenseMaxDeviceCount() {
                    return this.licenseMaxDeviceCount;
                }

                /* JADX INFO: renamed from: e, reason: from getter */
                public final String getAccountUrl() {
                    return this.accountUrl;
                }

                /* JADX INFO: renamed from: f, reason: from getter */
                public final String getActivateLicenseUrl() {
                    return this.activateLicenseUrl;
                }

                /* JADX INFO: renamed from: g, reason: from getter */
                public final String getAdBlockerUrl() {
                    return this.adBlockerUrl;
                }

                /* JADX INFO: renamed from: h, reason: from getter */
                public final String getBuyLicenseUrl() {
                    return this.buyLicenseUrl;
                }

                /* JADX INFO: renamed from: i, reason: from getter */
                public final String getLicenseKey() {
                    return this.licenseKey;
                }

                /* JADX INFO: renamed from: j, reason: from getter */
                public final String getLicenseUrl() {
                    return this.licenseUrl;
                }
            }

            /* JADX INFO: renamed from: I2.b$d$d$m */
            /* JADX INFO: compiled from: AboutLicenseViewModel.kt */
            @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001R\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004¨\u0006\u0006"}, m34209d2 = {"LI2/b$d$d$m;", "", "Ljava/util/Date;", "c", "()Ljava/util/Date;", "expirationDate", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
            public interface m {
                /* JADX INFO: renamed from: c */
                Date getExpirationDate();
            }
        }

        /* JADX INFO: renamed from: I2.b$d$e */
        /* JADX INFO: compiled from: AboutLicenseViewModel.kt */
        @Metadata(m34208d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m34209d2 = {"LI2/b$d$e;", "LI2/b$d;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final /* data */ class e implements d {

            /* JADX INFO: renamed from: a */
            public static final e f4406a = new e();

            public boolean equals(Object other) {
                return this == other || (other instanceof e);
            }

            public int hashCode() {
                return 1546135240;
            }

            public String toString() {
                return "Unknown";
            }
        }
    }

    /* JADX INFO: renamed from: I2.b$e */
    /* JADX INFO: compiled from: AboutLicenseViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LN0/f;", "a", "()LN0/f;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class e extends Lambda implements InterfaceC10177a<LicenseActivationState> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ String f4408i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(String str) {
            super(0);
            this.f4408i = str;
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final LicenseActivationState invoke() {
            LicenseActivationState licenseActivationStateMo7014Y1 = AboutLicenseViewModel.this.plusManager.mo7014Y1(this.f4408i);
            AboutLicenseViewModel aboutLicenseViewModel = AboutLicenseViewModel.this;
            AboutLicenseViewModel.f4308l.debug("license activation state is: " + aboutLicenseViewModel.m5411p(licenseActivationStateMo7014Y1));
            return licenseActivationStateMo7014Y1;
        }
    }

    /* JADX INFO: renamed from: I2.b$f */
    /* JADX INFO: compiled from: AboutLicenseViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LN0/c;", "a", "()LN0/c;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class f extends Lambda implements InterfaceC10177a<CheckLicenseActivationState> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ ActivationStrategy f4410i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(ActivationStrategy activationStrategy) {
            super(0);
            this.f4410i = activationStrategy;
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final CheckLicenseActivationState invoke() {
            return LicenseActivationAssistant.f7126a.m8270a(AboutLicenseViewModel.this.plusManager, this.f4410i);
        }
    }

    /* JADX INFO: renamed from: I2.b$g */
    /* JADX INFO: compiled from: AboutLicenseViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00002\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"", Action.KEY_ATTRIBUTE, "a", "(Ljava/lang/String;)Ljava/lang/String;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class g extends Lambda implements Function1<String, String> {
        public g() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke(String str) {
            Links links = AboutLicenseViewModel.this.links;
            if (str == null) {
                return null;
            }
            return links.mo1662s(str);
        }
    }

    /* JADX INFO: renamed from: I2.b$h */
    /* JADX INFO: compiled from: AboutLicenseViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"", Action.KEY_ATTRIBUTE, "a", "(Ljava/lang/String;)Ljava/lang/String;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class h extends Lambda implements Function1<String, String> {
        public h() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke(String str) {
            Links links = AboutLicenseViewModel.this.links;
            if (str == null) {
                str = "";
            }
            return links.mo1636Z(str);
        }
    }

    /* JADX INFO: renamed from: I2.b$i */
    /* JADX INFO: compiled from: AboutLicenseViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class i extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ boolean f4414i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(boolean z9) {
            super(0);
            this.f4414i = z9;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            AboutLicenseViewModel.this.m5407l().postValue(AboutLicenseViewModel.this.m5409n(AboutLicenseViewModel.this.plusManager.mo7015cb()));
            PlusManager plusManager = AboutLicenseViewModel.this.plusManager;
            boolean z9 = this.f4414i;
            AboutLicenseViewModel.this.m5407l().postValue(AboutLicenseViewModel.this.m5409n(plusManager.mo7016l7(z9 ? PlusManager.a.b.C10940b.f5928a : PlusManager.a.C10938a.f5926a, z9 ? new PlusManager.e.Retry(0, 1, null) : PlusManager.e.b.f5931b)));
        }
    }

    /* JADX INFO: renamed from: I2.b$j */
    /* JADX INFO: compiled from: AboutLicenseViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class j extends Lambda implements InterfaceC10177a<Unit> {
        public j() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            PlusState plusStateMo7015cb = AboutLicenseViewModel.this.plusManager.mo7015cb();
            PlusState plusStateMo7013V4 = AboutLicenseViewModel.this.plusManager.mo7013V4();
            if (Intrinsics3.m34262b(plusStateMo7013V4, plusStateMo7015cb)) {
                AboutLicenseViewModel.this.m5407l().postValue(AboutLicenseViewModel.this.m5409n(plusStateMo7013V4));
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AboutLicenseViewModel(Links links, SettingsManager settingsManager, PlusManager plusManager, Bus bus, EventsManager eventsManager, Threading threading) {
        super(eventsManager);
        Intrinsics3.m34267g(links, "links");
        Intrinsics3.m34267g(settingsManager, "settingsManager");
        Intrinsics3.m34267g(plusManager, "plusManager");
        Intrinsics3.m34267g(bus, "bus");
        Intrinsics3.m34267g(eventsManager, "eventsManager");
        Intrinsics3.m34267g(threading, "threading");
        this.links = links;
        this.settingsManager = settingsManager;
        this.plusManager = plusManager;
        this.bus = bus;
        this.configurationLiveData = new MutableLiveData<>();
        this.reactivationLiveData = new RealTimeLiveData<>();
        this.singleThread = threading.mo34954b("about-license");
        ArrayList<Subscription2> arrayList = new ArrayList<>();
        this.subscriptions = arrayList;
        arrayList.add(bus.mo35002b(Reflection.m34216b(PlusStateChanged.class), false, false, true, new a(this)));
        arrayList.add(bus.mo35002b(Reflection.m34216b(PlusManager.c.class), true, true, true, new b(this)));
    }

    /* JADX INFO: renamed from: j */
    public final LicenseActivationState m5405j(String key) {
        Intrinsics3.m34267g(key, "key");
        return (LicenseActivationState) this.singleThread.mo34949b(new e(key));
    }

    /* JADX INFO: renamed from: k */
    public final CheckLicenseActivationState m5406k(ActivationStrategy strategy) {
        Intrinsics3.m34267g(strategy, "strategy");
        return (CheckLicenseActivationState) this.singleThread.mo34949b(new f(strategy));
    }

    /* JADX INFO: renamed from: l */
    public final MutableLiveData<d> m5407l() {
        return this.configurationLiveData;
    }

    /* JADX INFO: renamed from: m */
    public final RealTimeLiveData<Unit> m5408m() {
        return this.reactivationLiveData;
    }

    /* JADX INFO: renamed from: n */
    public final d m5409n(PlusState state) {
        d gVar;
        String strMo1616F = this.links.mo1616F(PlusStateExtensions2.m28748a(state), this.settingsManager.mo14248I4(), this.settingsManager.mo14258P3());
        String strMo1643d = this.links.mo1643d();
        String strMo1661r = this.links.mo1661r(this.settingsManager.mo14248I4(), "license");
        String strMo1623M = this.links.mo1623M(this.settingsManager.mo14248I4(), "license");
        String strMo1613C = this.links.mo1613C();
        String strMo1647f = this.links.mo1647f();
        g gVar2 = new g();
        h hVar = new h();
        if (state == null || (state instanceof PlusState.t)) {
            return d.e.f4406a;
        }
        if ((state instanceof PlusState.d) || (state instanceof PlusState.a) || (state instanceof PlusState.Free)) {
            PlusState.Free free = state instanceof PlusState.Free ? (PlusState.Free) state : null;
            gVar = new d.InterfaceC10918d.g(strMo1616F, strMo1643d, strMo1623M, strMo1661r, strMo1613C, strMo1647f, free != null ? free.getExtTrialInfo() : null);
        } else if (state instanceof PlusState.CachedTrial) {
            gVar = new d.InterfaceC10918d.l(null, ((PlusState.CachedTrial) state).getExpirationDate(), strMo1616F, strMo1643d, strMo1623M, strMo1613C, strMo1647f, null, null, null);
        } else if (state instanceof PlusState.Trial) {
            PlusState.Trial trial = (PlusState.Trial) state;
            gVar = new d.InterfaceC10918d.l(trial.getLicenseKey(), trial.getExpirationDate(), strMo1616F, strMo1643d, strMo1623M, strMo1613C, strMo1647f, trial.getLicenseKeyOwner(), Integer.valueOf(trial.getLicenseDevicesCount()), Integer.valueOf(trial.getLicenseMaxDevicesCount()));
        } else if (state instanceof PlusState.ExpiredTrial) {
            PlusState.ExpiredTrial expiredTrial = (PlusState.ExpiredTrial) state;
            gVar = new d.InterfaceC10918d.f(expiredTrial.getLicenseKey(), expiredTrial.getExpirationDate(), strMo1616F, strMo1643d, strMo1623M, strMo1613C, strMo1647f, expiredTrial.getLicenseKeyOwner(), Integer.valueOf(expiredTrial.getLicenseDevicesCount()), Integer.valueOf(expiredTrial.getLicenseMaxDevicesCount()));
        } else if (state instanceof PlusState.BlockedTrial) {
            PlusState.BlockedTrial blockedTrial = (PlusState.BlockedTrial) state;
            gVar = new d.InterfaceC10918d.b(blockedTrial.getLicenseKey(), blockedTrial.getExpirationDate(), strMo1616F, strMo1643d, strMo1623M, strMo1613C, strMo1647f, blockedTrial.getLicenseKeyOwner(), Integer.valueOf(blockedTrial.getLicenseDevicesCount()), Integer.valueOf(blockedTrial.getLicenseMaxDevicesCount()));
        } else if (state instanceof PlusState.BlockedLicense) {
            PlusState.BlockedLicense blockedLicense = (PlusState.BlockedLicense) state;
            gVar = new d.InterfaceC10918d.a(blockedLicense.getLicenseType(), blockedLicense.getLicenseKey(), blockedLicense.getLicenseDevicesCount(), blockedLicense.getLicenseMaxDevicesCount(), strMo1643d, hVar.invoke(blockedLicense.getLicenseKey()), blockedLicense.getLicenseDuration(), blockedLicense.getLicenseKeyOwner());
        } else {
            if (state instanceof PlusState.PaidSubscription) {
                PlusState.PaidSubscription paidSubscription = (PlusState.PaidSubscription) state;
                return new d.InterfaceC10918d.j(paidSubscription.getSubscriptionType(), paidSubscription.getLicenseDuration(), paidSubscription.getLicenseDevicesCount(), paidSubscription.getLicenseMaxDevicesCount(), paidSubscription.getLicenseKey(), gVar2.invoke(paidSubscription.getLicenseKey()), strMo1643d, hVar.invoke(paidSubscription.getLicenseKey()), paidSubscription.getLicenseKeyOwner());
            }
            if (state instanceof PlusState.PaidLicense) {
                PlusState.PaidLicense paidLicense = (PlusState.PaidLicense) state;
                return new d.InterfaceC10918d.i(paidLicense.getLicenseDuration(), paidLicense.getLicenseDevicesCount(), paidLicense.getLicenseMaxDevicesCount(), paidLicense.getLicenseKey(), paidLicense.getLicenseType(), gVar2.invoke(paidLicense.getLicenseKey()), strMo1643d, hVar.invoke(paidLicense.getLicenseKey()), paidLicense.getLicenseKeyOwner(), paidLicense.getLicenseType() == PlusState.m.Family && Intrinsics3.m34262b(paidLicense.getLicenseDuration(), PlusState.l.a.f7238e));
            }
            if (!(state instanceof PlusState.CachedPaid)) {
                if (state instanceof PlusState.PastDueSubscription) {
                    PlusState.PastDueSubscription pastDueSubscription = (PlusState.PastDueSubscription) state;
                    return new d.InterfaceC10918d.k(pastDueSubscription.getLicenseDevicesCount(), pastDueSubscription.getLicenseMaxDevicesCount(), pastDueSubscription.getLicenseKey(), pastDueSubscription.getSubscriptionType(), pastDueSubscription.getSubscriptionDuration(), gVar2.invoke(pastDueSubscription.getLicenseKey()), strMo1643d, hVar.invoke(pastDueSubscription.getLicenseKey()), pastDueSubscription.getLicenseDuration(), pastDueSubscription.getLicenseKeyOwner());
                }
                if (!(state instanceof PlusState.ExpiredLicense)) {
                    throw new NoWhenBranchMatchedException();
                }
                PlusState.ExpiredLicense expiredLicense = (PlusState.ExpiredLicense) state;
                return new d.InterfaceC10918d.e(expiredLicense.getLicenseDevicesCount(), expiredLicense.getLicenseMaxDevicesCount(), expiredLicense.getLicenseKey(), expiredLicense.getLicenseType(), gVar2.invoke(expiredLicense.getLicenseKey()), strMo1643d, hVar.invoke(expiredLicense.getLicenseKey()), expiredLicense.getLicenseDuration(), expiredLicense.getLicenseKeyOwner());
            }
            gVar = new d.InterfaceC10918d.c(((PlusState.CachedPaid) state).getLicenseKey(), strMo1643d);
        }
        return gVar;
    }

    /* JADX INFO: renamed from: o */
    public final boolean m5410o(PlusState old, PlusState plusState) {
        if (Intrinsics3.m34262b(old, plusState)) {
            return false;
        }
        return (PlusStateExtensions.m7809d(old) && PlusStateExtensions.m7808c(plusState)) || (!PlusStateExtensions.m7808c(old) && !PlusStateExtensions.m7809d(old) && PlusStateExtensions.m7808c(plusState));
    }

    @Override // p126M5.C1230c, androidx.p562lifecycle.ViewModel
    public void onCleared() {
        super.onCleared();
        Bus.a.m35008c(this.bus, this.subscriptions, false, 2, null);
    }

    /* JADX INFO: renamed from: p */
    public final String m5411p(LicenseActivationState licenseActivationState) {
        if (licenseActivationState instanceof LicenseActivationState.Success) {
            return "activation success";
        }
        if (licenseActivationState instanceof LicenseActivationState.LicenseBlocked) {
            return "license blocked";
        }
        if (licenseActivationState instanceof LicenseActivationState.LicenseExpired) {
            return "license expired";
        }
        if (licenseActivationState instanceof LicenseActivationState.d) {
            return "no available licenses";
        }
        if (licenseActivationState instanceof LicenseActivationState.LicenseMaxedOut) {
            return "license maxed out";
        }
        if (licenseActivationState instanceof LicenseActivationState.f) {
            return "unknown error occurred";
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: renamed from: q */
    public final void m5412q(PlusManager.c event) {
        this.bus.mo35004d(Reflection.m34216b(event.getClass()));
        this.configurationLiveData.setValue(d.b.f4319a);
    }

    /* JADX INFO: renamed from: r */
    public final void m5413r(PlusStateChanged event) {
        this.configurationLiveData.postValue(m5409n(event.getNew()));
        if (m5410o(event.getOld(), event.getNew())) {
            this.reactivationLiveData.postValue(Unit.f31232a);
        }
    }

    /* JADX INFO: renamed from: s */
    public final void m5414s(boolean resetCache) {
        if (this.needShowCheckLicenseDialog) {
            this.needShowCheckLicenseDialog = false;
            this.configurationLiveData.setValue(d.a.f4318a);
        } else {
            this.configurationLiveData.setValue(d.c.f4320a);
            this.singleThread.mo34931d(new i(resetCache));
        }
    }

    /* JADX INFO: renamed from: t */
    public final void m5415t() {
        this.singleThread.mo34931d(new j());
    }

    /* JADX INFO: renamed from: u */
    public final void m5416u() {
        this.needShowCheckLicenseDialog = false;
    }

    /* JADX INFO: renamed from: v */
    public final void m5417v() {
        this.needShowCheckLicenseDialog = true;
    }
}
