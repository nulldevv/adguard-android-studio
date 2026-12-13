package p265c6;

import androidx.core.location.LocationRequestCompat;
import p231Z5.OnErrorNotImplementedException;
import p241a6.Action2;
import p241a6.Consumer2;
import p241a6.Function2;
import p241a6.LongConsumer;
import p241a6.Predicate2;
import p241a6.Supplier2;
import p346j6.RxJavaPlugins;
import p418q8.Subscription;

/* JADX INFO: renamed from: c6.a */
/* JADX INFO: compiled from: Functions.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C3469a {

    /* JADX INFO: renamed from: a */
    public static final Function2<Object, Object> f8533a = new g();

    /* JADX INFO: renamed from: b */
    public static final Runnable f8534b = new d();

    /* JADX INFO: renamed from: c */
    public static final Action2 f8535c = new a();

    /* JADX INFO: renamed from: d */
    public static final Consumer2<Object> f8536d = new b();

    /* JADX INFO: renamed from: e */
    public static final Consumer2<Throwable> f8537e = new e();

    /* JADX INFO: renamed from: f */
    public static final Consumer2<Throwable> f8538f = new j();

    /* JADX INFO: renamed from: g */
    public static final LongConsumer f8539g = new c();

    /* JADX INFO: renamed from: h */
    public static final Predicate2<Object> f8540h = new k();

    /* JADX INFO: renamed from: i */
    public static final Predicate2<Object> f8541i = new f();

    /* JADX INFO: renamed from: j */
    public static final Supplier2<Object> f8542j = new i();

    /* JADX INFO: renamed from: k */
    public static final Consumer2<Subscription> f8543k = new h();

    /* JADX INFO: renamed from: c6.a$c */
    /* JADX INFO: compiled from: Functions.java */
    public static final class c implements LongConsumer {
    }

    /* JADX INFO: renamed from: c6.a$e */
    /* JADX INFO: compiled from: Functions.java */
    public static final class e implements Consumer2<Throwable> {
        @Override // p241a6.Consumer2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable th) {
            RxJavaPlugins.m18857k(th);
        }
    }

    /* JADX INFO: renamed from: c6.a$f */
    /* JADX INFO: compiled from: Functions.java */
    public static final class f implements Predicate2<Object> {
    }

    /* JADX INFO: renamed from: c6.a$h */
    /* JADX INFO: compiled from: Functions.java */
    public static final class h implements Consumer2<Subscription> {
        @Override // p241a6.Consumer2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Subscription subscription) {
            subscription.m23642k(LocationRequestCompat.PASSIVE_INTERVAL);
        }
    }

    /* JADX INFO: renamed from: c6.a$i */
    /* JADX INFO: compiled from: Functions.java */
    public static final class i implements Supplier2<Object> {
        @Override // p241a6.Supplier2
        public Object get() {
            return null;
        }
    }

    /* JADX INFO: renamed from: c6.a$j */
    /* JADX INFO: compiled from: Functions.java */
    public static final class j implements Consumer2<Throwable> {
        @Override // p241a6.Consumer2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable th) {
            RxJavaPlugins.m18857k(new OnErrorNotImplementedException(th));
        }
    }

    /* JADX INFO: renamed from: c6.a$k */
    /* JADX INFO: compiled from: Functions.java */
    public static final class k implements Predicate2<Object> {
    }

    /* JADX INFO: renamed from: a */
    public static <T> Consumer2<T> m10287a() {
        return (Consumer2<T>) f8536d;
    }

    /* JADX INFO: renamed from: c6.a$a */
    /* JADX INFO: compiled from: Functions.java */
    public static final class a implements Action2 {
        public String toString() {
            return "EmptyAction";
        }

        @Override // p241a6.Action2
        public void run() {
        }
    }

    /* JADX INFO: renamed from: c6.a$d */
    /* JADX INFO: compiled from: Functions.java */
    public static final class d implements Runnable {
        public String toString() {
            return "EmptyRunnable";
        }

        @Override // java.lang.Runnable
        public void run() {
        }
    }

    /* JADX INFO: renamed from: c6.a$b */
    /* JADX INFO: compiled from: Functions.java */
    public static final class b implements Consumer2<Object> {
        public String toString() {
            return "EmptyConsumer";
        }

        @Override // p241a6.Consumer2
        public void accept(Object obj) {
        }
    }

    /* JADX INFO: renamed from: c6.a$g */
    /* JADX INFO: compiled from: Functions.java */
    public static final class g implements Function2<Object, Object> {
        public String toString() {
            return "IdentityFunction";
        }

        @Override // p241a6.Function2
        public Object apply(Object obj) {
            return obj;
        }
    }
}
