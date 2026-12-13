package p257Z6;

import java.io.Serializable;
import java.util.Objects;
import p157P6.Observer2;
import p167Q6.Disposable;
import p424n9.Subscriber;
import p424n9.Subscription;

/* JADX INFO: renamed from: Z6.b, reason: use source file name */
/* JADX INFO: compiled from: NotificationLite.java */
/* JADX INFO: loaded from: classes3.dex */
public enum NotificationLite {
    COMPLETE;

    /* JADX INFO: renamed from: Z6.b$a */
    /* JADX INFO: compiled from: NotificationLite.java */
    public static final class a implements Serializable {

        /* JADX INFO: renamed from: e */
        public final Disposable f12736e;

        public a(Disposable disposable) {
            this.f12736e = disposable;
        }

        public String toString() {
            return "NotificationLite.Disposable[" + this.f12736e + "]";
        }
    }

    /* JADX INFO: renamed from: Z6.b$b */
    /* JADX INFO: compiled from: NotificationLite.java */
    public static final class b implements Serializable {

        /* JADX INFO: renamed from: e */
        public final Throwable f12737e;

        public b(Throwable th) {
            this.f12737e = th;
        }

        public boolean equals(Object obj) {
            if (obj instanceof b) {
                return Objects.equals(this.f12737e, ((b) obj).f12737e);
            }
            return false;
        }

        public int hashCode() {
            return this.f12737e.hashCode();
        }

        public String toString() {
            return "NotificationLite.Error[" + this.f12737e + "]";
        }
    }

    /* JADX INFO: renamed from: Z6.b$c */
    /* JADX INFO: compiled from: NotificationLite.java */
    public static final class c implements Serializable {

        /* JADX INFO: renamed from: e */
        public final Subscription f12738e;

        public c(Subscription subscription) {
            this.f12738e = subscription;
        }

        public String toString() {
            return "NotificationLite.Subscription[" + this.f12738e + "]";
        }
    }

    public static <T> boolean accept(Object obj, Subscriber<? super T> subscriber) {
        if (obj == COMPLETE) {
            subscriber.m35457a();
            return true;
        }
        if (obj instanceof b) {
            subscriber.onError(((b) obj).f12737e);
            return true;
        }
        subscriber.m35459c(obj);
        return false;
    }

    public static <T> boolean acceptFull(Object obj, Subscriber<? super T> subscriber) {
        if (obj == COMPLETE) {
            subscriber.m35457a();
            return true;
        }
        if (obj instanceof b) {
            subscriber.onError(((b) obj).f12737e);
            return true;
        }
        if (obj instanceof c) {
            subscriber.m35458b(((c) obj).f12738e);
            return false;
        }
        subscriber.m35459c(obj);
        return false;
    }

    public static Object complete() {
        return COMPLETE;
    }

    public static Object disposable(Disposable disposable) {
        return new a(disposable);
    }

    public static Object error(Throwable th) {
        return new b(th);
    }

    public static Disposable getDisposable(Object obj) {
        return ((a) obj).f12736e;
    }

    public static Throwable getError(Object obj) {
        return ((b) obj).f12737e;
    }

    public static Subscription getSubscription(Object obj) {
        return ((c) obj).f12738e;
    }

    public static boolean isComplete(Object obj) {
        return obj == COMPLETE;
    }

    public static boolean isDisposable(Object obj) {
        return obj instanceof a;
    }

    public static boolean isError(Object obj) {
        return obj instanceof b;
    }

    public static boolean isSubscription(Object obj) {
        return obj instanceof c;
    }

    public static Object subscription(Subscription subscription) {
        return new c(subscription);
    }

    @Override // java.lang.Enum
    public String toString() {
        return "NotificationLite.Complete";
    }

    public static <T> boolean accept(Object obj, Observer2<? super T> observer2) {
        if (obj == COMPLETE) {
            observer2.mo9691a();
            return true;
        }
        if (obj instanceof b) {
            observer2.onError(((b) obj).f12737e);
            return true;
        }
        observer2.mo9693c(obj);
        return false;
    }

    public static <T> boolean acceptFull(Object obj, Observer2<? super T> observer2) {
        if (obj == COMPLETE) {
            observer2.mo9691a();
            return true;
        }
        if (obj instanceof b) {
            observer2.onError(((b) obj).f12737e);
            return true;
        }
        if (obj instanceof a) {
            observer2.mo9692b(((a) obj).f12736e);
            return false;
        }
        observer2.mo9693c(obj);
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static <T> T getValue(Object obj) {
        return obj;
    }

    public static <T> Object next(T t10) {
        return t10;
    }
}
