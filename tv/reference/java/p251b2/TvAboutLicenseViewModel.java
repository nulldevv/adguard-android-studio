package p251b2;

import androidx.core.app.NotificationCompat;
import androidx.p516lifecycle.ViewModel;
import ch.qos.logback.core.joran.action.Action;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.util.ArrayList;
import java.util.Date;
import p016B6.InterfaceC0107a;
import p037E0.PlusManager;
import p064H0.PlusState;
import p064H0.PlusStateChanged;
import p263c4.RealTimeLiveData;
import p376m6.NoWhenBranchMatchedException;
import p376m6.Unit;
import p402p2.Bus;
import p402p2.SerialWorkExecutor;
import p402p2.Threading;
import p431s1.Links;
import p432s2.Subscription2;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.FunctionReferenceImpl;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: b2.a, reason: use source file name */
/* JADX INFO: compiled from: TvAboutLicenseViewModel.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0001!B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0014¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u000eJ\r\u0010\u0010\u001a\u00020\f¢\u0006\u0004\b\u0010\u0010\u000eJ\u0017\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0019\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0002¢\u0006\u0004\b\u001b\u0010\u001cR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u001d\u0010(\u001a\b\u0012\u0004\u0012\u00020\u001a0#8\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u0014\u0010,\u001a\u00020)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+R$\u00101\u001a\u0012\u0012\u0004\u0012\u00020.0-j\b\u0012\u0004\u0012\u00020.`/8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u00100¨\u00062"}, m19802d2 = {"Lb2/a;", "Landroidx/lifecycle/ViewModel;", "Ls1/h;", "links", "LE0/a;", "plusManager", "Lp2/e;", "bus", "Lp2/M;", "threading", "<init>", "(Ls1/h;LE0/a;Lp2/e;Lp2/M;)V", "Lm6/E;", "onCleared", "()V", "j", "k", "LE0/a$c;", NotificationCompat.CATEGORY_EVENT, "h", "(LE0/a$c;)V", "LH0/j;", IntegerTokenConverter.CONVERTER_KEY, "(LH0/j;)V", "LH0/i;", "state", "Lb2/a$c;", "g", "(LH0/i;)Lb2/a$c;", "a", "Ls1/h;", "b", "LE0/a;", "c", "Lp2/e;", "Lc4/h;", DateTokenConverter.CONVERTER_KEY, "Lc4/h;", "f", "()Lc4/h;", "configurationLiveData", "Lp2/K;", "e", "Lp2/K;", "singleThread", "Ljava/util/ArrayList;", "Ls2/a;", "Lkotlin/collections/ArrayList;", "Ljava/util/ArrayList;", "subscriptions", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class TvAboutLicenseViewModel extends ViewModel {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Links links;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final PlusManager plusManager;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final Bus bus;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final RealTimeLiveData<c> configurationLiveData;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final SerialWorkExecutor singleThread;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final ArrayList<Subscription2> subscriptions;

    /* JADX INFO: renamed from: b2.a$a */
    /* JADX INFO: compiled from: TvAboutLicenseViewModel.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public /* synthetic */ class a extends FunctionReferenceImpl implements Function1<PlusStateChanged, Unit> {
        public a(Object obj) {
            super(1, obj, TvAboutLicenseViewModel.class, "onPlusStateChanged", "onPlusStateChanged(Lcom/adguard/android/management/plus/support/PlusStateChanged;)V", 0);
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(PlusStateChanged plusStateChanged) {
            m9683t(plusStateChanged);
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: t */
        public final void m9683t(PlusStateChanged p9) {
            Intrinsics.m19859f(p9, "p0");
            ((TvAboutLicenseViewModel) this.receiver).m9680i(p9);
        }
    }

    /* JADX INFO: renamed from: b2.a$b */
    /* JADX INFO: compiled from: TvAboutLicenseViewModel.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public /* synthetic */ class b extends FunctionReferenceImpl implements Function1<PlusManager.c, Unit> {
        public b(Object obj) {
            super(1, obj, TvAboutLicenseViewModel.class, "onFailedResetLicenseEvent", "onFailedResetLicenseEvent(Lcom/adguard/android/management/plus/PlusManager$FailedResetLicenseEvent;)V", 0);
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(PlusManager.c cVar) {
            m9684t(cVar);
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: t */
        public final void m9684t(PlusManager.c p9) {
            Intrinsics.m19859f(p9, "p0");
            ((TvAboutLicenseViewModel) this.receiver).m9679h(p9);
        }
    }

    /* JADX INFO: renamed from: b2.a$c */
    /* JADX INFO: compiled from: TvAboutLicenseViewModel.kt */
    @Metadata(m19801d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0004\b\t\n\u000b¨\u0006\f"}, m19802d2 = {"Lb2/a$c;", "", "<init>", "()V", "a", "b", "c", DateTokenConverter.CONVERTER_KEY, "Lb2/a$c$a;", "Lb2/a$c$b;", "Lb2/a$c$c;", "Lb2/a$c$d;", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static abstract class c {

        /* JADX INFO: renamed from: b2.a$c$a */
        /* JADX INFO: compiled from: TvAboutLicenseViewModel.kt */
        @Metadata(m19801d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m19802d2 = {"Lb2/a$c$a;", "Lb2/a$c;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
        public static final /* data */ class a extends c {

            /* JADX INFO: renamed from: a */
            public static final a f7888a = new a();

            public a() {
                super(null);
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof a);
            }

            public int hashCode() {
                return -878263865;
            }

            public String toString() {
                return "FailedResetLicense";
            }
        }

        /* JADX INFO: renamed from: b2.a$c$b */
        /* JADX INFO: compiled from: TvAboutLicenseViewModel.kt */
        @Metadata(m19801d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m19802d2 = {"Lb2/a$c$b;", "Lb2/a$c;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
        public static final /* data */ class b extends c {

            /* JADX INFO: renamed from: a */
            public static final b f7889a = new b();

            public b() {
                super(null);
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof b);
            }

            public int hashCode() {
                return -1370953501;
            }

            public String toString() {
                return "Refresh";
            }
        }

        /* JADX INFO: renamed from: b2.a$c$c, reason: collision with other inner class name */
        /* JADX INFO: compiled from: TvAboutLicenseViewModel.kt */
        @Metadata(m19801d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\b\u0004\u0005\u0006\u0007\b\t\n\u000bB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\b\f\r\u000e\u000f\u0010\u0011\u0012\u0013¨\u0006\u0014"}, m19802d2 = {"Lb2/a$c$c;", "Lb2/a$c;", "<init>", "()V", "a", "b", "c", DateTokenConverter.CONVERTER_KEY, "e", "f", "g", "h", "Lb2/a$c$c$a;", "Lb2/a$c$c$b;", "Lb2/a$c$c$c;", "Lb2/a$c$c$d;", "Lb2/a$c$c$e;", "Lb2/a$c$c$f;", "Lb2/a$c$c$g;", "Lb2/a$c$c$h;", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
        public static abstract class AbstractC7752c extends c {

            /* JADX INFO: renamed from: b2.a$c$c$a, reason: from toString */
            /* JADX INFO: compiled from: TvAboutLicenseViewModel.kt */
            @Metadata(m19801d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0007¨\u0006\u0012"}, m19802d2 = {"Lb2/a$c$c$a;", "Lb2/a$c$c;", "", "licenseKey", "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
            public static final /* data */ class CachedPaid extends AbstractC7752c {

                /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
                public final String licenseKey;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public CachedPaid(String licenseKey) {
                    super(null);
                    Intrinsics.m19859f(licenseKey, "licenseKey");
                    this.licenseKey = licenseKey;
                }

                /* JADX INFO: renamed from: a, reason: from getter */
                public final String getLicenseKey() {
                    return this.licenseKey;
                }

                public boolean equals(Object other) {
                    if (this == other) {
                        return true;
                    }
                    return (other instanceof CachedPaid) && Intrinsics.m19854a(this.licenseKey, ((CachedPaid) other).licenseKey);
                }

                public int hashCode() {
                    return this.licenseKey.hashCode();
                }

                public String toString() {
                    return "CachedPaid(licenseKey=" + this.licenseKey + ")";
                }
            }

            /* JADX INFO: renamed from: b2.a$c$c$b */
            /* JADX INFO: compiled from: TvAboutLicenseViewModel.kt */
            @Metadata(m19801d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m19802d2 = {"Lb2/a$c$c$b;", "Lb2/a$c$c;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
            public static final /* data */ class b extends AbstractC7752c {

                /* JADX INFO: renamed from: a */
                public static final b f7891a = new b();

                public b() {
                    super(null);
                }

                public boolean equals(Object other) {
                    return this == other || (other instanceof b);
                }

                public int hashCode() {
                    return 947852145;
                }

                public String toString() {
                    return "ExpiredLicense";
                }
            }

            /* JADX INFO: renamed from: b2.a$c$c$c, reason: collision with other inner class name */
            /* JADX INFO: compiled from: TvAboutLicenseViewModel.kt */
            @Metadata(m19801d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m19802d2 = {"Lb2/a$c$c$c;", "Lb2/a$c$c;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
            public static final /* data */ class C7753c extends AbstractC7752c {

                /* JADX INFO: renamed from: a */
                public static final C7753c f7892a = new C7753c();

                public C7753c() {
                    super(null);
                }

                public boolean equals(Object other) {
                    return this == other || (other instanceof C7753c);
                }

                public int hashCode() {
                    return -1528780218;
                }

                public String toString() {
                    return "ExpiredTrial";
                }
            }

            /* JADX INFO: renamed from: b2.a$c$c$d */
            /* JADX INFO: compiled from: TvAboutLicenseViewModel.kt */
            @Metadata(m19801d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m19802d2 = {"Lb2/a$c$c$d;", "Lb2/a$c$c;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
            public static final /* data */ class d extends AbstractC7752c {

                /* JADX INFO: renamed from: a */
                public static final d f7893a = new d();

                public d() {
                    super(null);
                }

                public boolean equals(Object other) {
                    return this == other || (other instanceof d);
                }

                public int hashCode() {
                    return -1183990079;
                }

                public String toString() {
                    return "Free";
                }
            }

            /* JADX INFO: renamed from: b2.a$c$c$e, reason: from toString */
            /* JADX INFO: compiled from: TvAboutLicenseViewModel.kt */
            @Metadata(m19801d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\u0000\n\u0002\b\u0015\b\u0086\b\u0018\u00002\u00020\u0001BS\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\u000b\u001a\u00020\t\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000e\u001a\u00020\f\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0018\u001a\u00020\f2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u001e\u0010 R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b!\u0010\u0015R\u0017\u0010\b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b#\u0010\"\u001a\u0004\b$\u0010\u0015R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b%\u0010\u0013R\u0017\u0010\u000b\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b$\u0010&\u001a\u0004\b#\u0010\u0013R\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\u001c\u0010'\u001a\u0004\b(\u0010)R\u0017\u0010\u000e\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b*\u0010'\u001a\u0004\b*\u0010)R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b(\u0010&\u001a\u0004\b\u001a\u0010\u0013¨\u0006+"}, m19802d2 = {"Lb2/a$c$c$e;", "Lb2/a$c$c;", "LH0/i$m;", "licenseType", "LH0/i$l;", "duration", "", "licenseDeviceCount", "licenseMaxDeviceCount", "", "licenseKeyOwner", "licenseKey", "", "upgradedFromTrial", "needHidePositiveButton", "bindLicenseUrl", "<init>", "(LH0/i$m;LH0/i$l;IILjava/lang/String;Ljava/lang/String;ZZLjava/lang/String;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "a", "LH0/i$m;", "g", "()LH0/i$m;", "b", "LH0/i$l;", "()LH0/i$l;", "c", "I", DateTokenConverter.CONVERTER_KEY, "f", "e", "Ljava/lang/String;", "Z", IntegerTokenConverter.CONVERTER_KEY, "()Z", "h", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
            public static final /* data */ class PaidLicense extends AbstractC7752c {

                /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
                public final PlusState.m licenseType;

                /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
                public final PlusState.l duration;

                /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
                public final int licenseDeviceCount;

                /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
                public final int licenseMaxDeviceCount;

                /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
                public final String licenseKeyOwner;

                /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
                public final String licenseKey;

                /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
                public final boolean upgradedFromTrial;

                /* JADX INFO: renamed from: h, reason: from kotlin metadata and from toString */
                public final boolean needHidePositiveButton;

                /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
                public final String bindLicenseUrl;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public PaidLicense(PlusState.m licenseType, PlusState.l duration, int i9, int i10, String str, String licenseKey, boolean z9, boolean z10, String str2) {
                    super(null);
                    Intrinsics.m19859f(licenseType, "licenseType");
                    Intrinsics.m19859f(duration, "duration");
                    Intrinsics.m19859f(licenseKey, "licenseKey");
                    this.licenseType = licenseType;
                    this.duration = duration;
                    this.licenseDeviceCount = i9;
                    this.licenseMaxDeviceCount = i10;
                    this.licenseKeyOwner = str;
                    this.licenseKey = licenseKey;
                    this.upgradedFromTrial = z9;
                    this.needHidePositiveButton = z10;
                    this.bindLicenseUrl = str2;
                }

                /* JADX INFO: renamed from: a, reason: from getter */
                public final String getBindLicenseUrl() {
                    return this.bindLicenseUrl;
                }

                /* JADX INFO: renamed from: b, reason: from getter */
                public final PlusState.l getDuration() {
                    return this.duration;
                }

                /* JADX INFO: renamed from: c, reason: from getter */
                public final int getLicenseDeviceCount() {
                    return this.licenseDeviceCount;
                }

                /* JADX INFO: renamed from: d, reason: from getter */
                public final String getLicenseKey() {
                    return this.licenseKey;
                }

                /* JADX INFO: renamed from: e, reason: from getter */
                public final String getLicenseKeyOwner() {
                    return this.licenseKeyOwner;
                }

                public boolean equals(Object other) {
                    if (this == other) {
                        return true;
                    }
                    if (!(other instanceof PaidLicense)) {
                        return false;
                    }
                    PaidLicense paidLicense = (PaidLicense) other;
                    return this.licenseType == paidLicense.licenseType && Intrinsics.m19854a(this.duration, paidLicense.duration) && this.licenseDeviceCount == paidLicense.licenseDeviceCount && this.licenseMaxDeviceCount == paidLicense.licenseMaxDeviceCount && Intrinsics.m19854a(this.licenseKeyOwner, paidLicense.licenseKeyOwner) && Intrinsics.m19854a(this.licenseKey, paidLicense.licenseKey) && this.upgradedFromTrial == paidLicense.upgradedFromTrial && this.needHidePositiveButton == paidLicense.needHidePositiveButton && Intrinsics.m19854a(this.bindLicenseUrl, paidLicense.bindLicenseUrl);
                }

                /* JADX INFO: renamed from: f, reason: from getter */
                public final int getLicenseMaxDeviceCount() {
                    return this.licenseMaxDeviceCount;
                }

                /* JADX INFO: renamed from: g, reason: from getter */
                public final PlusState.m getLicenseType() {
                    return this.licenseType;
                }

                /* JADX INFO: renamed from: h, reason: from getter */
                public final boolean getNeedHidePositiveButton() {
                    return this.needHidePositiveButton;
                }

                public int hashCode() {
                    int iHashCode = ((((((this.licenseType.hashCode() * 31) + this.duration.hashCode()) * 31) + Integer.hashCode(this.licenseDeviceCount)) * 31) + Integer.hashCode(this.licenseMaxDeviceCount)) * 31;
                    String str = this.licenseKeyOwner;
                    int iHashCode2 = (((((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.licenseKey.hashCode()) * 31) + Boolean.hashCode(this.upgradedFromTrial)) * 31) + Boolean.hashCode(this.needHidePositiveButton)) * 31;
                    String str2 = this.bindLicenseUrl;
                    return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
                }

                /* JADX INFO: renamed from: i, reason: from getter */
                public final boolean getUpgradedFromTrial() {
                    return this.upgradedFromTrial;
                }

                public String toString() {
                    return "PaidLicense(licenseType=" + this.licenseType + ", duration=" + this.duration + ", licenseDeviceCount=" + this.licenseDeviceCount + ", licenseMaxDeviceCount=" + this.licenseMaxDeviceCount + ", licenseKeyOwner=" + this.licenseKeyOwner + ", licenseKey=" + this.licenseKey + ", upgradedFromTrial=" + this.upgradedFromTrial + ", needHidePositiveButton=" + this.needHidePositiveButton + ", bindLicenseUrl=" + this.bindLicenseUrl + ")";
                }
            }

            /* JADX INFO: renamed from: b2.a$c$c$f, reason: from toString */
            /* JADX INFO: compiled from: TvAboutLicenseViewModel.kt */
            @Metadata(m19801d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u0000\n\u0002\b\u0017\b\u0086\b\u0018\u00002\u00020\u0001BS\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\u0006\u0010\r\u001a\u00020\u000b\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u0019\u001a\u00020\u000e2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b\u001f\u0010!R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b\"\u0010$R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b%\u0010\u0016R\u0017\u0010\n\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b'\u0010&\u001a\u0004\b(\u0010\u0016R\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b)\u0010\u0014R\u0017\u0010\r\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b(\u0010*\u001a\u0004\b'\u0010\u0014R\u0017\u0010\u000f\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b\u001d\u0010+\u001a\u0004\b,\u0010-R\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b,\u0010*\u001a\u0004\b\u001b\u0010\u0014¨\u0006."}, m19802d2 = {"Lb2/a$c$c$f;", "Lb2/a$c$c;", "LH0/i$r;", "subscriptionType", "LH0/i$q;", "duration", "Ljava/util/Date;", "expirationDate", "", "licenseDeviceCount", "licenseMaxDeviceCount", "", "licenseKeyOwner", "licenseKey", "", "upgradedFromTrial", "bindLicenseUrl", "<init>", "(LH0/i$r;LH0/i$q;Ljava/util/Date;IILjava/lang/String;Ljava/lang/String;ZLjava/lang/String;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "a", "LH0/i$r;", "h", "()LH0/i$r;", "b", "LH0/i$q;", "()LH0/i$q;", "c", "Ljava/util/Date;", "()Ljava/util/Date;", DateTokenConverter.CONVERTER_KEY, "I", "e", "g", "f", "Ljava/lang/String;", "Z", IntegerTokenConverter.CONVERTER_KEY, "()Z", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
            public static final /* data */ class PaidSubscription extends AbstractC7752c {

                /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
                public final PlusState.r subscriptionType;

                /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
                public final PlusState.q duration;

                /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
                public final Date expirationDate;

                /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
                public final int licenseDeviceCount;

                /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
                public final int licenseMaxDeviceCount;

                /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
                public final String licenseKeyOwner;

                /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
                public final String licenseKey;

                /* JADX INFO: renamed from: h, reason: from kotlin metadata and from toString */
                public final boolean upgradedFromTrial;

                /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
                public final String bindLicenseUrl;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public PaidSubscription(PlusState.r subscriptionType, PlusState.q duration, Date expirationDate, int i9, int i10, String str, String licenseKey, boolean z9, String str2) {
                    super(null);
                    Intrinsics.m19859f(subscriptionType, "subscriptionType");
                    Intrinsics.m19859f(duration, "duration");
                    Intrinsics.m19859f(expirationDate, "expirationDate");
                    Intrinsics.m19859f(licenseKey, "licenseKey");
                    this.subscriptionType = subscriptionType;
                    this.duration = duration;
                    this.expirationDate = expirationDate;
                    this.licenseDeviceCount = i9;
                    this.licenseMaxDeviceCount = i10;
                    this.licenseKeyOwner = str;
                    this.licenseKey = licenseKey;
                    this.upgradedFromTrial = z9;
                    this.bindLicenseUrl = str2;
                }

                /* JADX INFO: renamed from: a, reason: from getter */
                public final String getBindLicenseUrl() {
                    return this.bindLicenseUrl;
                }

                /* JADX INFO: renamed from: b, reason: from getter */
                public final PlusState.q getDuration() {
                    return this.duration;
                }

                /* JADX INFO: renamed from: c, reason: from getter */
                public final Date getExpirationDate() {
                    return this.expirationDate;
                }

                /* JADX INFO: renamed from: d, reason: from getter */
                public final int getLicenseDeviceCount() {
                    return this.licenseDeviceCount;
                }

                /* JADX INFO: renamed from: e, reason: from getter */
                public final String getLicenseKey() {
                    return this.licenseKey;
                }

                public boolean equals(Object other) {
                    if (this == other) {
                        return true;
                    }
                    if (!(other instanceof PaidSubscription)) {
                        return false;
                    }
                    PaidSubscription paidSubscription = (PaidSubscription) other;
                    return this.subscriptionType == paidSubscription.subscriptionType && this.duration == paidSubscription.duration && Intrinsics.m19854a(this.expirationDate, paidSubscription.expirationDate) && this.licenseDeviceCount == paidSubscription.licenseDeviceCount && this.licenseMaxDeviceCount == paidSubscription.licenseMaxDeviceCount && Intrinsics.m19854a(this.licenseKeyOwner, paidSubscription.licenseKeyOwner) && Intrinsics.m19854a(this.licenseKey, paidSubscription.licenseKey) && this.upgradedFromTrial == paidSubscription.upgradedFromTrial && Intrinsics.m19854a(this.bindLicenseUrl, paidSubscription.bindLicenseUrl);
                }

                /* JADX INFO: renamed from: f, reason: from getter */
                public final String getLicenseKeyOwner() {
                    return this.licenseKeyOwner;
                }

                /* JADX INFO: renamed from: g, reason: from getter */
                public final int getLicenseMaxDeviceCount() {
                    return this.licenseMaxDeviceCount;
                }

                /* JADX INFO: renamed from: h, reason: from getter */
                public final PlusState.r getSubscriptionType() {
                    return this.subscriptionType;
                }

                public int hashCode() {
                    int iHashCode = ((((((((this.subscriptionType.hashCode() * 31) + this.duration.hashCode()) * 31) + this.expirationDate.hashCode()) * 31) + Integer.hashCode(this.licenseDeviceCount)) * 31) + Integer.hashCode(this.licenseMaxDeviceCount)) * 31;
                    String str = this.licenseKeyOwner;
                    int iHashCode2 = (((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.licenseKey.hashCode()) * 31) + Boolean.hashCode(this.upgradedFromTrial)) * 31;
                    String str2 = this.bindLicenseUrl;
                    return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
                }

                /* JADX INFO: renamed from: i, reason: from getter */
                public final boolean getUpgradedFromTrial() {
                    return this.upgradedFromTrial;
                }

                public String toString() {
                    return "PaidSubscription(subscriptionType=" + this.subscriptionType + ", duration=" + this.duration + ", expirationDate=" + this.expirationDate + ", licenseDeviceCount=" + this.licenseDeviceCount + ", licenseMaxDeviceCount=" + this.licenseMaxDeviceCount + ", licenseKeyOwner=" + this.licenseKeyOwner + ", licenseKey=" + this.licenseKey + ", upgradedFromTrial=" + this.upgradedFromTrial + ", bindLicenseUrl=" + this.bindLicenseUrl + ")";
                }
            }

            /* JADX INFO: renamed from: b2.a$c$c$g, reason: from toString */
            /* JADX INFO: compiled from: TvAboutLicenseViewModel.kt */
            @Metadata(m19801d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u0000\n\u0002\b\u0017\b\u0086\b\u0018\u00002\u00020\u0001BS\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u0019\u001a\u00020\u000e2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\u0016R\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b!\u0010 \u001a\u0004\b\"\u0010\u0016R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010\u0014R\u0017\u0010\t\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b%\u0010$\u001a\u0004\b#\u0010\u0014R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\"\u0010&\u001a\u0004\b'\u0010(R\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b'\u0010)\u001a\u0004\b\u001f\u0010*R\u0017\u0010\u000f\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b\u001d\u0010+\u001a\u0004\b,\u0010-R\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b,\u0010$\u001a\u0004\b\u001b\u0010\u0014¨\u0006."}, m19802d2 = {"Lb2/a$c$c$g;", "Lb2/a$c$c;", "LH0/i$r;", "subscriptionType", "", "licenseDeviceCount", "licenseMaxDeviceCount", "", "licenseKeyOwner", "licenseKey", "Ljava/util/Date;", "nextBillDate", "LH0/i$q;", "duration", "", "upgradedFromTrial", "bindLicenseUrl", "<init>", "(LH0/i$r;IILjava/lang/String;Ljava/lang/String;Ljava/util/Date;LH0/i$q;ZLjava/lang/String;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "a", "LH0/i$r;", "h", "()LH0/i$r;", "b", "I", "c", "f", DateTokenConverter.CONVERTER_KEY, "Ljava/lang/String;", "e", "Ljava/util/Date;", "g", "()Ljava/util/Date;", "LH0/i$q;", "()LH0/i$q;", "Z", IntegerTokenConverter.CONVERTER_KEY, "()Z", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
            public static final /* data */ class PastDueSubscription extends AbstractC7752c {

                /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
                public final PlusState.r subscriptionType;

                /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
                public final int licenseDeviceCount;

                /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
                public final int licenseMaxDeviceCount;

                /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
                public final String licenseKeyOwner;

                /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
                public final String licenseKey;

                /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
                public final Date nextBillDate;

                /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
                public final PlusState.q duration;

                /* JADX INFO: renamed from: h, reason: from kotlin metadata and from toString */
                public final boolean upgradedFromTrial;

                /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
                public final String bindLicenseUrl;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public PastDueSubscription(PlusState.r subscriptionType, int i9, int i10, String str, String licenseKey, Date nextBillDate, PlusState.q duration, boolean z9, String str2) {
                    super(null);
                    Intrinsics.m19859f(subscriptionType, "subscriptionType");
                    Intrinsics.m19859f(licenseKey, "licenseKey");
                    Intrinsics.m19859f(nextBillDate, "nextBillDate");
                    Intrinsics.m19859f(duration, "duration");
                    this.subscriptionType = subscriptionType;
                    this.licenseDeviceCount = i9;
                    this.licenseMaxDeviceCount = i10;
                    this.licenseKeyOwner = str;
                    this.licenseKey = licenseKey;
                    this.nextBillDate = nextBillDate;
                    this.duration = duration;
                    this.upgradedFromTrial = z9;
                    this.bindLicenseUrl = str2;
                }

                /* JADX INFO: renamed from: a, reason: from getter */
                public final String getBindLicenseUrl() {
                    return this.bindLicenseUrl;
                }

                /* JADX INFO: renamed from: b, reason: from getter */
                public final PlusState.q getDuration() {
                    return this.duration;
                }

                /* JADX INFO: renamed from: c, reason: from getter */
                public final int getLicenseDeviceCount() {
                    return this.licenseDeviceCount;
                }

                /* JADX INFO: renamed from: d, reason: from getter */
                public final String getLicenseKey() {
                    return this.licenseKey;
                }

                /* JADX INFO: renamed from: e, reason: from getter */
                public final String getLicenseKeyOwner() {
                    return this.licenseKeyOwner;
                }

                public boolean equals(Object other) {
                    if (this == other) {
                        return true;
                    }
                    if (!(other instanceof PastDueSubscription)) {
                        return false;
                    }
                    PastDueSubscription pastDueSubscription = (PastDueSubscription) other;
                    return this.subscriptionType == pastDueSubscription.subscriptionType && this.licenseDeviceCount == pastDueSubscription.licenseDeviceCount && this.licenseMaxDeviceCount == pastDueSubscription.licenseMaxDeviceCount && Intrinsics.m19854a(this.licenseKeyOwner, pastDueSubscription.licenseKeyOwner) && Intrinsics.m19854a(this.licenseKey, pastDueSubscription.licenseKey) && Intrinsics.m19854a(this.nextBillDate, pastDueSubscription.nextBillDate) && this.duration == pastDueSubscription.duration && this.upgradedFromTrial == pastDueSubscription.upgradedFromTrial && Intrinsics.m19854a(this.bindLicenseUrl, pastDueSubscription.bindLicenseUrl);
                }

                /* JADX INFO: renamed from: f, reason: from getter */
                public final int getLicenseMaxDeviceCount() {
                    return this.licenseMaxDeviceCount;
                }

                /* JADX INFO: renamed from: g, reason: from getter */
                public final Date getNextBillDate() {
                    return this.nextBillDate;
                }

                /* JADX INFO: renamed from: h, reason: from getter */
                public final PlusState.r getSubscriptionType() {
                    return this.subscriptionType;
                }

                public int hashCode() {
                    int iHashCode = ((((this.subscriptionType.hashCode() * 31) + Integer.hashCode(this.licenseDeviceCount)) * 31) + Integer.hashCode(this.licenseMaxDeviceCount)) * 31;
                    String str = this.licenseKeyOwner;
                    int iHashCode2 = (((((((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.licenseKey.hashCode()) * 31) + this.nextBillDate.hashCode()) * 31) + this.duration.hashCode()) * 31) + Boolean.hashCode(this.upgradedFromTrial)) * 31;
                    String str2 = this.bindLicenseUrl;
                    return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
                }

                /* JADX INFO: renamed from: i, reason: from getter */
                public final boolean getUpgradedFromTrial() {
                    return this.upgradedFromTrial;
                }

                public String toString() {
                    return "PastDueSubscription(subscriptionType=" + this.subscriptionType + ", licenseDeviceCount=" + this.licenseDeviceCount + ", licenseMaxDeviceCount=" + this.licenseMaxDeviceCount + ", licenseKeyOwner=" + this.licenseKeyOwner + ", licenseKey=" + this.licenseKey + ", nextBillDate=" + this.nextBillDate + ", duration=" + this.duration + ", upgradedFromTrial=" + this.upgradedFromTrial + ", bindLicenseUrl=" + this.bindLicenseUrl + ")";
                }
            }

            /* JADX INFO: renamed from: b2.a$c$c$h, reason: from toString */
            /* JADX INFO: compiled from: TvAboutLicenseViewModel.kt */
            @Metadata(m19801d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\b\u0086\b\u0018\u00002\u00020\u0001B9\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0018\u0010\u001aR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0019\u001a\u0004\b\u001c\u0010\u001aR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001d\u0010\rR\u0019\u0010\t\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001e\u001a\u0004\b\u001b\u0010\r¨\u0006\u001f"}, m19802d2 = {"Lb2/a$c$c$h;", "Lb2/a$c$c;", "Ljava/util/Date;", "expirationDate", "", "licenseDeviceCount", "licenseMaxDeviceCount", "", "licenseKeyOwner", "licenseKey", "<init>", "(Ljava/util/Date;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/util/Date;", "()Ljava/util/Date;", "b", "Ljava/lang/Integer;", "()Ljava/lang/Integer;", "c", "e", DateTokenConverter.CONVERTER_KEY, "Ljava/lang/String;", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
            public static final /* data */ class Trial extends AbstractC7752c {

                /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
                public final Date expirationDate;

                /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
                public final Integer licenseDeviceCount;

                /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
                public final Integer licenseMaxDeviceCount;

                /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
                public final String licenseKeyOwner;

                /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
                public final String licenseKey;

                public Trial(Date date, Integer num, Integer num2, String str, String str2) {
                    super(null);
                    this.expirationDate = date;
                    this.licenseDeviceCount = num;
                    this.licenseMaxDeviceCount = num2;
                    this.licenseKeyOwner = str;
                    this.licenseKey = str2;
                }

                /* JADX INFO: renamed from: a, reason: from getter */
                public final Date getExpirationDate() {
                    return this.expirationDate;
                }

                /* JADX INFO: renamed from: b, reason: from getter */
                public final Integer getLicenseDeviceCount() {
                    return this.licenseDeviceCount;
                }

                /* JADX INFO: renamed from: c, reason: from getter */
                public final String getLicenseKey() {
                    return this.licenseKey;
                }

                /* JADX INFO: renamed from: d, reason: from getter */
                public final String getLicenseKeyOwner() {
                    return this.licenseKeyOwner;
                }

                /* JADX INFO: renamed from: e, reason: from getter */
                public final Integer getLicenseMaxDeviceCount() {
                    return this.licenseMaxDeviceCount;
                }

                public boolean equals(Object other) {
                    if (this == other) {
                        return true;
                    }
                    if (!(other instanceof Trial)) {
                        return false;
                    }
                    Trial trial = (Trial) other;
                    return Intrinsics.m19854a(this.expirationDate, trial.expirationDate) && Intrinsics.m19854a(this.licenseDeviceCount, trial.licenseDeviceCount) && Intrinsics.m19854a(this.licenseMaxDeviceCount, trial.licenseMaxDeviceCount) && Intrinsics.m19854a(this.licenseKeyOwner, trial.licenseKeyOwner) && Intrinsics.m19854a(this.licenseKey, trial.licenseKey);
                }

                public int hashCode() {
                    Date date = this.expirationDate;
                    int iHashCode = (date == null ? 0 : date.hashCode()) * 31;
                    Integer num = this.licenseDeviceCount;
                    int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
                    Integer num2 = this.licenseMaxDeviceCount;
                    int iHashCode3 = (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
                    String str = this.licenseKeyOwner;
                    int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
                    String str2 = this.licenseKey;
                    return iHashCode4 + (str2 != null ? str2.hashCode() : 0);
                }

                public String toString() {
                    return "Trial(expirationDate=" + this.expirationDate + ", licenseDeviceCount=" + this.licenseDeviceCount + ", licenseMaxDeviceCount=" + this.licenseMaxDeviceCount + ", licenseKeyOwner=" + this.licenseKeyOwner + ", licenseKey=" + this.licenseKey + ")";
                }
            }

            public /* synthetic */ AbstractC7752c(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public AbstractC7752c() {
                super(null);
            }
        }

        /* JADX INFO: renamed from: b2.a$c$d */
        /* JADX INFO: compiled from: TvAboutLicenseViewModel.kt */
        @Metadata(m19801d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m19802d2 = {"Lb2/a$c$d;", "Lb2/a$c;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
        public static final /* data */ class d extends c {

            /* JADX INFO: renamed from: a */
            public static final d f7926a = new d();

            public d() {
                super(null);
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof d);
            }

            public int hashCode() {
                return 1553728082;
            }

            public String toString() {
                return "Unknown";
            }
        }

        public c() {
        }

        public /* synthetic */ c(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: b2.a$d */
    /* JADX INFO: compiled from: TvAboutLicenseViewModel.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00002\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m19802d2 = {"", Action.KEY_ATTRIBUTE, "a", "(Ljava/lang/String;)Ljava/lang/String;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class d extends Lambda implements Function1<String, String> {
        public d() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke(String str) {
            Links links = TvAboutLicenseViewModel.this.links;
            if (str == null) {
                return null;
            }
            return links.mo15070k(str);
        }
    }

    /* JADX INFO: renamed from: b2.a$e */
    /* JADX INFO: compiled from: TvAboutLicenseViewModel.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class e extends Lambda implements InterfaceC0107a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ PlusStateChanged f7929i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(PlusStateChanged plusStateChanged) {
            super(0);
            this.f7929i = plusStateChanged;
        }

        @Override // p016B6.InterfaceC0107a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            TvAboutLicenseViewModel.this.m9677f().postValue(TvAboutLicenseViewModel.this.m9678g(this.f7929i.getNew()));
        }
    }

    /* JADX INFO: renamed from: b2.a$f */
    /* JADX INFO: compiled from: TvAboutLicenseViewModel.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class f extends Lambda implements InterfaceC0107a<Unit> {
        public f() {
            super(0);
        }

        @Override // p016B6.InterfaceC0107a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            TvAboutLicenseViewModel.this.m9677f().postValue(TvAboutLicenseViewModel.this.m9678g(TvAboutLicenseViewModel.this.plusManager.mo1109L1()));
            TvAboutLicenseViewModel.this.m9677f().postValue(TvAboutLicenseViewModel.this.m9678g(TvAboutLicenseViewModel.this.plusManager.mo1111Y0(PlusManager.a.b.C7664b.f924a, new PlusManager.e.Retry(0, 1, null))));
        }
    }

    /* JADX INFO: renamed from: b2.a$g */
    /* JADX INFO: compiled from: TvAboutLicenseViewModel.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class g extends Lambda implements InterfaceC0107a<Unit> {
        public g() {
            super(0);
        }

        @Override // p016B6.InterfaceC0107a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            TvAboutLicenseViewModel.this.m9677f().postValue(c.b.f7889a);
            TvAboutLicenseViewModel.this.m9677f().postValue(TvAboutLicenseViewModel.this.m9678g(TvAboutLicenseViewModel.this.plusManager.mo1111Y0(PlusManager.a.b.C7664b.f924a, new PlusManager.e.Retry(0, 1, null))));
        }
    }

    public TvAboutLicenseViewModel(Links links, PlusManager plusManager, Bus bus, Threading threading) {
        Intrinsics.m19859f(links, "links");
        Intrinsics.m19859f(plusManager, "plusManager");
        Intrinsics.m19859f(bus, "bus");
        Intrinsics.m19859f(threading, "threading");
        this.links = links;
        this.plusManager = plusManager;
        this.bus = bus;
        this.configurationLiveData = new RealTimeLiveData<>();
        this.singleThread = threading.mo22973b("tv-about-license");
        ArrayList<Subscription2> arrayList = new ArrayList<>();
        this.subscriptions = arrayList;
        arrayList.add(bus.mo23021c(Reflection.m19809b(PlusStateChanged.class), false, false, true, new a(this)));
        arrayList.add(bus.mo23021c(Reflection.m19809b(PlusManager.c.class), true, true, true, new b(this)));
    }

    /* JADX INFO: renamed from: f */
    public final RealTimeLiveData<c> m9677f() {
        return this.configurationLiveData;
    }

    /* JADX INFO: renamed from: g */
    public final c m9678g(PlusState state) {
        c cachedPaid;
        d dVar = new d();
        if (state == null || (state instanceof PlusState.t)) {
            return c.d.f7926a;
        }
        if ((state instanceof PlusState.a) || (state instanceof PlusState.BlockedLicense) || (state instanceof PlusState.ExpiredLicense)) {
            return c.AbstractC7752c.b.f7891a;
        }
        if ((state instanceof PlusState.Free) || (state instanceof PlusState.d)) {
            return c.AbstractC7752c.d.f7893a;
        }
        if ((state instanceof PlusState.BlockedTrial) || (state instanceof PlusState.ExpiredTrial)) {
            return c.AbstractC7752c.C7753c.f7892a;
        }
        if (state instanceof PlusState.CachedTrial) {
            cachedPaid = new c.AbstractC7752c.Trial(((PlusState.CachedTrial) state).getExpirationDate(), null, null, null, null);
        } else if (state instanceof PlusState.Trial) {
            PlusState.Trial trial = (PlusState.Trial) state;
            cachedPaid = new c.AbstractC7752c.Trial(trial.getExpirationDate(), Integer.valueOf(trial.getLicenseDevicesCount()), Integer.valueOf(trial.getLicenseMaxDevicesCount()), trial.getLicenseKeyOwner(), trial.getLicenseKey());
        } else {
            if (state instanceof PlusState.PaidSubscription) {
                PlusState.PaidSubscription paidSubscription = (PlusState.PaidSubscription) state;
                return new c.AbstractC7752c.PaidSubscription(paidSubscription.getSubscriptionType(), paidSubscription.getSubscriptionDuration(), paidSubscription.getExpirationDate(), paidSubscription.getLicenseDevicesCount(), paidSubscription.getLicenseMaxDevicesCount(), paidSubscription.getLicenseKeyOwner(), paidSubscription.getLicenseKey(), this.configurationLiveData.getValue() instanceof c.AbstractC7752c.Trial, dVar.invoke(paidSubscription.getLicenseKey()));
            }
            if (state instanceof PlusState.PaidLicense) {
                PlusState.PaidLicense paidLicense = (PlusState.PaidLicense) state;
                return new c.AbstractC7752c.PaidLicense(paidLicense.getLicenseType(), paidLicense.getLicenseDuration(), paidLicense.getLicenseDevicesCount(), paidLicense.getLicenseMaxDevicesCount(), paidLicense.getLicenseKeyOwner(), paidLicense.getLicenseKey(), this.configurationLiveData.getValue() instanceof c.AbstractC7752c.Trial, paidLicense.getLicenseType() == PlusState.m.Family && Intrinsics.m19854a(paidLicense.getLicenseDuration(), PlusState.l.a.f1818e), dVar.invoke(paidLicense.getLicenseKey()));
            }
            if (!(state instanceof PlusState.CachedPaid)) {
                if (!(state instanceof PlusState.PastDueSubscription)) {
                    throw new NoWhenBranchMatchedException();
                }
                PlusState.PastDueSubscription pastDueSubscription = (PlusState.PastDueSubscription) state;
                return new c.AbstractC7752c.PastDueSubscription(pastDueSubscription.getSubscriptionType(), pastDueSubscription.getLicenseDevicesCount(), pastDueSubscription.getLicenseMaxDevicesCount(), pastDueSubscription.getLicenseKeyOwner(), pastDueSubscription.getLicenseKey(), pastDueSubscription.getNextBillDate(), pastDueSubscription.getSubscriptionDuration(), this.configurationLiveData.getValue() instanceof c.AbstractC7752c.Trial, dVar.invoke(pastDueSubscription.getLicenseKey()));
            }
            cachedPaid = new c.AbstractC7752c.CachedPaid(((PlusState.CachedPaid) state).getLicenseKey());
        }
        return cachedPaid;
    }

    /* JADX INFO: renamed from: h */
    public final void m9679h(PlusManager.c event) {
        this.bus.mo23023e(Reflection.m19809b(event.getClass()));
        this.configurationLiveData.setValue(c.a.f7888a);
    }

    /* JADX INFO: renamed from: i */
    public final void m9680i(PlusStateChanged event) {
        this.singleThread.mo22949a(new e(event));
    }

    /* JADX INFO: renamed from: j */
    public final void m9681j() {
        this.configurationLiveData.setValue(c.b.f7889a);
        this.singleThread.mo22949a(new f());
    }

    /* JADX INFO: renamed from: k */
    public final void m9682k() {
        this.singleThread.mo22949a(new g());
    }

    @Override // androidx.p516lifecycle.ViewModel
    public void onCleared() {
        super.onCleared();
        Bus.a.m23025b(this.bus, this.subscriptions, false, 2, null);
    }
}
