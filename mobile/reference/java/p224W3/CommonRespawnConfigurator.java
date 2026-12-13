package p224W3;

import ch.qos.logback.core.joran.action.Action;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import kotlin.InternalLoggerFactory;
import kotlin.LoggerConfigurator;
import p056F5.LocaleConnector;
import p056F5.Localization;
import p066G5.C0663g;
import p066G5.DomainValidator;
import p066G5.PunycodeDomainEncoding;
import p094J3.EventsDataSource;
import p094J3.EventsManager;
import p094J3.EventsManagerImpl;
import p094J3.EventsPropertiesProvider;
import p094J3.EventsSender;
import p164Q3.HttpClient;
import p164Q3.HttpClientConfiguration;
import p164Q3.HttpRequestExecutor;
import p320e4.SystemCallConfiguration;
import p323e7.Unit;
import p331f4.StorageBootstrapper;
import p331f4.StorageBootstrapperImpl;
import p397l4.InterfaceC9494c;
import p407m3.Bus;
import p407m3.BusImpl;
import p407m3.Threading;
import p408m4.IpcLocker;
import p419n4.C9679j;
import p419n4.InterfaceC9676g;
import p419n4.MigrationManager;
import p430o4.PreferencesAdapter;
import p441p4.InterfaceC9929a;
import p441p4.ProcessFileSystemAdapter;
import p452q4.InterfaceC9980a;
import p488t7.InterfaceC10177a;
import p506v3.C10450g;
import p506v3.DI;
import p506v3.DIDependencyBundle;
import p530x5.C10621v;
import p530x5.Threader;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function2;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;
import p569l3.KitHttpClient;
import p569l3.KitLogging;

/* JADX INFO: renamed from: W3.c, reason: use source file name */
/* JADX INFO: compiled from: CommonRespawnConfigurator.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u009a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\b&\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\fJ\u000f\u0010\u000e\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000e\u0010\fJ\u000f\u0010\u000f\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000f\u0010\fJ\u000f\u0010\u0010\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0010\u0010\fJ\u001f\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u0004H$¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u0004H$¢\u0006\u0004\b\u0017\u0010\u0018J\u001f\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u0004H$¢\u0006\u0004\b\u001a\u0010\u001bJ\u001f\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u0004H$¢\u0006\u0004\b\u001d\u0010\u001eJ\u001f\u0010 \u001a\u00020\u001f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u0004H$¢\u0006\u0004\b \u0010!J\u001f\u0010#\u001a\u00020\"2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u0004H$¢\u0006\u0004\b#\u0010$J\u001f\u0010&\u001a\u00020%2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u0004H$¢\u0006\u0004\b&\u0010'J\u000f\u0010)\u001a\u00020(H$¢\u0006\u0004\b)\u0010*J\u001f\u0010,\u001a\u00020+2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u0004H$¢\u0006\u0004\b,\u0010-J\u001f\u0010/\u001a\u00020.2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u0004H$¢\u0006\u0004\b/\u00100J\u000f\u00102\u001a\u000201H$¢\u0006\u0004\b2\u00103J\u000f\u00104\u001a\u00020\nH$¢\u0006\u0004\b4\u0010\fJ\u001f\u00106\u001a\u0002052\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u0004H$¢\u0006\u0004\b6\u00107J\u001f\u00109\u001a\u0002082\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u0004H$¢\u0006\u0004\b9\u0010:J\u001f\u0010<\u001a\u00020;2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u0004H$¢\u0006\u0004\b<\u0010=R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0010\u0010>\u001a\u0004\b?\u0010@R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000b\u0010A\u001a\u0004\bB\u0010CR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010DR\u001a\u0010F\u001a\u00020\u00028\u0004X\u0084D¢\u0006\f\n\u0004\b\u000e\u0010>\u001a\u0004\bE\u0010@¨\u0006G"}, m34209d2 = {"LW3/c;", "LW3/e;", "", Action.NAME_ATTRIBUTE, "Lv3/g;", "requisite", "Lm3/N;", "threading", "<init>", "(Ljava/lang/String;Lv3/g;Lm3/N;)V", "Le7/E;", "b", "()V", "c", DateTokenConverter.CONVERTER_KEY, "e", "a", "Lv3/e;", "bundle", "Ll4/c;", "j", "(Lv3/e;Lv3/g;)Ll4/c;", "Lp4/d;", "s", "(Lv3/e;Lv3/g;)Lp4/d;", "Lq4/a;", "t", "(Lv3/e;Lv3/g;)Lq4/a;", "Lp4/a;", "n", "(Lv3/e;Lv3/g;)Lp4/a;", "Ln4/g;", "o", "(Lv3/e;Lv3/g;)Ln4/g;", "Ln4/j;", "q", "(Lv3/e;Lv3/g;)Ln4/j;", "Lo4/b;", "r", "(Lv3/e;Lv3/g;)Lo4/b;", "LF5/d;", "m", "()LF5/d;", "Ln4/h;", "p", "(Lv3/e;Lv3/g;)Ln4/h;", "Lm4/a;", "l", "(Lv3/e;Lv3/g;)Lm4/a;", "LC3/f;", "k", "()LC3/f;", "w", "LJ3/s;", "g", "(Lv3/e;Lv3/g;)LJ3/s;", "LJ3/v;", "h", "(Lv3/e;Lv3/g;)LJ3/v;", "LJ3/x;", IntegerTokenConverter.CONVERTER_KEY, "(Lv3/e;Lv3/g;)LJ3/x;", "Ljava/lang/String;", "getName", "()Ljava/lang/String;", "Lv3/g;", "u", "()Lv3/g;", "Lm3/N;", "v", "_bootScopeName", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public abstract class CommonRespawnConfigurator implements RespawnConfigurator {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final String name;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final C10450g requisite;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final Threading threading;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final String _bootScopeName;

    /* JADX INFO: renamed from: W3.c$a */
    /* JADX INFO: compiled from: CommonRespawnConfigurator.kt */
    @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lv3/e;", "Lv3/g;", "it", "Le7/E;", "a", "(Lv3/e;Lv3/g;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class a extends Lambda implements Function2<DIDependencyBundle, C10450g, Unit> {

        /* JADX INFO: renamed from: W3.c$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: CommonRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le4/f;", "a", "()Le4/f;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class C11005a extends Lambda implements InterfaceC10177a<SystemCallConfiguration> {

            /* JADX INFO: renamed from: e */
            public static final C11005a f11658e = new C11005a();

            public C11005a() {
                super(0);
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final SystemCallConfiguration invoke() {
                return new SystemCallConfiguration();
            }
        }

        /* JADX INFO: renamed from: W3.c$a$b */
        /* JADX INFO: compiled from: CommonRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Lx5/u;", "a", "()Lx5/u;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements InterfaceC10177a<Threader> {

            /* JADX INFO: renamed from: e */
            public static final b f11659e = new b();

            public b() {
                super(0);
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Threader invoke() {
                return new C10621v().m39957a();
            }
        }

        /* JADX INFO: renamed from: W3.c$a$c */
        /* JADX INFO: compiled from: CommonRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Lm3/N;", "a", "()Lm3/N;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class c extends Lambda implements InterfaceC10177a<Threading> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ CommonRespawnConfigurator f11660e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(CommonRespawnConfigurator commonRespawnConfigurator) {
                super(0);
                this.f11660e = commonRespawnConfigurator;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Threading invoke() {
                return this.f11660e.threading;
            }
        }

        /* JADX INFO: renamed from: W3.c$a$d */
        /* JADX INFO: compiled from: CommonRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LW3/d;", "a", "()LW3/d;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class d extends Lambda implements InterfaceC10177a<HibernateManager> {

            /* JADX INFO: renamed from: e */
            public static final d f11661e = new d();

            public d() {
                super(0);
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final HibernateManager invoke() {
                return new HibernateManager();
            }
        }

        /* JADX INFO: renamed from: W3.c$a$e */
        /* JADX INFO: compiled from: CommonRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LW3/g;", "a", "()LW3/g;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class e extends Lambda implements InterfaceC10177a<TerminationManager> {

            /* JADX INFO: renamed from: e */
            public static final e f11662e = new e();

            public e() {
                super(0);
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final TerminationManager invoke() {
                return new TerminationManager();
            }
        }

        /* JADX INFO: renamed from: W3.c$a$f */
        /* JADX INFO: compiled from: CommonRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Lp4/a;", "a", "()Lp4/a;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class f extends Lambda implements InterfaceC10177a<InterfaceC9929a> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ CommonRespawnConfigurator f11663e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ DIDependencyBundle f11664i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public f(CommonRespawnConfigurator commonRespawnConfigurator, DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f11663e = commonRespawnConfigurator;
                this.f11664i = dIDependencyBundle;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final InterfaceC9929a invoke() {
                CommonRespawnConfigurator commonRespawnConfigurator = this.f11663e;
                return commonRespawnConfigurator.mo12894n(this.f11664i, commonRespawnConfigurator.getRequisite());
            }
        }

        /* JADX INFO: renamed from: W3.c$a$g */
        /* JADX INFO: compiled from: CommonRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Lm3/e;", "a", "()Lm3/e;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class g extends Lambda implements InterfaceC10177a<Bus> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f11665e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public g(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f11665e = dIDependencyBundle;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Bus invoke() {
                return new BusImpl((Threading) this.f11665e.m39282b(Reflection.m34216b(Threading.class), null));
            }
        }

        /* JADX INFO: renamed from: W3.c$a$h */
        /* JADX INFO: compiled from: CommonRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LC3/o;", "a", "()LC3/o;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class h extends Lambda implements InterfaceC10177a<LoggerConfigurator> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f11666e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ CommonRespawnConfigurator f11667i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public h(DIDependencyBundle dIDependencyBundle, CommonRespawnConfigurator commonRespawnConfigurator) {
                super(0);
                this.f11666e = dIDependencyBundle;
                this.f11667i = commonRespawnConfigurator;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final LoggerConfigurator invoke() {
                return new LoggerConfigurator((InterfaceC9929a) this.f11666e.m39282b(Reflection.m34216b(InterfaceC9929a.class), null), this.f11667i.mo12891k());
            }
        }

        /* JADX INFO: renamed from: W3.c$a$i */
        /* JADX INFO: compiled from: CommonRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Lv3/g;", "a", "()Lv3/g;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class i extends Lambda implements InterfaceC10177a<C10450g> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ CommonRespawnConfigurator f11668e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public i(CommonRespawnConfigurator commonRespawnConfigurator) {
                super(0);
                this.f11668e = commonRespawnConfigurator;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final C10450g invoke() {
                return this.f11668e.getRequisite();
            }
        }

        /* JADX INFO: renamed from: W3.c$a$j */
        /* JADX INFO: compiled from: CommonRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Lp4/d;", "a", "()Lp4/d;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class j extends Lambda implements InterfaceC10177a<ProcessFileSystemAdapter> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ CommonRespawnConfigurator f11669e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ DIDependencyBundle f11670i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public j(CommonRespawnConfigurator commonRespawnConfigurator, DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f11669e = commonRespawnConfigurator;
                this.f11670i = dIDependencyBundle;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final ProcessFileSystemAdapter invoke() {
                CommonRespawnConfigurator commonRespawnConfigurator = this.f11669e;
                return commonRespawnConfigurator.mo12898s(this.f11670i, commonRespawnConfigurator.getRequisite());
            }
        }

        public a() {
            super(2);
        }

        /* JADX INFO: renamed from: a */
        public final void m12933a(DIDependencyBundle inflate, C10450g it) {
            Intrinsics3.m34267g(inflate, "$this$inflate");
            Intrinsics3.m34267g(it, "it");
            inflate.m39281a(Reflection.m34216b(Threader.class), b.f11659e);
            inflate.m39281a(Reflection.m34216b(Threading.class), new c(CommonRespawnConfigurator.this));
            inflate.m39281a(Reflection.m34216b(HibernateManager.class), d.f11661e);
            inflate.m39281a(Reflection.m34216b(TerminationManager.class), e.f11662e);
            inflate.m39281a(Reflection.m34216b(InterfaceC9929a.class), new f(CommonRespawnConfigurator.this, inflate));
            inflate.m39281a(Reflection.m34216b(Bus.class), new g(inflate));
            inflate.m39281a(Reflection.m34216b(LoggerConfigurator.class), new h(inflate, CommonRespawnConfigurator.this));
            inflate.m39281a(Reflection.m34216b(C10450g.class), new i(CommonRespawnConfigurator.this));
            inflate.m39281a(Reflection.m34216b(ProcessFileSystemAdapter.class), new j(CommonRespawnConfigurator.this, inflate));
            inflate.m39281a(Reflection.m34216b(SystemCallConfiguration.class), C11005a.f11658e);
        }

        @Override // p568kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Unit mo40893invoke(DIDependencyBundle dIDependencyBundle, C10450g c10450g) {
            m12933a(dIDependencyBundle, c10450g);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: W3.c$b */
    /* JADX INFO: compiled from: CommonRespawnConfigurator.kt */
    @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lv3/e;", "Lv3/g;", "it", "Le7/E;", "a", "(Lv3/e;Lv3/g;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class b extends Lambda implements Function2<DIDependencyBundle, C10450g, Unit> {

        /* JADX INFO: renamed from: W3.c$b$a */
        /* JADX INFO: compiled from: CommonRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Ll4/c;", "a", "()Ll4/c;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10177a<InterfaceC9494c> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ CommonRespawnConfigurator f11672e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ DIDependencyBundle f11673i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(CommonRespawnConfigurator commonRespawnConfigurator, DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f11672e = commonRespawnConfigurator;
                this.f11673i = dIDependencyBundle;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final InterfaceC9494c invoke() {
                CommonRespawnConfigurator commonRespawnConfigurator = this.f11672e;
                return commonRespawnConfigurator.mo12890j(this.f11673i, commonRespawnConfigurator.getRequisite());
            }
        }

        public b() {
            super(2);
        }

        /* JADX INFO: renamed from: a */
        public final void m12944a(DIDependencyBundle inflate, C10450g it) {
            Intrinsics3.m34267g(inflate, "$this$inflate");
            Intrinsics3.m34267g(it, "it");
            inflate.m39281a(Reflection.m34216b(InterfaceC9494c.class), new a(CommonRespawnConfigurator.this, inflate));
        }

        @Override // p568kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Unit mo40893invoke(DIDependencyBundle dIDependencyBundle, C10450g c10450g) {
            m12944a(dIDependencyBundle, c10450g);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: W3.c$c */
    /* JADX INFO: compiled from: CommonRespawnConfigurator.kt */
    @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lv3/e;", "Lv3/g;", "it", "Le7/E;", "a", "(Lv3/e;Lv3/g;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class c extends Lambda implements Function2<DIDependencyBundle, C10450g, Unit> {

        /* JADX INFO: renamed from: W3.c$c$a */
        /* JADX INFO: compiled from: CommonRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Ln4/j;", "a", "()Ln4/j;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10177a<C9679j> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ CommonRespawnConfigurator f11675e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ DIDependencyBundle f11676i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(CommonRespawnConfigurator commonRespawnConfigurator, DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f11675e = commonRespawnConfigurator;
                this.f11676i = dIDependencyBundle;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final C9679j invoke() {
                CommonRespawnConfigurator commonRespawnConfigurator = this.f11675e;
                return commonRespawnConfigurator.mo12896q(this.f11676i, commonRespawnConfigurator.getRequisite());
            }
        }

        /* JADX INFO: renamed from: W3.c$c$b */
        /* JADX INFO: compiled from: CommonRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LF5/f;", "a", "()LF5/f;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements InterfaceC10177a<Localization> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f11677e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f11677e = dIDependencyBundle;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Localization invoke() {
                return new Localization((LocaleConnector) this.f11677e.m39282b(Reflection.m34216b(LocaleConnector.class), null));
            }
        }

        /* JADX INFO: renamed from: W3.c$c$c, reason: collision with other inner class name */
        /* JADX INFO: compiled from: CommonRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Ln4/h;", "a", "()Ln4/h;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class C11006c extends Lambda implements InterfaceC10177a<MigrationManager> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ CommonRespawnConfigurator f11678e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ DIDependencyBundle f11679i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C11006c(CommonRespawnConfigurator commonRespawnConfigurator, DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f11678e = commonRespawnConfigurator;
                this.f11679i = dIDependencyBundle;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final MigrationManager invoke() {
                CommonRespawnConfigurator commonRespawnConfigurator = this.f11678e;
                return commonRespawnConfigurator.mo12930p(this.f11679i, commonRespawnConfigurator.getRequisite());
            }
        }

        /* JADX INFO: renamed from: W3.c$c$d */
        /* JADX INFO: compiled from: CommonRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LQ3/b;", "a", "()LQ3/b;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class d extends Lambda implements InterfaceC10177a<HttpClientConfiguration> {

            /* JADX INFO: renamed from: e */
            public static final d f11680e = new d();

            public d() {
                super(0);
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final HttpClientConfiguration invoke() {
                return new HttpClientConfiguration(null, null, 3, null);
            }
        }

        /* JADX INFO: renamed from: W3.c$c$e */
        /* JADX INFO: compiled from: CommonRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LQ3/a;", "a", "()LQ3/a;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class e extends Lambda implements InterfaceC10177a<HttpClient> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f11681e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public e(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f11681e = dIDependencyBundle;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final HttpClient invoke() {
                return KitHttpClient.m34356a((HttpRequestExecutor) this.f11681e.m39282b(Reflection.m34216b(HttpRequestExecutor.class), null));
            }
        }

        /* JADX INFO: renamed from: W3.c$c$f */
        /* JADX INFO: compiled from: CommonRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Lo4/b;", "a", "()Lo4/b;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class f extends Lambda implements InterfaceC10177a<PreferencesAdapter> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ CommonRespawnConfigurator f11682e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ DIDependencyBundle f11683i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public f(CommonRespawnConfigurator commonRespawnConfigurator, DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f11682e = commonRespawnConfigurator;
                this.f11683i = dIDependencyBundle;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final PreferencesAdapter invoke() {
                CommonRespawnConfigurator commonRespawnConfigurator = this.f11682e;
                return commonRespawnConfigurator.mo12897r(this.f11683i, commonRespawnConfigurator.getRequisite());
            }
        }

        /* JADX INFO: renamed from: W3.c$c$g */
        /* JADX INFO: compiled from: CommonRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Lf4/a;", "a", "()Lf4/a;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class g extends Lambda implements InterfaceC10177a<StorageBootstrapper> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f11684e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public g(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f11684e = dIDependencyBundle;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final StorageBootstrapper invoke() {
                return new StorageBootstrapperImpl((MigrationManager) this.f11684e.m39282b(Reflection.m34216b(MigrationManager.class), null));
            }
        }

        /* JADX INFO: renamed from: W3.c$c$h */
        /* JADX INFO: compiled from: CommonRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Lq4/a;", "a", "()Lq4/a;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class h extends Lambda implements InterfaceC10177a<InterfaceC9980a> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ CommonRespawnConfigurator f11685e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ DIDependencyBundle f11686i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public h(CommonRespawnConfigurator commonRespawnConfigurator, DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f11685e = commonRespawnConfigurator;
                this.f11686i = dIDependencyBundle;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final InterfaceC9980a invoke() {
                CommonRespawnConfigurator commonRespawnConfigurator = this.f11685e;
                return commonRespawnConfigurator.mo12899t(this.f11686i, commonRespawnConfigurator.getRequisite());
            }
        }

        /* JADX INFO: renamed from: W3.c$c$i */
        /* JADX INFO: compiled from: CommonRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LG5/h;", "a", "()LG5/h;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class i extends Lambda implements InterfaceC10177a<PunycodeDomainEncoding> {

            /* JADX INFO: renamed from: e */
            public static final i f11687e = new i();

            public i() {
                super(0);
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final PunycodeDomainEncoding invoke() {
                return new PunycodeDomainEncoding();
            }
        }

        /* JADX INFO: renamed from: W3.c$c$j */
        /* JADX INFO: compiled from: CommonRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LG5/c;", "a", "()LG5/c;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class j extends Lambda implements InterfaceC10177a<DomainValidator> {

            /* JADX INFO: renamed from: e */
            public static final j f11688e = new j();

            public j() {
                super(0);
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final DomainValidator invoke() {
                return new C0663g();
            }
        }

        /* JADX INFO: renamed from: W3.c$c$k */
        /* JADX INFO: compiled from: CommonRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LJ3/t;", "a", "()LJ3/t;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class k extends Lambda implements InterfaceC10177a<EventsManager> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f11689e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public k(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f11689e = dIDependencyBundle;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final EventsManager invoke() {
                return new EventsManagerImpl((EventsPropertiesProvider) this.f11689e.m39282b(Reflection.m34216b(EventsPropertiesProvider.class), null), (EventsDataSource) this.f11689e.m39282b(Reflection.m34216b(EventsDataSource.class), null), (EventsSender) this.f11689e.m39282b(Reflection.m34216b(EventsSender.class), null), (Threading) this.f11689e.m39282b(Reflection.m34216b(Threading.class), null), null);
            }
        }

        /* JADX INFO: renamed from: W3.c$c$l */
        /* JADX INFO: compiled from: CommonRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LF5/d;", "a", "()LF5/d;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class l extends Lambda implements InterfaceC10177a<LocaleConnector> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ CommonRespawnConfigurator f11690e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public l(CommonRespawnConfigurator commonRespawnConfigurator) {
                super(0);
                this.f11690e = commonRespawnConfigurator;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final LocaleConnector invoke() {
                return this.f11690e.mo12893m();
            }
        }

        /* JADX INFO: renamed from: W3.c$c$m */
        /* JADX INFO: compiled from: CommonRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LJ3/s;", "a", "()LJ3/s;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class m extends Lambda implements InterfaceC10177a<EventsDataSource> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ CommonRespawnConfigurator f11691e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ DIDependencyBundle f11692i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public m(CommonRespawnConfigurator commonRespawnConfigurator, DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f11691e = commonRespawnConfigurator;
                this.f11692i = dIDependencyBundle;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final EventsDataSource invoke() {
                CommonRespawnConfigurator commonRespawnConfigurator = this.f11691e;
                return commonRespawnConfigurator.mo12927g(this.f11692i, commonRespawnConfigurator.getRequisite());
            }
        }

        /* JADX INFO: renamed from: W3.c$c$n */
        /* JADX INFO: compiled from: CommonRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LJ3/v;", "a", "()LJ3/v;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class n extends Lambda implements InterfaceC10177a<EventsPropertiesProvider> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ CommonRespawnConfigurator f11693e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ DIDependencyBundle f11694i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public n(CommonRespawnConfigurator commonRespawnConfigurator, DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f11693e = commonRespawnConfigurator;
                this.f11694i = dIDependencyBundle;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final EventsPropertiesProvider invoke() {
                CommonRespawnConfigurator commonRespawnConfigurator = this.f11693e;
                return commonRespawnConfigurator.mo12928h(this.f11694i, commonRespawnConfigurator.getRequisite());
            }
        }

        /* JADX INFO: renamed from: W3.c$c$o */
        /* JADX INFO: compiled from: CommonRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LJ3/x;", "a", "()LJ3/x;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class o extends Lambda implements InterfaceC10177a<EventsSender> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ CommonRespawnConfigurator f11695e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ DIDependencyBundle f11696i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public o(CommonRespawnConfigurator commonRespawnConfigurator, DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f11695e = commonRespawnConfigurator;
                this.f11696i = dIDependencyBundle;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final EventsSender invoke() {
                CommonRespawnConfigurator commonRespawnConfigurator = this.f11695e;
                return commonRespawnConfigurator.mo12929i(this.f11696i, commonRespawnConfigurator.getRequisite());
            }
        }

        /* JADX INFO: renamed from: W3.c$c$p */
        /* JADX INFO: compiled from: CommonRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Lm4/a;", "a", "()Lm4/a;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class p extends Lambda implements InterfaceC10177a<IpcLocker> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ CommonRespawnConfigurator f11697e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ DIDependencyBundle f11698i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public p(CommonRespawnConfigurator commonRespawnConfigurator, DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f11697e = commonRespawnConfigurator;
                this.f11698i = dIDependencyBundle;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final IpcLocker invoke() {
                CommonRespawnConfigurator commonRespawnConfigurator = this.f11697e;
                return commonRespawnConfigurator.mo12892l(this.f11698i, commonRespawnConfigurator.getRequisite());
            }
        }

        /* JADX INFO: renamed from: W3.c$c$q */
        /* JADX INFO: compiled from: CommonRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Ln4/g;", "a", "()Ln4/g;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class q extends Lambda implements InterfaceC10177a<InterfaceC9676g> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ CommonRespawnConfigurator f11699e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ DIDependencyBundle f11700i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public q(CommonRespawnConfigurator commonRespawnConfigurator, DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f11699e = commonRespawnConfigurator;
                this.f11700i = dIDependencyBundle;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final InterfaceC9676g invoke() {
                CommonRespawnConfigurator commonRespawnConfigurator = this.f11699e;
                return commonRespawnConfigurator.mo12895o(this.f11700i, commonRespawnConfigurator.getRequisite());
            }
        }

        public c() {
            super(2);
        }

        /* JADX INFO: renamed from: a */
        public final void m12946a(DIDependencyBundle inflate, C10450g it) {
            Intrinsics3.m34267g(inflate, "$this$inflate");
            Intrinsics3.m34267g(it, "it");
            inflate.m39281a(Reflection.m34216b(PunycodeDomainEncoding.class), i.f11687e);
            inflate.m39281a(Reflection.m34216b(DomainValidator.class), j.f11688e);
            inflate.m39281a(Reflection.m34216b(EventsManager.class), new k(inflate));
            inflate.m39281a(Reflection.m34216b(LocaleConnector.class), new l(CommonRespawnConfigurator.this));
            inflate.m39281a(Reflection.m34216b(EventsDataSource.class), new m(CommonRespawnConfigurator.this, inflate));
            inflate.m39281a(Reflection.m34216b(EventsPropertiesProvider.class), new n(CommonRespawnConfigurator.this, inflate));
            inflate.m39281a(Reflection.m34216b(EventsSender.class), new o(CommonRespawnConfigurator.this, inflate));
            inflate.m39281a(Reflection.m34216b(IpcLocker.class), new p(CommonRespawnConfigurator.this, inflate));
            inflate.m39281a(Reflection.m34216b(InterfaceC9676g.class), new q(CommonRespawnConfigurator.this, inflate));
            inflate.m39281a(Reflection.m34216b(C9679j.class), new a(CommonRespawnConfigurator.this, inflate));
            inflate.m39281a(Reflection.m34216b(Localization.class), new b(inflate));
            inflate.m39281a(Reflection.m34216b(MigrationManager.class), new C11006c(CommonRespawnConfigurator.this, inflate));
            inflate.m39281a(Reflection.m34216b(HttpClientConfiguration.class), d.f11680e);
            inflate.m39281a(Reflection.m34216b(HttpClient.class), new e(inflate));
            inflate.m39281a(Reflection.m34216b(PreferencesAdapter.class), new f(CommonRespawnConfigurator.this, inflate));
            inflate.m39281a(Reflection.m34216b(StorageBootstrapper.class), new g(inflate));
            inflate.m39281a(Reflection.m34216b(InterfaceC9980a.class), new h(CommonRespawnConfigurator.this, inflate));
        }

        @Override // p568kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Unit mo40893invoke(DIDependencyBundle dIDependencyBundle, C10450g c10450g) {
            m12946a(dIDependencyBundle, c10450g);
            return Unit.f31232a;
        }
    }

    public CommonRespawnConfigurator(String name, C10450g requisite, Threading threading) {
        Intrinsics3.m34267g(name, "name");
        Intrinsics3.m34267g(requisite, "requisite");
        Intrinsics3.m34267g(threading, "threading");
        this.name = name;
        this.requisite = requisite;
        this.threading = threading;
        KitLogging.m34358a();
        this._bootScopeName = "boot";
    }

    @Override // p224W3.RespawnConfigurator
    /* JADX INFO: renamed from: b */
    public void mo12887b() {
        DI di = DI.f41138a;
        DI.m39271h(di, getRequisite(), null, true, new a(), 2, null);
        if (di.m39276f(Reflection.m34216b(Threading.class), null) != this.threading) {
            throw new IllegalStateException("Boot DI has a different Threading instance: keep one Threading through respawn".toString());
        }
        di.m39277g(getRequisite(), this._bootScopeName, true, new b());
    }

    @Override // p224W3.RespawnConfigurator
    /* JADX INFO: renamed from: c */
    public void mo12926c() {
        mo12900w();
        ((LoggerConfigurator) DI.f41138a.m39276f(Reflection.m34216b(LoggerConfigurator.class), null)).m1207a();
    }

    @Override // p224W3.RespawnConfigurator
    /* JADX INFO: renamed from: d */
    public void mo12888d() {
        DI.m39271h(DI.f41138a, getRequisite(), null, true, new c(), 2, null);
    }

    /* JADX INFO: renamed from: g */
    public abstract EventsDataSource mo12927g(DIDependencyBundle bundle, C10450g requisite);

    @Override // p224W3.RespawnConfigurator
    public String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: h */
    public abstract EventsPropertiesProvider mo12928h(DIDependencyBundle bundle, C10450g requisite);

    /* JADX INFO: renamed from: i */
    public abstract EventsSender mo12929i(DIDependencyBundle bundle, C10450g requisite);

    /* JADX INFO: renamed from: j */
    public abstract InterfaceC9494c mo12890j(DIDependencyBundle bundle, C10450g requisite);

    /* JADX INFO: renamed from: k */
    public abstract InternalLoggerFactory mo12891k();

    /* JADX INFO: renamed from: l */
    public abstract IpcLocker mo12892l(DIDependencyBundle bundle, C10450g requisite);

    /* JADX INFO: renamed from: m */
    public abstract LocaleConnector mo12893m();

    /* JADX INFO: renamed from: n */
    public abstract InterfaceC9929a mo12894n(DIDependencyBundle bundle, C10450g requisite);

    /* JADX INFO: renamed from: o */
    public abstract InterfaceC9676g mo12895o(DIDependencyBundle bundle, C10450g requisite);

    /* JADX INFO: renamed from: p */
    public abstract MigrationManager mo12930p(DIDependencyBundle bundle, C10450g requisite);

    /* JADX INFO: renamed from: q */
    public abstract C9679j mo12896q(DIDependencyBundle bundle, C10450g requisite);

    /* JADX INFO: renamed from: r */
    public abstract PreferencesAdapter mo12897r(DIDependencyBundle bundle, C10450g requisite);

    /* JADX INFO: renamed from: s */
    public abstract ProcessFileSystemAdapter mo12898s(DIDependencyBundle bundle, C10450g requisite);

    /* JADX INFO: renamed from: t */
    public abstract InterfaceC9980a mo12899t(DIDependencyBundle bundle, C10450g requisite);

    /* JADX INFO: renamed from: u, reason: from getter */
    public C10450g getRequisite() {
        return this.requisite;
    }

    /* JADX INFO: renamed from: v, reason: from getter */
    public final String get_bootScopeName() {
        return this._bootScopeName;
    }

    /* JADX INFO: renamed from: w */
    public abstract void mo12900w();

    @Override // p224W3.RespawnConfigurator
    /* JADX INFO: renamed from: a */
    public void mo12925a() {
    }

    @Override // p224W3.RespawnConfigurator
    /* JADX INFO: renamed from: e */
    public void mo12889e() {
    }
}
