package p348h;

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
import kotlin.Logger2;
import kotlin.LoggerFactory;
import p046E5.Icon;
import p139N8.Strings2;
import p194T3.PackageManagerWrapper;
import p315e.C7996l;
import p320e4.StorageChanged;
import p320e4.StorageKey;
import p323e7.Tuples;
import p323e7.Tuples3;
import p323e7.Unit;
import p334f7.Collections4;
import p334f7.Maps2;
import p334f7.MutableCollectionsJVM;
import p334f7._Arrays;
import p334f7._Collections;
import p367i7.Comparisons;
import p374j3.CacheBox;
import p374j3.CacheExpire;
import p385k3.AndroidVersion;
import p407m3.Bus;
import p407m3.Threading;
import p488t7.InterfaceC10177a;
import p493u1.PackageReceiver;
import p493u1.SystemLocaleChangeReceiver;
import p530x5.MemCache;
import p546z1.StorageKey2;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.FunctionReferenceImpl;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: h.d, reason: use source file name */
/* JADX INFO: compiled from: AppsProvider.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000\u009c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u0000 \\2\u00020\u0001:\u0004NPSVB;\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ'\u0010\u0015\u001a\u0014\u0012\u0004\u0012\u00020\u0013\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00140\u00122\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0015\u0010\u0016J\u001d\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u00142\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0015\u0010\u001b\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\u0005¢\u0006\u0004\b\u001b\u0010\u001cJ\u0011\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0019\u0010!\u001a\u0004\u0018\u00010\u00172\u0006\u0010 \u001a\u00020\u0002H\u0002¢\u0006\u0004\b!\u0010\"J\u0017\u0010$\u001a\u00020\u00022\u0006\u0010#\u001a\u00020\u0005H\u0002¢\u0006\u0004\b$\u0010%J\u001f\u0010(\u001a\u00020\u00052\u0006\u0010'\u001a\u00020&2\u0006\u0010 \u001a\u00020\u0002H\u0002¢\u0006\u0004\b(\u0010)J!\u0010*\u001a\u0004\u0018\u00010\u00052\u0006\u0010'\u001a\u00020&2\u0006\u0010 \u001a\u00020\u0002H\u0002¢\u0006\u0004\b*\u0010)J!\u0010,\u001a\u0004\u0018\u00010+2\u0006\u0010'\u001a\u00020&2\u0006\u0010 \u001a\u00020\u0002H\u0002¢\u0006\u0004\b,\u0010-J\u0017\u00101\u001a\u0002002\u0006\u0010/\u001a\u00020.H\u0002¢\u0006\u0004\b1\u00102J\u0017\u00104\u001a\u0002002\u0006\u0010/\u001a\u000203H\u0002¢\u0006\u0004\b4\u00105J\u000f\u00106\u001a\u000200H\u0002¢\u0006\u0004\b6\u00107J\u0017\u00109\u001a\u0002002\u0006\u0010/\u001a\u000208H\u0002¢\u0006\u0004\b9\u0010:J\u001f\u0010<\u001a\u0002002\u0006\u0010;\u001a\u00020\u001d2\u0006\u0010\u001a\u001a\u00020\u0005H\u0002¢\u0006\u0004\b<\u0010=J\u001f\u0010>\u001a\u0002002\u0006\u0010;\u001a\u00020\u001d2\u0006\u0010\u001a\u001a\u00020\u0005H\u0002¢\u0006\u0004\b>\u0010=J\u000f\u0010?\u001a\u00020\u001dH\u0002¢\u0006\u0004\b?\u0010\u001fJ\u001d\u0010@\u001a\b\u0012\u0004\u0012\u00020\u00170\u00142\u0006\u0010 \u001a\u00020\u0002H\u0002¢\u0006\u0004\b@\u0010AJ\u0017\u0010C\u001a\u00020\u00102\u0006\u0010'\u001a\u00020BH\u0002¢\u0006\u0004\bC\u0010DJ+\u0010G\u001a\u00020\u00102\u0006\u0010'\u001a\u00020B2\u0012\u0010F\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00050E\"\u00020\u0005H\u0002¢\u0006\u0004\bG\u0010HR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010IR \u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bJ\u0010KR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bL\u0010MR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bN\u0010OR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bP\u0010QR\u001a\u0010U\u001a\b\u0012\u0004\u0012\u00020\u001d0R8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bS\u0010TR\u0018\u0010X\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bV\u0010WR\u0018\u0010[\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bY\u0010Z¨\u0006]"}, m34209d2 = {"Lh/d;", "Lh/l;", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Lx5/n;", "", "LE5/b;", "iconCache", "Lm3/e;", "bus", "Lh/f;", "localizedContextProvider", "Lm3/N;", "threading", "<init>", "(Landroid/content/Context;Lx5/n;Lm3/e;Lh/f;Lm3/N;)V", "", "withAdGuard", "", "", "", "w", "(Z)Ljava/util/Map;", "Lh/d$d;", "a", "(Z)Ljava/util/List;", "packageName", "m", "(Ljava/lang/String;)Ljava/lang/String;", "Lh/d$g;", "v", "()Lh/d$g;", "pinnedContext", "A", "(Landroid/content/Context;)Lh/d$d;", "language", "u", "(Ljava/lang/String;)Landroid/content/Context;", "Landroid/content/pm/ApplicationInfo;", "info", "x", "(Landroid/content/pm/ApplicationInfo;Landroid/content/Context;)Ljava/lang/String;", "y", "Landroid/content/res/Resources;", "z", "(Landroid/content/pm/ApplicationInfo;Landroid/content/Context;)Landroid/content/res/Resources;", "Le4/b;", NotificationCompat.CATEGORY_EVENT, "Le7/E;", "s", "(Le4/b;)V", "Lu1/f$b;", "t", "(Lu1/f$b;)V", "k", "()V", "Lu1/d$b;", "r", "(Lu1/d$b;)V", "apps", "n", "(Lh/d$g;Ljava/lang/String;)V", "o", "l", "B", "(Landroid/content/Context;)Ljava/util/List;", "Landroid/content/pm/PackageInfo;", "p", "(Landroid/content/pm/PackageInfo;)Z", "", "perms", "q", "(Landroid/content/pm/PackageInfo;[Ljava/lang/String;)Z", "Landroid/content/Context;", "b", "Lx5/n;", "c", "Lm3/e;", DateTokenConverter.CONVERTER_KEY, "Lh/f;", "e", "Lm3/N;", "Lj3/a;", "f", "Lj3/a;", "appsBox", "g", "Ljava/lang/String;", "cachedLanguage", "h", "Lh/d$d;", "selfApp", IntegerTokenConverter.CONVERTER_KEY, "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class AppsProvider implements ManagedAppsProvider {

    /* JADX INFO: renamed from: j */
    public static final Logger2 f32528j = LoggerFactory.f756a.m1215b(Reflection.m34216b(AppsProvider.class));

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
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class a extends FunctionReferenceImpl implements Function1<PackageReceiver.b, Unit> {
        public a(Object obj) {
            super(1, obj, AppsProvider.class, "onPackageEvent", "onPackageEvent(Lcom/adguard/android/receiver/PackageReceiver$PackageEvent;)V", 0);
        }

        /* JADX INFO: renamed from: b */
        public final void m29389b(PackageReceiver.b p10) {
            Intrinsics3.m34267g(p10, "p0");
            ((AppsProvider) this.receiver).m29380r(p10);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(PackageReceiver.b bVar) {
            m29389b(bVar);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: h.d$b */
    /* JADX INFO: compiled from: AppsProvider.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class b extends FunctionReferenceImpl implements Function1<StorageChanged, Unit> {
        public b(Object obj) {
            super(1, obj, AppsProvider.class, "onStorageChanged", "onStorageChanged(Lcom/adguard/mobile/multikit/common/storage/StorageChanged;)V", 0);
        }

        /* JADX INFO: renamed from: b */
        public final void m29390b(StorageChanged p10) {
            Intrinsics3.m34267g(p10, "p0");
            ((AppsProvider) this.receiver).m29381s(p10);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(StorageChanged storageChanged) {
            m29390b(storageChanged);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: h.d$c */
    /* JADX INFO: compiled from: AppsProvider.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class c extends FunctionReferenceImpl implements Function1<SystemLocaleChangeReceiver.SystemLocaleChangedEvent, Unit> {
        public c(Object obj) {
            super(1, obj, AppsProvider.class, "onSystemLocaleChangedEvent", "onSystemLocaleChangedEvent(Lcom/adguard/android/receiver/SystemLocaleChangeReceiver$SystemLocaleChangedEvent;)V", 0);
        }

        /* JADX INFO: renamed from: b */
        public final void m29391b(SystemLocaleChangeReceiver.SystemLocaleChangedEvent p10) {
            Intrinsics3.m34267g(p10, "p0");
            ((AppsProvider) this.receiver).m29382t(p10);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(SystemLocaleChangeReceiver.SystemLocaleChangedEvent systemLocaleChangedEvent) {
            m29391b(systemLocaleChangedEvent);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: h.d$d */
    /* JADX INFO: compiled from: AppsProvider.kt */
    @Metadata(m34208d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\n\u001a\u0004\b\t\u0010\fR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\r\u0010\u000f¨\u0006\u0010"}, m34209d2 = {"Lh/d$d;", "", "", "packageName", Action.NAME_ATTRIBUTE, "", "uid", "<init>", "(Ljava/lang/String;Ljava/lang/String;I)V", "a", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "c", "I", "()I", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class d {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final String packageName;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public final String name;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public final int uid;

        public d(String packageName, String name, int i10) {
            Intrinsics3.m34267g(packageName, "packageName");
            Intrinsics3.m34267g(name, "name");
            this.packageName = packageName;
            this.name = name;
            this.uid = i10;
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
    @Metadata(m34208d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\n\u0010\f\u001a\u0004\b\b\u0010\r¨\u0006\u000e"}, m34209d2 = {"Lh/d$e;", "", "", "uid", "", "packageName", "<init>", "(ILjava/lang/String;)V", "a", "I", "b", "()I", "Ljava/lang/String;", "()Ljava/lang/String;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class e {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final int uid;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public final String packageName;

        public e(int i10, String packageName) {
            Intrinsics3.m34267g(packageName, "packageName");
            this.uid = i10;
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
    @Metadata(m34208d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0010\b\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\n\u0018\u00002\u00020\u0001B/\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0018\u0010\t\u001a\u0014\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u0005¢\u0006\u0004\b\n\u0010\u000bR\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR)\u0010\t\u001a\u0014\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u00058\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u0010\u001a\u0004\b\f\u0010\u0011¨\u0006\u0012"}, m34209d2 = {"Lh/d$g;", "", "", "Lh/d$d;", "managedAppsList", "", "", "", "", "managedAppGroups", "<init>", "(Ljava/util/List;Ljava/util/Map;)V", "a", "Ljava/util/List;", "b", "()Ljava/util/List;", "Ljava/util/Map;", "()Ljava/util/Map;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class g {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final List<d> managedAppsList;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public final Map<Integer, List<String>> managedAppGroups;

        public g(List<d> managedAppsList, Map<Integer, List<String>> managedAppGroups) {
            Intrinsics3.m34267g(managedAppsList, "managedAppsList");
            Intrinsics3.m34267g(managedAppGroups, "managedAppGroups");
            this.managedAppsList = managedAppsList;
            this.managedAppGroups = managedAppGroups;
        }

        /* JADX INFO: renamed from: a */
        public final Map<Integer, List<String>> m29397a() {
            return this.managedAppGroups;
        }

        /* JADX INFO: renamed from: b */
        public final List<d> m29398b() {
            return this.managedAppsList;
        }
    }

    /* JADX INFO: renamed from: h.d$h */
    /* JADX INFO: compiled from: AppsProvider.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class h extends FunctionReferenceImpl implements InterfaceC10177a<g> {
        public h(Object obj) {
            super(0, obj, AppsProvider.class, "getApps", "getApps()Lcom/adguard/android/management/AppsProvider$ManagedApps;", 0);
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final g invoke() {
            return ((AppsProvider) this.receiver).m29374l();
        }
    }

    /* JADX INFO: renamed from: h.d$i */
    /* JADX INFO: compiled from: Comparisons.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u00002\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00018\u00008\u00002\u000e\u0010\u0003\u001a\n \u0001*\u0004\u0018\u00018\u00008\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"T", "kotlin.jvm.PlatformType", "a", "b", "", "compare", "(Ljava/lang/Object;Ljava/lang/Object;)I", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class i<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t10, T t11) {
            return Comparisons.m29845d(((d) t10).getName(), ((d) t11).getName());
        }
    }

    /* JADX INFO: renamed from: h.d$j */
    /* JADX INFO: compiled from: Comparisons.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u00002\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00018\u00008\u00002\u000e\u0010\u0003\u001a\n \u0001*\u0004\u0018\u00018\u00008\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"T", "kotlin.jvm.PlatformType", "a", "b", "", "compare", "(Ljava/lang/Object;Ljava/lang/Object;)I", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class j<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t10, T t11) {
            return Comparisons.m29845d(((d) t10).getName(), ((d) t11).getName());
        }
    }

    /* JADX INFO: renamed from: h.d$k */
    /* JADX INFO: compiled from: AppsProvider.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class k extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ PackageReceiver.b f32545i;

        /* JADX INFO: renamed from: h.d$k$a */
        /* JADX INFO: compiled from: AppsProvider.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lh/d$g;", "it", "Le7/E;", "a", "(Lh/d$g;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<g, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ PackageReceiver.b f32546e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ AppsProvider f32547i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(PackageReceiver.b bVar, AppsProvider appsProvider) {
                super(1);
                this.f32546e = bVar;
                this.f32547i = appsProvider;
            }

            /* JADX INFO: renamed from: a */
            public final void m29400a(g gVar) {
                if (gVar == null) {
                    return;
                }
                String packageName = this.f32546e.getPackageName();
                if (Intrinsics3.m34262b(packageName, this.f32547i.context.getPackageName())) {
                    return;
                }
                String action = this.f32546e.getAction();
                if (Intrinsics3.m34262b(action, "android.intent.action.PACKAGE_ADDED")) {
                    this.f32547i.m29376n(gVar, packageName);
                    return;
                }
                if (Intrinsics3.m34262b(action, "android.intent.action.PACKAGE_FULLY_REMOVED")) {
                    this.f32547i.m29377o(gVar, packageName);
                    return;
                }
                AppsProvider.f32528j.debug("Bad event received: " + this.f32546e);
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(g gVar) {
                m29400a(gVar);
                return Unit.f31232a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(PackageReceiver.b bVar) {
            super(0);
            this.f32545i = bVar;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            CacheBox cacheBox = AppsProvider.this.appsBox;
            AppsProvider appsProvider = AppsProvider.this;
            PackageReceiver.b bVar = this.f32545i;
            synchronized (cacheBox) {
                Logger2 logger2 = AppsProvider.f32528j;
                try {
                    if (appsProvider.appsBox.m33055d()) {
                        AppsProvider.f32528j.debug("No need to handle the package receiver event, the apps box is not yet requested");
                    } else {
                        appsProvider.appsBox.m33057f(new a(bVar, appsProvider));
                    }
                } catch (Throwable th) {
                    logger2.error("Error occurred while method running safe with sync", th);
                }
                Unit unit = Unit.f31232a;
            }
        }
    }

    public AppsProvider(Context context, MemCache<String, Icon> iconCache, Bus bus, LocalizedContextProvider localizedContextProvider, Threading threading) {
        Intrinsics3.m34267g(context, "context");
        Intrinsics3.m34267g(iconCache, "iconCache");
        Intrinsics3.m34267g(bus, "bus");
        Intrinsics3.m34267g(localizedContextProvider, "localizedContextProvider");
        Intrinsics3.m34267g(threading, "threading");
        this.context = context;
        this.iconCache = iconCache;
        this.bus = bus;
        this.localizedContextProvider = localizedContextProvider;
        this.threading = threading;
        this.appsBox = new CacheBox<>(CacheExpire.b.f36033b, false, false, new h(this), 6, null);
        this.selfApp = m29370A(m29383u(localizedContextProvider.mo1089c()));
        bus.mo35002b(Reflection.m34216b(PackageReceiver.b.class), false, false, true, new a(this));
        bus.mo35002b(Reflection.m34216b(StorageChanged.class), false, false, true, new b(this));
        bus.mo35002b(Reflection.m34216b(SystemLocaleChangeReceiver.SystemLocaleChangedEvent.class), false, false, true, new c(this));
        f32528j.info("Apps settings provider is initialized");
    }

    /* JADX INFO: renamed from: A */
    public final d m29370A(Context pinnedContext) {
        PackageManagerWrapper packageManagerWrapper = PackageManagerWrapper.f9981a;
        PackageInfo packageInfoM11484e = packageManagerWrapper.m11484e(this.context);
        if (packageInfoM11484e == null) {
            return null;
        }
        Context context = this.context;
        String packageName = packageInfoM11484e.packageName;
        Intrinsics3.m34266f(packageName, "packageName");
        ApplicationInfo applicationInfoM11480a = packageManagerWrapper.m11480a(context, packageName);
        if (applicationInfoM11480a == null) {
            return null;
        }
        String packageName2 = packageInfoM11484e.packageName;
        Intrinsics3.m34266f(packageName2, "packageName");
        return new d(packageName2, m29386x(applicationInfoM11480a, pinnedContext), applicationInfoM11480a.uid);
    }

    /* JADX INFO: renamed from: B */
    public final List<d> m29371B(Context pinnedContext) {
        String packageName;
        ArrayList arrayList = new ArrayList();
        for (PackageInfo packageInfo : PackageManagerWrapper.f9981a.m11481b(this.context)) {
            if (!Intrinsics3.m34262b(packageInfo.packageName, this.context.getPackageName()) && m29378p(packageInfo)) {
                PackageManagerWrapper packageManagerWrapper = PackageManagerWrapper.f9981a;
                Context context = this.context;
                String packageName2 = packageInfo.packageName;
                Intrinsics3.m34266f(packageName2, "packageName");
                ApplicationInfo applicationInfoM11480a = packageManagerWrapper.m11480a(context, packageName2);
                if (applicationInfoM11480a == null || (packageName = m29386x(applicationInfoM11480a, pinnedContext)) == null) {
                    packageName = packageInfo.packageName;
                    Intrinsics3.m34266f(packageName, "packageName");
                }
                String packageName3 = packageInfo.packageName;
                Intrinsics3.m34266f(packageName3, "packageName");
                arrayList.add(new d(packageName3, packageName, applicationInfoM11480a != null ? applicationInfoM11480a.uid : -1));
            }
        }
        return arrayList;
    }

    @Override // p348h.ManagedAppsProvider
    /* JADX INFO: renamed from: a */
    public List<d> mo29372a(boolean withAdGuard) {
        List<d> listM29398b;
        List<d> listM28194Z0;
        synchronized (this.appsBox) {
            g gVarM29384v = m29384v();
            if (gVarM29384v != null && (listM29398b = gVarM29384v.m29398b()) != null && (listM28194Z0 = _Collections.m28194Z0(listM29398b)) != null) {
                d dVar = this.selfApp;
                if (withAdGuard && dVar != null) {
                    listM28194Z0 = _Collections.m28175I0(listM28194Z0, dVar);
                }
                return listM28194Z0;
            }
            return Collections4.m28624m();
        }
    }

    /* JADX INFO: renamed from: k */
    public final void m29373k() {
        synchronized (this.appsBox) {
            f32528j.info("The language has changed, dropping the cached apps to read their labels anew");
            this.cachedLanguage = null;
            this.appsBox.m33058g();
            Unit unit = Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: l */
    public final g m29374l() {
        g gVar;
        synchronized (this.appsBox) {
            try {
                String strMo1089c = this.localizedContextProvider.mo1089c();
                Context contextM29383u = m29383u(strMo1089c);
                this.cachedLanguage = strMo1089c;
                this.selfApp = m29370A(contextM29383u);
                List listM28185S0 = _Collections.m28185S0(m29371B(contextM29383u), new i());
                int iMin = Math.min(listM28185S0.size(), 10);
                for (int i10 = 0; i10 < iMin; i10++) {
                    this.iconCache.m39907i(((d) listM28185S0.get(i10)).getPackageName());
                }
                List listM28198b1 = _Collections.m28198b1(listM28185S0);
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (Object obj : listM28198b1) {
                    Integer numValueOf = Integer.valueOf(((d) obj).getUid());
                    Object arrayList = linkedHashMap.get(numValueOf);
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                        linkedHashMap.put(numValueOf, arrayList);
                    }
                    ((List) arrayList).add(((d) obj).getPackageName());
                }
                Tuples tuplesM27680a = Tuples3.m27680a(listM28198b1, Maps2.m28293w(linkedHashMap));
                gVar = new g((List) tuplesM27680a.m27664a(), (Map) tuplesM27680a.m27665b());
            } catch (Throwable th) {
                throw th;
            }
        }
        return gVar;
    }

    /* JADX INFO: renamed from: m */
    public final String m29375m(String packageName) {
        Intrinsics3.m34267g(packageName, "packageName");
        Context contextM29383u = m29383u(this.localizedContextProvider.mo1089c());
        if (Intrinsics3.m34262b(packageName, "com.adguard.system")) {
            String string = contextM29383u.getString(C7996l.f30576vy);
            Intrinsics3.m34266f(string, "getString(...)");
            return string;
        }
        if (Intrinsics3.m34262b(packageName, "com.adguard.dns")) {
            String string2 = contextM29383u.getString(C7996l.f30402rw);
            Intrinsics3.m34266f(string2, "getString(...)");
            return string2;
        }
        try {
            ApplicationInfo applicationInfo = this.context.getPackageManager().getApplicationInfo(packageName, 128);
            Intrinsics3.m34266f(applicationInfo, "getApplicationInfo(...)");
            return m29386x(applicationInfo, contextM29383u);
        } catch (PackageManager.NameNotFoundException unused) {
            return packageName;
        }
    }

    /* JADX INFO: renamed from: n */
    public final void m29376n(g apps, String packageName) {
        Object next;
        PackageManagerWrapper packageManagerWrapper;
        PackageInfo packageInfoM11485f;
        Iterator<T> it = apps.m29398b().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics3.m34262b(((d) next).getPackageName(), packageName));
        if (next == null && (packageInfoM11485f = (packageManagerWrapper = PackageManagerWrapper.f9981a).m11485f(this.context, packageName, 4224)) != null && m29378p(packageInfoM11485f)) {
            ApplicationInfo applicationInfoM11480a = packageManagerWrapper.m11480a(this.context, packageName);
            int i10 = applicationInfoM11480a != null ? applicationInfoM11480a.uid : -1;
            apps.m29398b().add(new d(packageName, m29375m(packageName), i10));
            List<d> listM29398b = apps.m29398b();
            if (listM29398b.size() > 1) {
                MutableCollectionsJVM.m28639B(listM29398b, new j());
            }
            Map<Integer, List<String>> mapM29397a = apps.m29397a();
            Integer numValueOf = Integer.valueOf(i10);
            List<String> listM28624m = apps.m29397a().get(Integer.valueOf(i10));
            if (listM28624m == null) {
                listM28624m = Collections4.m28624m();
            }
            mapM29397a.put(numValueOf, _Collections.m28175I0(listM28624m, packageName));
            this.bus.mo35001a(Reflection.m34216b(e.class), new e(i10, packageName));
        }
    }

    /* JADX INFO: renamed from: o */
    public final void m29377o(g apps, String packageName) {
        Object next;
        boolean z9;
        Iterator<T> it = apps.m29398b().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics3.m34262b(((d) next).getPackageName(), packageName));
        d dVar = (d) next;
        if (dVar == null) {
            f32528j.debug("Failed to find app with packageName " + packageName);
            return;
        }
        int iIndexOf = apps.m29398b().indexOf(dVar);
        if (iIndexOf != -1) {
            apps.m29398b().remove(iIndexOf);
            apps.m29397a();
            z9 = true;
        } else {
            z9 = false;
        }
        List<String> list = apps.m29397a().get(Integer.valueOf(dVar.getUid()));
        if (list != null) {
            if (list.size() == 1 && Intrinsics3.m34262b(_Collections.m28216n0(list), packageName)) {
                apps.m29397a().remove(Integer.valueOf(dVar.getUid()));
            } else {
                apps.m29397a().put(Integer.valueOf(dVar.getUid()), _Collections.m28171E0(list, packageName));
            }
            this.bus.mo35001a(Reflection.m34216b(e.class), new e(dVar.getUid(), packageName));
            return;
        }
        f32528j.debug("Failed to find app group with uid " + dVar.getUid());
        if (z9) {
            this.bus.mo35001a(Reflection.m34216b(e.class), new e(dVar.getUid(), packageName));
        }
    }

    /* JADX INFO: renamed from: p */
    public final boolean m29378p(PackageInfo info) {
        return m29379q(info, "android.permission.INTERNET", "android.permission.ACCESS_NETWORK_STATE", "android.permission.CHANGE_NETWORK_STATE", "android.permission.ACCESS_WIFI_STATE", "android.permission.CHANGE_WIFI_STATE", "android.permission.ACCESS_DOWNLOAD_MANAGER", "android.permission.ACCESS_DOWNLOAD_MANAGER_ADVANCED", "android.permission.SEND_DOWNLOAD_COMPLETED_INTENTS", "android.permission.DOWNLOAD_WITHOUT_NOTIFICATION", "com.android.vending.CHECK_LICENSE");
    }

    /* JADX INFO: renamed from: q */
    public final boolean m29379q(PackageInfo info, String... perms) {
        String[] strArr = info.requestedPermissions;
        if (strArr != null) {
            for (String str : strArr) {
                if (_Arrays.m28458D(perms, str)) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: r */
    public final void m29380r(PackageReceiver.b event) {
        this.threading.getBackground().mo34931d(new k(event));
    }

    /* JADX INFO: renamed from: s */
    public final void m29381s(StorageChanged event) {
        StorageKey storageKey = event.getStorageKey();
        if ((storageKey instanceof StorageKey2 ? (StorageKey2) storageKey : null) != StorageKey2.LanguageCode) {
            return;
        }
        m29373k();
    }

    /* JADX INFO: renamed from: t */
    public final void m29382t(SystemLocaleChangeReceiver.SystemLocaleChangedEvent event) {
        m29373k();
    }

    /* JADX INFO: renamed from: u */
    public final Context m29383u(String language) {
        return this.localizedContextProvider.mo1088a(this.context, language);
    }

    /* JADX INFO: renamed from: v */
    public final g m29384v() {
        g gVarM33053b;
        synchronized (this.appsBox) {
            try {
                String strMo1089c = this.localizedContextProvider.mo1089c();
                if (!Intrinsics3.m34262b(strMo1089c, this.cachedLanguage)) {
                    f32528j.info("The app language has changed from " + this.cachedLanguage + " to " + strMo1089c + ", reading the apps list anew");
                    this.cachedLanguage = strMo1089c;
                    this.appsBox.m33058g();
                }
                gVarM33053b = this.appsBox.m33053b();
            } catch (Throwable th) {
                throw th;
            }
        }
        return gVarM33053b;
    }

    /* JADX INFO: renamed from: w */
    public final Map<Integer, List<String>> m29385w(boolean withAdGuard) {
        Map<Integer, List<String>> mapM29397a;
        Map<Integer, List<String>> mapM28291u;
        synchronized (this.appsBox) {
            try {
                g gVarM29384v = m29384v();
                if (gVarM29384v != null && (mapM29397a = gVarM29384v.m29397a()) != null && (mapM28291u = Maps2.m28291u(mapM29397a)) != null) {
                    d dVar = this.selfApp;
                    if (withAdGuard && dVar != null) {
                        List<String> arrayList = mapM28291u.get(Integer.valueOf(dVar.getUid()));
                        if (arrayList == null) {
                            arrayList = new ArrayList<>();
                        }
                        mapM28291u = Maps2.m28284n(mapM28291u, Tuples3.m27680a(Integer.valueOf(dVar.getUid()), _Collections.m28175I0(arrayList, dVar.getPackageName())));
                    }
                    return mapM28291u;
                }
                return Maps2.m28278h();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: x */
    public final String m29386x(ApplicationInfo info, Context pinnedContext) {
        String string;
        CharSequence charSequence = info.nonLocalizedLabel;
        if (charSequence != null && (string = charSequence.toString()) != null) {
            return string;
        }
        String strM29387y = m29387y(info, pinnedContext);
        if (strM29387y != null) {
            return strM29387y;
        }
        String packageName = info.packageName;
        Intrinsics3.m34266f(packageName, "packageName");
        return packageName;
    }

    /* JADX INFO: renamed from: y */
    public final String m29387y(ApplicationInfo info, Context pinnedContext) {
        CharSequence text;
        String string;
        if (info.labelRes == 0) {
            return null;
        }
        try {
            Resources resourcesM29388z = m29388z(info, pinnedContext);
            if (resourcesM29388z == null || (text = resourcesM29388z.getText(info.labelRes)) == null || (string = text.toString()) == null) {
                return null;
            }
            return Strings2.m9045c1(string).toString();
        } catch (Resources.NotFoundException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: z */
    public final Resources m29388z(ApplicationInfo info, Context pinnedContext) {
        try {
            return AndroidVersion.f36465a.m33751h() ? this.context.getPackageManager().getResourcesForApplication(info, pinnedContext.getResources().getConfiguration()) : this.context.createPackageContext(info.packageName, 0).createConfigurationContext(pinnedContext.getResources().getConfiguration()).getResources();
        } catch (PackageManager.NameNotFoundException unused) {
            return null;
        }
    }
}
