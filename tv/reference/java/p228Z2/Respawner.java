package p228Z2;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import p016B6.InterfaceC0107a;
import p376m6.Lazy5;
import p376m6.LazyJVM;
import p376m6.Unit;
import p402p2.C6849F;
import p402p2.Future;
import p402p2.OptionalAtomicHolder;
import p402p2.ReportedFailures;
import p402p2.SerialWorkExecutor;
import p402p2.Threading;
import p456u6.EnumEntries;
import p456u6.EnumEntries2;
import p492y2.DI;
import p509F2.AsyncLoggerDecorator;
import p509F2.LoggerFactory;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: Z2.f, reason: use source file name */
/* JADX INFO: compiled from: Respawner.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001!B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0011\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u001b\u0010\u0017\u001a\u00020\u00128BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0014\u0010\u001a\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0016\u0010\u001d\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010\u001cR\"\u0010 \u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u001f¨\u0006\""}, m19802d2 = {"LZ2/f;", "", "<init>", "()V", "LZ2/e;", "configurator", "Lp2/r;", "Lm6/E;", "g", "(LZ2/e;)Lp2/r;", "", "failure", "e", "(Ljava/lang/Throwable;)V", "LF2/a;", "b", "LF2/a;", "LOG", "Lp2/K;", "c", "Lm6/g;", "f", "()Lp2/K;", "serial", DateTokenConverter.CONVERTER_KEY, "Ljava/lang/Object;", "sync", "LZ2/f$a;", "LZ2/f$a;", "state", "Lp2/A;", "Lp2/A;", "spawnFuture", "a", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class Respawner {

    /* JADX INFO: renamed from: a */
    public static final Respawner f6781a = new Respawner();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final AsyncLoggerDecorator LOG = new AsyncLoggerDecorator(LoggerFactory.f1319a.m1582b(Reflection.m19809b(Respawner.class)));

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public static final Lazy5 serial = LazyJVM.m21605a(c.f6788e);

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public static final Object sync = new Object();

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public static a state = a.Initial;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public static OptionalAtomicHolder<Future<Unit>> spawnFuture = new OptionalAtomicHolder<>(null);

    /* JADX INFO: renamed from: Z2.f$a */
    /* JADX INFO: compiled from: Respawner.kt */
    @Metadata(m19801d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u0011\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\b\u001a\u0004\b\t\u0010\u0007j\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012¨\u0006\u0013"}, m19802d2 = {"LZ2/f$a;", "", "", "stateName", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "toString", "()Ljava/lang/String;", "Ljava/lang/String;", "getStateName", "Initial", "Spawning", "Failed", "Active", "Hibernating", "Hibernated", "Resuming", "Terminating", "Terminated", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
    public enum a {
        Initial("Initial"),
        Spawning("Spawning"),
        Failed("Failed"),
        Active("Active"),
        Hibernating("Hibernating"),
        Hibernated("Hibernated"),
        Resuming("Resuming"),
        Terminating("Terminating"),
        Terminated("Terminated");

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntries2.m25252a(values());
        private final String stateName;

        a(String str) {
            this.stateName = str;
        }

        public static EnumEntries<a> getEntries() {
            return $ENTRIES;
        }

        public final String getStateName() {
            return this.stateName;
        }

        @Override // java.lang.Enum
        public String toString() {
            return this.stateName;
        }
    }

    /* JADX INFO: renamed from: Z2.f$b */
    /* JADX INFO: compiled from: Respawner.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class b extends Lambda implements InterfaceC0107a<Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Throwable f6787e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Throwable th) {
            super(0);
            this.f6787e = th;
        }

        @Override // p016B6.InterfaceC0107a
        public /* bridge */ /* synthetic */ Unit invoke() throws Throwable {
            invoke2();
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() throws Throwable {
            throw C6849F.m22959b(this.f6787e);
        }
    }

    /* JADX INFO: renamed from: Z2.f$c */
    /* JADX INFO: compiled from: Respawner.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lp2/K;", "a", "()Lp2/K;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class c extends Lambda implements InterfaceC0107a<SerialWorkExecutor> {

        /* JADX INFO: renamed from: e */
        public static final c f6788e = new c();

        public c() {
            super(0);
        }

        @Override // p016B6.InterfaceC0107a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final SerialWorkExecutor invoke() {
            return ((Threading) DI.f21784a.m26163f(Reflection.m19809b(Threading.class), null)).mo22973b("respawner");
        }
    }

    /* JADX INFO: renamed from: Z2.f$d */
    /* JADX INFO: compiled from: Respawner.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class d extends Lambda implements InterfaceC0107a<Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ RespawnConfigurator f6789e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(RespawnConfigurator respawnConfigurator) {
            super(0);
            this.f6789e = respawnConfigurator;
        }

        @Override // p016B6.InterfaceC0107a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            Respawner.LOG.info("Configuring Boot modules...");
            this.f6789e.mo8390c();
            Respawner.LOG.info("Boot modules configured");
        }
    }

    /* JADX INFO: renamed from: Z2.f$e */
    /* JADX INFO: compiled from: Respawner.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class e extends Lambda implements InterfaceC0107a<Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ RespawnConfigurator f6790e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(RespawnConfigurator respawnConfigurator) {
            super(0);
            this.f6790e = respawnConfigurator;
        }

        @Override // p016B6.InterfaceC0107a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            try {
                Respawner.LOG.info("Configuring User Space modules...");
                this.f6790e.mo8353e();
                Respawner.LOG.info("User Space modules configured, warming up User Space modules...");
                this.f6790e.mo8389a();
                Respawner.LOG.info("User Space modules warmed up. Spawning has been completed");
                synchronized (Respawner.sync) {
                    Respawner.state = a.Active;
                    Respawner.spawnFuture.m22946b(null);
                    Unit unit = Unit.f18551a;
                }
            } catch (Throwable th) {
                Respawner.LOG.error("User Space modules have failed; spawning cannot be retried", th);
                synchronized (Respawner.sync) {
                    Respawner.state = a.Failed;
                    Unit unit2 = Unit.f18551a;
                    throw th;
                }
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m8432e(Throwable failure) {
        state = a.Failed;
        spawnFuture.m22946b(new Future<>(new b(failure)));
    }

    /* JADX INFO: renamed from: f */
    public final SerialWorkExecutor m8433f() {
        return (SerialWorkExecutor) serial.getValue();
    }

    /* JADX INFO: renamed from: g */
    public final Future<Unit> m8434g(RespawnConfigurator configurator) {
        Intrinsics.m19859f(configurator, "configurator");
        synchronized (sync) {
            AsyncLoggerDecorator asyncLoggerDecorator = LOG;
            asyncLoggerDecorator.info("Request 'spawn' received, configurator's name: " + configurator.getName());
            if (state != a.Initial) {
                asyncLoggerDecorator.info("Spawning cannot be performed because the respawner is not in the initial state, current state: " + state);
                return spawnFuture.m22945a();
            }
            state = a.Spawning;
            try {
                asyncLoggerDecorator.info("Spawning is starting...");
                asyncLoggerDecorator.info("Configuring Boot DI...");
                try {
                    configurator.mo8351b();
                    Unit unit = Unit.f18551a;
                    asyncLoggerDecorator.info("Boot DI configured");
                    try {
                        Respawner respawner = f6781a;
                        respawner.m8433f().mo22949a(new d(configurator));
                        asyncLoggerDecorator.info("Configuring User Space DI...");
                        try {
                            configurator.mo8352d();
                            asyncLoggerDecorator.info("User Space DI configured");
                            try {
                                Future<Unit> futureM22957b = ReportedFailures.m22957b(respawner.m8433f(), new e(configurator));
                                spawnFuture.m22946b(state != a.Active ? futureM22957b : null);
                                return futureM22957b;
                            } catch (Throwable th) {
                                LOG.error("Scheduling the User Space modules has failed; spawning cannot be retried", th);
                                throw th;
                            }
                        } catch (Throwable th2) {
                            LOG.error("User Space DI has failed; spawning cannot be retried", th2);
                            throw th2;
                        }
                    } catch (Throwable th3) {
                        LOG.error("Scheduling the Boot modules has failed; spawning cannot be retried", th3);
                        throw th3;
                    }
                } catch (Throwable th4) {
                    LOG.error("Boot DI has failed; spawning cannot be retried", th4);
                    throw th4;
                }
            } catch (Throwable th5) {
                f6781a.m8432e(th5);
                throw th5;
            }
        }
    }
}
