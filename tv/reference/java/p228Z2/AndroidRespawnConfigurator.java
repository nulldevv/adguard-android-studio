package p228Z2;

import android.os.Looper;
import android.os.SystemClock;
import ch.qos.logback.core.joran.action.Action;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import com.adguard.mobile.multikit.common.storage.ipc.IpcLockerAndroidImpl;
import java.util.List;
import java.util.Locale;
import p014B4.C0098b;
import p014B4.LocaleConnector;
import p014B4.Localization;
import p015B5.AndroidThreeTen;
import p016B6.InterfaceC0107a;
import p148Q3.SymbioteCommander;
import p174T2.HttpClientConfiguration;
import p174T2.HttpDataUsage2;
import p174T2.HttpRequestExecutor;
import p183U2.LegacyHttpDataUsageMonitor;
import p183U2.LegacyHttpRequestExecutor;
import p229Z3.HandlerStoryPlaybackScheduler;
import p229Z3.StoryViewerIntegration;
import p229Z3.StoryViewerViewModel;
import p238a3.JsonSerializer2;
import p252b3.JsonerNativeLoader;
import p262c3.NativeJsonSerializer;
import p323h3.StorageChanged;
import p323h3.StorageKey;
import p323h3.SystemCallConfiguration;
import p333i3.StorageBootstrapper;
import p376m6.Unit;
import p386n6.CollectionsJVM;
import p393o3.FileSystemAdapterImpl;
import p393o3.InterfaceC6790a;
import p402p2.Bus;
import p402p2.DefaultExceptionHandler;
import p402p2.Threading;
import p403p3.IpcLocker;
import p413q3.AndroidPlatformMigrationAdapterFactoryImpl;
import p413q3.C6949j;
import p413q3.InterfaceC6946g;
import p423r3.AbstractC7007c;
import p423r3.PreferencesAdapter;
import p423r3.PreferencesInfoFactory;
import p423r3.SharedPreferencesAdapter;
import p423r3.SharedPreferencesInfoFactoryImpl;
import p433s3.InterfaceC7058a;
import p433s3.LoggerConfiguratorStorageAndroidImpl;
import p433s3.ProcessFileSystemAdapter;
import p433s3.ProcessFileSystemAdapterAndroidImpl;
import p443t3.InterfaceC7168a;
import p443t3.UserFileSystemAdapterAndroidImpl;
import p444t4.DateStringProviderImpl;
import p444t4.Threader;
import p453u3.AndroidZipperFactory;
import p453u3.AndroidZipperFactoryImpl;
import p453u3.ZipperFactory;
import p463v3.VpnPrepareViewModel;
import p483x3.BottomNavigationViewModel;
import p492y2.C7566g;
import p492y2.DI;
import p492y2.DIDependencyBundle;
import p503z3.DialogLaunchGuard;
import p504z4.HprofDumpDirectoryPathProvider;
import p504z4.HprofDumpDirectoryPathProviderImpl;
import p504z4.HprofDumper;
import p504z4.HprofFileRotator;
import p504z4.HprofFileRotatorImpl;
import p509F2.InternalLoggerFactory;
import p509F2.Logger2;
import p509F2.LoggerFactory;
import p509F2.Slf4jInternalLogger;
import p510I3.DialogViewModel6;
import p510I3.SceneDialogViewModel3;
import p521j3.PreferencesAdapterBootstrapDecorator;
import p521j3.UserFileSystemAdapterBootstrapDecoratorAndroidImpl;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.functions.Function2;
import p522kotlin.jvm.internal.FunctionReferenceImpl;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: Z2.b, reason: use source file name */
/* JADX INFO: compiled from: AndroidRespawnConfigurator.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b&\u0018\u0000 \u000e2\u00020\u0001:\u00014B!\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\fJ\u000f\u0010\u000e\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000e\u0010\fJ\u001f\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0015\u0010\u0016J\u001f\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0018\u0010\u0019J\u001f\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u001b\u0010\u001cJ\u001f\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u001e\u0010\u001fJ\u001f\u0010!\u001a\u00020 2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u0004H\u0014¢\u0006\u0004\b!\u0010\"J\u001f\u0010$\u001a\u00020#2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u0004H\u0014¢\u0006\u0004\b$\u0010%J\u000f\u0010'\u001a\u00020&H\u0014¢\u0006\u0004\b'\u0010(J\u001f\u0010*\u001a\u00020)2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u0004H\u0014¢\u0006\u0004\b*\u0010+J\u000f\u0010-\u001a\u00020,H\u0014¢\u0006\u0004\b-\u0010.J\u000f\u0010/\u001a\u00020\nH\u0014¢\u0006\u0004\b/\u0010\fJ\u0017\u00102\u001a\u00020\n2\u0006\u00101\u001a\u000200H\u0002¢\u0006\u0004\b2\u00103¨\u00065"}, m19802d2 = {"LZ2/b;", "LZ2/c;", "", Action.NAME_ATTRIBUTE, "Ly2/g;", "requisite", "Lp2/M;", "threading", "<init>", "(Ljava/lang/String;Ly2/g;Lp2/M;)V", "Lm6/E;", DateTokenConverter.CONVERTER_KEY, "()V", "b", "e", "Ly2/e;", "bundle", "Lo3/a;", "j", "(Ly2/e;Ly2/g;)Lo3/a;", "Ls3/d;", "s", "(Ly2/e;Ly2/g;)Ls3/d;", "Lt3/a;", "t", "(Ly2/e;Ly2/g;)Lt3/a;", "Ls3/a;", "n", "(Ly2/e;Ly2/g;)Ls3/a;", "Lq3/g;", "o", "(Ly2/e;Ly2/g;)Lq3/g;", "Lq3/j;", "q", "(Ly2/e;Ly2/g;)Lq3/j;", "Lr3/b;", "r", "(Ly2/e;Ly2/g;)Lr3/b;", "LB4/d;", "m", "()LB4/d;", "Lp3/a;", "l", "(Ly2/e;Ly2/g;)Lp3/a;", "LF2/f;", "k", "()LF2/f;", "w", "Lz4/c;", "hprofDumper", "z", "(Lz4/c;)V", "a", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public abstract class AndroidRespawnConfigurator extends CommonRespawnConfigurator {

    /* JADX INFO: renamed from: f */
    public static final Logger2 f6709f = LoggerFactory.f1319a.m1582b(Reflection.m19809b(AndroidRespawnConfigurator.class));

    /* JADX INFO: renamed from: Z2.b$b */
    /* JADX INFO: compiled from: AndroidRespawnConfigurator.kt */
    @Metadata(m19801d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m19802d2 = {"Ly2/e;", "Ly2/g;", "it", "Lm6/E;", "a", "(Ly2/e;Ly2/g;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class b extends Lambda implements Function2<DIDependencyBundle, C7566g, Unit> {

        /* JADX INFO: renamed from: e */
        public static final b f6710e = new b();

        /* JADX INFO: renamed from: Z2.b$b$a */
        /* JADX INFO: compiled from: AndroidRespawnConfigurator.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lz4/a;", "a", "()Lz4/a;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC0107a<HprofDumpDirectoryPathProvider> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f6711e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f6711e = dIDependencyBundle;
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final HprofDumpDirectoryPathProvider invoke() {
                return new HprofDumpDirectoryPathProviderImpl((ProcessFileSystemAdapter) this.f6711e.m26168b(Reflection.m19809b(ProcessFileSystemAdapter.class), null));
            }
        }

        /* JADX INFO: renamed from: Z2.b$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: AndroidRespawnConfigurator.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lz4/d;", "a", "()Lz4/d;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class C7732b extends Lambda implements InterfaceC0107a<HprofFileRotator> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f6712e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C7732b(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f6712e = dIDependencyBundle;
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final HprofFileRotator invoke() {
                return new HprofFileRotatorImpl((ProcessFileSystemAdapter) this.f6712e.m26168b(Reflection.m19809b(ProcessFileSystemAdapter.class), null));
            }
        }

        /* JADX INFO: renamed from: Z2.b$b$c */
        /* JADX INFO: compiled from: AndroidRespawnConfigurator.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lz4/c;", "a", "()Lz4/c;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class c extends Lambda implements InterfaceC0107a<HprofDumper> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f6713e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f6713e = dIDependencyBundle;
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final HprofDumper invoke() {
                HprofDumpDirectoryPathProvider hprofDumpDirectoryPathProvider = (HprofDumpDirectoryPathProvider) this.f6713e.m26168b(Reflection.m19809b(HprofDumpDirectoryPathProvider.class), null);
                HprofFileRotator hprofFileRotator = (HprofFileRotator) this.f6713e.m26168b(Reflection.m19809b(HprofFileRotator.class), null);
                Locale US = Locale.US;
                Intrinsics.m19858e(US, "US");
                return new HprofDumper(hprofDumpDirectoryPathProvider, hprofFileRotator, new DateStringProviderImpl(US));
            }
        }

        public b() {
            super(2);
        }

        /* JADX INFO: renamed from: a */
        public final void m8366a(DIDependencyBundle inflate, C7566g it) {
            Intrinsics.m19859f(inflate, "$this$inflate");
            Intrinsics.m19859f(it, "it");
            inflate.m26167a(Reflection.m19809b(HprofDumpDirectoryPathProvider.class), new a(inflate));
            inflate.m26167a(Reflection.m19809b(HprofFileRotator.class), new C7732b(inflate));
            inflate.m26167a(Reflection.m19809b(HprofDumper.class), new c(inflate));
        }

        @Override // p522kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Unit mo26418invoke(DIDependencyBundle dIDependencyBundle, C7566g c7566g) {
            m8366a(dIDependencyBundle, c7566g);
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: Z2.b$c */
    /* JADX INFO: compiled from: AndroidRespawnConfigurator.kt */
    @Metadata(m19801d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m19802d2 = {"Ly2/e;", "Ly2/g;", "it", "Lm6/E;", "a", "(Ly2/e;Ly2/g;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class c extends Lambda implements Function2<DIDependencyBundle, C7566g, Unit> {

        /* JADX INFO: renamed from: Z2.b$c$a */
        /* JADX INFO: compiled from: AndroidRespawnConfigurator.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"LQ3/b;", "a", "()LQ3/b;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC0107a<SymbioteCommander> {

            /* JADX INFO: renamed from: e */
            public static final a f6715e = new a();

            /* JADX INFO: renamed from: Z2.b$c$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: AndroidRespawnConfigurator.kt */
            @Metadata(m19801d1 = {"\u0000\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m19802d2 = {"Z2/b$c$a$a", "LQ3/b;", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
            public static final class C7733a extends SymbioteCommander {
            }

            public a() {
                super(0);
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final SymbioteCommander invoke() {
                return new C7733a();
            }
        }

        /* JADX INFO: renamed from: Z2.b$c$b */
        /* JADX INFO: compiled from: AndroidRespawnConfigurator.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lu3/k;", "a", "()Lu3/k;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class b extends Lambda implements InterfaceC0107a<ZipperFactory> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f6716e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f6716e = dIDependencyBundle;
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final ZipperFactory invoke() {
                return (ZipperFactory) this.f6716e.m26168b(Reflection.m19809b(AndroidZipperFactory.class), null);
            }
        }

        /* JADX INFO: renamed from: Z2.b$c$c, reason: collision with other inner class name */
        /* JADX INFO: compiled from: AndroidRespawnConfigurator.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"La3/c;", "a", "()La3/c;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class C7734c extends Lambda implements InterfaceC0107a<JsonSerializer2> {

            /* JADX INFO: renamed from: e */
            public static final C7734c f6717e = new C7734c();

            public C7734c() {
                super(0);
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final JsonSerializer2 invoke() {
                return new NativeJsonSerializer();
            }
        }

        /* JADX INFO: renamed from: Z2.b$c$d */
        /* JADX INFO: compiled from: AndroidRespawnConfigurator.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"LT2/d;", "a", "()LT2/d;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class d extends Lambda implements InterfaceC0107a<HttpDataUsage2> {

            /* JADX INFO: renamed from: e */
            public static final d f6718e = new d();

            public d() {
                super(0);
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final HttpDataUsage2 invoke() {
                return new LegacyHttpDataUsageMonitor();
            }
        }

        /* JADX INFO: renamed from: Z2.b$c$e */
        /* JADX INFO: compiled from: AndroidRespawnConfigurator.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"LT2/i;", "a", "()LT2/i;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class e extends Lambda implements InterfaceC0107a<HttpRequestExecutor> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f6719e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public e(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f6719e = dIDependencyBundle;
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final HttpRequestExecutor invoke() {
                return new LegacyHttpRequestExecutor((HttpClientConfiguration) this.f6719e.m26168b(Reflection.m19809b(HttpClientConfiguration.class), null));
            }
        }

        /* JADX INFO: renamed from: Z2.b$c$f */
        /* JADX INFO: compiled from: AndroidRespawnConfigurator.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lr3/d;", "a", "()Lr3/d;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class f extends Lambda implements InterfaceC0107a<PreferencesInfoFactory> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ C7566g f6720e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public f(C7566g c7566g) {
                super(0);
                this.f6720e = c7566g;
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final PreferencesInfoFactory invoke() {
                return new SharedPreferencesInfoFactoryImpl(this.f6720e.getCh.qos.logback.core.CoreConstants.CONTEXT_SCOPE_VALUE java.lang.String());
            }
        }

        /* JADX INFO: renamed from: Z2.b$c$g */
        /* JADX INFO: compiled from: AndroidRespawnConfigurator.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lx3/a;", "a", "()Lx3/a;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class g extends Lambda implements InterfaceC0107a<BottomNavigationViewModel> {

            /* JADX INFO: renamed from: e */
            public static final g f6721e = new g();

            public g() {
                super(0);
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final BottomNavigationViewModel invoke() {
                return new BottomNavigationViewModel(0.0f, 0, 3, null);
            }
        }

        /* JADX INFO: renamed from: Z2.b$c$h */
        /* JADX INFO: compiled from: AndroidRespawnConfigurator.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"LI3/g;", "a", "()LI3/g;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class h extends Lambda implements InterfaceC0107a<DialogViewModel6> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f6722e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public h(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f6722e = dIDependencyBundle;
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final DialogViewModel6 invoke() {
                return new DialogViewModel6((Bus) this.f6722e.m26168b(Reflection.m19809b(Bus.class), null), (Threading) this.f6722e.m26168b(Reflection.m19809b(Threading.class), null));
            }
        }

        /* JADX INFO: renamed from: Z2.b$c$i */
        /* JADX INFO: compiled from: AndroidRespawnConfigurator.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"LB4/f;", "a", "()LB4/f;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class i extends Lambda implements InterfaceC0107a<Localization> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ AndroidRespawnConfigurator f6723e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public i(AndroidRespawnConfigurator androidRespawnConfigurator) {
                super(0);
                this.f6723e = androidRespawnConfigurator;
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Localization invoke() {
                return new Localization(this.f6723e.mo8357m());
            }
        }

        /* JADX INFO: renamed from: Z2.b$c$j */
        /* JADX INFO: compiled from: AndroidRespawnConfigurator.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lz3/d;", "a", "()Lz3/d;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class j extends Lambda implements InterfaceC0107a<DialogLaunchGuard> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f6724e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public j(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f6724e = dIDependencyBundle;
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final DialogLaunchGuard invoke() {
                return new DialogLaunchGuard((Threading) this.f6724e.m26168b(Reflection.m19809b(Threading.class), null));
            }
        }

        /* JADX INFO: renamed from: Z2.b$c$k */
        /* JADX INFO: compiled from: AndroidRespawnConfigurator.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"LI3/k;", "a", "()LI3/k;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class k extends Lambda implements InterfaceC0107a<SceneDialogViewModel3> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f6725e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public k(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f6725e = dIDependencyBundle;
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final SceneDialogViewModel3 invoke() {
                return new SceneDialogViewModel3((Bus) this.f6725e.m26168b(Reflection.m19809b(Bus.class), null), (Threader) this.f6725e.m26168b(Reflection.m19809b(Threader.class), null), (Threading) this.f6725e.m26168b(Reflection.m19809b(Threading.class), null));
            }
        }

        /* JADX INFO: renamed from: Z2.b$c$l */
        /* JADX INFO: compiled from: AndroidRespawnConfigurator.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lv3/c;", "a", "()Lv3/c;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class l extends Lambda implements InterfaceC0107a<VpnPrepareViewModel> {

            /* JADX INFO: renamed from: e */
            public static final l f6726e = new l();

            public l() {
                super(0);
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final VpnPrepareViewModel invoke() {
                return new VpnPrepareViewModel();
            }
        }

        /* JADX INFO: renamed from: Z2.b$c$m */
        /* JADX INFO: compiled from: AndroidRespawnConfigurator.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"LZ3/o;", "a", "()LZ3/o;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class m extends Lambda implements InterfaceC0107a<StoryViewerViewModel> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f6727e;

            /* JADX INFO: renamed from: Z2.b$c$m$a */
            /* JADX INFO: compiled from: AndroidRespawnConfigurator.kt */
            @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
            public /* synthetic */ class a extends FunctionReferenceImpl implements InterfaceC0107a<Long> {

                /* JADX INFO: renamed from: e */
                public static final a f6728e = new a();

                public a() {
                    super(0, SystemClock.class, "elapsedRealtime", "elapsedRealtime()J", 0);
                }

                @Override // p016B6.InterfaceC0107a
                /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
                public final Long invoke() {
                    return Long.valueOf(SystemClock.elapsedRealtime());
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public m(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f6727e = dIDependencyBundle;
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final StoryViewerViewModel invoke() {
                return new StoryViewerViewModel((StoryViewerIntegration) this.f6727e.m26168b(Reflection.m19809b(StoryViewerIntegration.class), null), new HandlerStoryPlaybackScheduler(), a.f6728e);
            }
        }

        /* JADX INFO: renamed from: Z2.b$c$n */
        /* JADX INFO: compiled from: AndroidRespawnConfigurator.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lu3/b;", "a", "()Lu3/b;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class n extends Lambda implements InterfaceC0107a<AndroidZipperFactory> {

            /* JADX INFO: renamed from: e */
            public static final n f6729e = new n();

            public n() {
                super(0);
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final AndroidZipperFactory invoke() {
                return new AndroidZipperFactoryImpl();
            }
        }

        public c() {
            super(2);
        }

        /* JADX INFO: renamed from: a */
        public final void m8370a(DIDependencyBundle inflate, C7566g it) {
            Intrinsics.m19859f(inflate, "$this$inflate");
            Intrinsics.m19859f(it, "it");
            inflate.m26167a(Reflection.m19809b(SymbioteCommander.class), a.f6715e);
            inflate.m26167a(Reflection.m19809b(BottomNavigationViewModel.class), g.f6721e);
            inflate.m26167a(Reflection.m19809b(DialogViewModel6.class), new h(inflate));
            inflate.m26167a(Reflection.m19809b(Localization.class), new i(AndroidRespawnConfigurator.this));
            inflate.m26167a(Reflection.m19809b(DialogLaunchGuard.class), new j(inflate));
            inflate.m26167a(Reflection.m19809b(SceneDialogViewModel3.class), new k(inflate));
            inflate.m26167a(Reflection.m19809b(VpnPrepareViewModel.class), l.f6726e);
            inflate.m26167a(Reflection.m19809b(StoryViewerViewModel.class), new m(inflate));
            inflate.m26167a(Reflection.m19809b(AndroidZipperFactory.class), n.f6729e);
            inflate.m26167a(Reflection.m19809b(ZipperFactory.class), new b(inflate));
            inflate.m26167a(Reflection.m19809b(JsonSerializer2.class), C7734c.f6717e);
            inflate.m26167a(Reflection.m19809b(HttpDataUsage2.class), d.f6718e);
            inflate.m26167a(Reflection.m19809b(HttpRequestExecutor.class), new e(inflate));
            inflate.m26167a(Reflection.m19809b(PreferencesInfoFactory.class), new f(it));
        }

        @Override // p522kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Unit mo26418invoke(DIDependencyBundle dIDependencyBundle, C7566g c7566g) {
            m8370a(dIDependencyBundle, c7566g);
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: Z2.b$d */
    /* JADX INFO: compiled from: AndroidRespawnConfigurator.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Lh3/c;", "it", "Lm6/E;", "a", "(Lh3/c;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class d extends Lambda implements Function1<StorageKey, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Bus f6730e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(Bus bus) {
            super(1);
            this.f6730e = bus;
        }

        /* JADX INFO: renamed from: a */
        public final void m8386a(StorageKey it) {
            Intrinsics.m19859f(it, "it");
            this.f6730e.mo23020b(Reflection.m19809b(StorageChanged.class), new StorageChanged(it));
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(StorageKey storageKey) {
            m8386a(storageKey);
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: Z2.b$e */
    /* JADX INFO: compiled from: AndroidRespawnConfigurator.kt */
    @Metadata(m19801d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m19802d2 = {"Ljava/lang/Thread;", "thread", "", "throwable", "Lm6/E;", "a", "(Ljava/lang/Thread;Ljava/lang/Throwable;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class e extends Lambda implements Function2<Thread, Throwable, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Thread.UncaughtExceptionHandler f6731e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ HprofDumper f6732i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(Thread.UncaughtExceptionHandler uncaughtExceptionHandler, HprofDumper hprofDumper) {
            super(2);
            this.f6731e = uncaughtExceptionHandler;
            this.f6732i = hprofDumper;
        }

        /* JADX INFO: renamed from: a */
        public final void m8387a(Thread thread, Throwable throwable) {
            Thread.UncaughtExceptionHandler uncaughtExceptionHandler;
            Intrinsics.m19859f(thread, "thread");
            Intrinsics.m19859f(throwable, "throwable");
            if (Intrinsics.m19854a(Looper.getMainLooper().getThread(), thread) && (uncaughtExceptionHandler = this.f6731e) != null) {
                uncaughtExceptionHandler.uncaughtException(thread, throwable);
            }
            if (throwable instanceof OutOfMemoryError) {
                this.f6732i.m26368a();
            }
        }

        @Override // p522kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Unit mo26418invoke(Thread thread, Throwable th) {
            m8387a(thread, th);
            return Unit.f18551a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AndroidRespawnConfigurator(String name, C7566g requisite, Threading threading) {
        super(name, requisite, threading);
        Intrinsics.m19859f(name, "name");
        Intrinsics.m19859f(requisite, "requisite");
        Intrinsics.m19859f(threading, "threading");
    }

    /* JADX INFO: renamed from: y */
    public static final List m8350y(InterfaceC7058a storage) {
        Intrinsics.m19859f(storage, "storage");
        return CollectionsJVM.m22317e(new Slf4jInternalLogger(storage.mo23867a().mo22545a()));
    }

    @Override // p228Z2.CommonRespawnConfigurator, p228Z2.RespawnConfigurator
    /* JADX INFO: renamed from: b */
    public void mo8351b() {
        super.mo8351b();
        DI.m26158h(DI.f21784a, getRequisite(), null, true, b.f6710e, 2, null);
    }

    @Override // p228Z2.CommonRespawnConfigurator, p228Z2.RespawnConfigurator
    /* JADX INFO: renamed from: d */
    public void mo8352d() {
        super.mo8352d();
        UnsatisfiedLinkError unsatisfiedLinkErrorM10020b = JsonerNativeLoader.f8298a.m10020b();
        if (unsatisfiedLinkErrorM10020b != null) {
            f6709f.error("The error occurred while loading 'jsoner_jni' lib", unsatisfiedLinkErrorM10020b);
        }
        DI.m26158h(DI.f21784a, getRequisite(), null, true, new c(), 2, null);
    }

    @Override // p228Z2.CommonRespawnConfigurator, p228Z2.RespawnConfigurator
    /* JADX INFO: renamed from: e */
    public void mo8353e() {
        super.mo8353e();
        DI di = DI.f21784a;
        AndroidThreeTen.m380a(((C7566g) di.m26163f(Reflection.m19809b(C7566g.class), null)).getCh.qos.logback.core.CoreConstants.CONTEXT_SCOPE_VALUE java.lang.String());
        di.m26163f(Reflection.m19809b(SymbioteCommander.class), null);
        di.m26163f(Reflection.m19809b(HttpRequestExecutor.class), null);
    }

    @Override // p228Z2.CommonRespawnConfigurator
    /* JADX INFO: renamed from: j */
    public InterfaceC6790a mo8354j(DIDependencyBundle bundle, C7566g requisite) {
        Intrinsics.m19859f(bundle, "bundle");
        Intrinsics.m19859f(requisite, "requisite");
        return new FileSystemAdapterImpl(requisite.getCh.qos.logback.core.CoreConstants.CONTEXT_SCOPE_VALUE java.lang.String());
    }

    @Override // p228Z2.CommonRespawnConfigurator
    /* JADX INFO: renamed from: k */
    public InternalLoggerFactory mo8355k() {
        return new InternalLoggerFactory() { // from class: Z2.a
            @Override // p509F2.InternalLoggerFactory
            /* JADX INFO: renamed from: a */
            public final List mo1527a(InterfaceC7058a interfaceC7058a) {
                return AndroidRespawnConfigurator.m8350y(interfaceC7058a);
            }
        };
    }

    @Override // p228Z2.CommonRespawnConfigurator
    /* JADX INFO: renamed from: l */
    public IpcLocker mo8356l(DIDependencyBundle bundle, C7566g requisite) {
        Intrinsics.m19859f(bundle, "bundle");
        Intrinsics.m19859f(requisite, "requisite");
        return new IpcLockerAndroidImpl((InterfaceC6790a) bundle.m26168b(Reflection.m19809b(InterfaceC6790a.class), get_bootScopeName()));
    }

    @Override // p228Z2.CommonRespawnConfigurator
    /* JADX INFO: renamed from: m */
    public LocaleConnector mo8357m() {
        return new C0098b(getRequisite().getCh.qos.logback.core.CoreConstants.CONTEXT_SCOPE_VALUE java.lang.String());
    }

    @Override // p228Z2.CommonRespawnConfigurator
    /* JADX INFO: renamed from: n */
    public InterfaceC7058a mo8358n(DIDependencyBundle bundle, C7566g requisite) {
        Intrinsics.m19859f(bundle, "bundle");
        Intrinsics.m19859f(requisite, "requisite");
        return new LoggerConfiguratorStorageAndroidImpl((ProcessFileSystemAdapter) bundle.m26168b(Reflection.m19809b(ProcessFileSystemAdapter.class), null));
    }

    @Override // p228Z2.CommonRespawnConfigurator
    /* JADX INFO: renamed from: o */
    public InterfaceC6946g mo8359o(DIDependencyBundle bundle, C7566g requisite) {
        Intrinsics.m19859f(bundle, "bundle");
        Intrinsics.m19859f(requisite, "requisite");
        return new AndroidPlatformMigrationAdapterFactoryImpl((InterfaceC6790a) bundle.m26168b(Reflection.m19809b(InterfaceC6790a.class), get_bootScopeName()), (SystemCallConfiguration) bundle.m26168b(Reflection.m19809b(SystemCallConfiguration.class), null), (Threading) bundle.m26168b(Reflection.m19809b(Threading.class), null));
    }

    @Override // p228Z2.CommonRespawnConfigurator
    /* JADX INFO: renamed from: q */
    public C6949j mo8360q(DIDependencyBundle bundle, C7566g requisite) {
        Intrinsics.m19859f(bundle, "bundle");
        Intrinsics.m19859f(requisite, "requisite");
        return new C6949j((InterfaceC6790a) bundle.m26168b(Reflection.m19809b(InterfaceC6790a.class), get_bootScopeName()));
    }

    @Override // p228Z2.CommonRespawnConfigurator
    /* JADX INFO: renamed from: r */
    public PreferencesAdapter mo8361r(DIDependencyBundle bundle, C7566g requisite) {
        Intrinsics.m19859f(bundle, "bundle");
        Intrinsics.m19859f(requisite, "requisite");
        return new PreferencesAdapterBootstrapDecorator(new SharedPreferencesAdapter(new AbstractC7007c.a(requisite.getPrefsName(), requisite.getCh.qos.logback.core.CoreConstants.CONTEXT_SCOPE_VALUE java.lang.String()), new d((Bus) bundle.m26168b(Reflection.m19809b(Bus.class), null))), (StorageBootstrapper) bundle.m26168b(Reflection.m19809b(StorageBootstrapper.class), null), (Threading) bundle.m26168b(Reflection.m19809b(Threading.class), null));
    }

    @Override // p228Z2.CommonRespawnConfigurator
    /* JADX INFO: renamed from: s */
    public ProcessFileSystemAdapter mo8362s(DIDependencyBundle bundle, C7566g requisite) {
        Intrinsics.m19859f(bundle, "bundle");
        Intrinsics.m19859f(requisite, "requisite");
        return new ProcessFileSystemAdapterAndroidImpl((InterfaceC6790a) bundle.m26168b(Reflection.m19809b(InterfaceC6790a.class), get_bootScopeName()));
    }

    @Override // p228Z2.CommonRespawnConfigurator
    /* JADX INFO: renamed from: t */
    public InterfaceC7168a mo8363t(DIDependencyBundle bundle, C7566g requisite) {
        Intrinsics.m19859f(bundle, "bundle");
        Intrinsics.m19859f(requisite, "requisite");
        return new UserFileSystemAdapterBootstrapDecoratorAndroidImpl(new UserFileSystemAdapterAndroidImpl((InterfaceC6790a) bundle.m26168b(Reflection.m19809b(InterfaceC6790a.class), get_bootScopeName())), (StorageBootstrapper) bundle.m26168b(Reflection.m19809b(StorageBootstrapper.class), null), (Threading) bundle.m26168b(Reflection.m19809b(Threading.class), null));
    }

    @Override // p228Z2.CommonRespawnConfigurator
    /* JADX INFO: renamed from: w */
    public void mo8364w() {
        m8365z((HprofDumper) DI.f21784a.m26163f(Reflection.m19809b(HprofDumper.class), null));
    }

    /* JADX INFO: renamed from: z */
    public final void m8365z(HprofDumper hprofDumper) {
        DefaultExceptionHandler.m23047a(new e(Thread.getDefaultUncaughtExceptionHandler(), hprofDumper));
    }
}
