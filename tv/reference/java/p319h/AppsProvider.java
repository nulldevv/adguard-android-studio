package p319h;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import androidx.core.app.NotificationCompat;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.joran.action.Action;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import p005A4.Icon;
import p016B6.InterfaceC0107a;
import p197V7.Strings2;
import p201W2.PackageManagerWrapper;
import p289e.C5315j;
import p323h3.StorageChanged;
import p323h3.StorageKey;
import p361l1.PackageReceiver;
import p361l1.SystemLocaleChangeReceiver;
import p372m2.CacheBox;
import p372m2.CacheExpire;
import p376m6.Tuples;
import p376m6.Tuples3;
import p376m6.Unit;
import p382n2.AndroidVersion;
import p386n6.Collections5;
import p386n6.Maps2;
import p386n6.MutableCollectionsJVM;
import p386n6._Arrays;
import p386n6._Collections;
import p391o1.StorageKey2;
import p402p2.Bus;
import p402p2.Threading;
import p416q6.Comparisons3;
import p444t4.MemCache;
import p509F2.Logger2;
import p509F2.LoggerFactory;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.FunctionReferenceImpl;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: h.d, reason: use source file name */
/* JADX INFO: compiled from: AppsProvider.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000\u009c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u0000 \\2\u00020\u0001:\u0004NPSVB;\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ'\u0010\u0015\u001a\u0014\u0012\u0004\u0012\u00020\u0013\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00140\u00122\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0015\u0010\u0016J\u001d\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u00142\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0015\u0010\u001b\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\u0005¢\u0006\u0004\b\u001b\u0010\u001cJ\u0011\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0019\u0010!\u001a\u0004\u0018\u00010\u00172\u0006\u0010 \u001a\u00020\u0002H\u0002¢\u0006\u0004\b!\u0010\"J\u0017\u0010$\u001a\u00020\u00022\u0006\u0010#\u001a\u00020\u0005H\u0002¢\u0006\u0004\b$\u0010%J\u001f\u0010(\u001a\u00020\u00052\u0006\u0010'\u001a\u00020&2\u0006\u0010 \u001a\u00020\u0002H\u0002¢\u0006\u0004\b(\u0010)J!\u0010*\u001a\u0004\u0018\u00010\u00052\u0006\u0010'\u001a\u00020&2\u0006\u0010 \u001a\u00020\u0002H\u0002¢\u0006\u0004\b*\u0010)J!\u0010,\u001a\u0004\u0018\u00010+2\u0006\u0010'\u001a\u00020&2\u0006\u0010 \u001a\u00020\u0002H\u0002¢\u0006\u0004\b,\u0010-J\u0017\u00101\u001a\u0002002\u0006\u0010/\u001a\u00020.H\u0002¢\u0006\u0004\b1\u00102J\u0017\u00104\u001a\u0002002\u0006\u0010/\u001a\u000203H\u0002¢\u0006\u0004\b4\u00105J\u000f\u00106\u001a\u000200H\u0002¢\u0006\u0004\b6\u00107J\u0017\u00109\u001a\u0002002\u0006\u0010/\u001a\u000208H\u0002¢\u0006\u0004\b9\u0010:J\u001f\u0010<\u001a\u0002002\u0006\u0010;\u001a\u00020\u001d2\u0006\u0010\u001a\u001a\u00020\u0005H\u0002¢\u0006\u0004\b<\u0010=J\u001f\u0010>\u001a\u0002002\u0006\u0010;\u001a\u00020\u001d2\u0006\u0010\u001a\u001a\u00020\u0005H\u0002¢\u0006\u0004\b>\u0010=J\u000f\u0010?\u001a\u00020\u001dH\u0002¢\u0006\u0004\b?\u0010\u001fJ\u001d\u0010@\u001a\b\u0012\u0004\u0012\u00020\u00170\u00142\u0006\u0010 \u001a\u00020\u0002H\u0002¢\u0006\u0004\b@\u0010AJ\u0017\u0010C\u001a\u00020\u00102\u0006\u0010'\u001a\u00020BH\u0002¢\u0006\u0004\bC\u0010DJ+\u0010G\u001a\u00020\u00102\u0006\u0010'\u001a\u00020B2\u0012\u0010F\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00050E\"\u00020\u0005H\u0002¢\u0006\u0004\bG\u0010HR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010IR \u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bJ\u0010KR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bL\u0010MR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bN\u0010OR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bP\u0010QR\u001a\u0010U\u001a\b\u0012\u0004\u0012\u00020\u001d0R8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bS\u0010TR\u0018\u0010X\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bV\u0010WR\u0018\u0010[\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bY\u0010Z¨\u0006]"}, m19802d2 = {"Lh/d;", "Lh/l;", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Lt4/n;", "", "LA4/b;", "iconCache", "Lp2/e;", "bus", "Lh/f;", "localizedContextProvider", "Lp2/M;", "threading", "<init>", "(Landroid/content/Context;Lt4/n;Lp2/e;Lh/f;Lp2/M;)V", "", "withAdGuard", "", "", "", "w", "(Z)Ljava/util/Map;", "Lh/d$d;", "a", "(Z)Ljava/util/List;", "packageName", "m", "(Ljava/lang/String;)Ljava/lang/String;", "Lh/d$g;", "v", "()Lh/d$g;", "pinnedContext", "A", "(Landroid/content/Context;)Lh/d$d;", "language", "u", "(Ljava/lang/String;)Landroid/content/Context;", "Landroid/content/pm/ApplicationInfo;", "info", "x", "(Landroid/content/pm/ApplicationInfo;Landroid/content/Context;)Ljava/lang/String;", "y", "Landroid/content/res/Resources;", "z", "(Landroid/content/pm/ApplicationInfo;Landroid/content/Context;)Landroid/content/res/Resources;", "Lh3/b;", NotificationCompat.CATEGORY_EVENT, "Lm6/E;", "s", "(Lh3/b;)V", "Ll1/f$b;", "t", "(Ll1/f$b;)V", "k", "()V", "Ll1/d$b;", "r", "(Ll1/d$b;)V", "apps", "n", "(Lh/d$g;Ljava/lang/String;)V", "o", "l", "B", "(Landroid/content/Context;)Ljava/util/List;", "Landroid/content/pm/PackageInfo;", "p", "(Landroid/content/pm/PackageInfo;)Z", "", "perms", "q", "(Landroid/content/pm/PackageInfo;[Ljava/lang/String;)Z", "Landroid/content/Context;", "b", "Lt4/n;", "c", "Lp2/e;", DateTokenConverter.CONVERTER_KEY, "Lh/f;", "e", "Lp2/M;", "Lm2/a;", "f", "Lm2/a;", "appsBox", "g", "Ljava/lang/String;", "cachedLanguage", "h", "Lh/d$d;", "selfApp", IntegerTokenConverter.CONVERTER_KEY, "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class AppsProvider implements ManagedAppsProvider {

    /* JADX INFO: renamed from: j */
    public static final Logger2 f13636j = LoggerFactory.f1319a.m1582b(Reflection.m19809b(AppsProvider.class));

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Context context;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final MemCache<String, Icon> iconCache;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final Bus bus;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final LocalizedContextProvider localizedContextProvider;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final Threading threading;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final CacheBox<g> appsBox;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public String cachedLanguage;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public d selfApp;

    /* JADX INFO: renamed from: h.d$a */
    /* JADX INFO: compiled from: AppsProvider.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public /* synthetic */ class a extends FunctionReferenceImpl implements Function1<PackageReceiver.b, Unit> {
        public a(Object obj) {
            super(1, obj, AppsProvider.class, "onPackageEvent", "onPackageEvent(Lcom/adguard/android/receiver/PackageReceiver$PackageEvent;)V", 0);
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(PackageReceiver.b bVar) {
            m15284t(bVar);
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: t */
        public final void m15284t(PackageReceiver.b p9) {
            Intrinsics.m19859f(p9, "p0");
            ((AppsProvider) this.receiver).m15275r(p9);
        }
    }

    /* JADX INFO: renamed from: h.d$b */
    /* JADX INFO: compiled from: AppsProvider.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public /* synthetic */ class b extends FunctionReferenceImpl implements Function1<StorageChanged, Unit> {
        public b(Object obj) {
            super(1, obj, AppsProvider.class, "onStorageChanged", "onStorageChanged(Lcom/adguard/mobile/multikit/common/storage/StorageChanged;)V", 0);
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(StorageChanged storageChanged) {
            m15285t(storageChanged);
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: t */
        public final void m15285t(StorageChanged p9) {
            Intrinsics.m19859f(p9, "p0");
            ((AppsProvider) this.receiver).m15276s(p9);
        }
    }

    /* JADX INFO: renamed from: h.d$c */
    /* JADX INFO: compiled from: AppsProvider.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public /* synthetic */ class c extends FunctionReferenceImpl implements Function1<SystemLocaleChangeReceiver.SystemLocaleChangedEvent, Unit> {
        public c(Object obj) {
            super(1, obj, AppsProvider.class, "onSystemLocaleChangedEvent", "onSystemLocaleChangedEvent(Lcom/adguard/android/receiver/SystemLocaleChangeReceiver$SystemLocaleChangedEvent;)V", 0);
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(SystemLocaleChangeReceiver.SystemLocaleChangedEvent systemLocaleChangedEvent) {
            m15286t(systemLocaleChangedEvent);
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: t */
        public final void m15286t(SystemLocaleChangeReceiver.SystemLocaleChangedEvent p9) {
            Intrinsics.m19859f(p9, "p0");
            ((AppsProvider) this.receiver).m15277t(p9);
        }
    }

    /* JADX INFO: renamed from: h.d$d */
    /* JADX INFO: compiled from: AppsProvider.kt */
    @Metadata(m19801d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\n\u001a\u0004\b\t\u0010\fR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\r\u0010\u000f¨\u0006\u0010"}, m19802d2 = {"Lh/d$d;", "", "", "packageName", Action.NAME_ATTRIBUTE, "", "uid", "<init>", "(Ljava/lang/String;Ljava/lang/String;I)V", "a", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "c", "I", "()I", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class d {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final String packageName;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public final String name;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public final int uid;

        public d(String packageName, String name, int i9) {
            Intrinsics.m19859f(packageName, "packageName");
            Intrinsics.m19859f(name, "name");
            this.packageName = packageName;
            this.name = name;
            this.uid = i9;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getName() {
            return this.name;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getPackageName() {
            return this.packageName;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final int getUid() {
            return this.uid;
        }
    }

    /* JADX INFO: renamed from: h.d$e */
    /* JADX INFO: compiled from: AppsProvider.kt */
    @Metadata(m19801d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\n\u0010\f\u001a\u0004\b\b\u0010\r¨\u0006\u000e"}, m19802d2 = {"Lh/d$e;", "", "", "uid", "", "packageName", "<init>", "(ILjava/lang/String;)V", "a", "I", "b", "()I", "Ljava/lang/String;", "()Ljava/lang/String;", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class e {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final int uid;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public final String packageName;

        public e(int i9, String packageName) {
            Intrinsics.m19859f(packageName, "packageName");
            this.uid = i9;
            this.packageName = packageName;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getPackageName() {
            return this.packageName;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final int getUid() {
            return this.uid;
        }
    }

    /* JADX INFO: renamed from: h.d$g */
    /* JADX INFO: compiled from: AppsProvider.kt */
    @Metadata(m19801d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0010\b\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\n\u0018\u00002\u00020\u0001B/\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0018\u0010\t\u001a\u0014\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u0005¢\u0006\u0004\b\n\u0010\u000bR\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR)\u0010\t\u001a\u0014\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u00058\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u0010\u001a\u0004\b\f\u0010\u0011¨\u0006\u0012"}, m19802d2 = {"Lh/d$g;", "", "", "Lh/d$d;", "managedAppsList", "", "", "", "", "managedAppGroups", "<init>", "(Ljava/util/List;Ljava/util/Map;)V", "a", "Ljava/util/List;", "b", "()Ljava/util/List;", "Ljava/util/Map;", "()Ljava/util/Map;", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class g {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final List<d> managedAppsList;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public final Map<Integer, List<String>> managedAppGroups;

        public g(List<d> managedAppsList, Map<Integer, List<String>> managedAppGroups) {
            Intrinsics.m19859f(managedAppsList, "managedAppsList");
            Intrinsics.m19859f(managedAppGroups, "managedAppGroups");
            this.managedAppsList = managedAppsList;
            this.managedAppGroups = managedAppGroups;
        }

        /* JADX INFO: renamed from: a */
        public final Map<Integer, List<String>> m15292a() {
            return this.managedAppGroups;
        }

        /* JADX INFO: renamed from: b */
        public final List<d> m15293b() {
            return this.managedAppsList;
        }
    }

    /* JADX INFO: renamed from: h.d$h */
    /* JADX INFO: compiled from: AppsProvider.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public /* synthetic */ class h extends FunctionReferenceImpl implements InterfaceC0107a<g> {
        public h(Object obj) {
            super(0, obj, AppsProvider.class, "getApps", "getApps()Lcom/adguard/android/management/AppsProvider$ManagedApps;", 0);
        }

        @Override // p016B6.InterfaceC0107a
        /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
        public final g invoke() {
            return ((AppsProvider) this.receiver).m15269l();
        }
    }

    /* JADX INFO: renamed from: h.d$i */
    /* JADX INFO: compiled from: Comparisons.kt */
    @Metadata(m19801d1 = {"\u0000\f\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u00002\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00018\u00008\u00002\u000e\u0010\u0003\u001a\n \u0001*\u0004\u0018\u00018\u00008\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m19802d2 = {"T", "kotlin.jvm.PlatformType", "a", "b", "", "compare", "(Ljava/lang/Object;Ljava/lang/Object;)I", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class i<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t9, T t10) {
            return Comparisons3.m23542d(((d) t9).getName(), ((d) t10).getName());
        }
    }

    /* JADX INFO: renamed from: h.d$j */
    /* JADX INFO: compiled from: Comparisons.kt */
    @Metadata(m19801d1 = {"\u0000\f\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u00002\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00018\u00008\u00002\u000e\u0010\u0003\u001a\n \u0001*\u0004\u0018\u00018\u00008\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m19802d2 = {"T", "kotlin.jvm.PlatformType", "a", "b", "", "compare", "(Ljava/lang/Object;Ljava/lang/Object;)I", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class j<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t9, T t10) {
            return Comparisons3.m23542d(((d) t9).getName(), ((d) t10).getName());
        }
    }

    /* JADX INFO: renamed from: h.d$k */
    /* JADX INFO: compiled from: AppsProvider.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class k extends Lambda implements InterfaceC0107a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ PackageReceiver.b f13653i;

        /* JADX INFO: renamed from: h.d$k$a */
        /* JADX INFO: compiled from: AppsProvider.kt */
        @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Lh/d$g;", "it", "Lm6/E;", "a", "(Lh/d$g;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<g, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ PackageReceiver.b f13654e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ AppsProvider f13655i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(PackageReceiver.b bVar, AppsProvider appsProvider) {
                super(1);
                this.f13654e = bVar;
                this.f13655i = appsProvider;
            }

            /* JADX INFO: renamed from: a */
            public final void m15295a(g gVar) {
                if (gVar == null) {
                    return;
                }
                String packageName = this.f13654e.getPackageName();
                if (Intrinsics.m19854a(packageName, this.f13655i.context.getPackageName())) {
                    return;
                }
                String action = this.f13654e.getAction();
                if (Intrinsics.m19854a(action, "android.intent.action.PACKAGE_ADDED")) {
                    this.f13655i.m15271n(gVar, packageName);
                    return;
                }
                if (Intrinsics.m19854a(action, "android.intent.action.PACKAGE_FULLY_REMOVED")) {
                    this.f13655i.m15272o(gVar, packageName);
                    return;
                }
                AppsProvider.f13636j.debug("Bad event received: " + this.f13654e);
            }

            @Override // p522kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(g gVar) {
                m15295a(gVar);
                return Unit.f18551a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(PackageReceiver.b bVar) {
            super(0);
            this.f13653i = bVar;
        }

        @Override // p016B6.InterfaceC0107a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            CacheBox cacheBox = AppsProvider.this.appsBox;
            AppsProvider appsProvider = AppsProvider.this;
            PackageReceiver.b bVar = this.f13653i;
            synchronized (cacheBox) {
                Logger2 logger2 = AppsProvider.f13636j;
                try {
                    if (appsProvider.appsBox.m21426d()) {
                        AppsProvider.f13636j.debug("No need to handle the package receiver event, the apps box is not yet requested");
                    } else {
                        appsProvider.appsBox.m21428f(new a(bVar, appsProvider));
                    }
                } catch (Throwable th) {
                    logger2.error("Error occurred while method running safe with sync", th);
                }
                Unit unit = Unit.f18551a;
            }
        }
    }

    public AppsProvider(Context context, MemCache<String, Icon> iconCache, Bus bus, LocalizedContextProvider localizedContextProvider, Threading threading) {
        Intrinsics.m19859f(context, "context");
        Intrinsics.m19859f(iconCache, "iconCache");
        Intrinsics.m19859f(bus, "bus");
        Intrinsics.m19859f(localizedContextProvider, "localizedContextProvider");
        Intrinsics.m19859f(threading, "threading");
        this.context = context;
        this.iconCache = iconCache;
        this.bus = bus;
        this.localizedContextProvider = localizedContextProvider;
        this.threading = threading;
        this.appsBox = new CacheBox<>(CacheExpire.b.f18368b, false, false, new h(this), 6, null);
        this.selfApp = m15265A(m15278u(localizedContextProvider.mo5699b()));
        bus.mo23021c(Reflection.m19809b(PackageReceiver.b.class), false, false, true, new a(this));
        bus.mo23021c(Reflection.m19809b(StorageChanged.class), false, false, true, new b(this));
        bus.mo23021c(Reflection.m19809b(SystemLocaleChangeReceiver.SystemLocaleChangedEvent.class), false, false, true, new c(this));
        f13636j.info("Apps settings provider is initialized");
    }

    /* JADX INFO: renamed from: A */
    public final d m15265A(Context pinnedContext) {
        PackageManagerWrapper packageManagerWrapper = PackageManagerWrapper.f6089a;
        PackageInfo packageInfoM7313e = packageManagerWrapper.m7313e(this.context);
        if (packageInfoM7313e == null) {
            return null;
        }
        Context context = this.context;
        String packageName = packageInfoM7313e.packageName;
        Intrinsics.m19858e(packageName, "packageName");
        ApplicationInfo applicationInfoM7309a = packageManagerWrapper.m7309a(context, packageName);
        if (applicationInfoM7309a == null) {
            return null;
        }
        String packageName2 = packageInfoM7313e.packageName;
        Intrinsics.m19858e(packageName2, "packageName");
        return new d(packageName2, m15281x(applicationInfoM7309a, pinnedContext), applicationInfoM7309a.uid);
    }

    /* JADX INFO: renamed from: B */
    public final List<d> m15266B(Context pinnedContext) {
        String packageName;
        ArrayList arrayList = new ArrayList();
        for (PackageInfo packageInfo : PackageManagerWrapper.f6089a.m7310b(this.context)) {
            if (!Intrinsics.m19854a(packageInfo.packageName, this.context.getPackageName()) && m15273p(packageInfo)) {
                PackageManagerWrapper packageManagerWrapper = PackageManagerWrapper.f6089a;
                Context context = this.context;
                String packageName2 = packageInfo.packageName;
                Intrinsics.m19858e(packageName2, "packageName");
                ApplicationInfo applicationInfoM7309a = packageManagerWrapper.m7309a(context, packageName2);
                if (applicationInfoM7309a == null || (packageName = m15281x(applicationInfoM7309a, pinnedContext)) == null) {
                    packageName = packageInfo.packageName;
                    Intrinsics.m19858e(packageName, "packageName");
                }
                String packageName3 = packageInfo.packageName;
                Intrinsics.m19858e(packageName3, "packageName");
                arrayList.add(new d(packageName3, packageName, applicationInfoM7309a != null ? applicationInfoM7309a.uid : -1));
            }
        }
        return arrayList;
    }

    @Override // p319h.ManagedAppsProvider
    /* JADX INFO: renamed from: a */
    public List<d> mo15267a(boolean withAdGuard) {
        List<d> listM15293b;
        List<d> listM21902Z0;
        synchronized (this.appsBox) {
            g gVarM15279v = m15279v();
            if (gVarM15279v != null && (listM15293b = gVarM15279v.m15293b()) != null && (listM21902Z0 = _Collections.m21902Z0(listM15293b)) != null) {
                d dVar = this.selfApp;
                if (withAdGuard && dVar != null) {
                    listM21902Z0 = _Collections.m21883I0(listM21902Z0, dVar);
                }
                return listM21902Z0;
            }
            return Collections5.m22325m();
        }
    }

    /* JADX INFO: renamed from: k */
    public final void m15268k() {
        synchronized (this.appsBox) {
            f13636j.info("The language has changed, dropping the cached apps to read their labels anew");
            this.cachedLanguage = null;
            this.appsBox.m21429g();
            Unit unit = Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: l */
    public final g m15269l() {
        g gVar;
        synchronized (this.appsBox) {
            try {
                String strMo5699b = this.localizedContextProvider.mo5699b();
                Context contextM15278u = m15278u(strMo5699b);
                this.cachedLanguage = strMo5699b;
                this.selfApp = m15265A(contextM15278u);
                List listM21893S0 = _Collections.m21893S0(m15266B(contextM15278u), new i());
                int iMin = Math.min(listM21893S0.size(), 10);
                for (int i9 = 0; i9 < iMin; i9++) {
                    this.iconCache.m24723b(((d) listM21893S0.get(i9)).getPackageName());
                }
                List listM21906b1 = _Collections.m21906b1(listM21893S0);
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (Object obj : listM21906b1) {
                    Integer numValueOf = Integer.valueOf(((d) obj).getUid());
                    Object arrayList = linkedHashMap.get(numValueOf);
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                        linkedHashMap.put(numValueOf, arrayList);
                    }
                    ((List) arrayList).add(((d) obj).getPackageName());
                }
                Tuples tuplesM21624a = Tuples3.m21624a(listM21906b1, Maps2.m22001w(linkedHashMap));
                gVar = new g((List) tuplesM21624a.m21608a(), (Map) tuplesM21624a.m21609b());
            } catch (Throwable th) {
                throw th;
            }
        }
        return gVar;
    }

    /* JADX INFO: renamed from: m */
    public final String m15270m(String packageName) {
        Intrinsics.m19859f(packageName, "packageName");
        Context contextM15278u = m15278u(this.localizedContextProvider.mo5699b());
        if (Intrinsics.m19854a(packageName, "com.adguard.system")) {
            String string = contextM15278u.getString(C5315j.f12600O1);
            Intrinsics.m19858e(string, "getString(...)");
            return string;
        }
        if (Intrinsics.m19854a(packageName, "com.adguard.dns")) {
            String string2 = contextM15278u.getString(C5315j.f12594N1);
            Intrinsics.m19858e(string2, "getString(...)");
            return string2;
        }
        try {
            ApplicationInfo applicationInfo = this.context.getPackageManager().getApplicationInfo(packageName, 128);
            Intrinsics.m19858e(applicationInfo, "getApplicationInfo(...)");
            return m15281x(applicationInfo, contextM15278u);
        } catch (PackageManager.NameNotFoundException unused) {
            return packageName;
        }
    }

    /* JADX INFO: renamed from: n */
    public final void m15271n(g apps, String packageName) {
        Object next;
        PackageManagerWrapper packageManagerWrapper;
        PackageInfo packageInfoM7314f;
        Iterator<T> it = apps.m15293b().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.m19854a(((d) next).getPackageName(), packageName));
        if (next == null && (packageInfoM7314f = (packageManagerWrapper = PackageManagerWrapper.f6089a).m7314f(this.context, packageName, 4224)) != null && m15273p(packageInfoM7314f)) {
            ApplicationInfo applicationInfoM7309a = packageManagerWrapper.m7309a(this.context, packageName);
            int i9 = applicationInfoM7309a != null ? applicationInfoM7309a.uid : -1;
            apps.m15293b().add(new d(packageName, m15270m(packageName), i9));
            List<d> listM15293b = apps.m15293b();
            if (listM15293b.size() > 1) {
                MutableCollectionsJVM.m22340B(listM15293b, new j());
            }
            Map<Integer, List<String>> mapM15292a = apps.m15292a();
            Integer numValueOf = Integer.valueOf(i9);
            List<String> listM22325m = apps.m15292a().get(Integer.valueOf(i9));
            if (listM22325m == null) {
                listM22325m = Collections5.m22325m();
            }
            mapM15292a.put(numValueOf, _Collections.m21883I0(listM22325m, packageName));
            this.bus.mo23020b(Reflection.m19809b(e.class), new e(i9, packageName));
        }
    }

    /* JADX INFO: renamed from: o */
    public final void m15272o(g apps, String packageName) {
        Object next;
        boolean z9;
        Iterator<T> it = apps.m15293b().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.m19854a(((d) next).getPackageName(), packageName));
        d dVar = (d) next;
        if (dVar == null) {
            f13636j.debug("Failed to find app with packageName " + packageName);
            return;
        }
        int iIndexOf = apps.m15293b().indexOf(dVar);
        if (iIndexOf != -1) {
            apps.m15293b().remove(iIndexOf);
            apps.m15292a();
            z9 = true;
        } else {
            z9 = false;
        }
        List<String> list = apps.m15292a().get(Integer.valueOf(dVar.getUid()));
        if (list != null) {
            if (list.size() == 1 && Intrinsics.m19854a(_Collections.m21925o0(list), packageName)) {
                apps.m15292a().remove(Integer.valueOf(dVar.getUid()));
            } else {
                apps.m15292a().put(Integer.valueOf(dVar.getUid()), _Collections.m21879E0(list, packageName));
            }
            this.bus.mo23020b(Reflection.m19809b(e.class), new e(dVar.getUid(), packageName));
            return;
        }
        f13636j.debug("Failed to find app group with uid " + dVar.getUid());
        if (z9) {
            this.bus.mo23020b(Reflection.m19809b(e.class), new e(dVar.getUid(), packageName));
        }
    }

    /* JADX INFO: renamed from: p */
    public final boolean m15273p(PackageInfo info) {
        return m15274q(info, "android.permission.INTERNET", "android.permission.ACCESS_NETWORK_STATE", "android.permission.CHANGE_NETWORK_STATE", "android.permission.ACCESS_WIFI_STATE", "android.permission.CHANGE_WIFI_STATE", "android.permission.ACCESS_DOWNLOAD_MANAGER", "android.permission.ACCESS_DOWNLOAD_MANAGER_ADVANCED", "android.permission.SEND_DOWNLOAD_COMPLETED_INTENTS", "android.permission.DOWNLOAD_WITHOUT_NOTIFICATION", "com.android.vending.CHECK_LICENSE");
    }

    /* JADX INFO: renamed from: q */
    public final boolean m15274q(PackageInfo info, String... perms) {
        String[] strArr = info.requestedPermissions;
        if (strArr != null) {
            for (String str : strArr) {
                if (_Arrays.m22164D(perms, str)) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: r */
    public final void m15275r(PackageReceiver.b event) {
        this.threading.getBackground().mo22949a(new k(event));
    }

    /* JADX INFO: renamed from: s */
    public final void m15276s(StorageChanged event) {
        StorageKey storageKey = event.getStorageKey();
        if ((storageKey instanceof StorageKey2 ? (StorageKey2) storageKey : null) != StorageKey2.LanguageCode) {
            return;
        }
        m15268k();
    }

    /* JADX INFO: renamed from: t */
    public final void m15277t(SystemLocaleChangeReceiver.SystemLocaleChangedEvent event) {
        m15268k();
    }

    /* JADX INFO: renamed from: u */
    public final Context m15278u(String language) {
        return this.localizedContextProvider.mo5698a(this.context, language);
    }

    /* JADX INFO: renamed from: v */
    public final g m15279v() {
        g gVarM21424b;
        synchronized (this.appsBox) {
            try {
                String strMo5699b = this.localizedContextProvider.mo5699b();
                if (!Intrinsics.m19854a(strMo5699b, this.cachedLanguage)) {
                    f13636j.info("The app language has changed from " + this.cachedLanguage + " to " + strMo5699b + ", reading the apps list anew");
                    this.cachedLanguage = strMo5699b;
                    this.appsBox.m21429g();
                }
                gVarM21424b = this.appsBox.m21424b();
            } catch (Throwable th) {
                throw th;
            }
        }
        return gVarM21424b;
    }

    /* JADX INFO: renamed from: w */
    public final Map<Integer, List<String>> m15280w(boolean withAdGuard) {
        Map<Integer, List<String>> mapM15292a;
        Map<Integer, List<String>> mapM21999u;
        synchronized (this.appsBox) {
            try {
                g gVarM15279v = m15279v();
                if (gVarM15279v != null && (mapM15292a = gVarM15279v.m15292a()) != null && (mapM21999u = Maps2.m21999u(mapM15292a)) != null) {
                    d dVar = this.selfApp;
                    if (withAdGuard && dVar != null) {
                        List<String> arrayList = mapM21999u.get(Integer.valueOf(dVar.getUid()));
                        if (arrayList == null) {
                            arrayList = new ArrayList<>();
                        }
                        mapM21999u = Maps2.m21994p(mapM21999u, Tuples3.m21624a(Integer.valueOf(dVar.getUid()), _Collections.m21883I0(arrayList, dVar.getPackageName())));
                    }
                    return mapM21999u;
                }
                return Maps2.m21986h();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: x */
    public final String m15281x(ApplicationInfo info, Context pinnedContext) {
        String string;
        CharSequence charSequence = info.nonLocalizedLabel;
        if (charSequence != null && (string = charSequence.toString()) != null) {
            return string;
        }
        String strM15282y = m15282y(info, pinnedContext);
        if (strM15282y != null) {
            return strM15282y;
        }
        String packageName = info.packageName;
        Intrinsics.m19858e(packageName, "packageName");
        return packageName;
    }

    /* JADX INFO: renamed from: y */
    public final String m15282y(ApplicationInfo info, Context pinnedContext) {
        CharSequence text;
        String string;
        if (info.labelRes == 0) {
            return null;
        }
        try {
            Resources resourcesM15283z = m15283z(info, pinnedContext);
            if (resourcesM15283z == null || (text = resourcesM15283z.getText(info.labelRes)) == null || (string = text.toString()) == null) {
                return null;
            }
            return Strings2.m7191c1(string).toString();
        } catch (Resources.NotFoundException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: z */
    public final Resources m15283z(ApplicationInfo info, Context pinnedContext) {
        try {
            return AndroidVersion.f18740a.m21835h() ? this.context.getPackageManager().getResourcesForApplication(info, pinnedContext.getResources().getConfiguration()) : this.context.createPackageContext(info.packageName, 0).createConfigurationContext(pinnedContext.getResources().getConfiguration()).getResources();
        } catch (PackageManager.NameNotFoundException unused) {
            return null;
        }
    }
}
