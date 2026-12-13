package p027D;

import android.os.Build;
import androidx.core.app.NotificationCompat;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p016B6.InterfaceC0107a;
import p197V7.StringsJVM;
import p238a3.JsonSerializer2;
import p283d3.ListDeserializer;
import p319h.AppsProvider;
import p361l1.PackageReceiver;
import p372m2.CacheBox;
import p372m2.CacheExpire;
import p376m6.NoWhenBranchMatchedException;
import p376m6.Tuples;
import p376m6.Tuples3;
import p376m6.Unit;
import p386n6.Collections5;
import p386n6.CollectionsJVM;
import p386n6.Iterables2;
import p386n6.Maps2;
import p386n6.MutableCollections;
import p386n6._Arrays;
import p386n6._Collections;
import p391o1.PersistentFilteringPermissionsBundle;
import p402p2.Bus;
import p402p2.SerialWorkExecutor;
import p402p2.Threading;
import p402p2.WorkExecutor2;
import p431s1.FilteringExclusion;
import p441t1.FilteringPermissionsStorage;
import p444t4.AssetsProvider;
import p456u6.EnumEntries;
import p456u6.EnumEntries2;
import p509F2.Logger2;
import p509F2.LoggerFactory;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.FunctionReferenceImpl;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: D.b, reason: use source file name */
/* JADX INFO: compiled from: PermissionsProvider.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000\u009a\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u0000 V2\u00020\u0001:\u00049<@DB/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ'\u0010\u0013\u001a\u00020\u00112\u0018\u0010\u0012\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u000f\u0012\u0004\u0012\u00020\u00110\u000e¢\u0006\u0004\b\u0013\u0010\u0014J\u0019\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00170\u0015¢\u0006\u0004\b\u0018\u0010\u0019J\r\u0010\u001a\u001a\u00020\u0011¢\u0006\u0004\b\u001a\u0010\u001bJ#\u0010\u001f\u001a\u00020\u00112\u0012\u0010\u001e\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u001d0\u001c\"\u00020\u001dH\u0002¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010#\u001a\u00020\u00112\u0006\u0010\"\u001a\u00020!H\u0002¢\u0006\u0004\b#\u0010$J\u001d\u0010)\u001a\b\u0012\u0004\u0012\u00020(0'2\u0006\u0010&\u001a\u00020%H\u0002¢\u0006\u0004\b)\u0010*J\u0017\u0010,\u001a\u00020(2\u0006\u0010+\u001a\u00020%H\u0002¢\u0006\u0004\b,\u0010-J\u007f\u00103\u001a\u00020\u0011*\b\u0012\u0004\u0012\u00020\u00100\u000f2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020(0'2\u0018\u0010.\u001a\u0014\u0012\u0004\u0012\u00020\u0016\u0012\n\u0012\b\u0012\u0004\u0012\u00020(0'0\u00152\u0012\u0010/\u001a\u000e\u0012\u0004\u0012\u00020(\u0012\u0004\u0012\u00020\u00160\u00152\u0014\u00101\u001a\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0006\u0012\u0004\u0018\u0001000\u000e2\u0012\u00102\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u000eH\u0002¢\u0006\u0004\b3\u00104R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u00106R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u00108R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010:R\u0014\u0010>\u001a\u00020;8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010=R\u0014\u0010B\u001a\u00020?8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u0010AR&\u0010F\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00170\u00150C8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bD\u0010ER\u0017\u0010I\u001a\b\u0012\u0004\u0012\u00020(0'8F¢\u0006\u0006\u001a\u0004\bG\u0010HR\u0017\u0010L\u001a\b\u0012\u0004\u0012\u00020J0'8F¢\u0006\u0006\u001a\u0004\bK\u0010HR\u0017\u0010N\u001a\b\u0012\u0004\u0012\u00020J0'8F¢\u0006\u0006\u001a\u0004\bM\u0010HR\u0017\u0010P\u001a\b\u0012\u0004\u0012\u00020J0'8F¢\u0006\u0006\u001a\u0004\bO\u0010HR0\u0010U\u001a\b\u0012\u0004\u0012\u00020\u00100'2\f\u0010Q\u001a\b\u0012\u0004\u0012\u00020\u00100'8B@BX\u0082\u000e¢\u0006\f\u001a\u0004\bR\u0010H\"\u0004\bS\u0010T¨\u0006W"}, m19802d2 = {"LD/b;", "", "Lt1/p;", "storage", "Lh/d;", "appsProvider", "Lp2/e;", "bus", "La3/c;", "jsonSerializer", "Lp2/M;", "threading", "<init>", "(Lt1/p;Lh/d;Lp2/e;La3/c;Lp2/M;)V", "Lkotlin/Function1;", "", "Lo1/m;", "Lm6/E;", "block", "u", "(Lkotlin/jvm/functions/Function1;)V", "", "", "LD/a;", "r", "()Ljava/util/Map;", "s", "()V", "", "LD/b$e;", "exclusions", IntegerTokenConverter.CONVERTER_KEY, "([LD/b$e;)V", "Ll1/d$b;", NotificationCompat.CATEGORY_EVENT, "q", "(Ll1/d$b;)V", "LD/b$f;", "inclusions", "", "", "m", "(LD/b$f;)Ljava/util/List;", "list", "n", "(LD/b$f;)Ljava/lang/String;", "installedAppGroups", "packageNamesWithUids", "", "getter", "setter", "h", "(Ljava/util/List;Ljava/util/List;Ljava/util/Map;Ljava/util/Map;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "a", "Lt1/p;", "b", "Lh/d;", "c", "La3/c;", "Lp2/K;", DateTokenConverter.CONVERTER_KEY, "Lp2/K;", "singleThread", "LD/b$c;", "e", "LD/b$c;", "assistant", "Lm2/a;", "f", "Lm2/a;", "permissionsBox", "l", "()Ljava/util/List;", "filterHttpsTrafficDefaultInclusions", "Ls1/g;", "o", "filterTrafficDefaultExclusions", "j", "blockAdsDefaultExclusions", "k", "filterHttpsTrafficDefaultExclusions", "value", "p", "t", "(Ljava/util/List;)V", "filteringPermissionsList", "g", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class PermissionsProvider {

    /* JADX INFO: renamed from: h */
    public static final Logger2 f529h = LoggerFactory.f1319a.m1582b(Reflection.m19809b(PermissionsProvider.class));

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final FilteringPermissionsStorage storage;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final AppsProvider appsProvider;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final JsonSerializer2 jsonSerializer;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final SerialWorkExecutor singleThread;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final c assistant;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final CacheBox<Map<Integer, FilteringPermissionsBundle>> permissionsBox;

    /* JADX INFO: renamed from: D.b$a */
    /* JADX INFO: compiled from: PermissionsProvider.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class a extends Lambda implements InterfaceC0107a<Unit> {
        public a() {
            super(0);
        }

        @Override // p016B6.InterfaceC0107a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            try {
                PermissionsProvider permissionsProvider = PermissionsProvider.this;
                e[] eVarArrValues = e.values();
                permissionsProvider.m691i((e[]) Arrays.copyOf(eVarArrValues, eVarArrValues.length));
            } catch (Exception e9) {
                PermissionsProvider.f529h.error("Failed to apply default exclusions during initialization", e9);
            }
        }
    }

    /* JADX INFO: renamed from: D.b$b */
    /* JADX INFO: compiled from: PermissionsProvider.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public /* synthetic */ class b extends FunctionReferenceImpl implements Function1<PackageReceiver.b, Unit> {
        public b(Object obj) {
            super(1, obj, PermissionsProvider.class, "onAppsChanged", "onAppsChanged(Lcom/adguard/android/receiver/PackageReceiver$PackageEvent;)V", 0);
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(PackageReceiver.b bVar) {
            m704t(bVar);
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: t */
        public final void m704t(PackageReceiver.b p9) {
            Intrinsics.m19859f(p9, "p0");
            ((PermissionsProvider) this.receiver).m699q(p9);
        }
    }

    /* JADX INFO: renamed from: D.b$c */
    /* JADX INFO: compiled from: PermissionsProvider.kt */
    @Metadata(m19801d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J)\u0010\f\u001a\u00020\u000b2\u0018\u0010\n\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\t0\u0007H\u0002¢\u0006\u0004\b\f\u0010\rR&\u0010\u000f\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\t0\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u000e¨\u0006\u0010"}, m19802d2 = {"LD/b$c;", "", "<init>", "()V", "LD/b$f;", "b", "()LD/b$f;", "", "", "", "problematicDevicesMap", "", "a", "(Ljava/util/Map;)Z", "Ljava/util/Map;", "problematicForDefaultAndroidBrowserHttpsFiltering", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class c {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final Map<String, List<String>> problematicForDefaultAndroidBrowserHttpsFiltering = Maps2.m21989k(Tuples3.m21624a("fujitsu", Collections5.m22328p("F-01L", "F-03K")), Tuples3.m21624a("kyocera", Collections5.m22328p("KYV43", "KYV47", "KY-51B", "KY51B")));

        /* JADX INFO: renamed from: a */
        public final boolean m705a(Map<String, ? extends List<String>> problematicDevicesMap) {
            for (Map.Entry<String, ? extends List<String>> entry : problematicDevicesMap.entrySet()) {
                String key = entry.getKey();
                List<String> value = entry.getValue();
                if (StringsJVM.m7142x(Build.MANUFACTURER, key, true)) {
                    Iterator<String> it = value.iterator();
                    while (it.hasNext()) {
                        if (StringsJVM.m7142x(Build.MODEL, it.next(), true)) {
                            return true;
                        }
                    }
                }
            }
            return false;
        }

        /* JADX INFO: renamed from: b */
        public final f m706b() {
            return m705a(this.problematicForDefaultAndroidBrowserHttpsFiltering) ? f.Problematic : f.Default;
        }
    }

    /* JADX INFO: renamed from: D.b$e */
    /* JADX INFO: compiled from: PermissionsProvider.kt */
    @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m19802d2 = {"LD/b$e;", "", "<init>", "(Ljava/lang/String;I)V", "TrafficFiltering", "HttpsFiltering", "AdBlocking", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public enum e {
        TrafficFiltering,
        HttpsFiltering,
        AdBlocking;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntries2.m25252a(values());

        public static EnumEntries<e> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: renamed from: D.b$f */
    /* JADX INFO: compiled from: PermissionsProvider.kt */
    @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m19802d2 = {"LD/b$f;", "", "<init>", "(Ljava/lang/String;I)V", "Default", "Problematic", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public enum f {
        Default,
        Problematic;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntries2.m25252a(values());

        public static EnumEntries<f> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: renamed from: D.b$g */
    /* JADX INFO: compiled from: PermissionsProvider.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public /* synthetic */ class g {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f538a;

        /* JADX INFO: renamed from: b */
        public static final /* synthetic */ int[] f539b;

        static {
            int[] iArr = new int[e.values().length];
            try {
                iArr[e.TrafficFiltering.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[e.HttpsFiltering.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[e.AdBlocking.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f538a = iArr;
            int[] iArr2 = new int[f.values().length];
            try {
                iArr2[f.Problematic.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[f.Default.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            f539b = iArr2;
        }
    }

    /* JADX INFO: renamed from: D.b$h */
    /* JADX INFO: compiled from: PermissionsProvider.kt */
    @Metadata(m19801d1 = {"\u0000\u0012\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m19802d2 = {"", "Lo1/m;", "list", "Lm6/E;", "invoke", "(Ljava/util/List;)V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class h extends Lambda implements Function1<List<PersistentFilteringPermissionsBundle>, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ e[] f540e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ PermissionsProvider f541i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ Map<Integer, List<String>> f542j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ Map<String, Integer> f543k;

        /* JADX INFO: renamed from: D.b$h$a */
        /* JADX INFO: compiled from: PermissionsProvider.kt */
        @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m19802d2 = {"Lo1/m;", "", "a", "(Lo1/m;)Ljava/lang/Boolean;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<PersistentFilteringPermissionsBundle, Boolean> {

            /* JADX INFO: renamed from: e */
            public static final a f544e = new a();

            public a() {
                super(1);
            }

            @Override // p522kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(PersistentFilteringPermissionsBundle applyDefaultExclusions) {
                Intrinsics.m19859f(applyDefaultExclusions, "$this$applyDefaultExclusions");
                return applyDefaultExclusions.getFilterHttpsTraffic();
            }
        }

        /* JADX INFO: renamed from: D.b$h$b */
        /* JADX INFO: compiled from: PermissionsProvider.kt */
        @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m19802d2 = {"Lo1/m;", "Lm6/E;", "a", "(Lo1/m;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<PersistentFilteringPermissionsBundle, Unit> {

            /* JADX INFO: renamed from: e */
            public static final b f545e = new b();

            public b() {
                super(1);
            }

            /* JADX INFO: renamed from: a */
            public final void m708a(PersistentFilteringPermissionsBundle applyDefaultExclusions) {
                Intrinsics.m19859f(applyDefaultExclusions, "$this$applyDefaultExclusions");
                applyDefaultExclusions.m22501f(Boolean.TRUE);
            }

            @Override // p522kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(PersistentFilteringPermissionsBundle persistentFilteringPermissionsBundle) {
                m708a(persistentFilteringPermissionsBundle);
                return Unit.f18551a;
            }
        }

        /* JADX INFO: renamed from: D.b$h$c */
        /* JADX INFO: compiled from: PermissionsProvider.kt */
        @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m19802d2 = {"Lo1/m;", "", "a", "(Lo1/m;)Ljava/lang/Boolean;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class c extends Lambda implements Function1<PersistentFilteringPermissionsBundle, Boolean> {

            /* JADX INFO: renamed from: e */
            public static final c f546e = new c();

            public c() {
                super(1);
            }

            @Override // p522kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(PersistentFilteringPermissionsBundle applyDefaultExclusions) {
                Intrinsics.m19859f(applyDefaultExclusions, "$this$applyDefaultExclusions");
                return applyDefaultExclusions.getFilterTraffic();
            }
        }

        /* JADX INFO: renamed from: D.b$h$d */
        /* JADX INFO: compiled from: PermissionsProvider.kt */
        @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m19802d2 = {"Lo1/m;", "Lm6/E;", "a", "(Lo1/m;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class d extends Lambda implements Function1<PersistentFilteringPermissionsBundle, Unit> {

            /* JADX INFO: renamed from: e */
            public static final d f547e = new d();

            public d() {
                super(1);
            }

            /* JADX INFO: renamed from: a */
            public final void m710a(PersistentFilteringPermissionsBundle applyDefaultExclusions) {
                Intrinsics.m19859f(applyDefaultExclusions, "$this$applyDefaultExclusions");
                applyDefaultExclusions.m22502g(Boolean.FALSE);
            }

            @Override // p522kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(PersistentFilteringPermissionsBundle persistentFilteringPermissionsBundle) {
                m710a(persistentFilteringPermissionsBundle);
                return Unit.f18551a;
            }
        }

        /* JADX INFO: renamed from: D.b$h$e */
        /* JADX INFO: compiled from: PermissionsProvider.kt */
        @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m19802d2 = {"Lo1/m;", "", "a", "(Lo1/m;)Ljava/lang/Boolean;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class e extends Lambda implements Function1<PersistentFilteringPermissionsBundle, Boolean> {

            /* JADX INFO: renamed from: e */
            public static final e f548e = new e();

            public e() {
                super(1);
            }

            @Override // p522kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(PersistentFilteringPermissionsBundle applyDefaultExclusions) {
                Intrinsics.m19859f(applyDefaultExclusions, "$this$applyDefaultExclusions");
                return applyDefaultExclusions.getBlockAds();
            }
        }

        /* JADX INFO: renamed from: D.b$h$f */
        /* JADX INFO: compiled from: PermissionsProvider.kt */
        @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m19802d2 = {"Lo1/m;", "Lm6/E;", "a", "(Lo1/m;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class f extends Lambda implements Function1<PersistentFilteringPermissionsBundle, Unit> {

            /* JADX INFO: renamed from: e */
            public static final f f549e = new f();

            public f() {
                super(1);
            }

            /* JADX INFO: renamed from: a */
            public final void m712a(PersistentFilteringPermissionsBundle applyDefaultExclusions) {
                Intrinsics.m19859f(applyDefaultExclusions, "$this$applyDefaultExclusions");
                applyDefaultExclusions.m22500e(Boolean.FALSE);
            }

            @Override // p522kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(PersistentFilteringPermissionsBundle persistentFilteringPermissionsBundle) {
                m712a(persistentFilteringPermissionsBundle);
                return Unit.f18551a;
            }
        }

        /* JADX INFO: renamed from: D.b$h$g */
        /* JADX INFO: compiled from: PermissionsProvider.kt */
        @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m19802d2 = {"Lo1/m;", "", "a", "(Lo1/m;)Ljava/lang/Boolean;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class g extends Lambda implements Function1<PersistentFilteringPermissionsBundle, Boolean> {

            /* JADX INFO: renamed from: e */
            public static final g f550e = new g();

            public g() {
                super(1);
            }

            @Override // p522kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(PersistentFilteringPermissionsBundle applyDefaultExclusions) {
                Intrinsics.m19859f(applyDefaultExclusions, "$this$applyDefaultExclusions");
                return applyDefaultExclusions.getFilterHttpsTraffic();
            }
        }

        /* JADX INFO: renamed from: D.b$h$h, reason: collision with other inner class name */
        /* JADX INFO: compiled from: PermissionsProvider.kt */
        @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m19802d2 = {"Lo1/m;", "Lm6/E;", "a", "(Lo1/m;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class C7657h extends Lambda implements Function1<PersistentFilteringPermissionsBundle, Unit> {

            /* JADX INFO: renamed from: e */
            public static final C7657h f551e = new C7657h();

            public C7657h() {
                super(1);
            }

            /* JADX INFO: renamed from: a */
            public final void m714a(PersistentFilteringPermissionsBundle applyDefaultExclusions) {
                Intrinsics.m19859f(applyDefaultExclusions, "$this$applyDefaultExclusions");
                applyDefaultExclusions.m22501f(Boolean.FALSE);
            }

            @Override // p522kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(PersistentFilteringPermissionsBundle persistentFilteringPermissionsBundle) {
                m714a(persistentFilteringPermissionsBundle);
                return Unit.f18551a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public h(e[] eVarArr, PermissionsProvider permissionsProvider, Map<Integer, ? extends List<String>> map, Map<String, Integer> map2) {
            super(1);
            this.f540e = eVarArr;
            this.f541i = permissionsProvider;
            this.f542j = map;
            this.f543k = map2;
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(List<PersistentFilteringPermissionsBundle> list) {
            invoke2(list);
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(List<PersistentFilteringPermissionsBundle> list) {
            Intrinsics.m19859f(list, "list");
            if (_Arrays.m22164D(this.f540e, e.TrafficFiltering)) {
                PermissionsProvider permissionsProvider = this.f541i;
                List<FilteringExclusion> listM697o = permissionsProvider.m697o();
                ArrayList arrayList = new ArrayList(Iterables2.m22336x(listM697o, 10));
                Iterator<T> it = listM697o.iterator();
                while (it.hasNext()) {
                    arrayList.add(((FilteringExclusion) it.next()).getPackageName());
                }
                permissionsProvider.m690h(list, arrayList, this.f542j, this.f543k, c.f546e, d.f547e);
            }
            if (_Arrays.m22164D(this.f540e, e.AdBlocking)) {
                PermissionsProvider permissionsProvider2 = this.f541i;
                List<FilteringExclusion> listM692j = permissionsProvider2.m692j();
                ArrayList arrayList2 = new ArrayList(Iterables2.m22336x(listM692j, 10));
                Iterator<T> it2 = listM692j.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(((FilteringExclusion) it2.next()).getPackageName());
                }
                permissionsProvider2.m690h(list, arrayList2, this.f542j, this.f543k, e.f548e, f.f549e);
            }
            if (_Arrays.m22164D(this.f540e, e.HttpsFiltering)) {
                PermissionsProvider permissionsProvider3 = this.f541i;
                List<FilteringExclusion> listM693k = permissionsProvider3.m693k();
                ArrayList arrayList3 = new ArrayList(Iterables2.m22336x(listM693k, 10));
                Iterator<T> it3 = listM693k.iterator();
                while (it3.hasNext()) {
                    arrayList3.add(((FilteringExclusion) it3.next()).getPackageName());
                }
                permissionsProvider3.m690h(list, arrayList3, this.f542j, this.f543k, g.f550e, C7657h.f551e);
                PermissionsProvider permissionsProvider4 = this.f541i;
                permissionsProvider4.m690h(list, permissionsProvider4.m694l(), this.f542j, this.f543k, a.f544e, b.f545e);
            }
        }
    }

    /* JADX INFO: renamed from: D.b$i */
    /* JADX INFO: compiled from: PermissionsProvider.kt */
    @Metadata(m19801d1 = {"\u0000\u0010\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"", "", "LD/a;", "invoke", "()Ljava/util/Map;", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class i extends Lambda implements InterfaceC0107a<Map<Integer, ? extends FilteringPermissionsBundle>> {
        public i() {
            super(0);
        }

        @Override // p016B6.InterfaceC0107a
        public final Map<Integer, ? extends FilteringPermissionsBundle> invoke() {
            List<PersistentFilteringPermissionsBundle> listM698p = PermissionsProvider.this.m698p();
            Map<Integer, List<String>> mapM15280w = PermissionsProvider.this.appsProvider.m15280w(false);
            ArrayList arrayList = new ArrayList();
            for (Map.Entry<Integer, List<String>> entry : mapM15280w.entrySet()) {
                int iIntValue = entry.getKey().intValue();
                List<String> value = entry.getValue();
                ArrayList arrayList2 = new ArrayList(Iterables2.m22336x(value, 10));
                Iterator<T> it = value.iterator();
                while (it.hasNext()) {
                    arrayList2.add(Tuples3.m21624a((String) it.next(), Integer.valueOf(iIntValue)));
                }
                MutableCollections.m22341C(arrayList, arrayList2);
            }
            Map mapM21997s = Maps2.m21997s(arrayList);
            HashMap map = new HashMap();
            ArrayList<Tuples> arrayList3 = new ArrayList();
            for (PersistentFilteringPermissionsBundle persistentFilteringPermissionsBundle : listM698p) {
                List<String> listM22499d = persistentFilteringPermissionsBundle.m22499d();
                ArrayList arrayList4 = new ArrayList(Iterables2.m22336x(listM22499d, 10));
                Iterator<T> it2 = listM22499d.iterator();
                while (it2.hasNext()) {
                    arrayList4.add(Tuples3.m21624a((String) it2.next(), persistentFilteringPermissionsBundle));
                }
                MutableCollections.m22341C(arrayList3, arrayList4);
            }
            ArrayList arrayList5 = new ArrayList();
            for (Tuples tuples : arrayList3) {
                String str = (String) tuples.m21608a();
                PersistentFilteringPermissionsBundle persistentFilteringPermissionsBundle2 = (PersistentFilteringPermissionsBundle) tuples.m21609b();
                Integer num = (Integer) mapM21997s.get(str);
                if (num != null) {
                    int iIntValue2 = num.intValue();
                    if (map.get(num) == null) {
                        List<String> list = mapM15280w.get(num);
                        if (list == null) {
                            PermissionsProvider.f529h.debug("No UID associated with uid " + iIntValue2 + ", cannot assemble filtering permissions bundle");
                            arrayList5.add(new PersistentFilteringPermissionsBundle(CollectionsJVM.m22317e(str), persistentFilteringPermissionsBundle2.getFilterTraffic(), persistentFilteringPermissionsBundle2.getBlockAds(), persistentFilteringPermissionsBundle2.getFilterHttpsTraffic()));
                        } else {
                            map.put(num, new FilteringPermissionsBundle(iIntValue2, list, persistentFilteringPermissionsBundle2.getFilterTraffic(), persistentFilteringPermissionsBundle2.getBlockAds(), persistentFilteringPermissionsBundle2.getFilterHttpsTraffic()));
                        }
                    }
                } else {
                    PermissionsProvider.f529h.debug("No UID associated with packageName " + str + ", cannot assemble filtering permissions bundle");
                    arrayList5.add(new PersistentFilteringPermissionsBundle(CollectionsJVM.m22317e(str), persistentFilteringPermissionsBundle2.getFilterTraffic(), persistentFilteringPermissionsBundle2.getBlockAds(), persistentFilteringPermissionsBundle2.getFilterHttpsTraffic()));
                }
            }
            return map;
        }
    }

    /* JADX INFO: renamed from: D.b$j */
    /* JADX INFO: compiled from: PermissionsProvider.kt */
    @Metadata(m19801d1 = {"\u0000\u0010\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"", "", "LD/a;", "invoke", "()Ljava/util/Map;", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class j extends Lambda implements InterfaceC0107a<Map<Integer, ? extends FilteringPermissionsBundle>> {
        public j() {
            super(0);
        }

        @Override // p016B6.InterfaceC0107a
        public final Map<Integer, ? extends FilteringPermissionsBundle> invoke() {
            Map<Integer, ? extends FilteringPermissionsBundle> map = (Map) PermissionsProvider.this.permissionsBox.m21424b();
            return map == null ? Maps2.m21986h() : map;
        }
    }

    /* JADX INFO: renamed from: D.b$k */
    /* JADX INFO: compiled from: PermissionsProvider.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class k extends Lambda implements InterfaceC0107a<Unit> {
        public k() {
            super(0);
        }

        @Override // p016B6.InterfaceC0107a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            PermissionsProvider.this.permissionsBox.m21429g();
        }
    }

    public PermissionsProvider(FilteringPermissionsStorage storage, AppsProvider appsProvider, Bus bus, JsonSerializer2 jsonSerializer, Threading threading) {
        Intrinsics.m19859f(storage, "storage");
        Intrinsics.m19859f(appsProvider, "appsProvider");
        Intrinsics.m19859f(bus, "bus");
        Intrinsics.m19859f(jsonSerializer, "jsonSerializer");
        Intrinsics.m19859f(threading, "threading");
        this.storage = storage;
        this.appsProvider = appsProvider;
        this.jsonSerializer = jsonSerializer;
        SerialWorkExecutor serialWorkExecutorMo22973b = threading.mo22973b("permissions-provider");
        this.singleThread = serialWorkExecutorMo22973b;
        this.assistant = new c();
        this.permissionsBox = new CacheBox<>(CacheExpire.b.f18368b, false, false, new i(), 6, null);
        serialWorkExecutorMo22973b.mo22949a(new a());
        bus.mo23021c(Reflection.m19809b(PackageReceiver.b.class), false, false, true, new b(this));
    }

    /* JADX INFO: renamed from: h */
    public final void m690h(List<PersistentFilteringPermissionsBundle> list, List<String> list2, Map<Integer, ? extends List<String>> map, Map<String, Integer> map2, Function1<? super PersistentFilteringPermissionsBundle, Boolean> function1, Function1<? super PersistentFilteringPermissionsBundle, Unit> function2) {
        Object next;
        List<String> listM22317e;
        for (String str : list2) {
            Iterator<T> it = list.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!((PersistentFilteringPermissionsBundle) next).m22499d().contains(str));
            PersistentFilteringPermissionsBundle persistentFilteringPermissionsBundle = (PersistentFilteringPermissionsBundle) next;
            if (persistentFilteringPermissionsBundle == null) {
                Integer num = map2.get(str);
                if (num == null || (listM22317e = map.get(Integer.valueOf(num.intValue()))) == null) {
                    listM22317e = CollectionsJVM.m22317e(str);
                }
                PersistentFilteringPermissionsBundle persistentFilteringPermissionsBundle2 = new PersistentFilteringPermissionsBundle(listM22317e, null, null, null, 14, null);
                function2.invoke(persistentFilteringPermissionsBundle2);
                list.add(persistentFilteringPermissionsBundle2);
            } else if (function1.invoke(persistentFilteringPermissionsBundle) == null) {
                function2.invoke(persistentFilteringPermissionsBundle);
            }
        }
    }

    /* JADX INFO: renamed from: i */
    public final void m691i(e... exclusions) {
        Map<Integer, List<String>> mapM15280w = this.appsProvider.m15280w(false);
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<Integer, List<String>> entry : mapM15280w.entrySet()) {
            int iIntValue = entry.getKey().intValue();
            List<String> value = entry.getValue();
            ArrayList arrayList2 = new ArrayList(Iterables2.m22336x(value, 10));
            Iterator<T> it = value.iterator();
            while (it.hasNext()) {
                arrayList2.add(Tuples3.m21624a((String) it.next(), Integer.valueOf(iIntValue)));
            }
            MutableCollections.m22341C(arrayList, arrayList2);
        }
        m703u(new h(exclusions, this, mapM15280w, Maps2.m21997s(arrayList)));
    }

    /* JADX INFO: renamed from: j */
    public final List<FilteringExclusion> m692j() {
        AssetsProvider assetsProvider = AssetsProvider.f20767a;
        ListDeserializer listDeserializer = new ListDeserializer(FilteringExclusion.INSTANCE);
        JsonSerializer2 jsonSerializer2 = this.jsonSerializer;
        String strM24704d = assetsProvider.m24704d("/preset/permissions/block_ads_exclusions.json");
        List list = strM24704d == null ? null : (List) jsonSerializer2.mo8706a(strM24704d, listDeserializer);
        if (list == null) {
            return Collections5.m22325m();
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((FilteringExclusion) obj).getPackageName().length() > 0) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: k */
    public final List<FilteringExclusion> m693k() {
        AssetsProvider assetsProvider = AssetsProvider.f20767a;
        ListDeserializer listDeserializer = new ListDeserializer(FilteringExclusion.INSTANCE);
        JsonSerializer2 jsonSerializer2 = this.jsonSerializer;
        String strM24704d = assetsProvider.m24704d("/preset/permissions/filter_https_traffic_exclusions.json");
        List list = strM24704d == null ? null : (List) jsonSerializer2.mo8706a(strM24704d, listDeserializer);
        if (list == null) {
            return Collections5.m22325m();
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((FilteringExclusion) obj).getPackageName().length() > 0) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: l */
    public final List<String> m694l() {
        return m695m(this.assistant.m706b());
    }

    /* JADX INFO: renamed from: m */
    public final List<String> m695m(f inclusions) {
        List<String> listM24705e = AssetsProvider.f20767a.m24705e(m696n(inclusions), true);
        return listM24705e == null ? Collections5.m22325m() : listM24705e;
    }

    /* JADX INFO: renamed from: n */
    public final String m696n(f list) {
        int i9 = g.f539b[list.ordinal()];
        if (i9 == 1) {
            return "/preset/permissions/filter_https_traffic_inclusions_problematic_devices.txt";
        }
        if (i9 == 2) {
            return "/preset/permissions/filter_https_traffic_inclusions.txt";
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: renamed from: o */
    public final List<FilteringExclusion> m697o() {
        AssetsProvider assetsProvider = AssetsProvider.f20767a;
        ListDeserializer listDeserializer = new ListDeserializer(FilteringExclusion.INSTANCE);
        JsonSerializer2 jsonSerializer2 = this.jsonSerializer;
        String strM24704d = assetsProvider.m24704d("/preset/permissions/filter_traffic_exclusions.json");
        List list = strM24704d == null ? null : (List) jsonSerializer2.mo8706a(strM24704d, listDeserializer);
        if (list == null) {
            return Collections5.m22325m();
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((FilteringExclusion) obj).getPackageName().length() > 0) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: p */
    public final List<PersistentFilteringPermissionsBundle> m698p() {
        List<PersistentFilteringPermissionsBundle> listMo24556a = this.storage.mo24556a();
        return listMo24556a == null ? Collections5.m22325m() : listMo24556a;
    }

    /* JADX INFO: renamed from: q */
    public final void m699q(PackageReceiver.b event) {
        this.permissionsBox.m21429g();
    }

    /* JADX INFO: renamed from: r */
    public final Map<Integer, FilteringPermissionsBundle> m700r() {
        return (Map) WorkExecutor2.m23010a(this.singleThread, new j()).m23065c();
    }

    /* JADX INFO: renamed from: s */
    public final void m701s() {
        WorkExecutor2.m23010a(this.singleThread, new k()).m23065c();
    }

    /* JADX INFO: renamed from: t */
    public final void m702t(List<? extends PersistentFilteringPermissionsBundle> list) {
        this.storage.mo24557b(list);
    }

    /* JADX INFO: renamed from: u */
    public final synchronized void m703u(Function1<? super List<PersistentFilteringPermissionsBundle>, Unit> block) {
        Intrinsics.m19859f(block, "block");
        List<? extends PersistentFilteringPermissionsBundle> listM21906b1 = _Collections.m21906b1(m698p());
        block.invoke(listM21906b1);
        m702t(listM21906b1);
    }
}
