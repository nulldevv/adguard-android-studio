package p329i;

import android.app.Activity;
import android.content.Context;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import androidx.core.app.NotificationCompat;
import androidx.core.content.FileProvider;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.joran.action.Action;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import ch.qos.logback.core.spi.ComponentTracker;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import p010B0.NotificationManager;
import p014B4.Localization;
import p016B6.InterfaceC0107a;
import p057G2.DownloadProvider;
import p057G2.DownloadProvider2;
import p138P2.BaseUpdatableModule;
import p138P2.UpdateState;
import p165S2.Methods4;
import p174T2.HttpClient;
import p174T2.HttpRequestBuilder;
import p174T2.HttpResponse;
import p174T2.HttpResponseJsonResult;
import p181U0.SettingsManager;
import p197V7.StringsJVM;
import p238a3.JsonSerializer2;
import p323h3.StorageChanged;
import p372m2.CacheBox;
import p372m2.CacheExpire;
import p376m6.NoWhenBranchMatchedException;
import p376m6.Tuples;
import p376m6.Tuples3;
import p376m6.Unit;
import p386n6.Collections5;
import p391o1.StorageKey2;
import p402p2.Bus;
import p402p2.Threading;
import p412q2.BusType;
import p412q2.Butler;
import p412q2.SimpleButler;
import p431s1.Configurations;
import p431s1.Links;
import p444t4.Android2;
import p509F2.Logger2;
import p509F2.LoggerFactory;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.FunctionReferenceImpl;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: i.d, reason: use source file name */
/* JADX INFO: compiled from: ApplicationUpdateManager.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000Ù\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b*\u0001=\u0018\u0000 p2\u00020\u0001:\u0003qrsBW\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J'\u0010\u001d\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u001c0\u001a0\u00190\u0018H\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u001d\u0010$\u001a\u00020#2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010\"\u001a\u00020!¢\u0006\u0004\b$\u0010%J;\u0010-\u001a\u00020#2\u0006\u0010'\u001a\u00020&2\b\u0010(\u001a\u0004\u0018\u00010&2\u0006\u0010)\u001a\u00020\u001c2\u0012\u0010,\u001a\u000e\u0012\u0004\u0012\u00020+\u0012\u0004\u0012\u00020#0*¢\u0006\u0004\b-\u0010.J\r\u0010/\u001a\u00020#¢\u0006\u0004\b/\u00100J\u0015\u00103\u001a\u00020#2\u0006\u00102\u001a\u000201¢\u0006\u0004\b3\u00104J5\u00107\u001a\u00020#2\u0012\u00106\u001a\u000e\u0012\u0004\u0012\u00020+\u0012\u0004\u0012\u00020+052\u0006\u0010'\u001a\u00020&2\b\u0010(\u001a\u0004\u0018\u00010&H\u0002¢\u0006\u0004\b7\u00108J=\u0010>\u001a\u00020=2\u0012\u00106\u001a\u000e\u0012\u0004\u0012\u00020+\u0012\u0004\u0012\u00020+052\u0006\u0010:\u001a\u0002092\b\u0010(\u001a\u0004\u0018\u00010&2\u0006\u0010<\u001a\u00020;H\u0002¢\u0006\u0004\b>\u0010?J!\u0010@\u001a\u00020+2\u0006\u0010:\u001a\u0002092\b\u0010(\u001a\u0004\u0018\u00010&H\u0002¢\u0006\u0004\b@\u0010AJ\u0017\u0010D\u001a\u00020#2\u0006\u0010C\u001a\u00020BH\u0002¢\u0006\u0004\bD\u0010EJ\u0011\u0010G\u001a\u0004\u0018\u00010FH\u0002¢\u0006\u0004\bG\u0010HJ\u000f\u0010I\u001a\u00020#H\u0002¢\u0006\u0004\bI\u00100J!\u0010K\u001a\u0004\u0018\u00010!2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010J\u001a\u000209H\u0002¢\u0006\u0004\bK\u0010LJ\u0015\u0010N\u001a\b\u0012\u0004\u0012\u00020M0\u0018H\u0002¢\u0006\u0004\bN\u0010\u001eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bO\u0010PR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bQ\u0010RR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bS\u0010TR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bU\u0010VR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bW\u0010XR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bY\u0010ZR\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b[\u0010\\R\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b]\u0010^R\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b_\u0010`R\u001a\u0010d\u001a\b\u0012\u0004\u0012\u00020+0a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bb\u0010cR\u0016\u0010g\u001a\u0002018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\be\u0010fR\u0014\u0010k\u001a\u00020h8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bi\u0010jR\u001a\u0010o\u001a\b\u0012\u0004\u0012\u00020F0l8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bm\u0010n¨\u0006t"}, m19802d2 = {"Li/d;", "LP2/a;", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Ls1/h;", "links", "LU0/a;", "settingsManager", "LB0/c;", "notificationManager", "Ls1/a;", "configurations", "LB4/f;", "localization", "Lp2/e;", "bus", "LT2/a;", "httpClient", "La3/c;", "jsonSerializer", "Lp2/M;", "threading", "<init>", "(Landroid/content/Context;Ls1/h;LU0/a;LB0/c;Ls1/a;LB4/f;Lp2/e;LT2/a;La3/c;Lp2/M;)V", "", "Lkotlin/Function0;", "Lm6/n;", "LP2/d;", "", "O0", "()Ljava/util/List;", "Landroid/app/Activity;", "activity", "Landroid/net/Uri;", "uri", "Lm6/E;", "n2", "(Landroid/app/Activity;Landroid/net/Uri;)V", "", "url", "version", "onUiThread", "Lkotlin/Function1;", "Li/a;", "processProgress", "j2", "(Ljava/lang/String;Ljava/lang/String;ZLkotlin/jvm/functions/Function1;)V", "r2", "()V", "", "notificationId", "q2", "(I)V", "Lq2/d;", "butler", "k2", "(Lq2/d;Ljava/lang/String;Ljava/lang/String;)V", "Ljava/io/File;", "temp", "Ljava/util/concurrent/CountDownLatch;", "synchronizer", "i/d$l", "o2", "(Lq2/d;Ljava/io/File;Ljava/lang/String;Ljava/util/concurrent/CountDownLatch;)Li/d$l;", "i2", "(Ljava/io/File;Ljava/lang/String;)Li/a;", "Lh3/b;", NotificationCompat.CATEGORY_EVENT, "p2", "(Lh3/b;)V", "LT2/l;", "l2", "()LT2/l;", "h2", Action.FILE_ATTRIBUTE, "m2", "(Landroid/content/Context;Ljava/io/File;)Landroid/net/Uri;", "Li/b$b;", "s2", "g", "Landroid/content/Context;", "h", "Ls1/h;", IntegerTokenConverter.CONVERTER_KEY, "LU0/a;", "j", "LB0/c;", "k", "Ls1/a;", "l", "LB4/f;", "m", "LT2/a;", "n", "La3/c;", "o", "Lp2/M;", "Lq2/c;", "p", "Lq2/c;", "downloadApkButler", "q", "I", "downloadApkId", "Li/b;", "r", "Li/b;", "apkStorage", "Lm2/a;", "s", "Lm2/a;", "backendUpdateInfoCacheBox", "t", "b", "c", DateTokenConverter.CONVERTER_KEY, "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class ApplicationUpdateManager extends BaseUpdatableModule {

    /* JADX INFO: renamed from: u */
    public static final Logger2 f13836u = LoggerFactory.f1319a.m1582b(Reflection.m19809b(ApplicationUpdateManager.class));

    /* JADX INFO: renamed from: v */
    public static final CacheExpire.a f13837v = new CacheExpire.a(ComponentTracker.DEFAULT_TIMEOUT);

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final Context context;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public final Links links;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final SettingsManager settingsManager;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final NotificationManager notificationManager;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public final Configurations configurations;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public final Localization localization;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public final HttpClient httpClient;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public final JsonSerializer2 jsonSerializer;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public final Threading threading;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public final Butler<ApkDownloadingProgress> downloadApkButler;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public volatile int downloadApkId;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    public final ApkStorage apkStorage;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    public final CacheBox<HttpResponse> backendUpdateInfoCacheBox;

    /* JADX INFO: renamed from: i.d$a */
    /* JADX INFO: compiled from: ApplicationUpdateManager.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public /* synthetic */ class a extends FunctionReferenceImpl implements Function1<StorageChanged, Unit> {
        public a(Object obj) {
            super(1, obj, ApplicationUpdateManager.class, "onStorageChanged", "onStorageChanged(Lcom/adguard/mobile/multikit/common/storage/StorageChanged;)V", 0);
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(StorageChanged storageChanged) {
            m15558t(storageChanged);
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: t */
        public final void m15558t(StorageChanged p9) {
            Intrinsics.m19859f(p9, "p0");
            ((ApplicationUpdateManager) this.receiver).m15554p2(p9);
        }
    }

    /* JADX INFO: renamed from: i.d$b */
    /* JADX INFO: compiled from: ApplicationUpdateManager.kt */
    @Metadata(m19801d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005¨\u0006\u0006"}, m19802d2 = {"Li/d$b;", "", "a", "b", "Li/d$b$a;", "Li/d$b$b;", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public interface b {

        /* JADX INFO: renamed from: i.d$b$a, reason: from toString */
        /* JADX INFO: compiled from: ApplicationUpdateManager.kt */
        @Metadata(m19801d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014¨\u0006\u0015"}, m19802d2 = {"Li/d$b$a;", "LP2/d$a;", "Li/d$b;", "Li/d$d;", "updateInfo", "<init>", "(Li/d$d;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Li/d$d;", "()Li/d$d;", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
        public static final /* data */ class Finished implements UpdateState.a, b {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
            public final d updateInfo;

            public Finished(d updateInfo) {
                Intrinsics.m19859f(updateInfo, "updateInfo");
                this.updateInfo = updateInfo;
            }

            /* JADX INFO: renamed from: a, reason: from getter */
            public final d getUpdateInfo() {
                return this.updateInfo;
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Finished) && Intrinsics.m19854a(this.updateInfo, ((Finished) other).updateInfo);
            }

            public int hashCode() {
                return this.updateInfo.hashCode();
            }

            public String toString() {
                return "Finished(updateInfo=" + this.updateInfo + ")";
            }
        }

        /* JADX INFO: renamed from: i.d$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ApplicationUpdateManager.kt */
        @Metadata(m19801d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u00012\u00020\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m19802d2 = {"Li/d$b$b;", "", "Li/d$b;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
        public static final /* data */ class C7805b implements UpdateState, b {

            /* JADX INFO: renamed from: a */
            public static final C7805b f13852a = new C7805b();

            public boolean equals(Object other) {
                return this == other || (other instanceof C7805b);
            }

            public int hashCode() {
                return -149862575;
            }

            public String toString() {
                return "InProgress";
            }
        }
    }

    /* JADX INFO: renamed from: i.d$d */
    /* JADX INFO: compiled from: ApplicationUpdateManager.kt */
    @Metadata(m19801d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, m19802d2 = {"Li/d$d;", "", "<init>", "()V", "a", "b", "c", "Li/d$d$a;", "Li/d$d$b;", "Li/d$d$c;", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static abstract class d {

        /* JADX INFO: renamed from: i.d$d$a */
        /* JADX INFO: compiled from: ApplicationUpdateManager.kt */
        @Metadata(m19801d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m19802d2 = {"Li/d$d$a;", "Li/d$d;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
        public static final /* data */ class a extends d {

            /* JADX INFO: renamed from: a */
            public static final a f13853a = new a();

            public a() {
                super(null);
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof a);
            }

            public int hashCode() {
                return -1720771983;
            }

            public String toString() {
                return "FailedToCheckForUpdates";
            }
        }

        /* JADX INFO: renamed from: i.d$d$b */
        /* JADX INFO: compiled from: ApplicationUpdateManager.kt */
        @Metadata(m19801d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m19802d2 = {"Li/d$d$b;", "Li/d$d;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
        public static final /* data */ class b extends d {

            /* JADX INFO: renamed from: a */
            public static final b f13854a = new b();

            public b() {
                super(null);
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof b);
            }

            public int hashCode() {
                return 1826624772;
            }

            public String toString() {
                return "UpToDate";
            }
        }

        /* JADX INFO: renamed from: i.d$d$c, reason: from toString */
        /* JADX INFO: compiled from: ApplicationUpdateManager.kt */
        @Metadata(m19801d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, m19802d2 = {"Li/d$d$c;", "Li/d$d;", "Li/c;", "appBackendUpdateInfo", "<init>", "(Li/c;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Li/c;", "()Li/c;", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
        public static final /* data */ class UpdateAvailable extends d {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
            public final AppBackendUpdateInfo appBackendUpdateInfo;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public UpdateAvailable(AppBackendUpdateInfo appBackendUpdateInfo) {
                super(null);
                Intrinsics.m19859f(appBackendUpdateInfo, "appBackendUpdateInfo");
                this.appBackendUpdateInfo = appBackendUpdateInfo;
            }

            /* JADX INFO: renamed from: a, reason: from getter */
            public final AppBackendUpdateInfo getAppBackendUpdateInfo() {
                return this.appBackendUpdateInfo;
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof UpdateAvailable) && Intrinsics.m19854a(this.appBackendUpdateInfo, ((UpdateAvailable) other).appBackendUpdateInfo);
            }

            public int hashCode() {
                return this.appBackendUpdateInfo.hashCode();
            }

            public String toString() {
                return "UpdateAvailable(appBackendUpdateInfo=" + this.appBackendUpdateInfo + ")";
            }
        }

        public d() {
        }

        public /* synthetic */ d(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: i.d$e */
    /* JADX INFO: compiled from: ApplicationUpdateManager.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public /* synthetic */ class e extends FunctionReferenceImpl implements InterfaceC0107a<List<? extends ApkStorage.Directory>> {
        public e(Object obj) {
            super(0, obj, ApplicationUpdateManager.class, "resolveApkDirectories", "resolveApkDirectories()Ljava/util/List;", 0);
        }

        @Override // p016B6.InterfaceC0107a
        /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
        public final List<ApkStorage.Directory> invoke() {
            return ((ApplicationUpdateManager) this.receiver).m15557s2();
        }
    }

    /* JADX INFO: renamed from: i.d$f */
    /* JADX INFO: compiled from: ApplicationUpdateManager.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public /* synthetic */ class f extends FunctionReferenceImpl implements InterfaceC0107a<HttpResponse> {
        public f(Object obj) {
            super(0, obj, ApplicationUpdateManager.class, "downloadApplicationUpdateResponse", "downloadApplicationUpdateResponse()Lcom/adguard/mobile/multikit/common/net/http/api/HttpResponse;", 0);
        }

        @Override // p016B6.InterfaceC0107a
        /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
        public final HttpResponse invoke() {
            return ((ApplicationUpdateManager) this.receiver).m15550l2();
        }
    }

    /* JADX INFO: renamed from: i.d$g */
    /* JADX INFO: compiled from: ApplicationUpdateManager.kt */
    @Metadata(m19801d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Lq2/d;", "Li/a;", "Lm6/E;", "a", "(Lq2/d;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class g extends Lambda implements Function1<SimpleButler<ApkDownloadingProgress, ApkDownloadingProgress>, Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ String f13857i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ String f13858j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(String str, String str2) {
            super(1);
            this.f13857i = str;
            this.f13858j = str2;
        }

        /* JADX INFO: renamed from: a */
        public final void m15563a(SimpleButler<ApkDownloadingProgress, ApkDownloadingProgress> processData) {
            Intrinsics.m19859f(processData, "$this$processData");
            ApplicationUpdateManager.this.m15549k2(processData, this.f13857i, this.f13858j);
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(SimpleButler<ApkDownloadingProgress, ApkDownloadingProgress> simpleButler) {
            m15563a(simpleButler);
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: i.d$h */
    /* JADX INFO: compiled from: ApplicationUpdateManager.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Li/a;", "a", "()Li/a;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class h extends Lambda implements InterfaceC0107a<ApkDownloadingProgress> {

        /* JADX INFO: renamed from: e */
        public static final h f13859e = new h();

        public h() {
            super(0);
        }

        @Override // p016B6.InterfaceC0107a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final ApkDownloadingProgress invoke() {
            return null;
        }
    }

    /* JADX INFO: renamed from: i.d$i */
    /* JADX INFO: compiled from: ApplicationUpdateManager.kt */
    @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m19802d2 = {"LT2/h;", "Lm6/E;", "a", "(LT2/h;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class i extends Lambda implements Function1<HttpRequestBuilder, Unit> {
        public i() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m15565a(HttpRequestBuilder get) {
            Intrinsics.m19859f(get, "$this$get");
            get.m6255e(ApplicationUpdateManager.this.links.mo15055C());
            get.m6263m("app_id", ApplicationUpdateManager.this.settingsManager.mo6427A0());
            get.m6263m("app_version", ApplicationUpdateManager.this.configurations.getAppVersionToUpdate());
            get.m6263m("locale", ApplicationUpdateManager.this.localization.m369a().getLanguage());
            get.m6263m("force", "true");
            get.m6263m("channel", ApplicationUpdateManager.this.settingsManager.mo6441V().getChannelName());
            get.m6263m("sdk", String.valueOf(Build.VERSION.SDK_INT));
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(HttpRequestBuilder httpRequestBuilder) {
            m15565a(httpRequestBuilder);
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: i.d$j */
    /* JADX INFO: compiled from: ApplicationUpdateManager.kt */
    @Metadata(m19801d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Lm6/n;", "", "", "invoke", "()Lm6/n;", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class j extends Lambda implements InterfaceC0107a<Tuples<? extends Object, ? extends Boolean>> {

        /* JADX INFO: renamed from: e */
        public static final j f13861e = new j();

        public j() {
            super(0);
        }

        @Override // p016B6.InterfaceC0107a
        public final Tuples<? extends Object, ? extends Boolean> invoke() {
            return Tuples3.m21624a(b.C7805b.f13852a, Boolean.TRUE);
        }
    }

    /* JADX INFO: renamed from: i.d$k */
    /* JADX INFO: compiled from: ApplicationUpdateManager.kt */
    @Metadata(m19801d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Lm6/n;", "", "", "invoke", "()Lm6/n;", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class k extends Lambda implements InterfaceC0107a<Tuples<? extends Object, ? extends Boolean>> {
        public k() {
            super(0);
        }

        @Override // p016B6.InterfaceC0107a
        public final Tuples<? extends Object, ? extends Boolean> invoke() {
            d updateAvailable;
            HttpResponse httpResponse = (HttpResponse) ApplicationUpdateManager.this.backendUpdateInfoCacheBox.m21424b();
            ApplicationUpdateResponse applicationUpdateResponse = httpResponse != null ? (ApplicationUpdateResponse) HttpResponseJsonResult.m6282a(httpResponse, ApplicationUpdateResponse.INSTANCE, ApplicationUpdateManager.this.jsonSerializer) : null;
            if (applicationUpdateResponse == null) {
                updateAvailable = d.a.f13853a;
            } else {
                String updateUrl = applicationUpdateResponse.getUpdateUrl();
                if (updateUrl == null || StringsJVM.m7143y(updateUrl)) {
                    updateAvailable = d.b.f13854a;
                } else {
                    String version = applicationUpdateResponse.getVersion();
                    String versionTitle = applicationUpdateResponse.getVersionTitle();
                    String updateUrl2 = applicationUpdateResponse.getUpdateUrl();
                    Intrinsics.m19856c(updateUrl2);
                    updateAvailable = new d.UpdateAvailable(new AppBackendUpdateInfo(version, versionTitle, updateUrl2, applicationUpdateResponse.getReleaseNotes()));
                }
            }
            return Tuples3.m21624a(new b.Finished(updateAvailable), Boolean.TRUE);
        }
    }

    /* JADX INFO: renamed from: i.d$l */
    /* JADX INFO: compiled from: ApplicationUpdateManager.kt */
    @Metadata(m19801d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m19802d2 = {"i/d$l", "LG2/b;", "", "percent", "Lm6/E;", "a", "(I)V", "LS2/f;", "state", "b", "(LS2/f;)V", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class l extends DownloadProvider2 {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ SimpleButler<ApkDownloadingProgress, ApkDownloadingProgress> f13863a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ CountDownLatch f13864b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ ApplicationUpdateManager f13865c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ File f13866d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f13867e;

        /* JADX INFO: renamed from: i.d$l$a */
        /* JADX INFO: compiled from: ApplicationUpdateManager.kt */
        @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
        public /* synthetic */ class a {

            /* JADX INFO: renamed from: a */
            public static final /* synthetic */ int[] f13868a;

            static {
                int[] iArr = new int[Methods4.values().length];
                try {
                    iArr[Methods4.InProgress.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[Methods4.Canceled.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[Methods4.Done.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                f13868a = iArr;
            }
        }

        public l(SimpleButler<ApkDownloadingProgress, ApkDownloadingProgress> simpleButler, CountDownLatch countDownLatch, ApplicationUpdateManager applicationUpdateManager, File file, String str) {
            this.f13863a = simpleButler;
            this.f13864b = countDownLatch;
            this.f13865c = applicationUpdateManager;
            this.f13866d = file;
            this.f13867e = str;
        }

        @Override // p057G2.DownloadProvider2
        /* JADX INFO: renamed from: a */
        public void mo1720a(int percent) {
            ApplicationUpdateManager.f13836u.debug("APK downloading progress: " + percent);
            this.f13863a.m23349g(new ApkDownloadingProgress.c(percent));
        }

        @Override // p057G2.DownloadProvider2
        /* JADX INFO: renamed from: b */
        public void mo1721b(Methods4 state) {
            Intrinsics.m19859f(state, "state");
            int i9 = a.f13868a[state.ordinal()];
            if (i9 != 1) {
                if (i9 != 2) {
                    if (i9 != 3) {
                        throw new NoWhenBranchMatchedException();
                    }
                    this.f13863a.m23349g(this.f13865c.m15547i2(this.f13866d, this.f13867e));
                    this.f13864b.countDown();
                    return;
                }
                ApplicationUpdateManager.f13836u.info("APK downloading was canceled by cause: " + state.getCause());
                this.f13863a.m23349g(new ApkDownloadingProgress.b(ApkDownloadingProgress.b.a.Canceled));
                this.f13864b.countDown();
            }
        }
    }

    /* JADX INFO: renamed from: i.d$m */
    /* JADX INFO: compiled from: ApplicationUpdateManager.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class m extends Lambda implements InterfaceC0107a<Unit> {
        public m() {
            super(0);
        }

        @Override // p016B6.InterfaceC0107a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            ApplicationUpdateManager.this.apkStorage.m15522p();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ApplicationUpdateManager(Context context, Links links, SettingsManager settingsManager, NotificationManager notificationManager, Configurations configurations, Localization localization, Bus bus, HttpClient httpClient, JsonSerializer2 jsonSerializer, Threading threading) {
        super("application", threading);
        Intrinsics.m19859f(context, "context");
        Intrinsics.m19859f(links, "links");
        Intrinsics.m19859f(settingsManager, "settingsManager");
        Intrinsics.m19859f(notificationManager, "notificationManager");
        Intrinsics.m19859f(configurations, "configurations");
        Intrinsics.m19859f(localization, "localization");
        Intrinsics.m19859f(bus, "bus");
        Intrinsics.m19859f(httpClient, "httpClient");
        Intrinsics.m19859f(jsonSerializer, "jsonSerializer");
        Intrinsics.m19859f(threading, "threading");
        this.context = context;
        this.links = links;
        this.settingsManager = settingsManager;
        this.notificationManager = notificationManager;
        this.configurations = configurations;
        this.localization = localization;
        this.httpClient = httpClient;
        this.jsonSerializer = jsonSerializer;
        this.threading = threading;
        this.downloadApkButler = new Butler<>(new CacheBox(CacheExpire.d.f18370b, false, false, h.f13859e, 6, null), threading, BusType.WithReceivedLastEvent);
        e eVar = new e(this);
        String apkName = configurations.getApkName();
        String appPackageName = configurations.getAppPackageName();
        long versionCode = configurations.getVersionCode();
        PackageManager packageManager = context.getPackageManager();
        Intrinsics.m19858e(packageManager, "getPackageManager(...)");
        this.apkStorage = new ApkStorage(eVar, apkName, appPackageName, versionCode, packageManager);
        this.backendUpdateInfoCacheBox = new CacheBox<>(f13837v, true, false, new f(this), 4, null);
        bus.mo23021c(Reflection.m19809b(StorageChanged.class), false, false, true, new a(this));
    }

    @Override // p138P2.UpdatableModule
    /* JADX INFO: renamed from: O0 */
    public List<InterfaceC0107a<Tuples<UpdateState, Boolean>>> mo43O0() {
        return Collections5.m22328p(j.f13861e, new k());
    }

    /* JADX INFO: renamed from: h2 */
    public final void m15546h2() {
        this.notificationManager.m5095k(NotificationManager.e.f176b);
        this.settingsManager.mo6439S0(0);
        this.settingsManager.mo6429C0(false);
    }

    /* JADX INFO: renamed from: i2 */
    public final ApkDownloadingProgress m15547i2(File temp, String version) {
        File fileM15507a = this.apkStorage.m15507a(temp, version);
        if (fileM15507a == null) {
            return new ApkDownloadingProgress.b(ApkDownloadingProgress.b.a.FileOperationFailed);
        }
        if (version == null || StringsJVM.m7143y(version) || this.apkStorage.m15516j(fileM15507a, version)) {
            this.apkStorage.m15521o(fileM15507a);
            Uri uriM15551m2 = m15551m2(this.context, fileM15507a);
            return uriM15551m2 == null ? new ApkDownloadingProgress.b(ApkDownloadingProgress.b.a.EmptyFileUri) : new ApkDownloadingProgress.a(uriM15551m2);
        }
        f13836u.info("The downloaded APK does not belong to version " + version);
        fileM15507a.delete();
        return new ApkDownloadingProgress.b(ApkDownloadingProgress.b.a.InvalidApk);
    }

    /* JADX INFO: renamed from: j2 */
    public final void m15548j2(String url, String version, boolean onUiThread, Function1<? super ApkDownloadingProgress, Unit> processProgress) {
        Intrinsics.m19859f(url, "url");
        Intrinsics.m19859f(processProgress, "processProgress");
        this.downloadApkButler.m23341i(processProgress, onUiThread).m23350h(new g(url, version));
    }

    /* JADX INFO: renamed from: k2 */
    public final void m15549k2(SimpleButler<ApkDownloadingProgress, ApkDownloadingProgress> butler, String url, String version) {
        File fileM15511e = this.apkStorage.m15511e(version);
        if (fileM15511e != null) {
            Uri uriM15551m2 = m15551m2(this.context, fileM15511e);
            if (uriM15551m2 != null) {
                f13836u.info("Reusing the stored APK " + fileM15511e.getName());
                butler.m23349g(new ApkDownloadingProgress.a(uriM15551m2));
                butler.m23346c();
                return;
            }
            f13836u.warn("The stored APK " + fileM15511e.getName() + " cannot be handed to the installer, downloading the APK again");
        }
        File fileM15523q = this.apkStorage.m15523q(version);
        if (fileM15523q == null) {
            f13836u.info("APK downloading error, the file path is empty");
            butler.m23349g(new ApkDownloadingProgress.b(ApkDownloadingProgress.b.a.EmptyFilePath));
            butler.m23346c();
        } else {
            if (fileM15523q.exists() && !fileM15523q.delete()) {
                f13836u.info("APK downloading error, the existing file not deleted");
                butler.m23349g(new ApkDownloadingProgress.b(ApkDownloadingProgress.b.a.FileNotDeleted));
                butler.m23346c();
                return;
            }
            CountDownLatch countDownLatch = new CountDownLatch(1);
            try {
                this.downloadApkId = DownloadProvider.f1435a.m1684e(fileM15523q, url, m15553o2(butler, fileM15523q, version, countDownLatch));
                countDownLatch.await();
                fileM15523q.delete();
                butler.m23346c();
            } catch (Throwable th) {
                fileM15523q.delete();
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: l2 */
    public final HttpResponse m15550l2() {
        f13836u.info("Requesting app updates");
        HttpResponse httpResponseMo6223d = this.httpClient.mo6223d(this.links.mo15061b(), new i());
        if (httpResponseMo6223d.getStatusCode() == 200) {
            return httpResponseMo6223d;
        }
        return null;
    }

    /* JADX INFO: renamed from: m2 */
    public final Uri m15551m2(Context context, File file) {
        try {
            return FileProvider.getUriForFile(context, this.configurations.getAppPackageName() + ".file.provider", file);
        } catch (Throwable unused) {
            f13836u.warn("Failed to get uri for file " + file.getPath());
            return null;
        }
    }

    /* JADX INFO: renamed from: n2 */
    public final void m15552n2(Activity activity, Uri uri) {
        Intrinsics.m19859f(activity, "activity");
        Intrinsics.m19859f(uri, "uri");
        m15546h2();
        Android2.f20764a.m24700c(activity, uri);
    }

    /* JADX INFO: renamed from: o2 */
    public final l m15553o2(SimpleButler<ApkDownloadingProgress, ApkDownloadingProgress> butler, File temp, String version, CountDownLatch synchronizer) {
        return new l(butler, synchronizer, this, temp, version);
    }

    /* JADX INFO: renamed from: p2 */
    public final void m15554p2(StorageChanged event) {
        if (event.getStorageKey() == StorageKey2.UpdateChannel) {
            this.backendUpdateInfoCacheBox.m21429g();
        }
    }

    /* JADX INFO: renamed from: q2 */
    public final void m15555q2(int notificationId) {
        if (notificationId == NotificationManager.e.f176b.getValue()) {
            this.settingsManager.mo6429C0(false);
        }
    }

    /* JADX INFO: renamed from: r2 */
    public final void m15556r2() {
        this.threading.getBackground().mo22949a(new m());
    }

    /* JADX INFO: renamed from: s2 */
    public final List<ApkStorage.Directory> m15557s2() {
        ArrayList arrayList = new ArrayList();
        File externalCacheDir = this.context.getExternalCacheDir();
        if (externalCacheDir != null) {
            arrayList.add(new ApkStorage.Directory(externalCacheDir, false));
        }
        File externalStoragePublicDirectory = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS);
        if (externalStoragePublicDirectory != null) {
            arrayList.add(new ApkStorage.Directory(externalStoragePublicDirectory, true));
        }
        File cacheDir = this.context.getCacheDir();
        Intrinsics.m19858e(cacheDir, "getCacheDir(...)");
        arrayList.add(new ApkStorage.Directory(cacheDir, false));
        return arrayList;
    }
}
