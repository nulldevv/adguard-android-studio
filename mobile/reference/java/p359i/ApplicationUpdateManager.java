package p359i;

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
import kotlin.Logger2;
import kotlin.LoggerFactory;
import p032D1.Configurations;
import p032D1.Links;
import p034D3.DownloadProvider;
import p034D3.DownloadProvider2;
import p056F5.Localization;
import p061G0.NotificationManager;
import p124M3.BaseUpdatableModule;
import p124M3.UpdateState;
import p139N8.StringsJVM;
import p154P3.Methods4;
import p164Q3.HttpClient;
import p164Q3.HttpRequestBuilder;
import p164Q3.HttpResponse;
import p164Q3.HttpResponseJsonResult;
import p234X3.JsonSerializer2;
import p262a1.SettingsManager;
import p320e4.StorageChanged;
import p323e7.NoWhenBranchMatchedException;
import p323e7.Tuples;
import p323e7.Tuples3;
import p323e7.Unit;
import p334f7.Collections4;
import p374j3.CacheBox;
import p374j3.CacheExpire;
import p407m3.Bus;
import p407m3.Threading;
import p418n3.BusType;
import p418n3.Butler;
import p418n3.SimpleButler;
import p488t7.InterfaceC10177a;
import p530x5.Android2;
import p546z1.StorageKey2;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.FunctionReferenceImpl;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: i.d, reason: use source file name */
/* JADX INFO: compiled from: ApplicationUpdateManager.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000Ù\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b*\u0001?\u0018\u0000 r2\u00020\u0001:\u0003stuBW\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J'\u0010\u001d\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u001c0\u001a0\u00190\u0018H\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u001d\u0010$\u001a\u00020#2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010\"\u001a\u00020!¢\u0006\u0004\b$\u0010%J;\u0010-\u001a\u00020#2\u0006\u0010'\u001a\u00020&2\b\u0010(\u001a\u0004\u0018\u00010&2\u0006\u0010)\u001a\u00020\u001c2\u0012\u0010,\u001a\u000e\u0012\u0004\u0012\u00020+\u0012\u0004\u0012\u00020#0*¢\u0006\u0004\b-\u0010.J\r\u0010/\u001a\u00020#¢\u0006\u0004\b/\u00100J\r\u00101\u001a\u00020#¢\u0006\u0004\b1\u00100J\u0015\u00104\u001a\u00020#2\u0006\u00103\u001a\u000202¢\u0006\u0004\b4\u00105J\r\u00106\u001a\u00020#¢\u0006\u0004\b6\u00100J5\u00109\u001a\u00020#2\u0012\u00108\u001a\u000e\u0012\u0004\u0012\u00020+\u0012\u0004\u0012\u00020+072\u0006\u0010'\u001a\u00020&2\b\u0010(\u001a\u0004\u0018\u00010&H\u0002¢\u0006\u0004\b9\u0010:J=\u0010@\u001a\u00020?2\u0012\u00108\u001a\u000e\u0012\u0004\u0012\u00020+\u0012\u0004\u0012\u00020+072\u0006\u0010<\u001a\u00020;2\b\u0010(\u001a\u0004\u0018\u00010&2\u0006\u0010>\u001a\u00020=H\u0002¢\u0006\u0004\b@\u0010AJ!\u0010B\u001a\u00020+2\u0006\u0010<\u001a\u00020;2\b\u0010(\u001a\u0004\u0018\u00010&H\u0002¢\u0006\u0004\bB\u0010CJ\u0017\u0010F\u001a\u00020#2\u0006\u0010E\u001a\u00020DH\u0002¢\u0006\u0004\bF\u0010GJ\u0011\u0010I\u001a\u0004\u0018\u00010HH\u0002¢\u0006\u0004\bI\u0010JJ\u000f\u0010K\u001a\u00020#H\u0002¢\u0006\u0004\bK\u00100J!\u0010M\u001a\u0004\u0018\u00010!2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010L\u001a\u00020;H\u0002¢\u0006\u0004\bM\u0010NJ\u0015\u0010P\u001a\b\u0012\u0004\u0012\u00020O0\u0018H\u0002¢\u0006\u0004\bP\u0010\u001eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bQ\u0010RR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bS\u0010TR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bU\u0010VR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bW\u0010XR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bY\u0010ZR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b[\u0010\\R\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b]\u0010^R\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b_\u0010`R\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\ba\u0010bR\u001a\u0010f\u001a\b\u0012\u0004\u0012\u00020+0c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bd\u0010eR\u0016\u0010i\u001a\u0002028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bg\u0010hR\u0014\u0010m\u001a\u00020j8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bk\u0010lR\u001a\u0010q\u001a\b\u0012\u0004\u0012\u00020H0n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bo\u0010p¨\u0006v"}, m34209d2 = {"Li/d;", "LM3/a;", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "LD1/h;", "links", "La1/a;", "settingsManager", "LG0/c;", "notificationManager", "LD1/a;", "configurations", "LF5/f;", "localization", "Lm3/e;", "bus", "LQ3/a;", "httpClient", "LX3/c;", "jsonSerializer", "Lm3/N;", "threading", "<init>", "(Landroid/content/Context;LD1/h;La1/a;LG0/c;LD1/a;LF5/f;Lm3/e;LQ3/a;LX3/c;Lm3/N;)V", "", "Lkotlin/Function0;", "Le7/n;", "LM3/d;", "", "z", "()Ljava/util/List;", "Landroid/app/Activity;", "activity", "Landroid/net/Uri;", "uri", "Le7/E;", "Gb", "(Landroid/app/Activity;Landroid/net/Uri;)V", "", "url", "version", "onUiThread", "Lkotlin/Function1;", "Li/a;", "processProgress", "Cb", "(Ljava/lang/String;Ljava/lang/String;ZLkotlin/jvm/functions/Function1;)V", "yb", "()V", "Kb", "", "notificationId", "Jb", "(I)V", "Ab", "Ln3/d;", "butler", "Db", "(Ln3/d;Ljava/lang/String;Ljava/lang/String;)V", "Ljava/io/File;", "temp", "Ljava/util/concurrent/CountDownLatch;", "synchronizer", "i/d$l", "Hb", "(Ln3/d;Ljava/io/File;Ljava/lang/String;Ljava/util/concurrent/CountDownLatch;)Li/d$l;", "Bb", "(Ljava/io/File;Ljava/lang/String;)Li/a;", "Le4/b;", NotificationCompat.CATEGORY_EVENT, "Ib", "(Le4/b;)V", "LQ3/l;", "Eb", "()LQ3/l;", "zb", Action.FILE_ATTRIBUTE, "Fb", "(Landroid/content/Context;Ljava/io/File;)Landroid/net/Uri;", "Li/b$b;", "Lb", "g", "Landroid/content/Context;", "h", "LD1/h;", IntegerTokenConverter.CONVERTER_KEY, "La1/a;", "j", "LG0/c;", "k", "LD1/a;", "l", "LF5/f;", "m", "LQ3/a;", "n", "LX3/c;", "o", "Lm3/N;", "Ln3/c;", "p", "Ln3/c;", "downloadApkButler", "q", "I", "downloadApkId", "Li/b;", "r", "Li/b;", "apkStorage", "Lj3/a;", "s", "Lj3/a;", "backendUpdateInfoCacheBox", "t", "b", "c", DateTokenConverter.CONVERTER_KEY, "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class ApplicationUpdateManager extends BaseUpdatableModule {

    /* JADX INFO: renamed from: u */
    public static final Logger2 f32879u = LoggerFactory.f756a.m1215b(Reflection.m34216b(ApplicationUpdateManager.class));

    /* JADX INFO: renamed from: v */
    public static final CacheExpire.a f32880v = new CacheExpire.a(ComponentTracker.DEFAULT_TIMEOUT);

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
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class a extends FunctionReferenceImpl implements Function1<StorageChanged, Unit> {
        public a(Object obj) {
            super(1, obj, ApplicationUpdateManager.class, "onStorageChanged", "onStorageChanged(Lcom/adguard/mobile/multikit/common/storage/StorageChanged;)V", 0);
        }

        /* JADX INFO: renamed from: b */
        public final void m29692b(StorageChanged p10) {
            Intrinsics3.m34267g(p10, "p0");
            ((ApplicationUpdateManager) this.receiver).m29686Ib(p10);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(StorageChanged storageChanged) {
            m29692b(storageChanged);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: i.d$b */
    /* JADX INFO: compiled from: ApplicationUpdateManager.kt */
    @Metadata(m34208d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005¨\u0006\u0006"}, m34209d2 = {"Li/d$b;", "", "a", "b", "Li/d$b$a;", "Li/d$b$b;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public interface b {

        /* JADX INFO: renamed from: i.d$b$a, reason: from toString */
        /* JADX INFO: compiled from: ApplicationUpdateManager.kt */
        @Metadata(m34208d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014¨\u0006\u0015"}, m34209d2 = {"Li/d$b$a;", "LM3/d$a;", "Li/d$b;", "Li/d$d;", "updateInfo", "<init>", "(Li/d$d;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Li/d$d;", "()Li/d$d;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final /* data */ class Finished implements UpdateState.a, b {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
            public final d updateInfo;

            public Finished(d updateInfo) {
                Intrinsics3.m34267g(updateInfo, "updateInfo");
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
                return (other instanceof Finished) && Intrinsics3.m34262b(this.updateInfo, ((Finished) other).updateInfo);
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
        @Metadata(m34208d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u00012\u00020\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m34209d2 = {"Li/d$b$b;", "", "Li/d$b;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final /* data */ class C11593b implements UpdateState, b {

            /* JADX INFO: renamed from: a */
            public static final C11593b f32895a = new C11593b();

            public boolean equals(Object other) {
                return this == other || (other instanceof C11593b);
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
    @Metadata(m34208d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, m34209d2 = {"Li/d$d;", "", "<init>", "()V", "a", "b", "c", "Li/d$d$a;", "Li/d$d$b;", "Li/d$d$c;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static abstract class d {

        /* JADX INFO: renamed from: i.d$d$a */
        /* JADX INFO: compiled from: ApplicationUpdateManager.kt */
        @Metadata(m34208d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m34209d2 = {"Li/d$d$a;", "Li/d$d;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final /* data */ class a extends d {

            /* JADX INFO: renamed from: a */
            public static final a f32896a = new a();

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
        @Metadata(m34208d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m34209d2 = {"Li/d$d$b;", "Li/d$d;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final /* data */ class b extends d {

            /* JADX INFO: renamed from: a */
            public static final b f32897a = new b();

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
        @Metadata(m34208d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, m34209d2 = {"Li/d$d$c;", "Li/d$d;", "Li/c;", "appBackendUpdateInfo", "<init>", "(Li/c;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Li/c;", "()Li/c;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final /* data */ class UpdateAvailable extends d {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
            public final AppBackendUpdateInfo appBackendUpdateInfo;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public UpdateAvailable(AppBackendUpdateInfo appBackendUpdateInfo) {
                super(null);
                Intrinsics3.m34267g(appBackendUpdateInfo, "appBackendUpdateInfo");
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
                return (other instanceof UpdateAvailable) && Intrinsics3.m34262b(this.appBackendUpdateInfo, ((UpdateAvailable) other).appBackendUpdateInfo);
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
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class e extends FunctionReferenceImpl implements InterfaceC10177a<List<? extends ApkStorage.Directory>> {
        public e(Object obj) {
            super(0, obj, ApplicationUpdateManager.class, "resolveApkDirectories", "resolveApkDirectories()Ljava/util/List;", 0);
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final List<ApkStorage.Directory> invoke() {
            return ((ApplicationUpdateManager) this.receiver).m29689Lb();
        }
    }

    /* JADX INFO: renamed from: i.d$f */
    /* JADX INFO: compiled from: ApplicationUpdateManager.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class f extends FunctionReferenceImpl implements InterfaceC10177a<HttpResponse> {
        public f(Object obj) {
            super(0, obj, ApplicationUpdateManager.class, "downloadApplicationUpdateResponse", "downloadApplicationUpdateResponse()Lcom/adguard/mobile/multikit/common/net/http/api/HttpResponse;", 0);
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final HttpResponse invoke() {
            return ((ApplicationUpdateManager) this.receiver).m29682Eb();
        }
    }

    /* JADX INFO: renamed from: i.d$g */
    /* JADX INFO: compiled from: ApplicationUpdateManager.kt */
    @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Ln3/d;", "Li/a;", "Le7/E;", "a", "(Ln3/d;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class g extends Lambda implements Function1<SimpleButler<ApkDownloadingProgress, ApkDownloadingProgress>, Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ String f32900i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ String f32901j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(String str, String str2) {
            super(1);
            this.f32900i = str;
            this.f32901j = str2;
        }

        /* JADX INFO: renamed from: a */
        public final void m29697a(SimpleButler<ApkDownloadingProgress, ApkDownloadingProgress> processData) {
            Intrinsics3.m34267g(processData, "$this$processData");
            ApplicationUpdateManager.this.m29681Db(processData, this.f32900i, this.f32901j);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(SimpleButler<ApkDownloadingProgress, ApkDownloadingProgress> simpleButler) {
            m29697a(simpleButler);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: i.d$h */
    /* JADX INFO: compiled from: ApplicationUpdateManager.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Li/a;", "a", "()Li/a;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class h extends Lambda implements InterfaceC10177a<ApkDownloadingProgress> {

        /* JADX INFO: renamed from: e */
        public static final h f32902e = new h();

        public h() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final ApkDownloadingProgress invoke() {
            return null;
        }
    }

    /* JADX INFO: renamed from: i.d$i */
    /* JADX INFO: compiled from: ApplicationUpdateManager.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LQ3/h;", "Le7/E;", "a", "(LQ3/h;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class i extends Lambda implements Function1<HttpRequestBuilder, Unit> {
        public i() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m29699a(HttpRequestBuilder get) {
            Intrinsics3.m34267g(get, "$this$get");
            get.m10192e(ApplicationUpdateManager.this.links.mo1635Y());
            get.m10200m("app_id", ApplicationUpdateManager.this.settingsManager.mo14248I4());
            get.m10200m("app_version", ApplicationUpdateManager.this.configurations.getAppVersionToUpdate());
            get.m10200m("locale", ApplicationUpdateManager.this.localization.m3187a().getLanguage());
            get.m10200m("force", "true");
            get.m10200m("channel", ApplicationUpdateManager.this.settingsManager.mo14280k2().getChannelName());
            get.m10200m("sdk", String.valueOf(Build.VERSION.SDK_INT));
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(HttpRequestBuilder httpRequestBuilder) {
            m29699a(httpRequestBuilder);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: i.d$j */
    /* JADX INFO: compiled from: ApplicationUpdateManager.kt */
    @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Le7/n;", "", "", "invoke", "()Le7/n;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class j extends Lambda implements InterfaceC10177a<Tuples<? extends Object, ? extends Boolean>> {

        /* JADX INFO: renamed from: e */
        public static final j f32904e = new j();

        public j() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public final Tuples<? extends Object, ? extends Boolean> invoke() {
            return Tuples3.m27680a(b.C11593b.f32895a, Boolean.TRUE);
        }
    }

    /* JADX INFO: renamed from: i.d$k */
    /* JADX INFO: compiled from: ApplicationUpdateManager.kt */
    @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Le7/n;", "", "", "invoke", "()Le7/n;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class k extends Lambda implements InterfaceC10177a<Tuples<? extends Object, ? extends Boolean>> {
        public k() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public final Tuples<? extends Object, ? extends Boolean> invoke() {
            d updateAvailable;
            HttpResponse httpResponse = (HttpResponse) ApplicationUpdateManager.this.backendUpdateInfoCacheBox.m33053b();
            ApplicationUpdateResponse applicationUpdateResponse = httpResponse != null ? (ApplicationUpdateResponse) HttpResponseJsonResult.m10219a(httpResponse, ApplicationUpdateResponse.INSTANCE, ApplicationUpdateManager.this.jsonSerializer) : null;
            if (applicationUpdateResponse == null) {
                updateAvailable = d.a.f32896a;
            } else {
                String updateUrl = applicationUpdateResponse.getUpdateUrl();
                if (updateUrl == null || StringsJVM.m8997y(updateUrl)) {
                    updateAvailable = d.b.f32897a;
                } else {
                    String version = applicationUpdateResponse.getVersion();
                    String versionTitle = applicationUpdateResponse.getVersionTitle();
                    String updateUrl2 = applicationUpdateResponse.getUpdateUrl();
                    Intrinsics3.m34264d(updateUrl2);
                    updateAvailable = new d.UpdateAvailable(new AppBackendUpdateInfo(version, versionTitle, updateUrl2, applicationUpdateResponse.getReleaseNotes()));
                }
            }
            return Tuples3.m27680a(new b.Finished(updateAvailable), Boolean.TRUE);
        }
    }

    /* JADX INFO: renamed from: i.d$l */
    /* JADX INFO: compiled from: ApplicationUpdateManager.kt */
    @Metadata(m34208d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m34209d2 = {"i/d$l", "LD3/b;", "", "percent", "Le7/E;", "a", "(I)V", "LP3/f;", "state", "b", "(LP3/f;)V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class l extends DownloadProvider2 {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ SimpleButler<ApkDownloadingProgress, ApkDownloadingProgress> f32906a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ CountDownLatch f32907b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ ApplicationUpdateManager f32908c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ File f32909d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f32910e;

        /* JADX INFO: renamed from: i.d$l$a */
        /* JADX INFO: compiled from: ApplicationUpdateManager.kt */
        @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
        public /* synthetic */ class a {

            /* JADX INFO: renamed from: a */
            public static final /* synthetic */ int[] f32911a;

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
                f32911a = iArr;
            }
        }

        public l(SimpleButler<ApkDownloadingProgress, ApkDownloadingProgress> simpleButler, CountDownLatch countDownLatch, ApplicationUpdateManager applicationUpdateManager, File file, String str) {
            this.f32906a = simpleButler;
            this.f32907b = countDownLatch;
            this.f32908c = applicationUpdateManager;
            this.f32909d = file;
            this.f32910e = str;
        }

        @Override // p034D3.DownloadProvider2
        /* JADX INFO: renamed from: a */
        public void mo1735a(int percent) {
            ApplicationUpdateManager.f32879u.debug("APK downloading progress: " + percent);
            this.f32906a.m35381g(new ApkDownloadingProgress.c(percent));
        }

        @Override // p034D3.DownloadProvider2
        /* JADX INFO: renamed from: b */
        public void mo1736b(Methods4 state) {
            Intrinsics3.m34267g(state, "state");
            int i10 = a.f32911a[state.ordinal()];
            if (i10 != 1) {
                if (i10 != 2) {
                    if (i10 != 3) {
                        throw new NoWhenBranchMatchedException();
                    }
                    this.f32906a.m35381g(this.f32908c.m29679Bb(this.f32909d, this.f32910e));
                    this.f32907b.countDown();
                    return;
                }
                ApplicationUpdateManager.f32879u.info("APK downloading was canceled by cause: " + state.getCause());
                this.f32906a.m35381g(new ApkDownloadingProgress.b(ApkDownloadingProgress.b.a.Canceled));
                this.f32907b.countDown();
            }
        }
    }

    /* JADX INFO: renamed from: i.d$m */
    /* JADX INFO: compiled from: ApplicationUpdateManager.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class m extends Lambda implements InterfaceC10177a<Unit> {
        public m() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            ApplicationUpdateManager.this.apkStorage.m29653p();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ApplicationUpdateManager(Context context, Links links, SettingsManager settingsManager, NotificationManager notificationManager, Configurations configurations, Localization localization, Bus bus, HttpClient httpClient, JsonSerializer2 jsonSerializer, Threading threading) {
        super("application", threading);
        Intrinsics3.m34267g(context, "context");
        Intrinsics3.m34267g(links, "links");
        Intrinsics3.m34267g(settingsManager, "settingsManager");
        Intrinsics3.m34267g(notificationManager, "notificationManager");
        Intrinsics3.m34267g(configurations, "configurations");
        Intrinsics3.m34267g(localization, "localization");
        Intrinsics3.m34267g(bus, "bus");
        Intrinsics3.m34267g(httpClient, "httpClient");
        Intrinsics3.m34267g(jsonSerializer, "jsonSerializer");
        Intrinsics3.m34267g(threading, "threading");
        this.context = context;
        this.links = links;
        this.settingsManager = settingsManager;
        this.notificationManager = notificationManager;
        this.configurations = configurations;
        this.localization = localization;
        this.httpClient = httpClient;
        this.jsonSerializer = jsonSerializer;
        this.threading = threading;
        this.downloadApkButler = new Butler<>(new CacheBox(CacheExpire.d.f36035b, false, false, h.f32902e, 6, null), threading, BusType.WithReceivedLastEvent);
        e eVar = new e(this);
        String apkName = configurations.getApkName();
        String appPackageName = configurations.getAppPackageName();
        long versionCode = configurations.getVersionCode();
        PackageManager packageManager = context.getPackageManager();
        Intrinsics3.m34266f(packageManager, "getPackageManager(...)");
        this.apkStorage = new ApkStorage(eVar, apkName, appPackageName, versionCode, packageManager);
        this.backendUpdateInfoCacheBox = new CacheBox<>(f32880v, true, false, new f(this), 4, null);
        bus.mo35002b(Reflection.m34216b(StorageChanged.class), false, false, true, new a(this));
    }

    /* JADX INFO: renamed from: Ab */
    public final void m29678Ab() {
        if (this.settingsManager.mo14266a0()) {
            m29691zb();
        }
    }

    /* JADX INFO: renamed from: Bb */
    public final ApkDownloadingProgress m29679Bb(File temp, String version) {
        File fileM29638a = this.apkStorage.m29638a(temp, version);
        if (fileM29638a == null) {
            return new ApkDownloadingProgress.b(ApkDownloadingProgress.b.a.FileOperationFailed);
        }
        if (version == null || StringsJVM.m8997y(version) || this.apkStorage.m29647j(fileM29638a, version)) {
            this.apkStorage.m29652o(fileM29638a);
            Uri uriM29683Fb = m29683Fb(this.context, fileM29638a);
            return uriM29683Fb == null ? new ApkDownloadingProgress.b(ApkDownloadingProgress.b.a.EmptyFileUri) : new ApkDownloadingProgress.a(uriM29683Fb);
        }
        f32879u.info("The downloaded APK does not belong to version " + version);
        fileM29638a.delete();
        return new ApkDownloadingProgress.b(ApkDownloadingProgress.b.a.InvalidApk);
    }

    /* JADX INFO: renamed from: Cb */
    public final void m29680Cb(String url, String version, boolean onUiThread, Function1<? super ApkDownloadingProgress, Unit> processProgress) {
        Intrinsics3.m34267g(url, "url");
        Intrinsics3.m34267g(processProgress, "processProgress");
        this.downloadApkButler.m35373i(processProgress, onUiThread).m35382h(new g(url, version));
    }

    /* JADX INFO: renamed from: Db */
    public final void m29681Db(SimpleButler<ApkDownloadingProgress, ApkDownloadingProgress> butler, String url, String version) {
        File fileM29642e = this.apkStorage.m29642e(version);
        if (fileM29642e != null) {
            Uri uriM29683Fb = m29683Fb(this.context, fileM29642e);
            if (uriM29683Fb != null) {
                f32879u.info("Reusing the stored APK " + fileM29642e.getName());
                butler.m35381g(new ApkDownloadingProgress.a(uriM29683Fb));
                butler.m35378c();
                return;
            }
            f32879u.warn("The stored APK " + fileM29642e.getName() + " cannot be handed to the installer, downloading the APK again");
        }
        File fileM29654q = this.apkStorage.m29654q(version);
        if (fileM29654q == null) {
            f32879u.info("APK downloading error, the file path is empty");
            butler.m35381g(new ApkDownloadingProgress.b(ApkDownloadingProgress.b.a.EmptyFilePath));
            butler.m35378c();
        } else {
            if (fileM29654q.exists() && !fileM29654q.delete()) {
                f32879u.info("APK downloading error, the existing file not deleted");
                butler.m35381g(new ApkDownloadingProgress.b(ApkDownloadingProgress.b.a.FileNotDeleted));
                butler.m35378c();
                return;
            }
            CountDownLatch countDownLatch = new CountDownLatch(1);
            try {
                this.downloadApkId = DownloadProvider.f1022a.m1698f(fileM29654q, url, m29685Hb(butler, fileM29654q, version, countDownLatch));
                countDownLatch.await();
                fileM29654q.delete();
                butler.m35378c();
            } catch (Throwable th) {
                fileM29654q.delete();
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: Eb */
    public final HttpResponse m29682Eb() {
        f32879u.info("Requesting app updates");
        HttpResponse httpResponseMo10160d = this.httpClient.mo10160d(this.links.mo1649g(), new i());
        if (httpResponseMo10160d.getStatusCode() == 200) {
            return httpResponseMo10160d;
        }
        return null;
    }

    /* JADX INFO: renamed from: Fb */
    public final Uri m29683Fb(Context context, File file) {
        try {
            return FileProvider.getUriForFile(context, this.configurations.getAppPackageName() + ".file.provider", file);
        } catch (Throwable unused) {
            f32879u.warn("Failed to get uri for file " + file.getPath());
            return null;
        }
    }

    /* JADX INFO: renamed from: Gb */
    public final void m29684Gb(Activity activity, Uri uri) {
        Intrinsics3.m34267g(activity, "activity");
        Intrinsics3.m34267g(uri, "uri");
        m29691zb();
        Android2.f41758a.m39876c(activity, uri);
    }

    /* JADX INFO: renamed from: Hb */
    public final l m29685Hb(SimpleButler<ApkDownloadingProgress, ApkDownloadingProgress> butler, File temp, String version, CountDownLatch synchronizer) {
        return new l(butler, synchronizer, this, temp, version);
    }

    /* JADX INFO: renamed from: Ib */
    public final void m29686Ib(StorageChanged event) {
        if (event.getStorageKey() == StorageKey2.UpdateChannel) {
            this.backendUpdateInfoCacheBox.m33058g();
        }
    }

    /* JADX INFO: renamed from: Jb */
    public final void m29687Jb(int notificationId) {
        if (notificationId == NotificationManager.e.f2475b.getValue()) {
            this.settingsManager.mo14263Y4(false);
        }
    }

    /* JADX INFO: renamed from: Kb */
    public final void m29688Kb() {
        this.threading.getBackground().mo34931d(new m());
    }

    /* JADX INFO: renamed from: Lb */
    public final List<ApkStorage.Directory> m29689Lb() {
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
        Intrinsics3.m34266f(cacheDir, "getCacheDir(...)");
        arrayList.add(new ApkStorage.Directory(cacheDir, false));
        return arrayList;
    }

    /* JADX INFO: renamed from: yb */
    public final void m29690yb() {
        DownloadProvider.f1022a.m1697e(this.downloadApkId);
    }

    @Override // p124M3.UpdatableModule
    /* JADX INFO: renamed from: z */
    public List<InterfaceC10177a<Tuples<UpdateState, Boolean>>> mo1070z() {
        return Collections4.m28627p(j.f32904e, new k());
    }

    /* JADX INFO: renamed from: zb */
    public final void m29691zb() {
        this.notificationManager.m10791k(NotificationManager.e.f2475b);
        this.settingsManager.mo14297v6(0);
        this.settingsManager.mo14263Y4(false);
    }
}
