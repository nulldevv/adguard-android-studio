package p251b2;

import androidx.core.app.NotificationCompat;
import androidx.p516lifecycle.ViewModel;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.android.storage.UpdateChannel;
import java.util.ArrayList;
import p016B6.InterfaceC0107a;
import p181U0.SettingsManager;
import p263c4.RealTimeLiveData;
import p282d2.AppStoreDetector;
import p330i0.IntegrationFlowState;
import p330i0.IntegrationManager;
import p376m6.NoWhenBranchMatchedException;
import p376m6.Unit;
import p402p2.Bus;
import p402p2.SerialWorkExecutor;
import p402p2.Threading;
import p431s1.Links;
import p432s2.Subscription2;
import p456u6.EnumEntries;
import p456u6.EnumEntries2;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.FunctionReferenceImpl;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: b2.c, reason: use source file name */
/* JADX INFO: compiled from: TvAdGuardVpnViewModel.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u00192\u00020\u0001:\u0004!#%'B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0014¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0013\u001a\u00020\u0010¢\u0006\u0004\b\u0013\u0010\u0012J\r\u0010\u0014\u001a\u00020\u0010¢\u0006\u0004\b\u0014\u0010\u0012J\r\u0010\u0015\u001a\u00020\u0010¢\u0006\u0004\b\u0015\u0010\u0012J\r\u0010\u0016\u001a\u00020\u0010¢\u0006\u0004\b\u0016\u0010\u0012J\u0017\u0010\u0019\u001a\u00020\u00102\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0013\u0010\u001d\u001a\u00020\u001c*\u00020\u001bH\u0002¢\u0006\u0004\b\u001d\u0010\u001eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u0014\u0010,\u001a\u00020)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+R$\u00102\u001a\u0012\u0012\u0004\u0012\u00020.0-j\b\u0012\u0004\u0012\u00020.`/8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101R\u0018\u00105\u001a\u0004\u0018\u00010\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u00104R\u0016\u00109\u001a\u0002068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u00108R\u001d\u0010=\u001a\b\u0012\u0004\u0012\u00020\u001c0:8\u0006¢\u0006\f\n\u0004\b\u0013\u0010;\u001a\u0004\b3\u0010<R\u001d\u0010?\u001a\b\u0012\u0004\u0012\u00020>0:8\u0006¢\u0006\f\n\u0004\b\u0015\u0010;\u001a\u0004\b7\u0010<¨\u0006@"}, m19802d2 = {"Lb2/c;", "Landroidx/lifecycle/ViewModel;", "Ls1/h;", "links", "LU0/a;", "settingsManager", "Ld2/c;", "appStoreDetector", "Li0/c;", "integrationManager", "Lp2/e;", "bus", "Lp2/M;", "threading", "<init>", "(Ls1/h;LU0/a;Ld2/c;Li0/c;Lp2/e;Lp2/M;)V", "Lm6/E;", "onCleared", "()V", "j", "n", "k", "m", "Li0/c$b;", NotificationCompat.CATEGORY_EVENT, "l", "(Li0/c$b;)V", "Li0/b;", "Lb2/c$c;", "o", "(Li0/b;)Lb2/c$c;", "a", "Ls1/h;", "b", "LU0/a;", "c", "Ld2/c;", DateTokenConverter.CONVERTER_KEY, "Li0/c;", "e", "Lp2/e;", "Lp2/K;", "f", "Lp2/K;", "singleThread", "Ljava/util/ArrayList;", "Ls2/a;", "Lkotlin/collections/ArrayList;", "g", "Ljava/util/ArrayList;", "subscriptions", "h", "Li0/b;", "lastFlowState", "", IntegerTokenConverter.CONVERTER_KEY, "Z", "screenEntryUpdateRequiredDialogShown", "Lc4/h;", "Lc4/h;", "()Lc4/h;", "configurationLiveData", "Lb2/c$e;", "uiEffectLiveData", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class TvAdGuardVpnViewModel extends ViewModel {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Links links;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final SettingsManager settingsManager;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final AppStoreDetector appStoreDetector;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final IntegrationManager integrationManager;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final Bus bus;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final SerialWorkExecutor singleThread;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final ArrayList<Subscription2> subscriptions;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public IntegrationFlowState lastFlowState;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public boolean screenEntryUpdateRequiredDialogShown;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final RealTimeLiveData<c> configurationLiveData;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public final RealTimeLiveData<e> uiEffectLiveData;

    /* JADX INFO: renamed from: b2.c$a */
    /* JADX INFO: compiled from: TvAdGuardVpnViewModel.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public /* synthetic */ class a extends FunctionReferenceImpl implements Function1<IntegrationManager.IntegrationWorkStateSynchronizedEvent, Unit> {
        public a(Object obj) {
            super(1, obj, TvAdGuardVpnViewModel.class, "onIntegrationWorkStateSynchronized", "onIntegrationWorkStateSynchronized(Lcom/adguard/android/management/integration/IntegrationManager$IntegrationWorkStateSynchronizedEvent;)V", 0);
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(IntegrationManager.IntegrationWorkStateSynchronizedEvent integrationWorkStateSynchronizedEvent) {
            m9745t(integrationWorkStateSynchronizedEvent);
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: t */
        public final void m9745t(IntegrationManager.IntegrationWorkStateSynchronizedEvent p9) {
            Intrinsics.m19859f(p9, "p0");
            ((TvAdGuardVpnViewModel) this.receiver).m9741l(p9);
        }
    }

    /* JADX INFO: renamed from: b2.c$c */
    /* JADX INFO: compiled from: TvAdGuardVpnViewModel.kt */
    @Metadata(m19801d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005¨\u0006\u0006"}, m19802d2 = {"Lb2/c$c;", "", "a", "b", "Lb2/c$c$a;", "Lb2/c$c$b;", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public interface c {

        /* JADX INFO: renamed from: b2.c$c$a */
        /* JADX INFO: compiled from: TvAdGuardVpnViewModel.kt */
        @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m19802d2 = {"Lb2/c$c$a;", "Lb2/c$c;", "<init>", "()V", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
        public static final class a implements c {

            /* JADX INFO: renamed from: a */
            public static final a f7960a = new a();
        }

        /* JADX INFO: renamed from: b2.c$c$b, reason: from toString */
        /* JADX INFO: compiled from: TvAdGuardVpnViewModel.kt */
        @Metadata(m19801d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u00022\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017¨\u0006\u0018"}, m19802d2 = {"Lb2/c$c$b;", "Lb2/c$c;", "", "checked", "Lb2/c$d;", "note", "<init>", "(ZLb2/c$d;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Z", "()Z", "b", "Lb2/c$d;", "()Lb2/c$d;", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
        public static final /* data */ class Integration implements c {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
            public final boolean checked;

            /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
            public final d note;

            public Integration(boolean z9, d note) {
                Intrinsics.m19859f(note, "note");
                this.checked = z9;
                this.note = note;
            }

            /* JADX INFO: renamed from: a, reason: from getter */
            public final boolean getChecked() {
                return this.checked;
            }

            /* JADX INFO: renamed from: b, reason: from getter */
            public final d getNote() {
                return this.note;
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Integration)) {
                    return false;
                }
                Integration integration = (Integration) other;
                return this.checked == integration.checked && this.note == integration.note;
            }

            public int hashCode() {
                return (Boolean.hashCode(this.checked) * 31) + this.note.hashCode();
            }

            public String toString() {
                return "Integration(checked=" + this.checked + ", note=" + this.note + ")";
            }
        }
    }

    /* JADX INFO: renamed from: b2.c$d */
    /* JADX INFO: compiled from: TvAdGuardVpnViewModel.kt */
    @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, m19802d2 = {"Lb2/c$d;", "", "<init>", "(Ljava/lang/String;I)V", "None", "UpdateAdGuard", "UpdateVpn", "Failure", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public enum d {
        None,
        UpdateAdGuard,
        UpdateVpn,
        Failure;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntries2.m25252a(values());

        public static EnumEntries<d> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: renamed from: b2.c$e */
    /* JADX INFO: compiled from: TvAdGuardVpnViewModel.kt */
    @Metadata(m19801d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0006\u0002\u0003\u0004\u0005\u0006\u0007\u0082\u0001\u0006\b\t\n\u000b\f\r¨\u0006\u000e"}, m19802d2 = {"Lb2/c$e;", "", "a", "b", "c", DateTokenConverter.CONVERTER_KEY, "e", "f", "Lb2/c$e$a;", "Lb2/c$e$b;", "Lb2/c$e$c;", "Lb2/c$e$d;", "Lb2/c$e$e;", "Lb2/c$e$f;", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public interface e {

        /* JADX INFO: renamed from: b2.c$e$a */
        /* JADX INFO: compiled from: TvAdGuardVpnViewModel.kt */
        @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m19802d2 = {"Lb2/c$e$a;", "Lb2/c$e;", "<init>", "()V", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
        public static final class a implements e {

            /* JADX INFO: renamed from: a */
            public static final a f7963a = new a();
        }

        /* JADX INFO: renamed from: b2.c$e$b, reason: from toString */
        /* JADX INFO: compiled from: TvAdGuardVpnViewModel.kt */
        @Metadata(m19801d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0012\u001a\u0004\b\u0011\u0010\b¨\u0006\u0014"}, m19802d2 = {"Lb2/c$e$b;", "Lb2/c$e;", "", "packageName", "downloadUrl", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "b", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
        public static final /* data */ class RedirectToMarket implements e {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
            public final String packageName;

            /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
            public final String downloadUrl;

            public RedirectToMarket(String packageName, String downloadUrl) {
                Intrinsics.m19859f(packageName, "packageName");
                Intrinsics.m19859f(downloadUrl, "downloadUrl");
                this.packageName = packageName;
                this.downloadUrl = downloadUrl;
            }

            /* JADX INFO: renamed from: a, reason: from getter */
            public final String getDownloadUrl() {
                return this.downloadUrl;
            }

            /* JADX INFO: renamed from: b, reason: from getter */
            public final String getPackageName() {
                return this.packageName;
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof RedirectToMarket)) {
                    return false;
                }
                RedirectToMarket redirectToMarket = (RedirectToMarket) other;
                return Intrinsics.m19854a(this.packageName, redirectToMarket.packageName) && Intrinsics.m19854a(this.downloadUrl, redirectToMarket.downloadUrl);
            }

            public int hashCode() {
                return (this.packageName.hashCode() * 31) + this.downloadUrl.hashCode();
            }

            public String toString() {
                return "RedirectToMarket(packageName=" + this.packageName + ", downloadUrl=" + this.downloadUrl + ")";
            }
        }

        /* JADX INFO: renamed from: b2.c$e$c */
        /* JADX INFO: compiled from: TvAdGuardVpnViewModel.kt */
        @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m19802d2 = {"Lb2/c$e$c;", "Lb2/c$e;", "<init>", "()V", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
        public static final class c implements e {

            /* JADX INFO: renamed from: a */
            public static final c f7966a = new c();
        }

        /* JADX INFO: renamed from: b2.c$e$d, reason: from toString */
        /* JADX INFO: compiled from: TvAdGuardVpnViewModel.kt */
        @Metadata(m19801d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0007¨\u0006\u0012"}, m19802d2 = {"Lb2/c$e$d;", "Lb2/c$e;", "", "downloadUrl", "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
        public static final /* data */ class ShowQrDialog implements e {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
            public final String downloadUrl;

            public ShowQrDialog(String downloadUrl) {
                Intrinsics.m19859f(downloadUrl, "downloadUrl");
                this.downloadUrl = downloadUrl;
            }

            /* JADX INFO: renamed from: a, reason: from getter */
            public final String getDownloadUrl() {
                return this.downloadUrl;
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof ShowQrDialog) && Intrinsics.m19854a(this.downloadUrl, ((ShowQrDialog) other).downloadUrl);
            }

            public int hashCode() {
                return this.downloadUrl.hashCode();
            }

            public String toString() {
                return "ShowQrDialog(downloadUrl=" + this.downloadUrl + ")";
            }
        }

        /* JADX INFO: renamed from: b2.c$e$e, reason: collision with other inner class name */
        /* JADX INFO: compiled from: TvAdGuardVpnViewModel.kt */
        @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m19802d2 = {"Lb2/c$e$e;", "Lb2/c$e;", "<init>", "()V", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
        public static final class C7754e implements e {

            /* JADX INFO: renamed from: a */
            public static final C7754e f7968a = new C7754e();
        }

        /* JADX INFO: renamed from: b2.c$e$f */
        /* JADX INFO: compiled from: TvAdGuardVpnViewModel.kt */
        @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m19802d2 = {"Lb2/c$e$f;", "Lb2/c$e;", "<init>", "()V", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
        public static final class f implements e {

            /* JADX INFO: renamed from: a */
            public static final f f7969a = new f();
        }
    }

    /* JADX INFO: renamed from: b2.c$f */
    /* JADX INFO: compiled from: TvAdGuardVpnViewModel.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public /* synthetic */ class f {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f7970a;

        static {
            int[] iArr = new int[UpdateChannel.values().length];
            try {
                iArr[UpdateChannel.Release.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[UpdateChannel.Beta.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[UpdateChannel.Nightly.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f7970a = iArr;
        }
    }

    /* JADX INFO: renamed from: b2.c$g */
    /* JADX INFO: compiled from: TvAdGuardVpnViewModel.kt */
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
            IntegrationFlowState integrationFlowState = TvAdGuardVpnViewModel.this.lastFlowState;
            if (integrationFlowState instanceof IntegrationFlowState.Available) {
                if (((IntegrationFlowState.Available) integrationFlowState).getEnabled()) {
                    TvAdGuardVpnViewModel.this.m9738i().postValue(e.c.f7966a);
                    return;
                } else {
                    TvAdGuardVpnViewModel.this.integrationManager.mo15578y0(true);
                    TvAdGuardVpnViewModel.this.m9743n();
                    return;
                }
            }
            if (Intrinsics.m19854a(integrationFlowState, IntegrationFlowState.a.f13877b)) {
                TvAdGuardVpnViewModel.this.m9738i().postValue(e.C7754e.f7968a);
            } else if (Intrinsics.m19854a(integrationFlowState, IntegrationFlowState.f.f13881b)) {
                TvAdGuardVpnViewModel.this.m9738i().postValue(e.f.f7969a);
            } else {
                if (Intrinsics.m19854a(integrationFlowState, IntegrationFlowState.e.f13880b)) {
                    return;
                }
                Intrinsics.m19854a(integrationFlowState, IntegrationFlowState.d.f13879b);
            }
        }
    }

    /* JADX INFO: renamed from: b2.c$h */
    /* JADX INFO: compiled from: TvAdGuardVpnViewModel.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class h extends Lambda implements InterfaceC0107a<Unit> {
        public h() {
            super(0);
        }

        @Override // p016B6.InterfaceC0107a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            IntegrationFlowState integrationFlowStateM15573a = IntegrationFlowState.INSTANCE.m15573a(TvAdGuardVpnViewModel.this.integrationManager.m15574D0());
            TvAdGuardVpnViewModel.this.lastFlowState = integrationFlowStateM15573a;
            TvAdGuardVpnViewModel.this.m9737h().postValue(TvAdGuardVpnViewModel.this.m9744o(integrationFlowStateM15573a));
            if (TvAdGuardVpnViewModel.this.screenEntryUpdateRequiredDialogShown) {
                return;
            }
            TvAdGuardVpnViewModel.this.screenEntryUpdateRequiredDialogShown = true;
            if (Intrinsics.m19854a(integrationFlowStateM15573a, IntegrationFlowState.a.f13877b)) {
                TvAdGuardVpnViewModel.this.m9738i().postValue(e.C7754e.f7968a);
            } else if (Intrinsics.m19854a(integrationFlowStateM15573a, IntegrationFlowState.f.f13881b)) {
                TvAdGuardVpnViewModel.this.m9738i().postValue(e.f.f7969a);
            }
        }
    }

    public TvAdGuardVpnViewModel(Links links, SettingsManager settingsManager, AppStoreDetector appStoreDetector, IntegrationManager integrationManager, Bus bus, Threading threading) {
        Intrinsics.m19859f(links, "links");
        Intrinsics.m19859f(settingsManager, "settingsManager");
        Intrinsics.m19859f(appStoreDetector, "appStoreDetector");
        Intrinsics.m19859f(integrationManager, "integrationManager");
        Intrinsics.m19859f(bus, "bus");
        Intrinsics.m19859f(threading, "threading");
        this.links = links;
        this.settingsManager = settingsManager;
        this.appStoreDetector = appStoreDetector;
        this.integrationManager = integrationManager;
        this.bus = bus;
        this.singleThread = threading.mo22973b("tv-adguard-vpn-vm");
        ArrayList<Subscription2> arrayList = new ArrayList<>();
        this.subscriptions = arrayList;
        this.configurationLiveData = new RealTimeLiveData<>();
        this.uiEffectLiveData = new RealTimeLiveData<>();
        arrayList.add(bus.mo23021c(Reflection.m19809b(IntegrationManager.IntegrationWorkStateSynchronizedEvent.class), false, false, true, new a(this)));
    }

    /* JADX INFO: renamed from: h */
    public final RealTimeLiveData<c> m9737h() {
        return this.configurationLiveData;
    }

    /* JADX INFO: renamed from: i */
    public final RealTimeLiveData<e> m9738i() {
        return this.uiEffectLiveData;
    }

    /* JADX INFO: renamed from: j */
    public final void m9739j() {
        e redirectToMarket;
        String strMo15057E = this.links.mo15057E("tv_adguard_vpn_fragment", this.settingsManager.mo6441V().getChannelName(), String.valueOf(this.appStoreDetector.mo14319a()));
        int i9 = f.f7970a[this.settingsManager.mo6441V().ordinal()];
        if (i9 == 1 || i9 == 2) {
            redirectToMarket = new e.RedirectToMarket("com.adguard.vpn", strMo15057E);
        } else {
            if (i9 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            redirectToMarket = new e.ShowQrDialog(strMo15057E);
        }
        this.uiEffectLiveData.postValue(redirectToMarket);
    }

    /* JADX INFO: renamed from: k */
    public final void m9740k() {
        this.singleThread.mo22949a(new g());
    }

    /* JADX INFO: renamed from: l */
    public final void m9741l(IntegrationManager.IntegrationWorkStateSynchronizedEvent event) {
        m9743n();
    }

    /* JADX INFO: renamed from: m */
    public final void m9742m() {
        this.uiEffectLiveData.postValue(e.a.f7963a);
    }

    /* JADX INFO: renamed from: n */
    public final void m9743n() {
        this.singleThread.mo22949a(new h());
    }

    /* JADX INFO: renamed from: o */
    public final c m9744o(IntegrationFlowState integrationFlowState) {
        if (Intrinsics.m19854a(integrationFlowState, IntegrationFlowState.e.f13880b)) {
            return c.a.f7960a;
        }
        if (integrationFlowState instanceof IntegrationFlowState.Available) {
            return new c.Integration(((IntegrationFlowState.Available) integrationFlowState).getEnabled(), d.None);
        }
        if (Intrinsics.m19854a(integrationFlowState, IntegrationFlowState.a.f13877b)) {
            return new c.Integration(false, d.UpdateAdGuard);
        }
        if (Intrinsics.m19854a(integrationFlowState, IntegrationFlowState.f.f13881b)) {
            return new c.Integration(false, d.UpdateVpn);
        }
        if (Intrinsics.m19854a(integrationFlowState, IntegrationFlowState.d.f13879b)) {
            return new c.Integration(false, d.Failure);
        }
        throw new NoWhenBranchMatchedException();
    }

    @Override // androidx.p516lifecycle.ViewModel
    public void onCleared() {
        super.onCleared();
        Bus.a.m23025b(this.bus, this.subscriptions, false, 2, null);
    }
}
