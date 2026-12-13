package p207U6;

import androidx.core.location.LocationRequestCompat;
import p177R6.OnErrorNotImplementedException;
import p187S6.Action2;
import p187S6.Consumer2;
import p187S6.Function2;
import p187S6.LongConsumer;
import p187S6.Predicate2;
import p187S6.Supplier2;
import p283b7.RxJavaPlugins;
import p424n9.Subscription;

/* JADX INFO: renamed from: U6.a */
/* JADX INFO: compiled from: Functions.java */
/* JADX INFO: loaded from: classes3.dex */
public final class C2183a {

    /* JADX INFO: renamed from: a */
    public static final Function2<Object, Object> f10456a = new g();

    /* JADX INFO: renamed from: b */
    public static final Runnable f10457b = new d();

    /* JADX INFO: renamed from: c */
    public static final Action2 f10458c = new a();

    /* JADX INFO: renamed from: d */
    public static final Consumer2<Object> f10459d = new b();

    /* JADX INFO: renamed from: e */
    public static final Consumer2<Throwable> f10460e = new e();

    /* JADX INFO: renamed from: f */
    public static final Consumer2<Throwable> f10461f = new j();

    /* JADX INFO: renamed from: g */
    public static final LongConsumer f10462g = new c();

    /* JADX INFO: renamed from: h */
    public static final Predicate2<Object> f10463h = new k();

    /* JADX INFO: renamed from: i */
    public static final Predicate2<Object> f10464i = new f();

    /* JADX INFO: renamed from: j */
    public static final Supplier2<Object> f10465j = new i();

    /* JADX INFO: renamed from: k */
    public static final Consumer2<Subscription> f10466k = new h();

    /* JADX INFO: renamed from: U6.a$c */
    /* JADX INFO: compiled from: Functions.java */
    public static final class c implements LongConsumer {
    }

    /* JADX INFO: renamed from: U6.a$e */
    /* JADX INFO: compiled from: Functions.java */
    public static final class e implements Consumer2<Throwable> {
        @Override // p187S6.Consumer2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable th) {
            RxJavaPlugins.m15686k(th);
        }
    }

    /* JADX INFO: renamed from: U6.a$f */
    /* JADX INFO: compiled from: Functions.java */
    public static final class f implements Predicate2<Object> {
    }

    /* JADX INFO: renamed from: U6.a$h */
    /* JADX INFO: compiled from: Functions.java */
    public static final class h implements Consumer2<Subscription> {
        @Override // p187S6.Consumer2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Subscription subscription) {
            subscription.m35460l(LocationRequestCompat.PASSIVE_INTERVAL);
        }
    }

    /* JADX INFO: renamed from: U6.a$i */
    /* JADX INFO: compiled from: Functions.java */
    public static final class i implements Supplier2<Object> {
        @Override // p187S6.Supplier2
        public Object get() {
            return null;
        }
    }

    /* JADX INFO: renamed from: U6.a$j */
    /* JADX INFO: compiled from: Functions.java */
    public static final class j implements Consumer2<Throwable> {
        @Override // p187S6.Consumer2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable th) {
            RxJavaPlugins.m15686k(new OnErrorNotImplementedException(th));
        }
    }

    /* JADX INFO: renamed from: U6.a$k */
    /* JADX INFO: compiled from: Functions.java */
    public static final class k implements Predicate2<Object> {
    }

    /* JADX INFO: renamed from: a */
    public static <T> Consumer2<T> m11865a() {
        return (Consumer2<T>) f10459d;
    }

    /* JADX INFO: renamed from: U6.a$a */
    /* JADX INFO: compiled from: Functions.java */
    public static final class a implements Action2 {
        public String toString() {
            return "EmptyAction";
        }

        @Override // p187S6.Action2
        public void run() {
        }
    }

    /* JADX INFO: renamed from: U6.a$d */
    /* JADX INFO: compiled from: Functions.java */
    public static final class d implements Runnable {
        public String toString() {
            return "EmptyRunnable";
        }

        @Override // java.lang.Runnable
        public void run() {
        }
    }

    /* JADX INFO: renamed from: U6.a$b */
    /* JADX INFO: compiled from: Functions.java */
    public static final class b implements Consumer2<Object> {
        public String toString() {
            return "EmptyConsumer";
        }

        @Override // p187S6.Consumer2
        public void accept(Object obj) {
        }
    }

    /* JADX INFO: renamed from: U6.a$g */
    /* JADX INFO: compiled from: Functions.java */
    public static final class g implements Function2<Object, Object> {
        public String toString() {
            return "IdentityFunction";
        }

        @Override // p187S6.Function2
        public Object apply(Object obj) {
            return obj;
        }
    }
}
