package p294c7;

import java.util.concurrent.Executor;
import p157P6.Scheduler2;
import p187S6.Supplier2;
import p247Y6.ComputationScheduler;
import p247Y6.IoScheduler;
import p247Y6.NewThreadScheduler;
import p247Y6.SingleScheduler;
import p247Y6.TrampolineScheduler;
import p283b7.RxJavaPlugins;

/* JADX INFO: renamed from: c7.a, reason: use source file name */
/* JADX INFO: compiled from: Schedulers.java */
/* JADX INFO: loaded from: classes3.dex */
public final class Schedulers2 {

    /* JADX INFO: renamed from: a */
    public static final Scheduler2 f14893a = RxJavaPlugins.m15683h(new h());

    /* JADX INFO: renamed from: b */
    public static final Scheduler2 f14894b = RxJavaPlugins.m15680e(new b());

    /* JADX INFO: renamed from: c */
    public static final Scheduler2 f14895c = RxJavaPlugins.m15681f(new c());

    /* JADX INFO: renamed from: d */
    public static final Scheduler2 f14896d = TrampolineScheduler.m13906e();

    /* JADX INFO: renamed from: e */
    public static final Scheduler2 f14897e = RxJavaPlugins.m15682g(new f());

    /* JADX INFO: renamed from: c7.a$a */
    /* JADX INFO: compiled from: Schedulers.java */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public static final Scheduler2 f14898a = new ComputationScheduler();
    }

    /* JADX INFO: renamed from: c7.a$b */
    /* JADX INFO: compiled from: Schedulers.java */
    public static final class b implements Supplier2<Scheduler2> {
        @Override // p187S6.Supplier2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Scheduler2 get() {
            return a.f14898a;
        }
    }

    /* JADX INFO: renamed from: c7.a$c */
    /* JADX INFO: compiled from: Schedulers.java */
    public static final class c implements Supplier2<Scheduler2> {
        @Override // p187S6.Supplier2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Scheduler2 get() {
            return d.f14899a;
        }
    }

    /* JADX INFO: renamed from: c7.a$d */
    /* JADX INFO: compiled from: Schedulers.java */
    public static final class d {

        /* JADX INFO: renamed from: a */
        public static final Scheduler2 f14899a = new IoScheduler();
    }

    /* JADX INFO: renamed from: c7.a$e */
    /* JADX INFO: compiled from: Schedulers.java */
    public static final class e {

        /* JADX INFO: renamed from: a */
        public static final Scheduler2 f14900a = new NewThreadScheduler();
    }

    /* JADX INFO: renamed from: c7.a$f */
    /* JADX INFO: compiled from: Schedulers.java */
    public static final class f implements Supplier2<Scheduler2> {
        @Override // p187S6.Supplier2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Scheduler2 get() {
            return e.f14900a;
        }
    }

    /* JADX INFO: renamed from: c7.a$g */
    /* JADX INFO: compiled from: Schedulers.java */
    public static final class g {

        /* JADX INFO: renamed from: a */
        public static final Scheduler2 f14901a = new SingleScheduler();
    }

    /* JADX INFO: renamed from: c7.a$h */
    /* JADX INFO: compiled from: Schedulers.java */
    public static final class h implements Supplier2<Scheduler2> {
        @Override // p187S6.Supplier2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Scheduler2 get() {
            return g.f14901a;
        }
    }

    /* JADX INFO: renamed from: a */
    public static Scheduler2 m16384a(Executor executor) {
        return m16385b(executor, false, false);
    }

    /* JADX INFO: renamed from: b */
    public static Scheduler2 m16385b(Executor executor, boolean z9, boolean z10) {
        return RxJavaPlugins.m15679d(executor, z9, z10);
    }

    /* JADX INFO: renamed from: c */
    public static Scheduler2 m16386c() {
        return RxJavaPlugins.m15688m(f14893a);
    }
}
