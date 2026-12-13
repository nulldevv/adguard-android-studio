package p228Z2;

import ch.qos.logback.core.joran.action.Action;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import p014B4.LocaleConnector;
import p014B4.Localization;
import p016B6.InterfaceC0107a;
import p023C4.C0175g;
import p023C4.DomainValidator;
import p023C4.PunycodeDomainEncoding;
import p111M2.EventsDataSource;
import p111M2.EventsManager;
import p111M2.EventsManagerImpl;
import p111M2.EventsPropertiesProvider;
import p111M2.EventsSender;
import p174T2.HttpClient;
import p174T2.HttpClientConfiguration;
import p174T2.HttpRequestExecutor;
import p323h3.SystemCallConfiguration;
import p333i3.StorageBootstrapper;
import p333i3.StorageBootstrapperImpl;
import p376m6.Unit;
import p393o3.InterfaceC6790a;
import p402p2.Bus;
import p402p2.BusImpl;
import p402p2.Threading;
import p403p3.IpcLocker;
import p413q3.C6949j;
import p413q3.InterfaceC6946g;
import p413q3.MigrationManager;
import p423r3.PreferencesAdapter;
import p433s3.InterfaceC7058a;
import p433s3.ProcessFileSystemAdapter;
import p443t3.InterfaceC7168a;
import p444t4.C7191u;
import p444t4.Threader;
import p492y2.C7566g;
import p492y2.DI;
import p492y2.DIDependencyBundle;
import p509F2.InternalLoggerFactory;
import p509F2.LoggerConfigurator;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function2;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;
import p522kotlin.jvm.internal.Reflection;
import p523o2.KitHttpClient;
import p523o2.KitLogging;

/* JADX INFO: renamed from: Z2.c, reason: use source file name */
/* JADX INFO: compiled from: CommonRespawnConfigurator.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000\u009a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\b&\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\fJ\u000f\u0010\u000e\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000e\u0010\fJ\u000f\u0010\u000f\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000f\u0010\fJ\u000f\u0010\u0010\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0010\u0010\fJ\u001f\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u0004H$¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u0004H$¢\u0006\u0004\b\u0017\u0010\u0018J\u001f\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u0004H$¢\u0006\u0004\b\u001a\u0010\u001bJ\u001f\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u0004H$¢\u0006\u0004\b\u001d\u0010\u001eJ\u001f\u0010 \u001a\u00020\u001f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u0004H$¢\u0006\u0004\b \u0010!J\u001f\u0010#\u001a\u00020\"2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u0004H$¢\u0006\u0004\b#\u0010$J\u001f\u0010&\u001a\u00020%2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u0004H$¢\u0006\u0004\b&\u0010'J\u000f\u0010)\u001a\u00020(H$¢\u0006\u0004\b)\u0010*J\u001f\u0010,\u001a\u00020+2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u0004H$¢\u0006\u0004\b,\u0010-J\u001f\u0010/\u001a\u00020.2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u0004H$¢\u0006\u0004\b/\u00100J\u000f\u00102\u001a\u000201H$¢\u0006\u0004\b2\u00103J\u000f\u00104\u001a\u00020\nH$¢\u0006\u0004\b4\u0010\fJ\u001f\u00106\u001a\u0002052\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u0004H$¢\u0006\u0004\b6\u00107J\u001f\u00109\u001a\u0002082\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u0004H$¢\u0006\u0004\b9\u0010:J\u001f\u0010<\u001a\u00020;2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u0004H$¢\u0006\u0004\b<\u0010=R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0010\u0010>\u001a\u0004\b?\u0010@R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000b\u0010A\u001a\u0004\bB\u0010CR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010DR\u001a\u0010F\u001a\u00020\u00028\u0004X\u0084D¢\u0006\f\n\u0004\b\u000e\u0010>\u001a\u0004\bE\u0010@¨\u0006G"}, m19802d2 = {"LZ2/c;", "LZ2/e;", "", Action.NAME_ATTRIBUTE, "Ly2/g;", "requisite", "Lp2/M;", "threading", "<init>", "(Ljava/lang/String;Ly2/g;Lp2/M;)V", "Lm6/E;", "b", "()V", "c", DateTokenConverter.CONVERTER_KEY, "e", "a", "Ly2/e;", "bundle", "Lo3/a;", "j", "(Ly2/e;Ly2/g;)Lo3/a;", "Ls3/d;", "s", "(Ly2/e;Ly2/g;)Ls3/d;", "Lt3/a;", "t", "(Ly2/e;Ly2/g;)Lt3/a;", "Ls3/a;", "n", "(Ly2/e;Ly2/g;)Ls3/a;", "Lq3/g;", "o", "(Ly2/e;Ly2/g;)Lq3/g;", "Lq3/j;", "q", "(Ly2/e;Ly2/g;)Lq3/j;", "Lr3/b;", "r", "(Ly2/e;Ly2/g;)Lr3/b;", "LB4/d;", "m", "()LB4/d;", "Lq3/h;", "p", "(Ly2/e;Ly2/g;)Lq3/h;", "Lp3/a;", "l", "(Ly2/e;Ly2/g;)Lp3/a;", "LF2/f;", "k", "()LF2/f;", "w", "LM2/r;", "g", "(Ly2/e;Ly2/g;)LM2/r;", "LM2/u;", "h", "(Ly2/e;Ly2/g;)LM2/u;", "LM2/w;", IntegerTokenConverter.CONVERTER_KEY, "(Ly2/e;Ly2/g;)LM2/w;", "Ljava/lang/String;", "getName", "()Ljava/lang/String;", "Ly2/g;", "u", "()Ly2/g;", "Lp2/M;", "v", "_bootScopeName", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public abstract class CommonRespawnConfigurator implements RespawnConfigurator {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final String name;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final C7566g requisite;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final Threading threading;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final String _bootScopeName;

    /* JADX INFO: renamed from: Z2.c$a */
    /* JADX INFO: compiled from: CommonRespawnConfigurator.kt */
    @Metadata(m19801d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m19802d2 = {"Ly2/e;", "Ly2/g;", "it", "Lm6/E;", "a", "(Ly2/e;Ly2/g;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class a extends Lambda implements Function2<DIDependencyBundle, C7566g, Unit> {

        /* JADX INFO: renamed from: Z2.c$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: CommonRespawnConfigurator.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lh3/f;", "a", "()Lh3/f;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class C7735a extends Lambda implements InterfaceC0107a<SystemCallConfiguration> {

            /* JADX INFO: renamed from: e */
            public static final C7735a f6738e = new C7735a();

            public C7735a() {
                super(0);
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final SystemCallConfiguration invoke() {
                return new SystemCallConfiguration();
            }
        }

        /* JADX INFO: renamed from: Z2.c$a$b */
        /* JADX INFO: compiled from: CommonRespawnConfigurator.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lt4/t;", "a", "()Lt4/t;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class b extends Lambda implements InterfaceC0107a<Threader> {

            /* JADX INFO: renamed from: e */
            public static final b f6739e = new b();

            public b() {
                super(0);
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Threader invoke() {
                return new C7191u().m24762a();
            }
        }

        /* JADX INFO: renamed from: Z2.c$a$c */
        /* JADX INFO: compiled from: CommonRespawnConfigurator.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lp2/M;", "a", "()Lp2/M;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class c extends Lambda implements InterfaceC0107a<Threading> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ CommonRespawnConfigurator f6740e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(CommonRespawnConfigurator commonRespawnConfigurator) {
                super(0);
                this.f6740e = commonRespawnConfigurator;
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Threading invoke() {
                return this.f6740e.threading;
            }
        }

        /* JADX INFO: renamed from: Z2.c$a$d */
        /* JADX INFO: compiled from: CommonRespawnConfigurator.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"LZ2/d;", "a", "()LZ2/d;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class d extends Lambda implements InterfaceC0107a<HibernateManager> {

            /* JADX INFO: renamed from: e */
            public static final d f6741e = new d();

            public d() {
                super(0);
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final HibernateManager invoke() {
                return new HibernateManager();
            }
        }

        /* JADX INFO: renamed from: Z2.c$a$e */
        /* JADX INFO: compiled from: CommonRespawnConfigurator.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"LZ2/g;", "a", "()LZ2/g;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class e extends Lambda implements InterfaceC0107a<TerminationManager> {

            /* JADX INFO: renamed from: e */
            public static final e f6742e = new e();

            public e() {
                super(0);
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final TerminationManager invoke() {
                return new TerminationManager();
            }
        }

        /* JADX INFO: renamed from: Z2.c$a$f */
        /* JADX INFO: compiled from: CommonRespawnConfigurator.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Ls3/a;", "a", "()Ls3/a;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class f extends Lambda implements InterfaceC0107a<InterfaceC7058a> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ CommonRespawnConfigurator f6743e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ DIDependencyBundle f6744i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public f(CommonRespawnConfigurator commonRespawnConfigurator, DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f6743e = commonRespawnConfigurator;
                this.f6744i = dIDependencyBundle;
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final InterfaceC7058a invoke() {
                CommonRespawnConfigurator commonRespawnConfigurator = this.f6743e;
                return commonRespawnConfigurator.mo8358n(this.f6744i, commonRespawnConfigurator.getRequisite());
            }
        }

        /* JADX INFO: renamed from: Z2.c$a$g */
        /* JADX INFO: compiled from: CommonRespawnConfigurator.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lp2/e;", "a", "()Lp2/e;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class g extends Lambda implements InterfaceC0107a<Bus> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f6745e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public g(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f6745e = dIDependencyBundle;
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Bus invoke() {
                return new BusImpl((Threading) this.f6745e.m26168b(Reflection.m19809b(Threading.class), null));
            }
        }

        /* JADX INFO: renamed from: Z2.c$a$h */
        /* JADX INFO: compiled from: CommonRespawnConfigurator.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"LF2/o;", "a", "()LF2/o;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class h extends Lambda implements InterfaceC0107a<LoggerConfigurator> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f6746e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ CommonRespawnConfigurator f6747i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public h(DIDependencyBundle dIDependencyBundle, CommonRespawnConfigurator commonRespawnConfigurator) {
                super(0);
                this.f6746e = dIDependencyBundle;
                this.f6747i = commonRespawnConfigurator;
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final LoggerConfigurator invoke() {
                return new LoggerConfigurator((InterfaceC7058a) this.f6746e.m26168b(Reflection.m19809b(InterfaceC7058a.class), null), this.f6747i.mo8355k());
            }
        }

        /* JADX INFO: renamed from: Z2.c$a$i */
        /* JADX INFO: compiled from: CommonRespawnConfigurator.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Ly2/g;", "a", "()Ly2/g;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class i extends Lambda implements InterfaceC0107a<C7566g> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ CommonRespawnConfigurator f6748e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public i(CommonRespawnConfigurator commonRespawnConfigurator) {
                super(0);
                this.f6748e = commonRespawnConfigurator;
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final C7566g invoke() {
                return this.f6748e.getRequisite();
            }
        }

        /* JADX INFO: renamed from: Z2.c$a$j */
        /* JADX INFO: compiled from: CommonRespawnConfigurator.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Ls3/d;", "a", "()Ls3/d;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class j extends Lambda implements InterfaceC0107a<ProcessFileSystemAdapter> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ CommonRespawnConfigurator f6749e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ DIDependencyBundle f6750i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public j(CommonRespawnConfigurator commonRespawnConfigurator, DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f6749e = commonRespawnConfigurator;
                this.f6750i = dIDependencyBundle;
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final ProcessFileSystemAdapter invoke() {
                CommonRespawnConfigurator commonRespawnConfigurator = this.f6749e;
                return commonRespawnConfigurator.mo8362s(this.f6750i, commonRespawnConfigurator.getRequisite());
            }
        }

        public a() {
            super(2);
        }

        /* JADX INFO: renamed from: a */
        public final void m8397a(DIDependencyBundle inflate, C7566g it) {
            Intrinsics.m19859f(inflate, "$this$inflate");
            Intrinsics.m19859f(it, "it");
            inflate.m26167a(Reflection.m19809b(Threader.class), b.f6739e);
            inflate.m26167a(Reflection.m19809b(Threading.class), new c(CommonRespawnConfigurator.this));
            inflate.m26167a(Reflection.m19809b(HibernateManager.class), d.f6741e);
            inflate.m26167a(Reflection.m19809b(TerminationManager.class), e.f6742e);
            inflate.m26167a(Reflection.m19809b(InterfaceC7058a.class), new f(CommonRespawnConfigurator.this, inflate));
            inflate.m26167a(Reflection.m19809b(Bus.class), new g(inflate));
            inflate.m26167a(Reflection.m19809b(LoggerConfigurator.class), new h(inflate, CommonRespawnConfigurator.this));
            inflate.m26167a(Reflection.m19809b(C7566g.class), new i(CommonRespawnConfigurator.this));
            inflate.m26167a(Reflection.m19809b(ProcessFileSystemAdapter.class), new j(CommonRespawnConfigurator.this, inflate));
            inflate.m26167a(Reflection.m19809b(SystemCallConfiguration.class), C7735a.f6738e);
        }

        @Override // p522kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Unit mo26418invoke(DIDependencyBundle dIDependencyBundle, C7566g c7566g) {
            m8397a(dIDependencyBundle, c7566g);
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: Z2.c$b */
    /* JADX INFO: compiled from: CommonRespawnConfigurator.kt */
    @Metadata(m19801d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m19802d2 = {"Ly2/e;", "Ly2/g;", "it", "Lm6/E;", "a", "(Ly2/e;Ly2/g;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class b extends Lambda implements Function2<DIDependencyBundle, C7566g, Unit> {

        /* JADX INFO: renamed from: Z2.c$b$a */
        /* JADX INFO: compiled from: CommonRespawnConfigurator.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lo3/a;", "a", "()Lo3/a;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC0107a<InterfaceC6790a> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ CommonRespawnConfigurator f6752e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ DIDependencyBundle f6753i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(CommonRespawnConfigurator commonRespawnConfigurator, DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f6752e = commonRespawnConfigurator;
                this.f6753i = dIDependencyBundle;
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final InterfaceC6790a invoke() {
                CommonRespawnConfigurator commonRespawnConfigurator = this.f6752e;
                return commonRespawnConfigurator.mo8354j(this.f6753i, commonRespawnConfigurator.getRequisite());
            }
        }

        public b() {
            super(2);
        }

        /* JADX INFO: renamed from: a */
        public final void m8408a(DIDependencyBundle inflate, C7566g it) {
            Intrinsics.m19859f(inflate, "$this$inflate");
            Intrinsics.m19859f(it, "it");
            inflate.m26167a(Reflection.m19809b(InterfaceC6790a.class), new a(CommonRespawnConfigurator.this, inflate));
        }

        @Override // p522kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Unit mo26418invoke(DIDependencyBundle dIDependencyBundle, C7566g c7566g) {
            m8408a(dIDependencyBundle, c7566g);
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: Z2.c$c */
    /* JADX INFO: compiled from: CommonRespawnConfigurator.kt */
    @Metadata(m19801d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m19802d2 = {"Ly2/e;", "Ly2/g;", "it", "Lm6/E;", "a", "(Ly2/e;Ly2/g;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class c extends Lambda implements Function2<DIDependencyBundle, C7566g, Unit> {

        /* JADX INFO: renamed from: Z2.c$c$a */
        /* JADX INFO: compiled from: CommonRespawnConfigurator.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lq3/j;", "a", "()Lq3/j;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC0107a<C6949j> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ CommonRespawnConfigurator f6755e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ DIDependencyBundle f6756i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(CommonRespawnConfigurator commonRespawnConfigurator, DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f6755e = commonRespawnConfigurator;
                this.f6756i = dIDependencyBundle;
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final C6949j invoke() {
                CommonRespawnConfigurator commonRespawnConfigurator = this.f6755e;
                return commonRespawnConfigurator.mo8360q(this.f6756i, commonRespawnConfigurator.getRequisite());
            }
        }

        /* JADX INFO: renamed from: Z2.c$c$b */
        /* JADX INFO: compiled from: CommonRespawnConfigurator.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"LB4/f;", "a", "()LB4/f;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class b extends Lambda implements InterfaceC0107a<Localization> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f6757e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f6757e = dIDependencyBundle;
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Localization invoke() {
                return new Localization((LocaleConnector) this.f6757e.m26168b(Reflection.m19809b(LocaleConnector.class), null));
            }
        }

        /* JADX INFO: renamed from: Z2.c$c$c, reason: collision with other inner class name */
        /* JADX INFO: compiled from: CommonRespawnConfigurator.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lq3/h;", "a", "()Lq3/h;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class C7736c extends Lambda implements InterfaceC0107a<MigrationManager> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ CommonRespawnConfigurator f6758e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ DIDependencyBundle f6759i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C7736c(CommonRespawnConfigurator commonRespawnConfigurator, DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f6758e = commonRespawnConfigurator;
                this.f6759i = dIDependencyBundle;
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final MigrationManager invoke() {
                CommonRespawnConfigurator commonRespawnConfigurator = this.f6758e;
                return commonRespawnConfigurator.mo8394p(this.f6759i, commonRespawnConfigurator.getRequisite());
            }
        }

        /* JADX INFO: renamed from: Z2.c$c$d */
        /* JADX INFO: compiled from: CommonRespawnConfigurator.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"LT2/b;", "a", "()LT2/b;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class d extends Lambda implements InterfaceC0107a<HttpClientConfiguration> {

            /* JADX INFO: renamed from: e */
            public static final d f6760e = new d();

            public d() {
                super(0);
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final HttpClientConfiguration invoke() {
                return new HttpClientConfiguration(null, null, 3, null);
            }
        }

        /* JADX INFO: renamed from: Z2.c$c$e */
        /* JADX INFO: compiled from: CommonRespawnConfigurator.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"LT2/a;", "a", "()LT2/a;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class e extends Lambda implements InterfaceC0107a<HttpClient> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f6761e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public e(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f6761e = dIDependencyBundle;
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final HttpClient invoke() {
                return KitHttpClient.m22535a((HttpRequestExecutor) this.f6761e.m26168b(Reflection.m19809b(HttpRequestExecutor.class), null));
            }
        }

        /* JADX INFO: renamed from: Z2.c$c$f */
        /* JADX INFO: compiled from: CommonRespawnConfigurator.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lr3/b;", "a", "()Lr3/b;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class f extends Lambda implements InterfaceC0107a<PreferencesAdapter> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ CommonRespawnConfigurator f6762e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ DIDependencyBundle f6763i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public f(CommonRespawnConfigurator commonRespawnConfigurator, DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f6762e = commonRespawnConfigurator;
                this.f6763i = dIDependencyBundle;
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final PreferencesAdapter invoke() {
                CommonRespawnConfigurator commonRespawnConfigurator = this.f6762e;
                return commonRespawnConfigurator.mo8361r(this.f6763i, commonRespawnConfigurator.getRequisite());
            }
        }

        /* JADX INFO: renamed from: Z2.c$c$g */
        /* JADX INFO: compiled from: CommonRespawnConfigurator.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Li3/a;", "a", "()Li3/a;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class g extends Lambda implements InterfaceC0107a<StorageBootstrapper> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f6764e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public g(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f6764e = dIDependencyBundle;
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final StorageBootstrapper invoke() {
                return new StorageBootstrapperImpl((MigrationManager) this.f6764e.m26168b(Reflection.m19809b(MigrationManager.class), null));
            }
        }

        /* JADX INFO: renamed from: Z2.c$c$h */
        /* JADX INFO: compiled from: CommonRespawnConfigurator.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lt3/a;", "a", "()Lt3/a;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class h extends Lambda implements InterfaceC0107a<InterfaceC7168a> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ CommonRespawnConfigurator f6765e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ DIDependencyBundle f6766i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public h(CommonRespawnConfigurator commonRespawnConfigurator, DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f6765e = commonRespawnConfigurator;
                this.f6766i = dIDependencyBundle;
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final InterfaceC7168a invoke() {
                CommonRespawnConfigurator commonRespawnConfigurator = this.f6765e;
                return commonRespawnConfigurator.mo8363t(this.f6766i, commonRespawnConfigurator.getRequisite());
            }
        }

        /* JADX INFO: renamed from: Z2.c$c$i */
        /* JADX INFO: compiled from: CommonRespawnConfigurator.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"LC4/h;", "a", "()LC4/h;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class i extends Lambda implements InterfaceC0107a<PunycodeDomainEncoding> {

            /* JADX INFO: renamed from: e */
            public static final i f6767e = new i();

            public i() {
                super(0);
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final PunycodeDomainEncoding invoke() {
                return new PunycodeDomainEncoding();
            }
        }

        /* JADX INFO: renamed from: Z2.c$c$j */
        /* JADX INFO: compiled from: CommonRespawnConfigurator.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"LC4/c;", "a", "()LC4/c;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class j extends Lambda implements InterfaceC0107a<DomainValidator> {

            /* JADX INFO: renamed from: e */
            public static final j f6768e = new j();

            public j() {
                super(0);
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final DomainValidator invoke() {
                return new C0175g();
            }
        }

        /* JADX INFO: renamed from: Z2.c$c$k */
        /* JADX INFO: compiled from: CommonRespawnConfigurator.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"LM2/s;", "a", "()LM2/s;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class k extends Lambda implements InterfaceC0107a<EventsManager> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f6769e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public k(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f6769e = dIDependencyBundle;
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final EventsManager invoke() {
                return new EventsManagerImpl((EventsPropertiesProvider) this.f6769e.m26168b(Reflection.m19809b(EventsPropertiesProvider.class), null), (EventsDataSource) this.f6769e.m26168b(Reflection.m19809b(EventsDataSource.class), null), (EventsSender) this.f6769e.m26168b(Reflection.m19809b(EventsSender.class), null), (Threading) this.f6769e.m26168b(Reflection.m19809b(Threading.class), null), null);
            }
        }

        /* JADX INFO: renamed from: Z2.c$c$l */
        /* JADX INFO: compiled from: CommonRespawnConfigurator.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"LB4/d;", "a", "()LB4/d;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class l extends Lambda implements InterfaceC0107a<LocaleConnector> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ CommonRespawnConfigurator f6770e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public l(CommonRespawnConfigurator commonRespawnConfigurator) {
                super(0);
                this.f6770e = commonRespawnConfigurator;
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final LocaleConnector invoke() {
                return this.f6770e.mo8357m();
            }
        }

        /* JADX INFO: renamed from: Z2.c$c$m */
        /* JADX INFO: compiled from: CommonRespawnConfigurator.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"LM2/r;", "a", "()LM2/r;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class m extends Lambda implements InterfaceC0107a<EventsDataSource> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ CommonRespawnConfigurator f6771e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ DIDependencyBundle f6772i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public m(CommonRespawnConfigurator commonRespawnConfigurator, DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f6771e = commonRespawnConfigurator;
                this.f6772i = dIDependencyBundle;
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final EventsDataSource invoke() {
                CommonRespawnConfigurator commonRespawnConfigurator = this.f6771e;
                return commonRespawnConfigurator.mo8391g(this.f6772i, commonRespawnConfigurator.getRequisite());
            }
        }

        /* JADX INFO: renamed from: Z2.c$c$n */
        /* JADX INFO: compiled from: CommonRespawnConfigurator.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"LM2/u;", "a", "()LM2/u;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class n extends Lambda implements InterfaceC0107a<EventsPropertiesProvider> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ CommonRespawnConfigurator f6773e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ DIDependencyBundle f6774i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public n(CommonRespawnConfigurator commonRespawnConfigurator, DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f6773e = commonRespawnConfigurator;
                this.f6774i = dIDependencyBundle;
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final EventsPropertiesProvider invoke() {
                CommonRespawnConfigurator commonRespawnConfigurator = this.f6773e;
                return commonRespawnConfigurator.mo8392h(this.f6774i, commonRespawnConfigurator.getRequisite());
            }
        }

        /* JADX INFO: renamed from: Z2.c$c$o */
        /* JADX INFO: compiled from: CommonRespawnConfigurator.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"LM2/w;", "a", "()LM2/w;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class o extends Lambda implements InterfaceC0107a<EventsSender> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ CommonRespawnConfigurator f6775e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ DIDependencyBundle f6776i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public o(CommonRespawnConfigurator commonRespawnConfigurator, DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f6775e = commonRespawnConfigurator;
                this.f6776i = dIDependencyBundle;
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final EventsSender invoke() {
                CommonRespawnConfigurator commonRespawnConfigurator = this.f6775e;
                return commonRespawnConfigurator.mo8393i(this.f6776i, commonRespawnConfigurator.getRequisite());
            }
        }

        /* JADX INFO: renamed from: Z2.c$c$p */
        /* JADX INFO: compiled from: CommonRespawnConfigurator.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lp3/a;", "a", "()Lp3/a;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class p extends Lambda implements InterfaceC0107a<IpcLocker> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ CommonRespawnConfigurator f6777e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ DIDependencyBundle f6778i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public p(CommonRespawnConfigurator commonRespawnConfigurator, DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f6777e = commonRespawnConfigurator;
                this.f6778i = dIDependencyBundle;
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final IpcLocker invoke() {
                CommonRespawnConfigurator commonRespawnConfigurator = this.f6777e;
                return commonRespawnConfigurator.mo8356l(this.f6778i, commonRespawnConfigurator.getRequisite());
            }
        }

        /* JADX INFO: renamed from: Z2.c$c$q */
        /* JADX INFO: compiled from: CommonRespawnConfigurator.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lq3/g;", "a", "()Lq3/g;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class q extends Lambda implements InterfaceC0107a<InterfaceC6946g> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ CommonRespawnConfigurator f6779e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ DIDependencyBundle f6780i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public q(CommonRespawnConfigurator commonRespawnConfigurator, DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f6779e = commonRespawnConfigurator;
                this.f6780i = dIDependencyBundle;
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final InterfaceC6946g invoke() {
                CommonRespawnConfigurator commonRespawnConfigurator = this.f6779e;
                return commonRespawnConfigurator.mo8359o(this.f6780i, commonRespawnConfigurator.getRequisite());
            }
        }

        public c() {
            super(2);
        }

        /* JADX INFO: renamed from: a */
        public final void m8410a(DIDependencyBundle inflate, C7566g it) {
            Intrinsics.m19859f(inflate, "$this$inflate");
            Intrinsics.m19859f(it, "it");
            inflate.m26167a(Reflection.m19809b(PunycodeDomainEncoding.class), i.f6767e);
            inflate.m26167a(Reflection.m19809b(DomainValidator.class), j.f6768e);
            inflate.m26167a(Reflection.m19809b(EventsManager.class), new k(inflate));
            inflate.m26167a(Reflection.m19809b(LocaleConnector.class), new l(CommonRespawnConfigurator.this));
            inflate.m26167a(Reflection.m19809b(EventsDataSource.class), new m(CommonRespawnConfigurator.this, inflate));
            inflate.m26167a(Reflection.m19809b(EventsPropertiesProvider.class), new n(CommonRespawnConfigurator.this, inflate));
            inflate.m26167a(Reflection.m19809b(EventsSender.class), new o(CommonRespawnConfigurator.this, inflate));
            inflate.m26167a(Reflection.m19809b(IpcLocker.class), new p(CommonRespawnConfigurator.this, inflate));
            inflate.m26167a(Reflection.m19809b(InterfaceC6946g.class), new q(CommonRespawnConfigurator.this, inflate));
            inflate.m26167a(Reflection.m19809b(C6949j.class), new a(CommonRespawnConfigurator.this, inflate));
            inflate.m26167a(Reflection.m19809b(Localization.class), new b(inflate));
            inflate.m26167a(Reflection.m19809b(MigrationManager.class), new C7736c(CommonRespawnConfigurator.this, inflate));
            inflate.m26167a(Reflection.m19809b(HttpClientConfiguration.class), d.f6760e);
            inflate.m26167a(Reflection.m19809b(HttpClient.class), new e(inflate));
            inflate.m26167a(Reflection.m19809b(PreferencesAdapter.class), new f(CommonRespawnConfigurator.this, inflate));
            inflate.m26167a(Reflection.m19809b(StorageBootstrapper.class), new g(inflate));
            inflate.m26167a(Reflection.m19809b(InterfaceC7168a.class), new h(CommonRespawnConfigurator.this, inflate));
        }

        @Override // p522kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Unit mo26418invoke(DIDependencyBundle dIDependencyBundle, C7566g c7566g) {
            m8410a(dIDependencyBundle, c7566g);
            return Unit.f18551a;
        }
    }

    public CommonRespawnConfigurator(String name, C7566g requisite, Threading threading) {
        Intrinsics.m19859f(name, "name");
        Intrinsics.m19859f(requisite, "requisite");
        Intrinsics.m19859f(threading, "threading");
        this.name = name;
        this.requisite = requisite;
        this.threading = threading;
        KitLogging.m22537a();
        this._bootScopeName = "boot";
    }

    @Override // p228Z2.RespawnConfigurator
    /* JADX INFO: renamed from: b */
    public void mo8351b() {
        DI di = DI.f21784a;
        DI.m26158h(di, getRequisite(), null, true, new a(), 2, null);
        if (di.m26163f(Reflection.m19809b(Threading.class), null) != this.threading) {
            throw new IllegalStateException("Boot DI has a different Threading instance: keep one Threading through respawn".toString());
        }
        di.m26164g(getRequisite(), this._bootScopeName, true, new b());
    }

    @Override // p228Z2.RespawnConfigurator
    /* JADX INFO: renamed from: c */
    public void mo8390c() {
        mo8364w();
        ((LoggerConfigurator) DI.f21784a.m26163f(Reflection.m19809b(LoggerConfigurator.class), null)).m1574a();
    }

    @Override // p228Z2.RespawnConfigurator
    /* JADX INFO: renamed from: d */
    public void mo8352d() {
        DI.m26158h(DI.f21784a, getRequisite(), null, true, new c(), 2, null);
    }

    /* JADX INFO: renamed from: g */
    public abstract EventsDataSource mo8391g(DIDependencyBundle bundle, C7566g requisite);

    @Override // p228Z2.RespawnConfigurator
    public String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: h */
    public abstract EventsPropertiesProvider mo8392h(DIDependencyBundle bundle, C7566g requisite);

    /* JADX INFO: renamed from: i */
    public abstract EventsSender mo8393i(DIDependencyBundle bundle, C7566g requisite);

    /* JADX INFO: renamed from: j */
    public abstract InterfaceC6790a mo8354j(DIDependencyBundle bundle, C7566g requisite);

    /* JADX INFO: renamed from: k */
    public abstract InternalLoggerFactory mo8355k();

    /* JADX INFO: renamed from: l */
    public abstract IpcLocker mo8356l(DIDependencyBundle bundle, C7566g requisite);

    /* JADX INFO: renamed from: m */
    public abstract LocaleConnector mo8357m();

    /* JADX INFO: renamed from: n */
    public abstract InterfaceC7058a mo8358n(DIDependencyBundle bundle, C7566g requisite);

    /* JADX INFO: renamed from: o */
    public abstract InterfaceC6946g mo8359o(DIDependencyBundle bundle, C7566g requisite);

    /* JADX INFO: renamed from: p */
    public abstract MigrationManager mo8394p(DIDependencyBundle bundle, C7566g requisite);

    /* JADX INFO: renamed from: q */
    public abstract C6949j mo8360q(DIDependencyBundle bundle, C7566g requisite);

    /* JADX INFO: renamed from: r */
    public abstract PreferencesAdapter mo8361r(DIDependencyBundle bundle, C7566g requisite);

    /* JADX INFO: renamed from: s */
    public abstract ProcessFileSystemAdapter mo8362s(DIDependencyBundle bundle, C7566g requisite);

    /* JADX INFO: renamed from: t */
    public abstract InterfaceC7168a mo8363t(DIDependencyBundle bundle, C7566g requisite);

    /* JADX INFO: renamed from: u, reason: from getter */
    public C7566g getRequisite() {
        return this.requisite;
    }

    /* JADX INFO: renamed from: v, reason: from getter */
    public final String get_bootScopeName() {
        return this._bootScopeName;
    }

    /* JADX INFO: renamed from: w */
    public abstract void mo8364w();

    @Override // p228Z2.RespawnConfigurator
    /* JADX INFO: renamed from: a */
    public void mo8389a() {
    }

    @Override // p228Z2.RespawnConfigurator
    /* JADX INFO: renamed from: e */
    public void mo8353e() {
    }
}
