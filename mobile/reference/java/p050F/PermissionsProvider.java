package p050F;

import android.os.Build;
import androidx.core.app.NotificationCompat;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Logger2;
import kotlin.LoggerFactory;
import p032D1.FilteringExclusion;
import p042E1.FilteringPermissionsStorage;
import p139N8.StringsJVM;
import p234X3.JsonSerializer2;
import p265a4.ListDeserializer;
import p323e7.NoWhenBranchMatchedException;
import p323e7.Tuples;
import p323e7.Tuples3;
import p323e7.Unit;
import p334f7.Collections4;
import p334f7.CollectionsJVM;
import p334f7.Iterables2;
import p334f7.Maps2;
import p334f7.MutableCollections;
import p334f7._Arrays;
import p334f7._Collections;
import p348h.AppsProvider;
import p374j3.CacheBox;
import p374j3.CacheExpire;
import p407m3.Bus;
import p407m3.Future;
import p407m3.SerialWorkExecutor;
import p407m3.Threading;
import p407m3.WorkExecutor2;
import p411m7.EnumEntries;
import p411m7.EnumEntries2;
import p488t7.InterfaceC10177a;
import p493u1.PackageReceiver;
import p530x5.AssetsProvider;
import p546z1.PersistentFilteringPermissionsBundle;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.FunctionReferenceImpl;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: F.b, reason: use source file name */
/* JADX INFO: compiled from: PermissionsProvider.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000¦\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0013\u0018\u0000 b2\u00020\u0001:\u0004FIMQB/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ'\u0010\u0013\u001a\u00020\u00112\u0018\u0010\u0012\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u000f\u0012\u0004\u0012\u00020\u00110\u000e¢\u0006\u0004\b\u0013\u0010\u0014J\u0019\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00170\u0015¢\u0006\u0004\b\u0018\u0010\u0019J\r\u0010\u001a\u001a\u00020\u0011¢\u0006\u0004\b\u001a\u0010\u001bJ\u001f\u0010!\u001a\u0004\u0018\u00010 2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\b!\u0010\"J\u0015\u0010$\u001a\u00020#2\u0006\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\b$\u0010%J'\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00110(2\u0012\u0010'\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u001c0&\"\u00020\u001c¢\u0006\u0004\b)\u0010*J#\u0010-\u001a\u00020\u00112\f\u0010,\u001a\b\u0012\u0004\u0012\u00020\u001e0+2\u0006\u0010'\u001a\u00020\u001c¢\u0006\u0004\b-\u0010.J#\u0010/\u001a\u00020\u00112\u0012\u0010'\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u001c0&\"\u00020\u001cH\u0002¢\u0006\u0004\b/\u00100J\u0017\u00103\u001a\u00020\u00112\u0006\u00102\u001a\u000201H\u0002¢\u0006\u0004\b3\u00104J\u001d\u00107\u001a\b\u0012\u0004\u0012\u00020\u001e0+2\u0006\u00106\u001a\u000205H\u0002¢\u0006\u0004\b7\u00108J\u0017\u0010:\u001a\u00020\u001e2\u0006\u00109\u001a\u000205H\u0002¢\u0006\u0004\b:\u0010;J\u007f\u0010@\u001a\u00020\u0011*\b\u0012\u0004\u0012\u00020\u00100\u000f2\f\u0010'\u001a\b\u0012\u0004\u0012\u00020\u001e0+2\u0018\u0010<\u001a\u0014\u0012\u0004\u0012\u00020\u0016\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001e0+0\u00152\u0012\u0010=\u001a\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u00160\u00152\u0014\u0010>\u001a\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0006\u0012\u0004\u0018\u00010#0\u000e2\u0012\u0010?\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u000eH\u0002¢\u0006\u0004\b@\u0010AR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u0010CR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bD\u0010ER\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bF\u0010GR\u0014\u0010K\u001a\u00020H8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bI\u0010JR\u0014\u0010O\u001a\u00020L8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bM\u0010NR&\u0010S\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00170\u00150P8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bQ\u0010RR\u0017\u0010V\u001a\b\u0012\u0004\u0012\u00020\u001e0+8F¢\u0006\u0006\u001a\u0004\bT\u0010UR\u0017\u0010X\u001a\b\u0012\u0004\u0012\u00020 0+8F¢\u0006\u0006\u001a\u0004\bW\u0010UR\u0017\u0010Z\u001a\b\u0012\u0004\u0012\u00020 0+8F¢\u0006\u0006\u001a\u0004\bY\u0010UR\u0017\u0010\\\u001a\b\u0012\u0004\u0012\u00020 0+8F¢\u0006\u0006\u001a\u0004\b[\u0010UR0\u0010a\u001a\b\u0012\u0004\u0012\u00020\u00100+2\f\u0010]\u001a\b\u0012\u0004\u0012\u00020\u00100+8B@BX\u0082\u000e¢\u0006\f\u001a\u0004\b^\u0010U\"\u0004\b_\u0010`¨\u0006c"}, m34209d2 = {"LF/b;", "", "LE1/p;", "storage", "Lh/d;", "appsProvider", "Lm3/e;", "bus", "LX3/c;", "jsonSerializer", "Lm3/N;", "threading", "<init>", "(LE1/p;Lh/d;Lm3/e;LX3/c;Lm3/N;)V", "Lkotlin/Function1;", "", "Lz1/m;", "Le7/E;", "block", "y", "(Lkotlin/jvm/functions/Function1;)V", "", "", "LF/a;", "v", "()Ljava/util/Map;", "w", "()V", "LF/b$e;", "defaultExclusions", "", "packageName", "LD1/g;", "m", "(LF/b$e;Ljava/lang/String;)LD1/g;", "", "t", "(Ljava/lang/String;)Z", "", "exclusions", "Lm3/s;", "h", "([LF/b$e;)Lm3/s;", "", "packageNames", IntegerTokenConverter.CONVERTER_KEY, "(Ljava/util/List;LF/b$e;)V", "k", "([LF/b$e;)V", "Lu1/d$b;", NotificationCompat.CATEGORY_EVENT, "u", "(Lu1/d$b;)V", "LF/b$f;", "inclusions", "p", "(LF/b$f;)Ljava/util/List;", "list", "q", "(LF/b$f;)Ljava/lang/String;", "installedAppGroups", "packageNamesWithUids", "getter", "setter", "j", "(Ljava/util/List;Ljava/util/List;Ljava/util/Map;Ljava/util/Map;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "a", "LE1/p;", "b", "Lh/d;", "c", "LX3/c;", "Lm3/L;", DateTokenConverter.CONVERTER_KEY, "Lm3/L;", "singleThread", "LF/b$c;", "e", "LF/b$c;", "assistant", "Lj3/a;", "f", "Lj3/a;", "permissionsBox", "o", "()Ljava/util/List;", "filterHttpsTrafficDefaultInclusions", "r", "filterTrafficDefaultExclusions", "l", "blockAdsDefaultExclusions", "n", "filterHttpsTrafficDefaultExclusions", "value", "s", "x", "(Ljava/util/List;)V", "filteringPermissionsList", "g", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class PermissionsProvider {

    /* JADX INFO: renamed from: h */
    public static final Logger2 f1961h = LoggerFactory.f756a.m1215b(Reflection.m34216b(PermissionsProvider.class));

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

    /* JADX INFO: renamed from: F.b$a */
    /* JADX INFO: compiled from: PermissionsProvider.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class a extends Lambda implements InterfaceC10177a<Unit> {
        public a() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            try {
                PermissionsProvider permissionsProvider = PermissionsProvider.this;
                e[] eVarArrValues = e.values();
                permissionsProvider.m3074k((e[]) Arrays.copyOf(eVarArrValues, eVarArrValues.length));
            } catch (Exception e10) {
                PermissionsProvider.f1961h.error("Failed to apply default exclusions during initialization", e10);
            }
        }
    }

    /* JADX INFO: renamed from: F.b$b */
    /* JADX INFO: compiled from: PermissionsProvider.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class b extends FunctionReferenceImpl implements Function1<PackageReceiver.b, Unit> {
        public b(Object obj) {
            super(1, obj, PermissionsProvider.class, "onAppsChanged", "onAppsChanged(Lcom/adguard/android/receiver/PackageReceiver$PackageEvent;)V", 0);
        }

        /* JADX INFO: renamed from: b */
        public final void m3089b(PackageReceiver.b p10) {
            Intrinsics3.m34267g(p10, "p0");
            ((PermissionsProvider) this.receiver).m3084u(p10);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(PackageReceiver.b bVar) {
            m3089b(bVar);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: F.b$c */
    /* JADX INFO: compiled from: PermissionsProvider.kt */
    @Metadata(m34208d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J)\u0010\f\u001a\u00020\u000b2\u0018\u0010\n\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\t0\u0007H\u0002¢\u0006\u0004\b\f\u0010\rR&\u0010\u000f\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\t0\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u000e¨\u0006\u0010"}, m34209d2 = {"LF/b$c;", "", "<init>", "()V", "LF/b$f;", "b", "()LF/b$f;", "", "", "", "problematicDevicesMap", "", "a", "(Ljava/util/Map;)Z", "Ljava/util/Map;", "problematicForDefaultAndroidBrowserHttpsFiltering", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class c {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final Map<String, List<String>> problematicForDefaultAndroidBrowserHttpsFiltering = Maps2.m28281k(Tuples3.m27680a("fujitsu", Collections4.m28627p("F-01L", "F-03K")), Tuples3.m27680a("kyocera", Collections4.m28627p("KYV43", "KYV47", "KY-51B", "KY51B")));

        /* JADX INFO: renamed from: a */
        public final boolean m3090a(Map<String, ? extends List<String>> problematicDevicesMap) {
            for (Map.Entry<String, ? extends List<String>> entry : problematicDevicesMap.entrySet()) {
                String key = entry.getKey();
                List<String> value = entry.getValue();
                if (StringsJVM.m8996x(Build.MANUFACTURER, key, true)) {
                    Iterator<String> it = value.iterator();
                    while (it.hasNext()) {
                        if (StringsJVM.m8996x(Build.MODEL, it.next(), true)) {
                            return true;
                        }
                    }
                }
            }
            return false;
        }

        /* JADX INFO: renamed from: b */
        public final f m3091b() {
            return m3090a(this.problematicForDefaultAndroidBrowserHttpsFiltering) ? f.Problematic : f.Default;
        }
    }

    /* JADX INFO: renamed from: F.b$e */
    /* JADX INFO: compiled from: PermissionsProvider.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m34209d2 = {"LF/b$e;", "", "<init>", "(Ljava/lang/String;I)V", "TrafficFiltering", "HttpsFiltering", "AdBlocking", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public enum e {
        TrafficFiltering,
        HttpsFiltering,
        AdBlocking;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntries2.m35125a(values());

        public static EnumEntries<e> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: renamed from: F.b$f */
    /* JADX INFO: compiled from: PermissionsProvider.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m34209d2 = {"LF/b$f;", "", "<init>", "(Ljava/lang/String;I)V", "Default", "Problematic", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public enum f {
        Default,
        Problematic;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntries2.m35125a(values());

        public static EnumEntries<f> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: renamed from: F.b$g */
    /* JADX INFO: compiled from: PermissionsProvider.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class g {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f1970a;

        /* JADX INFO: renamed from: b */
        public static final /* synthetic */ int[] f1971b;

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
            f1970a = iArr;
            int[] iArr2 = new int[f.values().length];
            try {
                iArr2[f.Problematic.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[f.Default.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            f1971b = iArr2;
        }
    }

    /* JADX INFO: renamed from: F.b$h */
    /* JADX INFO: compiled from: PermissionsProvider.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class h extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ e[] f1973i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(e[] eVarArr) {
            super(0);
            this.f1973i = eVarArr;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            PermissionsProvider permissionsProvider = PermissionsProvider.this;
            e[] eVarArr = this.f1973i;
            permissionsProvider.m3074k((e[]) Arrays.copyOf(eVarArr, eVarArr.length));
        }
    }

    /* JADX INFO: renamed from: F.b$i */
    /* JADX INFO: compiled from: PermissionsProvider.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class i extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ e f1975i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ List<String> f1976j;

        /* JADX INFO: renamed from: F.b$i$a */
        /* JADX INFO: compiled from: PermissionsProvider.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"", "Lz1/m;", "list", "Le7/E;", "invoke", "(Ljava/util/List;)V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<List<PersistentFilteringPermissionsBundle>, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ e f1977e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ PermissionsProvider f1978i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ List<String> f1979j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ Map<Integer, List<String>> f1980k;

            /* JADX INFO: renamed from: l */
            public final /* synthetic */ Map<String, Integer> f1981l;

            /* JADX INFO: renamed from: F.b$i$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: PermissionsProvider.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"Lz1/m;", "", "a", "(Lz1/m;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C10880a extends Lambda implements Function1<PersistentFilteringPermissionsBundle, Boolean> {

                /* JADX INFO: renamed from: e */
                public static final C10880a f1982e = new C10880a();

                public C10880a() {
                    super(1);
                }

                @Override // p568kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final Boolean invoke(PersistentFilteringPermissionsBundle applyDefaultExclusions) {
                    Intrinsics3.m34267g(applyDefaultExclusions, "$this$applyDefaultExclusions");
                    return applyDefaultExclusions.getFilterHttpsTraffic();
                }
            }

            /* JADX INFO: renamed from: F.b$i$a$b */
            /* JADX INFO: compiled from: PermissionsProvider.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"Lz1/m;", "Le7/E;", "a", "(Lz1/m;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class b extends Lambda implements Function1<PersistentFilteringPermissionsBundle, Unit> {

                /* JADX INFO: renamed from: e */
                public static final b f1983e = new b();

                public b() {
                    super(1);
                }

                /* JADX INFO: renamed from: a */
                public final void m3093a(PersistentFilteringPermissionsBundle applyDefaultExclusions) {
                    Intrinsics3.m34267g(applyDefaultExclusions, "$this$applyDefaultExclusions");
                    applyDefaultExclusions.m40675f(Boolean.TRUE);
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(PersistentFilteringPermissionsBundle persistentFilteringPermissionsBundle) {
                    m3093a(persistentFilteringPermissionsBundle);
                    return Unit.f31232a;
                }
            }

            /* JADX INFO: renamed from: F.b$i$a$c */
            /* JADX INFO: compiled from: PermissionsProvider.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"Lz1/m;", "", "a", "(Lz1/m;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class c extends Lambda implements Function1<PersistentFilteringPermissionsBundle, Boolean> {

                /* JADX INFO: renamed from: e */
                public static final c f1984e = new c();

                public c() {
                    super(1);
                }

                @Override // p568kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final Boolean invoke(PersistentFilteringPermissionsBundle applyDefaultExclusions) {
                    Intrinsics3.m34267g(applyDefaultExclusions, "$this$applyDefaultExclusions");
                    return applyDefaultExclusions.getFilterTraffic();
                }
            }

            /* JADX INFO: renamed from: F.b$i$a$d */
            /* JADX INFO: compiled from: PermissionsProvider.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"Lz1/m;", "Le7/E;", "a", "(Lz1/m;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class d extends Lambda implements Function1<PersistentFilteringPermissionsBundle, Unit> {

                /* JADX INFO: renamed from: e */
                public static final d f1985e = new d();

                public d() {
                    super(1);
                }

                /* JADX INFO: renamed from: a */
                public final void m3095a(PersistentFilteringPermissionsBundle applyDefaultExclusions) {
                    Intrinsics3.m34267g(applyDefaultExclusions, "$this$applyDefaultExclusions");
                    applyDefaultExclusions.m40676g(Boolean.FALSE);
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(PersistentFilteringPermissionsBundle persistentFilteringPermissionsBundle) {
                    m3095a(persistentFilteringPermissionsBundle);
                    return Unit.f31232a;
                }
            }

            /* JADX INFO: renamed from: F.b$i$a$e */
            /* JADX INFO: compiled from: PermissionsProvider.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"Lz1/m;", "", "a", "(Lz1/m;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class e extends Lambda implements Function1<PersistentFilteringPermissionsBundle, Boolean> {

                /* JADX INFO: renamed from: e */
                public static final e f1986e = new e();

                public e() {
                    super(1);
                }

                @Override // p568kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final Boolean invoke(PersistentFilteringPermissionsBundle applyDefaultExclusions) {
                    Intrinsics3.m34267g(applyDefaultExclusions, "$this$applyDefaultExclusions");
                    return applyDefaultExclusions.getBlockAds();
                }
            }

            /* JADX INFO: renamed from: F.b$i$a$f */
            /* JADX INFO: compiled from: PermissionsProvider.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"Lz1/m;", "Le7/E;", "a", "(Lz1/m;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class f extends Lambda implements Function1<PersistentFilteringPermissionsBundle, Unit> {

                /* JADX INFO: renamed from: e */
                public static final f f1987e = new f();

                public f() {
                    super(1);
                }

                /* JADX INFO: renamed from: a */
                public final void m3097a(PersistentFilteringPermissionsBundle applyDefaultExclusions) {
                    Intrinsics3.m34267g(applyDefaultExclusions, "$this$applyDefaultExclusions");
                    applyDefaultExclusions.m40674e(Boolean.FALSE);
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(PersistentFilteringPermissionsBundle persistentFilteringPermissionsBundle) {
                    m3097a(persistentFilteringPermissionsBundle);
                    return Unit.f31232a;
                }
            }

            /* JADX INFO: renamed from: F.b$i$a$g */
            /* JADX INFO: compiled from: PermissionsProvider.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"Lz1/m;", "", "a", "(Lz1/m;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class g extends Lambda implements Function1<PersistentFilteringPermissionsBundle, Boolean> {

                /* JADX INFO: renamed from: e */
                public static final g f1988e = new g();

                public g() {
                    super(1);
                }

                @Override // p568kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final Boolean invoke(PersistentFilteringPermissionsBundle applyDefaultExclusions) {
                    Intrinsics3.m34267g(applyDefaultExclusions, "$this$applyDefaultExclusions");
                    return applyDefaultExclusions.getFilterHttpsTraffic();
                }
            }

            /* JADX INFO: renamed from: F.b$i$a$h */
            /* JADX INFO: compiled from: PermissionsProvider.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"Lz1/m;", "Le7/E;", "a", "(Lz1/m;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class h extends Lambda implements Function1<PersistentFilteringPermissionsBundle, Unit> {

                /* JADX INFO: renamed from: e */
                public static final h f1989e = new h();

                public h() {
                    super(1);
                }

                /* JADX INFO: renamed from: a */
                public final void m3099a(PersistentFilteringPermissionsBundle applyDefaultExclusions) {
                    Intrinsics3.m34267g(applyDefaultExclusions, "$this$applyDefaultExclusions");
                    applyDefaultExclusions.m40675f(Boolean.FALSE);
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(PersistentFilteringPermissionsBundle persistentFilteringPermissionsBundle) {
                    m3099a(persistentFilteringPermissionsBundle);
                    return Unit.f31232a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public a(e eVar, PermissionsProvider permissionsProvider, List<String> list, Map<Integer, ? extends List<String>> map, Map<String, Integer> map2) {
                super(1);
                this.f1977e = eVar;
                this.f1978i = permissionsProvider;
                this.f1979j = list;
                this.f1980k = map;
                this.f1981l = map2;
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(List<PersistentFilteringPermissionsBundle> list) {
                invoke2(list);
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(List<PersistentFilteringPermissionsBundle> list) {
                Intrinsics3.m34267g(list, "list");
                if (this.f1977e == e.TrafficFiltering) {
                    List<FilteringExclusion> listM3081r = this.f1978i.m3081r();
                    ArrayList arrayList = new ArrayList(Iterables2.m28635x(listM3081r, 10));
                    Iterator<T> it = listM3081r.iterator();
                    while (it.hasNext()) {
                        arrayList.add(((FilteringExclusion) it.next()).getPackageName());
                    }
                    List<String> list2 = this.f1979j;
                    Set setM28202d1 = _Collections.m28202d1(arrayList);
                    Iterator<T> it2 = list2.iterator();
                    while (it2.hasNext()) {
                        if (setM28202d1.contains(it2.next())) {
                            this.f1978i.m3073j(list, this.f1979j, this.f1980k, this.f1981l, c.f1984e, d.f1985e);
                            return;
                        }
                    }
                }
                if (this.f1977e == e.AdBlocking) {
                    List<FilteringExclusion> listM3075l = this.f1978i.m3075l();
                    ArrayList arrayList2 = new ArrayList(Iterables2.m28635x(listM3075l, 10));
                    Iterator<T> it3 = listM3075l.iterator();
                    while (it3.hasNext()) {
                        arrayList2.add(((FilteringExclusion) it3.next()).getPackageName());
                    }
                    List<String> list3 = this.f1979j;
                    Set setM28202d2 = _Collections.m28202d1(arrayList2);
                    Iterator<T> it4 = list3.iterator();
                    while (it4.hasNext()) {
                        if (setM28202d2.contains(it4.next())) {
                            this.f1978i.m3073j(list, this.f1979j, this.f1980k, this.f1981l, e.f1986e, f.f1987e);
                            return;
                        }
                    }
                }
                if (this.f1977e == e.HttpsFiltering) {
                    List<FilteringExclusion> listM3077n = this.f1978i.m3077n();
                    ArrayList arrayList3 = new ArrayList(Iterables2.m28635x(listM3077n, 10));
                    Iterator<T> it5 = listM3077n.iterator();
                    while (it5.hasNext()) {
                        arrayList3.add(((FilteringExclusion) it5.next()).getPackageName());
                    }
                    List<String> list4 = this.f1979j;
                    Set setM28202d3 = _Collections.m28202d1(arrayList3);
                    Iterator<T> it6 = list4.iterator();
                    while (it6.hasNext()) {
                        if (setM28202d3.contains(it6.next())) {
                            this.f1978i.m3073j(list, this.f1979j, this.f1980k, this.f1981l, g.f1988e, h.f1989e);
                            return;
                        }
                    }
                }
                if (this.f1977e == e.HttpsFiltering) {
                    List<String> listM3078o = this.f1978i.m3078o();
                    List<String> list5 = this.f1979j;
                    Set setM28202d4 = _Collections.m28202d1(listM3078o);
                    Iterator<T> it7 = list5.iterator();
                    while (it7.hasNext()) {
                        if (setM28202d4.contains(it7.next())) {
                            this.f1978i.m3073j(list, this.f1979j, this.f1980k, this.f1981l, C10880a.f1982e, b.f1983e);
                            return;
                        }
                    }
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(e eVar, List<String> list) {
            super(0);
            this.f1975i = eVar;
            this.f1976j = list;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            Map<Integer, List<String>> mapM29385w = PermissionsProvider.this.appsProvider.m29385w(false);
            ArrayList arrayList = new ArrayList();
            for (Map.Entry<Integer, List<String>> entry : mapM29385w.entrySet()) {
                int iIntValue = entry.getKey().intValue();
                List<String> value = entry.getValue();
                ArrayList arrayList2 = new ArrayList(Iterables2.m28635x(value, 10));
                Iterator<T> it = value.iterator();
                while (it.hasNext()) {
                    arrayList2.add(Tuples3.m27680a((String) it.next(), Integer.valueOf(iIntValue)));
                }
                MutableCollections.m28640C(arrayList, arrayList2);
            }
            Map mapM28289s = Maps2.m28289s(arrayList);
            PermissionsProvider permissionsProvider = PermissionsProvider.this;
            permissionsProvider.m3088y(new a(this.f1975i, permissionsProvider, this.f1976j, mapM29385w, mapM28289s));
        }
    }

    /* JADX INFO: renamed from: F.b$j */
    /* JADX INFO: compiled from: PermissionsProvider.kt */
    @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"", "Lz1/m;", "list", "Le7/E;", "invoke", "(Ljava/util/List;)V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class j extends Lambda implements Function1<List<PersistentFilteringPermissionsBundle>, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ e[] f1990e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ PermissionsProvider f1991i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ Map<Integer, List<String>> f1992j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ Map<String, Integer> f1993k;

        /* JADX INFO: renamed from: F.b$j$a */
        /* JADX INFO: compiled from: PermissionsProvider.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"Lz1/m;", "", "a", "(Lz1/m;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<PersistentFilteringPermissionsBundle, Boolean> {

            /* JADX INFO: renamed from: e */
            public static final a f1994e = new a();

            public a() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(PersistentFilteringPermissionsBundle applyDefaultExclusions) {
                Intrinsics3.m34267g(applyDefaultExclusions, "$this$applyDefaultExclusions");
                return applyDefaultExclusions.getFilterHttpsTraffic();
            }
        }

        /* JADX INFO: renamed from: F.b$j$b */
        /* JADX INFO: compiled from: PermissionsProvider.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"Lz1/m;", "Le7/E;", "a", "(Lz1/m;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<PersistentFilteringPermissionsBundle, Unit> {

            /* JADX INFO: renamed from: e */
            public static final b f1995e = new b();

            public b() {
                super(1);
            }

            /* JADX INFO: renamed from: a */
            public final void m3101a(PersistentFilteringPermissionsBundle applyDefaultExclusions) {
                Intrinsics3.m34267g(applyDefaultExclusions, "$this$applyDefaultExclusions");
                applyDefaultExclusions.m40675f(Boolean.TRUE);
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(PersistentFilteringPermissionsBundle persistentFilteringPermissionsBundle) {
                m3101a(persistentFilteringPermissionsBundle);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: F.b$j$c */
        /* JADX INFO: compiled from: PermissionsProvider.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"Lz1/m;", "", "a", "(Lz1/m;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class c extends Lambda implements Function1<PersistentFilteringPermissionsBundle, Boolean> {

            /* JADX INFO: renamed from: e */
            public static final c f1996e = new c();

            public c() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(PersistentFilteringPermissionsBundle applyDefaultExclusions) {
                Intrinsics3.m34267g(applyDefaultExclusions, "$this$applyDefaultExclusions");
                return applyDefaultExclusions.getFilterTraffic();
            }
        }

        /* JADX INFO: renamed from: F.b$j$d */
        /* JADX INFO: compiled from: PermissionsProvider.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"Lz1/m;", "Le7/E;", "a", "(Lz1/m;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class d extends Lambda implements Function1<PersistentFilteringPermissionsBundle, Unit> {

            /* JADX INFO: renamed from: e */
            public static final d f1997e = new d();

            public d() {
                super(1);
            }

            /* JADX INFO: renamed from: a */
            public final void m3103a(PersistentFilteringPermissionsBundle applyDefaultExclusions) {
                Intrinsics3.m34267g(applyDefaultExclusions, "$this$applyDefaultExclusions");
                applyDefaultExclusions.m40676g(Boolean.FALSE);
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(PersistentFilteringPermissionsBundle persistentFilteringPermissionsBundle) {
                m3103a(persistentFilteringPermissionsBundle);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: F.b$j$e */
        /* JADX INFO: compiled from: PermissionsProvider.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"Lz1/m;", "", "a", "(Lz1/m;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class e extends Lambda implements Function1<PersistentFilteringPermissionsBundle, Boolean> {

            /* JADX INFO: renamed from: e */
            public static final e f1998e = new e();

            public e() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(PersistentFilteringPermissionsBundle applyDefaultExclusions) {
                Intrinsics3.m34267g(applyDefaultExclusions, "$this$applyDefaultExclusions");
                return applyDefaultExclusions.getBlockAds();
            }
        }

        /* JADX INFO: renamed from: F.b$j$f */
        /* JADX INFO: compiled from: PermissionsProvider.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"Lz1/m;", "Le7/E;", "a", "(Lz1/m;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class f extends Lambda implements Function1<PersistentFilteringPermissionsBundle, Unit> {

            /* JADX INFO: renamed from: e */
            public static final f f1999e = new f();

            public f() {
                super(1);
            }

            /* JADX INFO: renamed from: a */
            public final void m3105a(PersistentFilteringPermissionsBundle applyDefaultExclusions) {
                Intrinsics3.m34267g(applyDefaultExclusions, "$this$applyDefaultExclusions");
                applyDefaultExclusions.m40674e(Boolean.FALSE);
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(PersistentFilteringPermissionsBundle persistentFilteringPermissionsBundle) {
                m3105a(persistentFilteringPermissionsBundle);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: F.b$j$g */
        /* JADX INFO: compiled from: PermissionsProvider.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"Lz1/m;", "", "a", "(Lz1/m;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class g extends Lambda implements Function1<PersistentFilteringPermissionsBundle, Boolean> {

            /* JADX INFO: renamed from: e */
            public static final g f2000e = new g();

            public g() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(PersistentFilteringPermissionsBundle applyDefaultExclusions) {
                Intrinsics3.m34267g(applyDefaultExclusions, "$this$applyDefaultExclusions");
                return applyDefaultExclusions.getFilterHttpsTraffic();
            }
        }

        /* JADX INFO: renamed from: F.b$j$h */
        /* JADX INFO: compiled from: PermissionsProvider.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"Lz1/m;", "Le7/E;", "a", "(Lz1/m;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class h extends Lambda implements Function1<PersistentFilteringPermissionsBundle, Unit> {

            /* JADX INFO: renamed from: e */
            public static final h f2001e = new h();

            public h() {
                super(1);
            }

            /* JADX INFO: renamed from: a */
            public final void m3107a(PersistentFilteringPermissionsBundle applyDefaultExclusions) {
                Intrinsics3.m34267g(applyDefaultExclusions, "$this$applyDefaultExclusions");
                applyDefaultExclusions.m40675f(Boolean.FALSE);
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(PersistentFilteringPermissionsBundle persistentFilteringPermissionsBundle) {
                m3107a(persistentFilteringPermissionsBundle);
                return Unit.f31232a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public j(e[] eVarArr, PermissionsProvider permissionsProvider, Map<Integer, ? extends List<String>> map, Map<String, Integer> map2) {
            super(1);
            this.f1990e = eVarArr;
            this.f1991i = permissionsProvider;
            this.f1992j = map;
            this.f1993k = map2;
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(List<PersistentFilteringPermissionsBundle> list) {
            invoke2(list);
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(List<PersistentFilteringPermissionsBundle> list) {
            Intrinsics3.m34267g(list, "list");
            if (_Arrays.m28458D(this.f1990e, e.TrafficFiltering)) {
                PermissionsProvider permissionsProvider = this.f1991i;
                List<FilteringExclusion> listM3081r = permissionsProvider.m3081r();
                ArrayList arrayList = new ArrayList(Iterables2.m28635x(listM3081r, 10));
                Iterator<T> it = listM3081r.iterator();
                while (it.hasNext()) {
                    arrayList.add(((FilteringExclusion) it.next()).getPackageName());
                }
                permissionsProvider.m3073j(list, arrayList, this.f1992j, this.f1993k, c.f1996e, d.f1997e);
            }
            if (_Arrays.m28458D(this.f1990e, e.AdBlocking)) {
                PermissionsProvider permissionsProvider2 = this.f1991i;
                List<FilteringExclusion> listM3075l = permissionsProvider2.m3075l();
                ArrayList arrayList2 = new ArrayList(Iterables2.m28635x(listM3075l, 10));
                Iterator<T> it2 = listM3075l.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(((FilteringExclusion) it2.next()).getPackageName());
                }
                permissionsProvider2.m3073j(list, arrayList2, this.f1992j, this.f1993k, e.f1998e, f.f1999e);
            }
            if (_Arrays.m28458D(this.f1990e, e.HttpsFiltering)) {
                PermissionsProvider permissionsProvider3 = this.f1991i;
                List<FilteringExclusion> listM3077n = permissionsProvider3.m3077n();
                ArrayList arrayList3 = new ArrayList(Iterables2.m28635x(listM3077n, 10));
                Iterator<T> it3 = listM3077n.iterator();
                while (it3.hasNext()) {
                    arrayList3.add(((FilteringExclusion) it3.next()).getPackageName());
                }
                permissionsProvider3.m3073j(list, arrayList3, this.f1992j, this.f1993k, g.f2000e, h.f2001e);
                PermissionsProvider permissionsProvider4 = this.f1991i;
                permissionsProvider4.m3073j(list, permissionsProvider4.m3078o(), this.f1992j, this.f1993k, a.f1994e, b.f1995e);
            }
        }
    }

    /* JADX INFO: renamed from: F.b$k */
    /* JADX INFO: compiled from: PermissionsProvider.kt */
    @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "", "LF/a;", "invoke", "()Ljava/util/Map;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class k extends Lambda implements InterfaceC10177a<Map<Integer, ? extends FilteringPermissionsBundle>> {
        public k() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public final Map<Integer, ? extends FilteringPermissionsBundle> invoke() {
            List<PersistentFilteringPermissionsBundle> listM3082s = PermissionsProvider.this.m3082s();
            Map<Integer, List<String>> mapM29385w = PermissionsProvider.this.appsProvider.m29385w(false);
            ArrayList arrayList = new ArrayList();
            for (Map.Entry<Integer, List<String>> entry : mapM29385w.entrySet()) {
                int iIntValue = entry.getKey().intValue();
                List<String> value = entry.getValue();
                ArrayList arrayList2 = new ArrayList(Iterables2.m28635x(value, 10));
                Iterator<T> it = value.iterator();
                while (it.hasNext()) {
                    arrayList2.add(Tuples3.m27680a((String) it.next(), Integer.valueOf(iIntValue)));
                }
                MutableCollections.m28640C(arrayList, arrayList2);
            }
            Map mapM28289s = Maps2.m28289s(arrayList);
            HashMap map = new HashMap();
            ArrayList<Tuples> arrayList3 = new ArrayList();
            for (PersistentFilteringPermissionsBundle persistentFilteringPermissionsBundle : listM3082s) {
                List<String> listM40673d = persistentFilteringPermissionsBundle.m40673d();
                ArrayList arrayList4 = new ArrayList(Iterables2.m28635x(listM40673d, 10));
                Iterator<T> it2 = listM40673d.iterator();
                while (it2.hasNext()) {
                    arrayList4.add(Tuples3.m27680a((String) it2.next(), persistentFilteringPermissionsBundle));
                }
                MutableCollections.m28640C(arrayList3, arrayList4);
            }
            ArrayList arrayList5 = new ArrayList();
            for (Tuples tuples : arrayList3) {
                String str = (String) tuples.m27664a();
                PersistentFilteringPermissionsBundle persistentFilteringPermissionsBundle2 = (PersistentFilteringPermissionsBundle) tuples.m27665b();
                Integer num = (Integer) mapM28289s.get(str);
                if (num != null) {
                    int iIntValue2 = num.intValue();
                    if (map.get(num) == null) {
                        List<String> list = mapM29385w.get(num);
                        if (list == null) {
                            PermissionsProvider.f1961h.debug("No UID associated with uid " + iIntValue2 + ", cannot assemble filtering permissions bundle");
                            arrayList5.add(new PersistentFilteringPermissionsBundle(CollectionsJVM.m28616e(str), persistentFilteringPermissionsBundle2.getFilterTraffic(), persistentFilteringPermissionsBundle2.getBlockAds(), persistentFilteringPermissionsBundle2.getFilterHttpsTraffic()));
                        } else {
                            map.put(num, new FilteringPermissionsBundle(iIntValue2, list, persistentFilteringPermissionsBundle2.getFilterTraffic(), persistentFilteringPermissionsBundle2.getBlockAds(), persistentFilteringPermissionsBundle2.getFilterHttpsTraffic()));
                        }
                    }
                } else {
                    PermissionsProvider.f1961h.debug("No UID associated with packageName " + str + ", cannot assemble filtering permissions bundle");
                    arrayList5.add(new PersistentFilteringPermissionsBundle(CollectionsJVM.m28616e(str), persistentFilteringPermissionsBundle2.getFilterTraffic(), persistentFilteringPermissionsBundle2.getBlockAds(), persistentFilteringPermissionsBundle2.getFilterHttpsTraffic()));
                }
            }
            return map;
        }
    }

    /* JADX INFO: renamed from: F.b$l */
    /* JADX INFO: compiled from: PermissionsProvider.kt */
    @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "", "LF/a;", "invoke", "()Ljava/util/Map;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class l extends Lambda implements InterfaceC10177a<Map<Integer, ? extends FilteringPermissionsBundle>> {
        public l() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public final Map<Integer, ? extends FilteringPermissionsBundle> invoke() {
            Map<Integer, ? extends FilteringPermissionsBundle> map = (Map) PermissionsProvider.this.permissionsBox.m33053b();
            return map == null ? Maps2.m28278h() : map;
        }
    }

    /* JADX INFO: renamed from: F.b$m */
    /* JADX INFO: compiled from: PermissionsProvider.kt */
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
            PermissionsProvider.this.permissionsBox.m33058g();
        }
    }

    public PermissionsProvider(FilteringPermissionsStorage storage, AppsProvider appsProvider, Bus bus, JsonSerializer2 jsonSerializer, Threading threading) {
        Intrinsics3.m34267g(storage, "storage");
        Intrinsics3.m34267g(appsProvider, "appsProvider");
        Intrinsics3.m34267g(bus, "bus");
        Intrinsics3.m34267g(jsonSerializer, "jsonSerializer");
        Intrinsics3.m34267g(threading, "threading");
        this.storage = storage;
        this.appsProvider = appsProvider;
        this.jsonSerializer = jsonSerializer;
        SerialWorkExecutor serialWorkExecutorMo34954b = threading.mo34954b("permissions-provider");
        this.singleThread = serialWorkExecutorMo34954b;
        this.assistant = new c();
        this.permissionsBox = new CacheBox<>(CacheExpire.b.f36033b, false, false, new k(), 6, null);
        serialWorkExecutorMo34954b.mo34931d(new a());
        bus.mo35002b(Reflection.m34216b(PackageReceiver.b.class), false, false, true, new b(this));
    }

    /* JADX INFO: renamed from: h */
    public final Future<Unit> m3071h(e... exclusions) {
        Intrinsics3.m34267g(exclusions, "exclusions");
        return WorkExecutor2.m34992a(this.singleThread, new h(exclusions));
    }

    /* JADX INFO: renamed from: i */
    public final void m3072i(List<String> packageNames, e exclusions) {
        Intrinsics3.m34267g(packageNames, "packageNames");
        Intrinsics3.m34267g(exclusions, "exclusions");
        WorkExecutor2.m34992a(this.singleThread, new i(exclusions, packageNames)).m35048c();
    }

    /* JADX INFO: renamed from: j */
    public final void m3073j(List<PersistentFilteringPermissionsBundle> list, List<String> list2, Map<Integer, ? extends List<String>> map, Map<String, Integer> map2, Function1<? super PersistentFilteringPermissionsBundle, Boolean> function1, Function1<? super PersistentFilteringPermissionsBundle, Unit> function2) {
        Object next;
        List<String> listM28616e;
        for (String str : list2) {
            Iterator<T> it = list.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!((PersistentFilteringPermissionsBundle) next).m40673d().contains(str));
            PersistentFilteringPermissionsBundle persistentFilteringPermissionsBundle = (PersistentFilteringPermissionsBundle) next;
            if (persistentFilteringPermissionsBundle == null) {
                Integer num = map2.get(str);
                if (num == null || (listM28616e = map.get(Integer.valueOf(num.intValue()))) == null) {
                    listM28616e = CollectionsJVM.m28616e(str);
                }
                PersistentFilteringPermissionsBundle persistentFilteringPermissionsBundle2 = new PersistentFilteringPermissionsBundle(listM28616e, null, null, null, 14, null);
                function2.invoke(persistentFilteringPermissionsBundle2);
                list.add(persistentFilteringPermissionsBundle2);
            } else if (function1.invoke(persistentFilteringPermissionsBundle) == null) {
                function2.invoke(persistentFilteringPermissionsBundle);
            }
        }
    }

    /* JADX INFO: renamed from: k */
    public final void m3074k(e... exclusions) {
        Map<Integer, List<String>> mapM29385w = this.appsProvider.m29385w(false);
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<Integer, List<String>> entry : mapM29385w.entrySet()) {
            int iIntValue = entry.getKey().intValue();
            List<String> value = entry.getValue();
            ArrayList arrayList2 = new ArrayList(Iterables2.m28635x(value, 10));
            Iterator<T> it = value.iterator();
            while (it.hasNext()) {
                arrayList2.add(Tuples3.m27680a((String) it.next(), Integer.valueOf(iIntValue)));
            }
            MutableCollections.m28640C(arrayList, arrayList2);
        }
        m3088y(new j(exclusions, this, mapM29385w, Maps2.m28289s(arrayList)));
    }

    /* JADX INFO: renamed from: l */
    public final List<FilteringExclusion> m3075l() {
        AssetsProvider assetsProvider = AssetsProvider.f41761a;
        ListDeserializer listDeserializer = new ListDeserializer(FilteringExclusion.INSTANCE);
        JsonSerializer2 jsonSerializer2 = this.jsonSerializer;
        String strM39880d = assetsProvider.m39880d("/preset/permissions/block_ads_exclusions.json");
        List list = strM39880d == null ? null : (List) jsonSerializer2.mo13517b(strM39880d, listDeserializer);
        if (list == null) {
            return Collections4.m28624m();
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((FilteringExclusion) obj).getPackageName().length() > 0) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: m */
    public final FilteringExclusion m3076m(e defaultExclusions, String packageName) {
        List<FilteringExclusion> listM3081r;
        Object next;
        Intrinsics3.m34267g(defaultExclusions, "defaultExclusions");
        Intrinsics3.m34267g(packageName, "packageName");
        int i10 = g.f1970a[defaultExclusions.ordinal()];
        if (i10 == 1) {
            listM3081r = m3081r();
        } else if (i10 == 2) {
            listM3081r = m3077n();
        } else {
            if (i10 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            listM3081r = m3075l();
        }
        Iterator<T> it = listM3081r.iterator();
        while (it.hasNext()) {
            next = it.next();
            if (Intrinsics3.m34262b(((FilteringExclusion) next).getPackageName(), packageName)) {
                return (FilteringExclusion) next;
            }
        }
        next = null;
        return (FilteringExclusion) next;
    }

    /* JADX INFO: renamed from: n */
    public final List<FilteringExclusion> m3077n() {
        AssetsProvider assetsProvider = AssetsProvider.f41761a;
        ListDeserializer listDeserializer = new ListDeserializer(FilteringExclusion.INSTANCE);
        JsonSerializer2 jsonSerializer2 = this.jsonSerializer;
        String strM39880d = assetsProvider.m39880d("/preset/permissions/filter_https_traffic_exclusions.json");
        List list = strM39880d == null ? null : (List) jsonSerializer2.mo13517b(strM39880d, listDeserializer);
        if (list == null) {
            return Collections4.m28624m();
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((FilteringExclusion) obj).getPackageName().length() > 0) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: o */
    public final List<String> m3078o() {
        return m3079p(this.assistant.m3091b());
    }

    /* JADX INFO: renamed from: p */
    public final List<String> m3079p(f inclusions) {
        List<String> listM39881e = AssetsProvider.f41761a.m39881e(m3080q(inclusions), true);
        return listM39881e == null ? Collections4.m28624m() : listM39881e;
    }

    /* JADX INFO: renamed from: q */
    public final String m3080q(f list) {
        int i10 = g.f1971b[list.ordinal()];
        if (i10 == 1) {
            return "/preset/permissions/filter_https_traffic_inclusions_problematic_devices.txt";
        }
        if (i10 == 2) {
            return "/preset/permissions/filter_https_traffic_inclusions.txt";
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: renamed from: r */
    public final List<FilteringExclusion> m3081r() {
        AssetsProvider assetsProvider = AssetsProvider.f41761a;
        ListDeserializer listDeserializer = new ListDeserializer(FilteringExclusion.INSTANCE);
        JsonSerializer2 jsonSerializer2 = this.jsonSerializer;
        String strM39880d = assetsProvider.m39880d("/preset/permissions/filter_traffic_exclusions.json");
        List list = strM39880d == null ? null : (List) jsonSerializer2.mo13517b(strM39880d, listDeserializer);
        if (list == null) {
            return Collections4.m28624m();
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((FilteringExclusion) obj).getPackageName().length() > 0) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: s */
    public final List<PersistentFilteringPermissionsBundle> m3082s() {
        List<PersistentFilteringPermissionsBundle> listMo2673a = this.storage.mo2673a();
        return listMo2673a == null ? Collections4.m28624m() : listMo2673a;
    }

    /* JADX INFO: renamed from: t */
    public final boolean m3083t(String packageName) {
        Intrinsics3.m34267g(packageName, "packageName");
        List<String> listM3078o = m3078o();
        if ((listM3078o instanceof Collection) && listM3078o.isEmpty()) {
            return false;
        }
        Iterator<T> it = listM3078o.iterator();
        while (it.hasNext()) {
            if (StringsJVM.m8996x((String) it.next(), packageName, true)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: u */
    public final void m3084u(PackageReceiver.b event) {
        this.permissionsBox.m33058g();
    }

    /* JADX INFO: renamed from: v */
    public final Map<Integer, FilteringPermissionsBundle> m3085v() {
        return (Map) WorkExecutor2.m34992a(this.singleThread, new l()).m35048c();
    }

    /* JADX INFO: renamed from: w */
    public final void m3086w() {
        WorkExecutor2.m34992a(this.singleThread, new m()).m35048c();
    }

    /* JADX INFO: renamed from: x */
    public final void m3087x(List<? extends PersistentFilteringPermissionsBundle> list) {
        this.storage.mo2674b(list);
    }

    /* JADX INFO: renamed from: y */
    public final synchronized void m3088y(Function1<? super List<PersistentFilteringPermissionsBundle>, Unit> block) {
        Intrinsics3.m34267g(block, "block");
        List<? extends PersistentFilteringPermissionsBundle> listM28198b1 = _Collections.m28198b1(m3082s());
        block.invoke(listM28198b1);
        m3087x(listM28198b1);
    }
}
