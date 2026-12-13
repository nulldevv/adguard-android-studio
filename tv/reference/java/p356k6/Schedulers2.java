package p356k6;

import java.util.concurrent.Executor;
import p213X5.Scheduler2;
import p241a6.Supplier2;
import p316g6.ComputationScheduler;
import p316g6.IoScheduler;
import p316g6.NewThreadScheduler;
import p316g6.SingleScheduler;
import p316g6.TrampolineScheduler;
import p346j6.RxJavaPlugins;

/* JADX INFO: renamed from: k6.a, reason: use source file name */
/* JADX INFO: compiled from: Schedulers.java */
/* JADX INFO: loaded from: classes2.dex */
public final class Schedulers2 {

    /* JADX INFO: renamed from: a */
    public static final Scheduler2 f16703a = RxJavaPlugins.m18854h(new h());

    /* JADX INFO: renamed from: b */
    public static final Scheduler2 f16704b = RxJavaPlugins.m18851e(new b());

    /* JADX INFO: renamed from: c */
    public static final Scheduler2 f16705c = RxJavaPlugins.m18852f(new c());

    /* JADX INFO: renamed from: d */
    public static final Scheduler2 f16706d = TrampolineScheduler.m15210e();

    /* JADX INFO: renamed from: e */
    public static final Scheduler2 f16707e = RxJavaPlugins.m18853g(new f());

    /* JADX INFO: renamed from: k6.a$a */
    /* JADX INFO: compiled from: Schedulers.java */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public static final Scheduler2 f16708a = new ComputationScheduler();
    }

    /* JADX INFO: renamed from: k6.a$b */
    /* JADX INFO: compiled from: Schedulers.java */
    public static final class b implements Supplier2<Scheduler2> {
        @Override // p241a6.Supplier2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Scheduler2 get() {
            return a.f16708a;
        }
    }

    /* JADX INFO: renamed from: k6.a$c */
    /* JADX INFO: compiled from: Schedulers.java */
    public static final class c implements Supplier2<Scheduler2> {
        @Override // p241a6.Supplier2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Scheduler2 get() {
            return d.f16709a;
        }
    }

    /* JADX INFO: renamed from: k6.a$d */
    /* JADX INFO: compiled from: Schedulers.java */
    public static final class d {

        /* JADX INFO: renamed from: a */
        public static final Scheduler2 f16709a = new IoScheduler();
    }

    /* JADX INFO: renamed from: k6.a$e */
    /* JADX INFO: compiled from: Schedulers.java */
    public static final class e {

        /* JADX INFO: renamed from: a */
        public static final Scheduler2 f16710a = new NewThreadScheduler();
    }

    /* JADX INFO: renamed from: k6.a$f */
    /* JADX INFO: compiled from: Schedulers.java */
    public static final class f implements Supplier2<Scheduler2> {
        @Override // p241a6.Supplier2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Scheduler2 get() {
            return e.f16710a;
        }
    }

    /* JADX INFO: renamed from: k6.a$g */
    /* JADX INFO: compiled from: Schedulers.java */
    public static final class g {

        /* JADX INFO: renamed from: a */
        public static final Scheduler2 f16711a = new SingleScheduler();
    }

    /* JADX INFO: renamed from: k6.a$h */
    /* JADX INFO: compiled from: Schedulers.java */
    public static final class h implements Supplier2<Scheduler2> {
        @Override // p241a6.Supplier2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Scheduler2 get() {
            return g.f16711a;
        }
    }

    /* JADX INFO: renamed from: a */
    public static Scheduler2 m19754a(Executor executor) {
        return m19755b(executor, false, false);
    }

    /* JADX INFO: renamed from: b */
    public static Scheduler2 m19755b(Executor executor, boolean z9, boolean z10) {
        return RxJavaPlugins.m18850d(executor, z9, z10);
    }

    /* JADX INFO: renamed from: c */
    public static Scheduler2 m19756c() {
        return RxJavaPlugins.m18859m(f16703a);
    }
}
