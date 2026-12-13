package p224W3;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import kotlin.AsyncLoggerDecorator;
import kotlin.LoggerFactory;
import p323e7.Lazy5;
import p323e7.LazyJVM;
import p323e7.Unit;
import p407m3.C9570G;
import p407m3.Future;
import p407m3.OptionalAtomicHolder;
import p407m3.ReportedFailures;
import p407m3.SerialWorkExecutor;
import p407m3.Threading;
import p411m7.EnumEntries;
import p411m7.EnumEntries2;
import p488t7.InterfaceC10177a;
import p506v3.DI;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: W3.f, reason: use source file name */
/* JADX INFO: compiled from: Respawner.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001!B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0011\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u001b\u0010\u0017\u001a\u00020\u00128BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0014\u0010\u001a\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0016\u0010\u001d\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010\u001cR\"\u0010 \u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u001f¨\u0006\""}, m34209d2 = {"LW3/f;", "", "<init>", "()V", "LW3/e;", "configurator", "Lm3/s;", "Le7/E;", "g", "(LW3/e;)Lm3/s;", "", "failure", "e", "(Ljava/lang/Throwable;)V", "LC3/a;", "b", "LC3/a;", "LOG", "Lm3/L;", "c", "Le7/g;", "f", "()Lm3/L;", "serial", DateTokenConverter.CONVERTER_KEY, "Ljava/lang/Object;", "sync", "LW3/f$a;", "LW3/f$a;", "state", "Lm3/B;", "Lm3/B;", "spawnFuture", "a", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class Respawner {

    /* JADX INFO: renamed from: a */
    public static final Respawner f11701a = new Respawner();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final AsyncLoggerDecorator LOG = new AsyncLoggerDecorator(LoggerFactory.f756a.m1215b(Reflection.m34216b(Respawner.class)));

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public static final Lazy5 serial = LazyJVM.m27662b(c.f11708e);

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public static final Object sync = new Object();

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public static a state = a.Initial;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public static OptionalAtomicHolder<Future<Unit>> spawnFuture = new OptionalAtomicHolder<>(null);

    /* JADX INFO: renamed from: W3.f$a */
    /* JADX INFO: compiled from: Respawner.kt */
    @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u0011\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\b\u001a\u0004\b\t\u0010\u0007j\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012¨\u0006\u0013"}, m34209d2 = {"LW3/f$a;", "", "", "stateName", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "toString", "()Ljava/lang/String;", "Ljava/lang/String;", "getStateName", "Initial", "Spawning", "Failed", "Active", "Hibernating", "Hibernated", "Resuming", "Terminating", "Terminated", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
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

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntries2.m35125a(values());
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

    /* JADX INFO: renamed from: W3.f$b */
    /* JADX INFO: compiled from: Respawner.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class b extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Throwable f11707e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Throwable th) {
            super(0);
            this.f11707e = th;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() throws Throwable {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() throws Throwable {
            throw C9570G.m34940b(this.f11707e);
        }
    }

    /* JADX INFO: renamed from: W3.f$c */
    /* JADX INFO: compiled from: Respawner.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Lm3/L;", "a", "()Lm3/L;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class c extends Lambda implements InterfaceC10177a<SerialWorkExecutor> {

        /* JADX INFO: renamed from: e */
        public static final c f11708e = new c();

        public c() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final SerialWorkExecutor invoke() {
            return ((Threading) DI.f41138a.m39276f(Reflection.m34216b(Threading.class), null)).mo34954b("respawner");
        }
    }

    /* JADX INFO: renamed from: W3.f$d */
    /* JADX INFO: compiled from: Respawner.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class d extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ RespawnConfigurator f11709e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(RespawnConfigurator respawnConfigurator) {
            super(0);
            this.f11709e = respawnConfigurator;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            Respawner.LOG.info("Configuring Boot modules...");
            this.f11709e.mo12926c();
            Respawner.LOG.info("Boot modules configured");
        }
    }

    /* JADX INFO: renamed from: W3.f$e */
    /* JADX INFO: compiled from: Respawner.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class e extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ RespawnConfigurator f11710e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(RespawnConfigurator respawnConfigurator) {
            super(0);
            this.f11710e = respawnConfigurator;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            try {
                Respawner.LOG.info("Configuring User Space modules...");
                this.f11710e.mo12889e();
                Respawner.LOG.info("User Space modules configured, warming up User Space modules...");
                this.f11710e.mo12925a();
                Respawner.LOG.info("User Space modules warmed up. Spawning has been completed");
                synchronized (Respawner.sync) {
                    Respawner.state = a.Active;
                    Respawner.spawnFuture.m34927b(null);
                    Unit unit = Unit.f31232a;
                }
            } catch (Throwable th) {
                Respawner.LOG.error("User Space modules have failed; spawning cannot be retried", th);
                synchronized (Respawner.sync) {
                    Respawner.state = a.Failed;
                    Unit unit2 = Unit.f31232a;
                    throw th;
                }
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m12968e(Throwable failure) {
        state = a.Failed;
        spawnFuture.m34927b(new Future<>(new b(failure)));
    }

    /* JADX INFO: renamed from: f */
    public final SerialWorkExecutor m12969f() {
        return (SerialWorkExecutor) serial.getValue();
    }

    /* JADX INFO: renamed from: g */
    public final Future<Unit> m12970g(RespawnConfigurator configurator) {
        Intrinsics3.m34267g(configurator, "configurator");
        synchronized (sync) {
            AsyncLoggerDecorator asyncLoggerDecorator = LOG;
            asyncLoggerDecorator.info("Request 'spawn' received, configurator's name: " + configurator.getName());
            if (state != a.Initial) {
                asyncLoggerDecorator.info("Spawning cannot be performed because the respawner is not in the initial state, current state: " + state);
                return spawnFuture.m34926a();
            }
            state = a.Spawning;
            try {
                asyncLoggerDecorator.info("Spawning is starting...");
                asyncLoggerDecorator.info("Configuring Boot DI...");
                try {
                    configurator.mo12887b();
                    Unit unit = Unit.f31232a;
                    asyncLoggerDecorator.info("Boot DI configured");
                    try {
                        Respawner respawner = f11701a;
                        respawner.m12969f().mo34931d(new d(configurator));
                        asyncLoggerDecorator.info("Configuring User Space DI...");
                        try {
                            configurator.mo12888d();
                            asyncLoggerDecorator.info("User Space DI configured");
                            try {
                                Future<Unit> futureM34938b = ReportedFailures.m34938b(respawner.m12969f(), new e(configurator));
                                spawnFuture.m34927b(state != a.Active ? futureM34938b : null);
                                return futureM34938b;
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
                f11701a.m12968e(th5);
                throw th5;
            }
        }
    }
}
