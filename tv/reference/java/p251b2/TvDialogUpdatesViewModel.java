package p251b2;

import android.app.Activity;
import android.net.Uri;
import androidx.p516lifecycle.ViewModel;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.android.management.filtering.FilteringManager;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import p003A2.MapExtensions;
import p016B6.InterfaceC0107a;
import p037E0.PlusManager;
import p055G0.PlusStateExtensions;
import p138P2.UpdateState;
import p263c4.RealTimeLiveData;
import p291e1.Finished;
import p291e1.InProgress;
import p291e1.UpdateManager2;
import p311g1.DnsFilterWithMeta;
import p329i.ApkDownloadingProgress;
import p329i.AppBackendUpdateInfo;
import p329i.ApplicationUpdateManager;
import p376m6.NoWhenBranchMatchedException;
import p376m6.Unit;
import p402p2.SerialWorkExecutor;
import p402p2.Threading;
import p469w.DnsFilteringManager;
import p494y4.OptionalHolder;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.functions.Function2;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;
import p522kotlin.jvm.internal.Ref3;

/* JADX INFO: renamed from: b2.t, reason: use source file name */
/* JADX INFO: compiled from: TvDialogUpdatesViewModel.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000\u008c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0005*,.02B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0016\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u00132\b\u0010\u0015\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b\u0016\u0010\u0017J\u001d\u0010\u001c\u001a\u00020\u00102\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001c\u0010\u001dJ\u0011\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0002¢\u0006\u0004\b\u001f\u0010 J\u0011\u0010\"\u001a\u0004\u0018\u00010!H\u0002¢\u0006\u0004\b\"\u0010#J\u0011\u0010%\u001a\u0004\u0018\u00010$H\u0002¢\u0006\u0004\b%\u0010&J\u0011\u0010(\u001a\u0004\u0018\u00010'H\u0002¢\u0006\u0004\b(\u0010)R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00103R#\u0010;\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020605048\u0006¢\u0006\f\n\u0004\b7\u00108\u001a\u0004\b9\u0010:R\u001d\u0010>\u001a\b\u0012\u0004\u0012\u00020<048\u0006¢\u0006\f\n\u0004\b=\u00108\u001a\u0004\b=\u0010:R\u001a\u0010@\u001a\b\u0012\u0004\u0012\u000206058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010?R\u0014\u0010C\u001a\u00020A8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010B¨\u0006D"}, m19802d2 = {"Lb2/t;", "Landroidx/lifecycle/ViewModel;", "Le1/d;", "updateManager", "Li/d;", "applicationUpdateManager", "Lcom/adguard/android/management/filtering/a;", "filteringManager", "LE0/a;", "plusManager", "Lw/b;", "dnsFilteringManager", "Lp2/M;", "threading", "<init>", "(Le1/d;Li/d;Lcom/adguard/android/management/filtering/a;LE0/a;Lw/b;Lp2/M;)V", "Lm6/E;", "j", "()V", "", "url", "version", "o", "(Ljava/lang/String;Ljava/lang/String;)V", "Landroid/app/Activity;", "activity", "Landroid/net/Uri;", "uri", IntegerTokenConverter.CONVERTER_KEY, "(Landroid/app/Activity;Landroid/net/Uri;)V", "Lb2/t$a;", "k", "()Lb2/t$a;", "Lb2/t$c;", "m", "()Lb2/t$c;", "Lb2/t$d;", "n", "()Lb2/t$d;", "Lb2/t$b;", "l", "()Lb2/t$b;", "a", "Le1/d;", "b", "Li/d;", "c", "Lcom/adguard/android/management/filtering/a;", DateTokenConverter.CONVERTER_KEY, "LE0/a;", "e", "Lw/b;", "Lc4/h;", "Ly4/b;", "Lb2/t$e;", "f", "Lc4/h;", "h", "()Lc4/h;", "updateLiveData", "Li/a;", "g", "apkDownloadingLiveData", "Ly4/b;", "updateConfigurationHolder", "Lp2/K;", "Lp2/K;", "singleThread", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class TvDialogUpdatesViewModel extends ViewModel {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final UpdateManager2 updateManager;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final ApplicationUpdateManager applicationUpdateManager;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final FilteringManager filteringManager;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final PlusManager plusManager;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final DnsFilteringManager dnsFilteringManager;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final RealTimeLiveData<OptionalHolder<UpdateConfiguration>> updateLiveData;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final RealTimeLiveData<ApkDownloadingProgress> apkDownloadingLiveData;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public final OptionalHolder<UpdateConfiguration> updateConfigurationHolder;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final SerialWorkExecutor singleThread;

    /* JADX INFO: renamed from: b2.t$a */
    /* JADX INFO: compiled from: TvDialogUpdatesViewModel.kt */
    @Metadata(m19801d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0004\b\t\n\u000b¨\u0006\f"}, m19802d2 = {"Lb2/t$a;", "", "<init>", "()V", "a", "b", "c", DateTokenConverter.CONVERTER_KEY, "Lb2/t$a$a;", "Lb2/t$a$b;", "Lb2/t$a$c;", "Lb2/t$a$d;", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static abstract class a {

        /* JADX INFO: renamed from: b2.t$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: TvDialogUpdatesViewModel.kt */
        @Metadata(m19801d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m19802d2 = {"Lb2/t$a$a;", "Lb2/t$a;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
        public static final /* data */ class C7763a extends a {

            /* JADX INFO: renamed from: a */
            public static final C7763a f8161a = new C7763a();

            public C7763a() {
                super(null);
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof C7763a);
            }

            public int hashCode() {
                return -1541164785;
            }

            public String toString() {
                return "AppUpdateNotAvailable";
            }
        }

        /* JADX INFO: renamed from: b2.t$a$b */
        /* JADX INFO: compiled from: TvDialogUpdatesViewModel.kt */
        @Metadata(m19801d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m19802d2 = {"Lb2/t$a$b;", "Lb2/t$a;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
        public static final /* data */ class b extends a {

            /* JADX INFO: renamed from: a */
            public static final b f8162a = new b();

            public b() {
                super(null);
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof b);
            }

            public int hashCode() {
                return 1641204855;
            }

            public String toString() {
                return "Error";
            }
        }

        /* JADX INFO: renamed from: b2.t$a$c */
        /* JADX INFO: compiled from: TvDialogUpdatesViewModel.kt */
        @Metadata(m19801d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m19802d2 = {"Lb2/t$a$c;", "Lb2/t$a;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
        public static final /* data */ class c extends a {

            /* JADX INFO: renamed from: a */
            public static final c f8163a = new c();

            public c() {
                super(null);
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof c);
            }

            public int hashCode() {
                return 750678371;
            }

            public String toString() {
                return "InProgress";
            }
        }

        /* JADX INFO: renamed from: b2.t$a$d, reason: from toString */
        /* JADX INFO: compiled from: TvDialogUpdatesViewModel.kt */
        @Metadata(m19801d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, m19802d2 = {"Lb2/t$a$d;", "Lb2/t$a;", "Li/c;", "applicationUpdateResponse", "<init>", "(Li/c;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Li/c;", "()Li/c;", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
        public static final /* data */ class Success extends a {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
            public final AppBackendUpdateInfo applicationUpdateResponse;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Success(AppBackendUpdateInfo applicationUpdateResponse) {
                super(null);
                Intrinsics.m19859f(applicationUpdateResponse, "applicationUpdateResponse");
                this.applicationUpdateResponse = applicationUpdateResponse;
            }

            /* JADX INFO: renamed from: a, reason: from getter */
            public final AppBackendUpdateInfo getApplicationUpdateResponse() {
                return this.applicationUpdateResponse;
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Success) && Intrinsics.m19854a(this.applicationUpdateResponse, ((Success) other).applicationUpdateResponse);
            }

            public int hashCode() {
                return this.applicationUpdateResponse.hashCode();
            }

            public String toString() {
                return "Success(applicationUpdateResponse=" + this.applicationUpdateResponse + ")";
            }
        }

        public a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: b2.t$b */
    /* JADX INFO: compiled from: TvDialogUpdatesViewModel.kt */
    @Metadata(m19801d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0004\b\t\n\u000b¨\u0006\f"}, m19802d2 = {"Lb2/t$b;", "", "<init>", "()V", "a", "b", "c", DateTokenConverter.CONVERTER_KEY, "Lb2/t$b$a;", "Lb2/t$b$b;", "Lb2/t$b$c;", "Lb2/t$b$d;", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static abstract class b {

        /* JADX INFO: renamed from: b2.t$b$a */
        /* JADX INFO: compiled from: TvDialogUpdatesViewModel.kt */
        @Metadata(m19801d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m19802d2 = {"Lb2/t$b$a;", "Lb2/t$b;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
        public static final /* data */ class a extends b {

            /* JADX INFO: renamed from: a */
            public static final a f8165a = new a();

            public a() {
                super(null);
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof a);
            }

            public int hashCode() {
                return -1875872328;
            }

            public String toString() {
                return "DnsFilteringDisabled";
            }
        }

        /* JADX INFO: renamed from: b2.t$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: TvDialogUpdatesViewModel.kt */
        @Metadata(m19801d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m19802d2 = {"Lb2/t$b$b;", "Lb2/t$b;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
        public static final /* data */ class C7764b extends b {

            /* JADX INFO: renamed from: a */
            public static final C7764b f8166a = new C7764b();

            public C7764b() {
                super(null);
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof C7764b);
            }

            public int hashCode() {
                return 644637069;
            }

            public String toString() {
                return "Error";
            }
        }

        /* JADX INFO: renamed from: b2.t$b$c */
        /* JADX INFO: compiled from: TvDialogUpdatesViewModel.kt */
        @Metadata(m19801d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m19802d2 = {"Lb2/t$b$c;", "Lb2/t$b;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
        public static final /* data */ class c extends b {

            /* JADX INFO: renamed from: a */
            public static final c f8167a = new c();

            public c() {
                super(null);
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof c);
            }

            public int hashCode() {
                return -949708275;
            }

            public String toString() {
                return "InProgress";
            }
        }

        /* JADX INFO: renamed from: b2.t$b$d */
        /* JADX INFO: compiled from: TvDialogUpdatesViewModel.kt */
        @Metadata(m19801d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m19802d2 = {"Lb2/t$b$d;", "Lb2/t$b;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
        public static final /* data */ class d extends b {

            /* JADX INFO: renamed from: a */
            public static final d f8168a = new d();

            public d() {
                super(null);
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof d);
            }

            public int hashCode() {
                return 632750664;
            }

            public String toString() {
                return "Success";
            }
        }

        public b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: b2.t$c */
    /* JADX INFO: compiled from: TvDialogUpdatesViewModel.kt */
    @Metadata(m19801d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0004\b\t\n\u000b¨\u0006\f"}, m19802d2 = {"Lb2/t$c;", "", "<init>", "()V", "a", "b", "c", DateTokenConverter.CONVERTER_KEY, "Lb2/t$c$a;", "Lb2/t$c$b;", "Lb2/t$c$c;", "Lb2/t$c$d;", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static abstract class c {

        /* JADX INFO: renamed from: b2.t$c$a */
        /* JADX INFO: compiled from: TvDialogUpdatesViewModel.kt */
        @Metadata(m19801d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m19802d2 = {"Lb2/t$c$a;", "Lb2/t$c;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
        public static final /* data */ class a extends c {

            /* JADX INFO: renamed from: a */
            public static final a f8169a = new a();

            public a() {
                super(null);
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof a);
            }

            public int hashCode() {
                return 1494319138;
            }

            public String toString() {
                return "Error";
            }
        }

        /* JADX INFO: renamed from: b2.t$c$b */
        /* JADX INFO: compiled from: TvDialogUpdatesViewModel.kt */
        @Metadata(m19801d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m19802d2 = {"Lb2/t$c$b;", "Lb2/t$c;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
        public static final /* data */ class b extends c {

            /* JADX INFO: renamed from: a */
            public static final b f8170a = new b();

            public b() {
                super(null);
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof b);
            }

            public int hashCode() {
                return 1045128480;
            }

            public String toString() {
                return "FilteringDisabled";
            }
        }

        /* JADX INFO: renamed from: b2.t$c$c, reason: collision with other inner class name */
        /* JADX INFO: compiled from: TvDialogUpdatesViewModel.kt */
        @Metadata(m19801d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m19802d2 = {"Lb2/t$c$c;", "Lb2/t$c;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
        public static final /* data */ class C7765c extends c {

            /* JADX INFO: renamed from: a */
            public static final C7765c f8171a = new C7765c();

            public C7765c() {
                super(null);
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof C7765c);
            }

            public int hashCode() {
                return -1551609704;
            }

            public String toString() {
                return "InProgress";
            }
        }

        /* JADX INFO: renamed from: b2.t$c$d */
        /* JADX INFO: compiled from: TvDialogUpdatesViewModel.kt */
        @Metadata(m19801d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m19802d2 = {"Lb2/t$c$d;", "Lb2/t$c;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
        public static final /* data */ class d extends c {

            /* JADX INFO: renamed from: a */
            public static final d f8172a = new d();

            public d() {
                super(null);
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof d);
            }

            public int hashCode() {
                return 1133432733;
            }

            public String toString() {
                return "Success";
            }
        }

        public c() {
        }

        public /* synthetic */ c(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: b2.t$d */
    /* JADX INFO: compiled from: TvDialogUpdatesViewModel.kt */
    @Metadata(m19801d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0005\u0004\u0005\u0006\u0007\bB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0005\t\n\u000b\f\r¨\u0006\u000e"}, m19802d2 = {"Lb2/t$d;", "", "<init>", "()V", "a", "b", "c", DateTokenConverter.CONVERTER_KEY, "e", "Lb2/t$d$a;", "Lb2/t$d$b;", "Lb2/t$d$c;", "Lb2/t$d$d;", "Lb2/t$d$e;", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static abstract class d {

        /* JADX INFO: renamed from: b2.t$d$a */
        /* JADX INFO: compiled from: TvDialogUpdatesViewModel.kt */
        @Metadata(m19801d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m19802d2 = {"Lb2/t$d$a;", "Lb2/t$d;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
        public static final /* data */ class a extends d {

            /* JADX INFO: renamed from: a */
            public static final a f8173a = new a();

            public a() {
                super(null);
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof a);
            }

            public int hashCode() {
                return -1552840753;
            }

            public String toString() {
                return "Error";
            }
        }

        /* JADX INFO: renamed from: b2.t$d$b */
        /* JADX INFO: compiled from: TvDialogUpdatesViewModel.kt */
        @Metadata(m19801d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m19802d2 = {"Lb2/t$d$b;", "Lb2/t$d;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
        public static final /* data */ class b extends d {

            /* JADX INFO: renamed from: a */
            public static final b f8174a = new b();

            public b() {
                super(null);
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof b);
            }

            public int hashCode() {
                return -297333493;
            }

            public String toString() {
                return "InProgress";
            }
        }

        /* JADX INFO: renamed from: b2.t$d$c */
        /* JADX INFO: compiled from: TvDialogUpdatesViewModel.kt */
        @Metadata(m19801d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m19802d2 = {"Lb2/t$d$c;", "Lb2/t$d;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
        public static final /* data */ class c extends d {

            /* JADX INFO: renamed from: a */
            public static final c f8175a = new c();

            public c() {
                super(null);
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof c);
            }

            public int hashCode() {
                return -724674231;
            }

            public String toString() {
                return "SafebrowsingDisabled";
            }
        }

        /* JADX INFO: renamed from: b2.t$d$d, reason: collision with other inner class name */
        /* JADX INFO: compiled from: TvDialogUpdatesViewModel.kt */
        @Metadata(m19801d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m19802d2 = {"Lb2/t$d$d;", "Lb2/t$d;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
        public static final /* data */ class C7766d extends d {

            /* JADX INFO: renamed from: a */
            public static final C7766d f8176a = new C7766d();

            public C7766d() {
                super(null);
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof C7766d);
            }

            public int hashCode() {
                return 1980473354;
            }

            public String toString() {
                return "Success";
            }
        }

        /* JADX INFO: renamed from: b2.t$d$e */
        /* JADX INFO: compiled from: TvDialogUpdatesViewModel.kt */
        @Metadata(m19801d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m19802d2 = {"Lb2/t$d$e;", "Lb2/t$d;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
        public static final /* data */ class e extends d {

            /* JADX INFO: renamed from: a */
            public static final e f8177a = new e();

            public e() {
                super(null);
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof e);
            }

            public int hashCode() {
                return -106121187;
            }

            public String toString() {
                return "UpToDate";
            }
        }

        public d() {
        }

        public /* synthetic */ d(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: b2.t$e, reason: from toString */
    /* JADX INFO: compiled from: TvDialogUpdatesViewModel.kt */
    @Metadata(m19801d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u001e\u0010 \u001a\u0004\b\u0019\u0010!¨\u0006\""}, m19802d2 = {"Lb2/t$e;", "", "Lb2/t$a;", "appUpdateInfo", "Lb2/t$c;", "filtersUpdateInfo", "Lb2/t$d;", "safebrowsingUpdateInfo", "Lb2/t$b;", "dnsFiltersUpdateInfo", "<init>", "(Lb2/t$a;Lb2/t$c;Lb2/t$d;Lb2/t$b;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lb2/t$a;", "()Lb2/t$a;", "b", "Lb2/t$c;", "c", "()Lb2/t$c;", "Lb2/t$d;", DateTokenConverter.CONVERTER_KEY, "()Lb2/t$d;", "Lb2/t$b;", "()Lb2/t$b;", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final /* data */ class UpdateConfiguration {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final a appUpdateInfo;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final c filtersUpdateInfo;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        public final d safebrowsingUpdateInfo;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
        public final b dnsFiltersUpdateInfo;

        public UpdateConfiguration(a aVar, c cVar, d dVar, b bVar) {
            this.appUpdateInfo = aVar;
            this.filtersUpdateInfo = cVar;
            this.safebrowsingUpdateInfo = dVar;
            this.dnsFiltersUpdateInfo = bVar;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final a getAppUpdateInfo() {
            return this.appUpdateInfo;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final b getDnsFiltersUpdateInfo() {
            return this.dnsFiltersUpdateInfo;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final c getFiltersUpdateInfo() {
            return this.filtersUpdateInfo;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final d getSafebrowsingUpdateInfo() {
            return this.safebrowsingUpdateInfo;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof UpdateConfiguration)) {
                return false;
            }
            UpdateConfiguration updateConfiguration = (UpdateConfiguration) other;
            return Intrinsics.m19854a(this.appUpdateInfo, updateConfiguration.appUpdateInfo) && Intrinsics.m19854a(this.filtersUpdateInfo, updateConfiguration.filtersUpdateInfo) && Intrinsics.m19854a(this.safebrowsingUpdateInfo, updateConfiguration.safebrowsingUpdateInfo) && Intrinsics.m19854a(this.dnsFiltersUpdateInfo, updateConfiguration.dnsFiltersUpdateInfo);
        }

        public int hashCode() {
            a aVar = this.appUpdateInfo;
            int iHashCode = (aVar == null ? 0 : aVar.hashCode()) * 31;
            c cVar = this.filtersUpdateInfo;
            int iHashCode2 = (iHashCode + (cVar == null ? 0 : cVar.hashCode())) * 31;
            d dVar = this.safebrowsingUpdateInfo;
            int iHashCode3 = (iHashCode2 + (dVar == null ? 0 : dVar.hashCode())) * 31;
            b bVar = this.dnsFiltersUpdateInfo;
            return iHashCode3 + (bVar != null ? bVar.hashCode() : 0);
        }

        public String toString() {
            return "UpdateConfiguration(appUpdateInfo=" + this.appUpdateInfo + ", filtersUpdateInfo=" + this.filtersUpdateInfo + ", safebrowsingUpdateInfo=" + this.safebrowsingUpdateInfo + ", dnsFiltersUpdateInfo=" + this.dnsFiltersUpdateInfo + ")";
        }
    }

    /* JADX INFO: renamed from: b2.t$f */
    /* JADX INFO: compiled from: TvDialogUpdatesViewModel.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class f extends Lambda implements InterfaceC0107a<Unit> {
        public f() {
            super(0);
        }

        @Override // p016B6.InterfaceC0107a
        public /* bridge */ /* synthetic */ Unit invoke() throws InterruptedException {
            invoke2();
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() throws InterruptedException {
            TvDialogUpdatesViewModel.this.updateConfigurationHolder.m26199d(new UpdateConfiguration(TvDialogUpdatesViewModel.this.m9915k(), TvDialogUpdatesViewModel.this.m9917m(), TvDialogUpdatesViewModel.this.m9918n(), TvDialogUpdatesViewModel.this.m9916l()));
            TvDialogUpdatesViewModel.this.m9912h().postValue(TvDialogUpdatesViewModel.this.updateConfigurationHolder);
        }
    }

    /* JADX INFO: renamed from: b2.t$g */
    /* JADX INFO: compiled from: TvDialogUpdatesViewModel.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"LP2/d;", "it", "Lm6/E;", "a", "(LP2/d;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class g extends Lambda implements Function1<UpdateState, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Ref3<a> f8183e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ CountDownLatch f8184i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(Ref3<a> ref3, CountDownLatch countDownLatch) {
            super(1);
            this.f8183e = ref3;
            this.f8184i = countDownLatch;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: a */
        public final void m9925a(UpdateState it) {
            T success;
            Intrinsics.m19859f(it, "it");
            ApplicationUpdateManager.b bVar = it instanceof ApplicationUpdateManager.b ? (ApplicationUpdateManager.b) it : null;
            if (bVar == null) {
                success = a.b.f8162a;
            } else if (bVar instanceof ApplicationUpdateManager.b.C7805b) {
                success = a.c.f8163a;
            } else {
                if (!(bVar instanceof ApplicationUpdateManager.b.Finished)) {
                    throw new NoWhenBranchMatchedException();
                }
                ApplicationUpdateManager.d updateInfo = ((ApplicationUpdateManager.b.Finished) bVar).getUpdateInfo();
                if (Intrinsics.m19854a(updateInfo, ApplicationUpdateManager.d.b.f13854a)) {
                    success = a.C7763a.f8161a;
                } else if (Intrinsics.m19854a(updateInfo, ApplicationUpdateManager.d.a.f13853a)) {
                    success = a.b.f8162a;
                } else {
                    if (!(updateInfo instanceof ApplicationUpdateManager.d.UpdateAvailable)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    success = new a.Success(((ApplicationUpdateManager.d.UpdateAvailable) updateInfo).getAppBackendUpdateInfo());
                }
            }
            if (Intrinsics.m19854a(success, a.c.f8163a)) {
                return;
            }
            this.f8183e.f16745e = success;
            this.f8184i.countDown();
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(UpdateState updateState) {
            m9925a(updateState);
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: b2.t$h */
    /* JADX INFO: compiled from: TvDialogUpdatesViewModel.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"LP2/d;", "it", "Lm6/E;", "a", "(LP2/d;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class h extends Lambda implements Function1<UpdateState, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Ref3<b> f8185e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ CountDownLatch f8186i;

        /* JADX INFO: renamed from: b2.t$h$a */
        /* JADX INFO: compiled from: TvDialogUpdatesViewModel.kt */
        @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m19802d2 = {"", "<anonymous parameter 0>", "", "value", "a", "(IZ)Ljava/lang/Boolean;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class a extends Lambda implements Function2<Integer, Boolean, Boolean> {

            /* JADX INFO: renamed from: e */
            public static final a f8187e = new a();

            public a() {
                super(2);
            }

            /* JADX INFO: renamed from: a */
            public final Boolean m9927a(int i9, boolean z9) {
                return Boolean.valueOf(z9);
            }

            @Override // p522kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: invoke */
            public /* bridge */ /* synthetic */ Boolean mo26418invoke(Integer num, Boolean bool) {
                return m9927a(num.intValue(), bool.booleanValue());
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(Ref3<b> ref3, CountDownLatch countDownLatch) {
            super(1);
            this.f8185e = ref3;
            this.f8186i = countDownLatch;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: a */
        public final void m9926a(UpdateState it) {
            T t9;
            Intrinsics.m19859f(it, "it");
            if (it instanceof InProgress) {
                t9 = b.c.f8167a;
            } else if (it instanceof Finished) {
                Finished finished = (Finished) it;
                if (finished.getFailure()) {
                    t9 = b.C7764b.f8166a;
                } else {
                    Map<Integer, Boolean> mapM14474b = finished.m14474b();
                    t9 = (MapExtensions.m97a(mapM14474b, a.f8187e) == null && (mapM14474b.isEmpty() ^ true)) ? b.C7764b.f8166a : b.d.f8168a;
                }
            } else {
                t9 = b.C7764b.f8166a;
            }
            if (Intrinsics.m19854a(t9, b.c.f8167a)) {
                return;
            }
            this.f8185e.f16745e = t9;
            this.f8186i.countDown();
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(UpdateState updateState) {
            m9926a(updateState);
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: b2.t$i */
    /* JADX INFO: compiled from: TvDialogUpdatesViewModel.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"LP2/d;", "it", "Lm6/E;", "a", "(LP2/d;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class i extends Lambda implements Function1<UpdateState, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Ref3<c> f8188e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ CountDownLatch f8189i;

        /* JADX INFO: renamed from: b2.t$i$a */
        /* JADX INFO: compiled from: TvDialogUpdatesViewModel.kt */
        @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m19802d2 = {"", "<anonymous parameter 0>", "", "value", "a", "(IZ)Ljava/lang/Boolean;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class a extends Lambda implements Function2<Integer, Boolean, Boolean> {

            /* JADX INFO: renamed from: e */
            public static final a f8190e = new a();

            public a() {
                super(2);
            }

            /* JADX INFO: renamed from: a */
            public final Boolean m9929a(int i9, boolean z9) {
                return Boolean.valueOf(z9);
            }

            @Override // p522kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: invoke */
            public /* bridge */ /* synthetic */ Boolean mo26418invoke(Integer num, Boolean bool) {
                return m9929a(num.intValue(), bool.booleanValue());
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(Ref3<c> ref3, CountDownLatch countDownLatch) {
            super(1);
            this.f8188e = ref3;
            this.f8189i = countDownLatch;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: a */
        public final void m9928a(UpdateState it) {
            T t9;
            Intrinsics.m19859f(it, "it");
            if (it instanceof InProgress) {
                t9 = c.C7765c.f8171a;
            } else if (it instanceof Finished) {
                Finished finished = (Finished) it;
                if (finished.getFailure()) {
                    t9 = c.a.f8169a;
                } else {
                    Map<Integer, Boolean> mapM14474b = finished.m14474b();
                    t9 = (MapExtensions.m97a(mapM14474b, a.f8190e) == null && (mapM14474b.isEmpty() ^ true)) ? c.a.f8169a : c.d.f8172a;
                }
            } else {
                t9 = c.a.f8169a;
            }
            if (Intrinsics.m19854a(t9, c.C7765c.f8171a)) {
                return;
            }
            this.f8188e.f16745e = t9;
            this.f8189i.countDown();
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(UpdateState updateState) {
            m9928a(updateState);
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: b2.t$j */
    /* JADX INFO: compiled from: TvDialogUpdatesViewModel.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"LP2/d;", "it", "Lm6/E;", "a", "(LP2/d;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class j extends Lambda implements Function1<UpdateState, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Ref3<d> f8191e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ CountDownLatch f8192i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(Ref3<d> ref3, CountDownLatch countDownLatch) {
            super(1);
            this.f8191e = ref3;
            this.f8192i = countDownLatch;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: a */
        public final void m9930a(UpdateState it) {
            T t9;
            Intrinsics.m19859f(it, "it");
            FilteringManager.f fVar = it instanceof FilteringManager.f ? (FilteringManager.f) it : null;
            if (fVar == null) {
                t9 = d.a.f8173a;
            } else if (fVar instanceof FilteringManager.f.b) {
                t9 = d.b.f8174a;
            } else {
                if (!(fVar instanceof FilteringManager.f.Finished)) {
                    throw new NoWhenBranchMatchedException();
                }
                FilteringManager.e safebrowsingDBUpdate = ((FilteringManager.f.Finished) fVar).getSafebrowsingDBUpdate();
                if (safebrowsingDBUpdate instanceof FilteringManager.e.Success) {
                    t9 = d.C7766d.f8176a;
                } else if (safebrowsingDBUpdate instanceof FilteringManager.e.UpToDate) {
                    t9 = d.e.f8177a;
                } else {
                    if (!Intrinsics.m19854a(safebrowsingDBUpdate, FilteringManager.e.a.f9279a)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    t9 = d.a.f8173a;
                }
            }
            if (Intrinsics.m19854a(t9, d.b.f8174a)) {
                return;
            }
            this.f8191e.f16745e = t9;
            this.f8192i.countDown();
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(UpdateState updateState) {
            m9930a(updateState);
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: b2.t$k */
    /* JADX INFO: compiled from: TvDialogUpdatesViewModel.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class k extends Lambda implements InterfaceC0107a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ String f8194i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ String f8195j;

        /* JADX INFO: renamed from: b2.t$k$a */
        /* JADX INFO: compiled from: TvDialogUpdatesViewModel.kt */
        @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Li/a;", "it", "Lm6/E;", "a", "(Li/a;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<ApkDownloadingProgress, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ TvDialogUpdatesViewModel f8196e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(TvDialogUpdatesViewModel tvDialogUpdatesViewModel) {
                super(1);
                this.f8196e = tvDialogUpdatesViewModel;
            }

            /* JADX INFO: renamed from: a */
            public final void m9931a(ApkDownloadingProgress it) {
                Intrinsics.m19859f(it, "it");
                this.f8196e.m9911g().postValue(it);
            }

            @Override // p522kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(ApkDownloadingProgress apkDownloadingProgress) {
                m9931a(apkDownloadingProgress);
                return Unit.f18551a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(String str, String str2) {
            super(0);
            this.f8194i = str;
            this.f8195j = str2;
        }

        @Override // p016B6.InterfaceC0107a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            TvDialogUpdatesViewModel.this.applicationUpdateManager.m15548j2(this.f8194i, this.f8195j, true, new a(TvDialogUpdatesViewModel.this));
        }
    }

    public TvDialogUpdatesViewModel(UpdateManager2 updateManager, ApplicationUpdateManager applicationUpdateManager, FilteringManager filteringManager, PlusManager plusManager, DnsFilteringManager dnsFilteringManager, Threading threading) {
        Intrinsics.m19859f(updateManager, "updateManager");
        Intrinsics.m19859f(applicationUpdateManager, "applicationUpdateManager");
        Intrinsics.m19859f(filteringManager, "filteringManager");
        Intrinsics.m19859f(plusManager, "plusManager");
        Intrinsics.m19859f(dnsFilteringManager, "dnsFilteringManager");
        Intrinsics.m19859f(threading, "threading");
        this.updateManager = updateManager;
        this.applicationUpdateManager = applicationUpdateManager;
        this.filteringManager = filteringManager;
        this.plusManager = plusManager;
        this.dnsFilteringManager = dnsFilteringManager;
        this.updateLiveData = new RealTimeLiveData<>();
        this.apkDownloadingLiveData = new RealTimeLiveData<>();
        this.updateConfigurationHolder = new OptionalHolder<>(null, 1, null);
        this.singleThread = threading.mo22973b("tv-updates-view-model");
    }

    /* JADX INFO: renamed from: g */
    public final RealTimeLiveData<ApkDownloadingProgress> m9911g() {
        return this.apkDownloadingLiveData;
    }

    /* JADX INFO: renamed from: h */
    public final RealTimeLiveData<OptionalHolder<UpdateConfiguration>> m9912h() {
        return this.updateLiveData;
    }

    /* JADX INFO: renamed from: i */
    public final void m9913i(Activity activity, Uri uri) {
        Intrinsics.m19859f(activity, "activity");
        Intrinsics.m19859f(uri, "uri");
        this.applicationUpdateManager.m15552n2(activity, uri);
    }

    /* JADX INFO: renamed from: j */
    public final void m9914j() {
        this.singleThread.mo22949a(new f());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: k */
    public final a m9915k() throws InterruptedException {
        CountDownLatch countDownLatch = new CountDownLatch(1);
        Ref3 ref3 = new Ref3();
        this.updateManager.m5076c("application", new g(ref3, countDownLatch));
        countDownLatch.await();
        return (a) ref3.f16745e;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0038  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v2, types: [T, b2.t$b$a] */
    /* JADX WARN: Type inference failed for: r2v3, types: [T, b2.t$b$c] */
    /* JADX INFO: renamed from: l */
    public final b m9916l() throws InterruptedException {
        Object next;
        CountDownLatch countDownLatch = new CountDownLatch(1);
        Ref3 ref3 = new Ref3();
        if (this.dnsFilteringManager.mo25492R()) {
            Iterator<T> it = this.dnsFilteringManager.mo25490M0().iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!((DnsFilterWithMeta) next).getMeta().getEnabled());
            if (next == null) {
                ref3.f16745e = b.a.f8165a;
                countDownLatch.countDown();
            }
        } else {
            ref3.f16745e = b.a.f8165a;
            countDownLatch.countDown();
        }
        ref3.f16745e = b.c.f8167a;
        this.updateManager.m5076c("dns-filters-with-locales", new h(ref3, countDownLatch));
        countDownLatch.await();
        return (b) ref3.f16745e;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v2, types: [T, b2.t$c$c] */
    /* JADX WARN: Type inference failed for: r2v4, types: [T, b2.t$c$b] */
    /* JADX INFO: renamed from: m */
    public final c m9917m() throws InterruptedException {
        CountDownLatch countDownLatch = new CountDownLatch(1);
        Ref3 ref3 = new Ref3();
        if (!this.filteringManager.mo10495p1()) {
            ref3.f16745e = c.b.f8170a;
            countDownLatch.countDown();
        }
        ref3.f16745e = c.C7765c.f8171a;
        this.updateManager.m5076c("filters-with-locales", new i(ref3, countDownLatch));
        countDownLatch.await();
        return (c) ref3.f16745e;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v3, types: [T, b2.t$d$c] */
    /* JADX INFO: renamed from: n */
    public final d m9918n() throws InterruptedException {
        CountDownLatch countDownLatch = new CountDownLatch(1);
        Ref3 ref3 = new Ref3();
        if (!PlusStateExtensions.m1668a(PlusManager.b.m1113a(this.plusManager, null, null, 3, null)) || !this.filteringManager.mo10494m0()) {
            ref3.f16745e = d.c.f8175a;
            countDownLatch.countDown();
        }
        this.updateManager.m5076c("safebrowsing", new j(ref3, countDownLatch));
        countDownLatch.await();
        return (d) ref3.f16745e;
    }

    /* JADX INFO: renamed from: o */
    public final void m9919o(String url, String version) {
        Intrinsics.m19859f(url, "url");
        this.singleThread.mo22949a(new k(url, version));
    }
}
