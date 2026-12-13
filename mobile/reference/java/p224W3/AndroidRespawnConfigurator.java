package p224W3;

import android.os.Looper;
import android.os.SystemClock;
import ch.qos.logback.core.joran.action.Action;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import com.adguard.mobile.multikit.common.storage.ipc.IpcLockerAndroidImpl;
import java.util.List;
import java.util.Locale;
import kotlin.InternalLoggerFactory;
import kotlin.Logger2;
import kotlin.LoggerFactory;
import kotlin.Slf4jInternalLogger;
import p036D5.HprofDumpDirectoryPathProvider;
import p036D5.HprofDumpDirectoryPathProviderImpl;
import p036D5.HprofDumper;
import p036D5.HprofFileRotator;
import p036D5.HprofFileRotatorImpl;
import p056F5.C0568b;
import p056F5.LocaleConnector;
import p056F5.Localization;
import p164Q3.HttpClientConfiguration;
import p164Q3.HttpDataUsage2;
import p164Q3.HttpRequestExecutor;
import p174R3.LegacyHttpDataUsageMonitor;
import p174R3.LegacyHttpRequestExecutor;
import p195T4.SymbioteCommander2;
import p234X3.JsonSerializer2;
import p244Y3.JsonerNativeLoader;
import p254Z3.NativeJsonSerializer;
import p292c5.HandlerStoryPlaybackScheduler;
import p292c5.StoryViewerIntegration;
import p292c5.StoryViewerViewModel;
import p320e4.StorageChanged;
import p320e4.StorageKey;
import p320e4.SystemCallConfiguration;
import p323e7.Unit;
import p331f4.StorageBootstrapper;
import p334f7.CollectionsJVM;
import p397l4.FileSystemAdapterImpl;
import p397l4.InterfaceC9494c;
import p407m3.Bus;
import p407m3.DefaultExceptionHandler;
import p407m3.Threading;
import p408m4.IpcLocker;
import p419n4.AndroidPlatformMigrationAdapterFactoryImpl;
import p419n4.C9679j;
import p419n4.InterfaceC9676g;
import p430o4.AbstractC9808c;
import p430o4.PreferencesAdapter;
import p430o4.PreferencesInfoFactory;
import p430o4.SharedPreferencesAdapter;
import p430o4.SharedPreferencesInfoFactoryImpl;
import p441p4.InterfaceC9929a;
import p441p4.LoggerConfiguratorStorageAndroidImpl;
import p441p4.ProcessFileSystemAdapter;
import p441p4.ProcessFileSystemAdapterAndroidImpl;
import p452q4.InterfaceC9980a;
import p452q4.UserFileSystemAdapterAndroidImpl;
import p463r4.AndroidZipperFactory;
import p463r4.AndroidZipperFactoryImpl;
import p463r4.ZipperFactory;
import p474s4.VpnPrepareViewModel;
import p476s6.AndroidThreeTen;
import p488t7.InterfaceC10177a;
import p496u4.BottomNavigationViewModel;
import p506v3.C10450g;
import p506v3.DI;
import p506v3.DIDependencyBundle;
import p530x5.DateStringProviderImpl;
import p530x5.Threader;
import p539y4.DialogLaunchGuard;
import p555I4.DialogViewModel6;
import p555I4.SceneDialogViewModel3;
import p567g4.PreferencesAdapterBootstrapDecorator;
import p567g4.UserFileSystemAdapterBootstrapDecoratorAndroidImpl;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.functions.Function2;
import p568kotlin.jvm.internal.FunctionReferenceImpl;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: W3.b, reason: use source file name */
/* JADX INFO: compiled from: AndroidRespawnConfigurator.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b&\u0018\u0000 \u000e2\u00020\u0001:\u00014B!\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\fJ\u000f\u0010\u000e\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000e\u0010\fJ\u001f\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0015\u0010\u0016J\u001f\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0018\u0010\u0019J\u001f\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u001b\u0010\u001cJ\u001f\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u001e\u0010\u001fJ\u001f\u0010!\u001a\u00020 2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u0004H\u0014¢\u0006\u0004\b!\u0010\"J\u001f\u0010$\u001a\u00020#2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u0004H\u0014¢\u0006\u0004\b$\u0010%J\u000f\u0010'\u001a\u00020&H\u0014¢\u0006\u0004\b'\u0010(J\u001f\u0010*\u001a\u00020)2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u0004H\u0014¢\u0006\u0004\b*\u0010+J\u000f\u0010-\u001a\u00020,H\u0014¢\u0006\u0004\b-\u0010.J\u000f\u0010/\u001a\u00020\nH\u0014¢\u0006\u0004\b/\u0010\fJ\u0017\u00102\u001a\u00020\n2\u0006\u00101\u001a\u000200H\u0002¢\u0006\u0004\b2\u00103¨\u00065"}, m34209d2 = {"LW3/b;", "LW3/c;", "", Action.NAME_ATTRIBUTE, "Lv3/g;", "requisite", "Lm3/N;", "threading", "<init>", "(Ljava/lang/String;Lv3/g;Lm3/N;)V", "Le7/E;", DateTokenConverter.CONVERTER_KEY, "()V", "b", "e", "Lv3/e;", "bundle", "Ll4/c;", "j", "(Lv3/e;Lv3/g;)Ll4/c;", "Lp4/d;", "s", "(Lv3/e;Lv3/g;)Lp4/d;", "Lq4/a;", "t", "(Lv3/e;Lv3/g;)Lq4/a;", "Lp4/a;", "n", "(Lv3/e;Lv3/g;)Lp4/a;", "Ln4/g;", "o", "(Lv3/e;Lv3/g;)Ln4/g;", "Ln4/j;", "q", "(Lv3/e;Lv3/g;)Ln4/j;", "Lo4/b;", "r", "(Lv3/e;Lv3/g;)Lo4/b;", "LF5/d;", "m", "()LF5/d;", "Lm4/a;", "l", "(Lv3/e;Lv3/g;)Lm4/a;", "LC3/f;", "k", "()LC3/f;", "w", "LD5/c;", "hprofDumper", "z", "(LD5/c;)V", "a", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public abstract class AndroidRespawnConfigurator extends CommonRespawnConfigurator {

    /* JADX INFO: renamed from: f */
    public static final Logger2 f11629f = LoggerFactory.f756a.m1215b(Reflection.m34216b(AndroidRespawnConfigurator.class));

    /* JADX INFO: renamed from: W3.b$b */
    /* JADX INFO: compiled from: AndroidRespawnConfigurator.kt */
    @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lv3/e;", "Lv3/g;", "it", "Le7/E;", "a", "(Lv3/e;Lv3/g;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class b extends Lambda implements Function2<DIDependencyBundle, C10450g, Unit> {

        /* JADX INFO: renamed from: e */
        public static final b f11630e = new b();

        /* JADX INFO: renamed from: W3.b$b$a */
        /* JADX INFO: compiled from: AndroidRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LD5/a;", "a", "()LD5/a;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10177a<HprofDumpDirectoryPathProvider> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f11631e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f11631e = dIDependencyBundle;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final HprofDumpDirectoryPathProvider invoke() {
                return new HprofDumpDirectoryPathProviderImpl((ProcessFileSystemAdapter) this.f11631e.m39282b(Reflection.m34216b(ProcessFileSystemAdapter.class), null));
            }
        }

        /* JADX INFO: renamed from: W3.b$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: AndroidRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LD5/d;", "a", "()LD5/d;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class C11002b extends Lambda implements InterfaceC10177a<HprofFileRotator> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f11632e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C11002b(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f11632e = dIDependencyBundle;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final HprofFileRotator invoke() {
                return new HprofFileRotatorImpl((ProcessFileSystemAdapter) this.f11632e.m39282b(Reflection.m34216b(ProcessFileSystemAdapter.class), null));
            }
        }

        /* JADX INFO: renamed from: W3.b$b$c */
        /* JADX INFO: compiled from: AndroidRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LD5/c;", "a", "()LD5/c;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class c extends Lambda implements InterfaceC10177a<HprofDumper> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f11633e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f11633e = dIDependencyBundle;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final HprofDumper invoke() {
                HprofDumpDirectoryPathProvider hprofDumpDirectoryPathProvider = (HprofDumpDirectoryPathProvider) this.f11633e.m39282b(Reflection.m34216b(HprofDumpDirectoryPathProvider.class), null);
                HprofFileRotator hprofFileRotator = (HprofFileRotator) this.f11633e.m39282b(Reflection.m34216b(HprofFileRotator.class), null);
                Locale US = Locale.US;
                Intrinsics3.m34266f(US, "US");
                return new HprofDumper(hprofDumpDirectoryPathProvider, hprofFileRotator, new DateStringProviderImpl(US));
            }
        }

        public b() {
            super(2);
        }

        /* JADX INFO: renamed from: a */
        public final void m12902a(DIDependencyBundle inflate, C10450g it) {
            Intrinsics3.m34267g(inflate, "$this$inflate");
            Intrinsics3.m34267g(it, "it");
            inflate.m39281a(Reflection.m34216b(HprofDumpDirectoryPathProvider.class), new a(inflate));
            inflate.m39281a(Reflection.m34216b(HprofFileRotator.class), new C11002b(inflate));
            inflate.m39281a(Reflection.m34216b(HprofDumper.class), new c(inflate));
        }

        @Override // p568kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Unit mo40893invoke(DIDependencyBundle dIDependencyBundle, C10450g c10450g) {
            m12902a(dIDependencyBundle, c10450g);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: W3.b$c */
    /* JADX INFO: compiled from: AndroidRespawnConfigurator.kt */
    @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lv3/e;", "Lv3/g;", "it", "Le7/E;", "a", "(Lv3/e;Lv3/g;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class c extends Lambda implements Function2<DIDependencyBundle, C10450g, Unit> {

        /* JADX INFO: renamed from: W3.b$c$a */
        /* JADX INFO: compiled from: AndroidRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LT4/b;", "a", "()LT4/b;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10177a<SymbioteCommander2> {

            /* JADX INFO: renamed from: e */
            public static final a f11635e = new a();

            /* JADX INFO: renamed from: W3.b$c$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: AndroidRespawnConfigurator.kt */
            @Metadata(m34208d1 = {"\u0000\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m34209d2 = {"W3/b$c$a$a", "LT4/b;", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
            public static final class C11003a extends SymbioteCommander2 {
            }

            public a() {
                super(0);
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final SymbioteCommander2 invoke() {
                return new C11003a();
            }
        }

        /* JADX INFO: renamed from: W3.b$c$b */
        /* JADX INFO: compiled from: AndroidRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Lr4/n;", "a", "()Lr4/n;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements InterfaceC10177a<ZipperFactory> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f11636e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f11636e = dIDependencyBundle;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final ZipperFactory invoke() {
                return (ZipperFactory) this.f11636e.m39282b(Reflection.m34216b(AndroidZipperFactory.class), null);
            }
        }

        /* JADX INFO: renamed from: W3.b$c$c, reason: collision with other inner class name */
        /* JADX INFO: compiled from: AndroidRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LX3/c;", "a", "()LX3/c;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class C11004c extends Lambda implements InterfaceC10177a<JsonSerializer2> {

            /* JADX INFO: renamed from: e */
            public static final C11004c f11637e = new C11004c();

            public C11004c() {
                super(0);
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final JsonSerializer2 invoke() {
                return new NativeJsonSerializer();
            }
        }

        /* JADX INFO: renamed from: W3.b$c$d */
        /* JADX INFO: compiled from: AndroidRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LQ3/d;", "a", "()LQ3/d;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class d extends Lambda implements InterfaceC10177a<HttpDataUsage2> {

            /* JADX INFO: renamed from: e */
            public static final d f11638e = new d();

            public d() {
                super(0);
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final HttpDataUsage2 invoke() {
                return new LegacyHttpDataUsageMonitor();
            }
        }

        /* JADX INFO: renamed from: W3.b$c$e */
        /* JADX INFO: compiled from: AndroidRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LQ3/i;", "a", "()LQ3/i;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class e extends Lambda implements InterfaceC10177a<HttpRequestExecutor> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f11639e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public e(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f11639e = dIDependencyBundle;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final HttpRequestExecutor invoke() {
                return new LegacyHttpRequestExecutor((HttpClientConfiguration) this.f11639e.m39282b(Reflection.m34216b(HttpClientConfiguration.class), null));
            }
        }

        /* JADX INFO: renamed from: W3.b$c$f */
        /* JADX INFO: compiled from: AndroidRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Lo4/d;", "a", "()Lo4/d;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class f extends Lambda implements InterfaceC10177a<PreferencesInfoFactory> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ C10450g f11640e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public f(C10450g c10450g) {
                super(0);
                this.f11640e = c10450g;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final PreferencesInfoFactory invoke() {
                return new SharedPreferencesInfoFactoryImpl(this.f11640e.getCh.qos.logback.core.CoreConstants.CONTEXT_SCOPE_VALUE java.lang.String());
            }
        }

        /* JADX INFO: renamed from: W3.b$c$g */
        /* JADX INFO: compiled from: AndroidRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Lu4/a;", "a", "()Lu4/a;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class g extends Lambda implements InterfaceC10177a<BottomNavigationViewModel> {

            /* JADX INFO: renamed from: e */
            public static final g f11641e = new g();

            public g() {
                super(0);
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final BottomNavigationViewModel invoke() {
                return new BottomNavigationViewModel(0.0f, 0, 3, null);
            }
        }

        /* JADX INFO: renamed from: W3.b$c$h */
        /* JADX INFO: compiled from: AndroidRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LI4/g;", "a", "()LI4/g;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class h extends Lambda implements InterfaceC10177a<DialogViewModel6> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f11642e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public h(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f11642e = dIDependencyBundle;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final DialogViewModel6 invoke() {
                return new DialogViewModel6((Bus) this.f11642e.m39282b(Reflection.m34216b(Bus.class), null), (Threading) this.f11642e.m39282b(Reflection.m34216b(Threading.class), null));
            }
        }

        /* JADX INFO: renamed from: W3.b$c$i */
        /* JADX INFO: compiled from: AndroidRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LF5/f;", "a", "()LF5/f;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class i extends Lambda implements InterfaceC10177a<Localization> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ AndroidRespawnConfigurator f11643e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public i(AndroidRespawnConfigurator androidRespawnConfigurator) {
                super(0);
                this.f11643e = androidRespawnConfigurator;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Localization invoke() {
                return new Localization(this.f11643e.mo12893m());
            }
        }

        /* JADX INFO: renamed from: W3.b$c$j */
        /* JADX INFO: compiled from: AndroidRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Ly4/e;", "a", "()Ly4/e;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class j extends Lambda implements InterfaceC10177a<DialogLaunchGuard> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f11644e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public j(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f11644e = dIDependencyBundle;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final DialogLaunchGuard invoke() {
                return new DialogLaunchGuard((Threading) this.f11644e.m39282b(Reflection.m34216b(Threading.class), null));
            }
        }

        /* JADX INFO: renamed from: W3.b$c$k */
        /* JADX INFO: compiled from: AndroidRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LI4/k;", "a", "()LI4/k;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class k extends Lambda implements InterfaceC10177a<SceneDialogViewModel3> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f11645e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public k(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f11645e = dIDependencyBundle;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final SceneDialogViewModel3 invoke() {
                return new SceneDialogViewModel3((Bus) this.f11645e.m39282b(Reflection.m34216b(Bus.class), null), (Threader) this.f11645e.m39282b(Reflection.m34216b(Threader.class), null), (Threading) this.f11645e.m39282b(Reflection.m34216b(Threading.class), null));
            }
        }

        /* JADX INFO: renamed from: W3.b$c$l */
        /* JADX INFO: compiled from: AndroidRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Ls4/c;", "a", "()Ls4/c;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class l extends Lambda implements InterfaceC10177a<VpnPrepareViewModel> {

            /* JADX INFO: renamed from: e */
            public static final l f11646e = new l();

            public l() {
                super(0);
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final VpnPrepareViewModel invoke() {
                return new VpnPrepareViewModel();
            }
        }

        /* JADX INFO: renamed from: W3.b$c$m */
        /* JADX INFO: compiled from: AndroidRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Lc5/s;", "a", "()Lc5/s;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class m extends Lambda implements InterfaceC10177a<StoryViewerViewModel> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f11647e;

            /* JADX INFO: renamed from: W3.b$c$m$a */
            /* JADX INFO: compiled from: AndroidRespawnConfigurator.kt */
            @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
            public /* synthetic */ class a extends FunctionReferenceImpl implements InterfaceC10177a<Long> {

                /* JADX INFO: renamed from: e */
                public static final a f11648e = new a();

                public a() {
                    super(0, SystemClock.class, "elapsedRealtime", "elapsedRealtime()J", 0);
                }

                @Override // p488t7.InterfaceC10177a
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final Long invoke() {
                    return Long.valueOf(SystemClock.elapsedRealtime());
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public m(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f11647e = dIDependencyBundle;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final StoryViewerViewModel invoke() {
                return new StoryViewerViewModel((StoryViewerIntegration) this.f11647e.m39282b(Reflection.m34216b(StoryViewerIntegration.class), null), new HandlerStoryPlaybackScheduler(), a.f11648e);
            }
        }

        /* JADX INFO: renamed from: W3.b$c$n */
        /* JADX INFO: compiled from: AndroidRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Lr4/b;", "a", "()Lr4/b;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class n extends Lambda implements InterfaceC10177a<AndroidZipperFactory> {

            /* JADX INFO: renamed from: e */
            public static final n f11649e = new n();

            public n() {
                super(0);
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final AndroidZipperFactory invoke() {
                return new AndroidZipperFactoryImpl();
            }
        }

        public c() {
            super(2);
        }

        /* JADX INFO: renamed from: a */
        public final void m12906a(DIDependencyBundle inflate, C10450g it) {
            Intrinsics3.m34267g(inflate, "$this$inflate");
            Intrinsics3.m34267g(it, "it");
            inflate.m39281a(Reflection.m34216b(SymbioteCommander2.class), a.f11635e);
            inflate.m39281a(Reflection.m34216b(BottomNavigationViewModel.class), g.f11641e);
            inflate.m39281a(Reflection.m34216b(DialogViewModel6.class), new h(inflate));
            inflate.m39281a(Reflection.m34216b(Localization.class), new i(AndroidRespawnConfigurator.this));
            inflate.m39281a(Reflection.m34216b(DialogLaunchGuard.class), new j(inflate));
            inflate.m39281a(Reflection.m34216b(SceneDialogViewModel3.class), new k(inflate));
            inflate.m39281a(Reflection.m34216b(VpnPrepareViewModel.class), l.f11646e);
            inflate.m39281a(Reflection.m34216b(StoryViewerViewModel.class), new m(inflate));
            inflate.m39281a(Reflection.m34216b(AndroidZipperFactory.class), n.f11649e);
            inflate.m39281a(Reflection.m34216b(ZipperFactory.class), new b(inflate));
            inflate.m39281a(Reflection.m34216b(JsonSerializer2.class), C11004c.f11637e);
            inflate.m39281a(Reflection.m34216b(HttpDataUsage2.class), d.f11638e);
            inflate.m39281a(Reflection.m34216b(HttpRequestExecutor.class), new e(inflate));
            inflate.m39281a(Reflection.m34216b(PreferencesInfoFactory.class), new f(it));
        }

        @Override // p568kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Unit mo40893invoke(DIDependencyBundle dIDependencyBundle, C10450g c10450g) {
            m12906a(dIDependencyBundle, c10450g);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: W3.b$d */
    /* JADX INFO: compiled from: AndroidRespawnConfigurator.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Le4/c;", "it", "Le7/E;", "a", "(Le4/c;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class d extends Lambda implements Function1<StorageKey, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Bus f11650e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(Bus bus) {
            super(1);
            this.f11650e = bus;
        }

        /* JADX INFO: renamed from: a */
        public final void m12922a(StorageKey it) {
            Intrinsics3.m34267g(it, "it");
            this.f11650e.mo35001a(Reflection.m34216b(StorageChanged.class), new StorageChanged(it));
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(StorageKey storageKey) {
            m12922a(storageKey);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: W3.b$e */
    /* JADX INFO: compiled from: AndroidRespawnConfigurator.kt */
    @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"Ljava/lang/Thread;", "thread", "", "throwable", "Le7/E;", "a", "(Ljava/lang/Thread;Ljava/lang/Throwable;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class e extends Lambda implements Function2<Thread, Throwable, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Thread.UncaughtExceptionHandler f11651e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ HprofDumper f11652i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(Thread.UncaughtExceptionHandler uncaughtExceptionHandler, HprofDumper hprofDumper) {
            super(2);
            this.f11651e = uncaughtExceptionHandler;
            this.f11652i = hprofDumper;
        }

        /* JADX INFO: renamed from: a */
        public final void m12923a(Thread thread, Throwable throwable) {
            Thread.UncaughtExceptionHandler uncaughtExceptionHandler;
            Intrinsics3.m34267g(thread, "thread");
            Intrinsics3.m34267g(throwable, "throwable");
            if (Intrinsics3.m34262b(Looper.getMainLooper().getThread(), thread) && (uncaughtExceptionHandler = this.f11651e) != null) {
                uncaughtExceptionHandler.uncaughtException(thread, throwable);
            }
            if (throwable instanceof OutOfMemoryError) {
                this.f11652i.m1810a();
            }
        }

        @Override // p568kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Unit mo40893invoke(Thread thread, Throwable th) {
            m12923a(thread, th);
            return Unit.f31232a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AndroidRespawnConfigurator(String name, C10450g requisite, Threading threading) {
        super(name, requisite, threading);
        Intrinsics3.m34267g(name, "name");
        Intrinsics3.m34267g(requisite, "requisite");
        Intrinsics3.m34267g(threading, "threading");
    }

    /* JADX INFO: renamed from: y */
    public static final List m12886y(InterfaceC9929a storage) {
        Intrinsics3.m34267g(storage, "storage");
        return CollectionsJVM.m28616e(new Slf4jInternalLogger(storage.mo37247a().mo34366a()));
    }

    @Override // p224W3.CommonRespawnConfigurator, p224W3.RespawnConfigurator
    /* JADX INFO: renamed from: b */
    public void mo12887b() {
        super.mo12887b();
        DI.m39271h(DI.f41138a, getRequisite(), null, true, b.f11630e, 2, null);
    }

    @Override // p224W3.CommonRespawnConfigurator, p224W3.RespawnConfigurator
    /* JADX INFO: renamed from: d */
    public void mo12888d() {
        super.mo12888d();
        UnsatisfiedLinkError unsatisfiedLinkErrorM13801b = JsonerNativeLoader.f12376a.m13801b();
        if (unsatisfiedLinkErrorM13801b != null) {
            f11629f.error("The error occurred while loading 'jsoner_jni' lib", unsatisfiedLinkErrorM13801b);
        }
        DI.m39271h(DI.f41138a, getRequisite(), null, true, new c(), 2, null);
    }

    @Override // p224W3.CommonRespawnConfigurator, p224W3.RespawnConfigurator
    /* JADX INFO: renamed from: e */
    public void mo12889e() {
        super.mo12889e();
        DI di = DI.f41138a;
        AndroidThreeTen.m37980a(((C10450g) di.m39276f(Reflection.m34216b(C10450g.class), null)).getCh.qos.logback.core.CoreConstants.CONTEXT_SCOPE_VALUE java.lang.String());
        di.m39276f(Reflection.m34216b(SymbioteCommander2.class), null);
        di.m39276f(Reflection.m34216b(HttpRequestExecutor.class), null);
    }

    @Override // p224W3.CommonRespawnConfigurator
    /* JADX INFO: renamed from: j */
    public InterfaceC9494c mo12890j(DIDependencyBundle bundle, C10450g requisite) {
        Intrinsics3.m34267g(bundle, "bundle");
        Intrinsics3.m34267g(requisite, "requisite");
        return new FileSystemAdapterImpl(requisite.getCh.qos.logback.core.CoreConstants.CONTEXT_SCOPE_VALUE java.lang.String());
    }

    @Override // p224W3.CommonRespawnConfigurator
    /* JADX INFO: renamed from: k */
    public InternalLoggerFactory mo12891k() {
        return new InternalLoggerFactory() { // from class: W3.a
            @Override // kotlin.InternalLoggerFactory
            /* JADX INFO: renamed from: a */
            public final List mo1159a(InterfaceC9929a interfaceC9929a) {
                return AndroidRespawnConfigurator.m12886y(interfaceC9929a);
            }
        };
    }

    @Override // p224W3.CommonRespawnConfigurator
    /* JADX INFO: renamed from: l */
    public IpcLocker mo12892l(DIDependencyBundle bundle, C10450g requisite) {
        Intrinsics3.m34267g(bundle, "bundle");
        Intrinsics3.m34267g(requisite, "requisite");
        return new IpcLockerAndroidImpl((InterfaceC9494c) bundle.m39282b(Reflection.m34216b(InterfaceC9494c.class), get_bootScopeName()));
    }

    @Override // p224W3.CommonRespawnConfigurator
    /* JADX INFO: renamed from: m */
    public LocaleConnector mo12893m() {
        return new C0568b(getRequisite().getCh.qos.logback.core.CoreConstants.CONTEXT_SCOPE_VALUE java.lang.String());
    }

    @Override // p224W3.CommonRespawnConfigurator
    /* JADX INFO: renamed from: n */
    public InterfaceC9929a mo12894n(DIDependencyBundle bundle, C10450g requisite) {
        Intrinsics3.m34267g(bundle, "bundle");
        Intrinsics3.m34267g(requisite, "requisite");
        return new LoggerConfiguratorStorageAndroidImpl((ProcessFileSystemAdapter) bundle.m39282b(Reflection.m34216b(ProcessFileSystemAdapter.class), null));
    }

    @Override // p224W3.CommonRespawnConfigurator
    /* JADX INFO: renamed from: o */
    public InterfaceC9676g mo12895o(DIDependencyBundle bundle, C10450g requisite) {
        Intrinsics3.m34267g(bundle, "bundle");
        Intrinsics3.m34267g(requisite, "requisite");
        return new AndroidPlatformMigrationAdapterFactoryImpl((InterfaceC9494c) bundle.m39282b(Reflection.m34216b(InterfaceC9494c.class), get_bootScopeName()), (SystemCallConfiguration) bundle.m39282b(Reflection.m34216b(SystemCallConfiguration.class), null), (Threading) bundle.m39282b(Reflection.m34216b(Threading.class), null));
    }

    @Override // p224W3.CommonRespawnConfigurator
    /* JADX INFO: renamed from: q */
    public C9679j mo12896q(DIDependencyBundle bundle, C10450g requisite) {
        Intrinsics3.m34267g(bundle, "bundle");
        Intrinsics3.m34267g(requisite, "requisite");
        return new C9679j((InterfaceC9494c) bundle.m39282b(Reflection.m34216b(InterfaceC9494c.class), get_bootScopeName()));
    }

    @Override // p224W3.CommonRespawnConfigurator
    /* JADX INFO: renamed from: r */
    public PreferencesAdapter mo12897r(DIDependencyBundle bundle, C10450g requisite) {
        Intrinsics3.m34267g(bundle, "bundle");
        Intrinsics3.m34267g(requisite, "requisite");
        return new PreferencesAdapterBootstrapDecorator(new SharedPreferencesAdapter(new AbstractC9808c.a(requisite.getPrefsName(), requisite.getCh.qos.logback.core.CoreConstants.CONTEXT_SCOPE_VALUE java.lang.String()), new d((Bus) bundle.m39282b(Reflection.m34216b(Bus.class), null))), (StorageBootstrapper) bundle.m39282b(Reflection.m34216b(StorageBootstrapper.class), null), (Threading) bundle.m39282b(Reflection.m34216b(Threading.class), null));
    }

    @Override // p224W3.CommonRespawnConfigurator
    /* JADX INFO: renamed from: s */
    public ProcessFileSystemAdapter mo12898s(DIDependencyBundle bundle, C10450g requisite) {
        Intrinsics3.m34267g(bundle, "bundle");
        Intrinsics3.m34267g(requisite, "requisite");
        return new ProcessFileSystemAdapterAndroidImpl((InterfaceC9494c) bundle.m39282b(Reflection.m34216b(InterfaceC9494c.class), get_bootScopeName()));
    }

    @Override // p224W3.CommonRespawnConfigurator
    /* JADX INFO: renamed from: t */
    public InterfaceC9980a mo12899t(DIDependencyBundle bundle, C10450g requisite) {
        Intrinsics3.m34267g(bundle, "bundle");
        Intrinsics3.m34267g(requisite, "requisite");
        return new UserFileSystemAdapterBootstrapDecoratorAndroidImpl(new UserFileSystemAdapterAndroidImpl((InterfaceC9494c) bundle.m39282b(Reflection.m34216b(InterfaceC9494c.class), get_bootScopeName())), (StorageBootstrapper) bundle.m39282b(Reflection.m34216b(StorageBootstrapper.class), null), (Threading) bundle.m39282b(Reflection.m34216b(Threading.class), null));
    }

    @Override // p224W3.CommonRespawnConfigurator
    /* JADX INFO: renamed from: w */
    public void mo12900w() {
        m12901z((HprofDumper) DI.f41138a.m39276f(Reflection.m34216b(HprofDumper.class), null));
    }

    /* JADX INFO: renamed from: z */
    public final void m12901z(HprofDumper hprofDumper) {
        DefaultExceptionHandler.m35030a(new e(Thread.getDefaultUncaughtExceptionHandler(), hprofDumper));
    }
}
