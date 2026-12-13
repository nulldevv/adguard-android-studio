package p326h6;

import java.io.Serializable;
import java.util.Objects;
import p213X5.Observer2;
import p222Y5.Disposable;
import p418q8.Subscriber;
import p418q8.Subscription;

/* JADX INFO: renamed from: h6.b, reason: use source file name */
/* JADX INFO: compiled from: NotificationLite.java */
/* JADX INFO: loaded from: classes2.dex */
public enum NotificationLite {
    COMPLETE;

    /* JADX INFO: renamed from: h6.b$a */
    /* JADX INFO: compiled from: NotificationLite.java */
    public static final class a implements Serializable {

        /* JADX INFO: renamed from: e */
        public final Disposable f13749e;

        public a(Disposable disposable) {
            this.f13749e = disposable;
        }

        public String toString() {
            return "NotificationLite.Disposable[" + this.f13749e + "]";
        }
    }

    /* JADX INFO: renamed from: h6.b$b */
    /* JADX INFO: compiled from: NotificationLite.java */
    public static final class b implements Serializable {

        /* JADX INFO: renamed from: e */
        public final Throwable f13750e;

        public b(Throwable th) {
            this.f13750e = th;
        }

        public boolean equals(Object obj) {
            if (obj instanceof b) {
                return Objects.equals(this.f13750e, ((b) obj).f13750e);
            }
            return false;
        }

        public int hashCode() {
            return this.f13750e.hashCode();
        }

        public String toString() {
            return "NotificationLite.Error[" + this.f13750e + "]";
        }
    }

    /* JADX INFO: renamed from: h6.b$c */
    /* JADX INFO: compiled from: NotificationLite.java */
    public static final class c implements Serializable {

        /* JADX INFO: renamed from: e */
        public final Subscription f13751e;

        public c(Subscription subscription) {
            this.f13751e = subscription;
        }

        public String toString() {
            return "NotificationLite.Subscription[" + this.f13751e + "]";
        }
    }

    public static <T> boolean accept(Object obj, Subscriber<? super T> subscriber) {
        if (obj == COMPLETE) {
            subscriber.m23639a();
            return true;
        }
        if (obj instanceof b) {
            subscriber.onError(((b) obj).f13750e);
            return true;
        }
        subscriber.m23641c(obj);
        return false;
    }

    public static <T> boolean acceptFull(Object obj, Subscriber<? super T> subscriber) {
        if (obj == COMPLETE) {
            subscriber.m23639a();
            return true;
        }
        if (obj instanceof b) {
            subscriber.onError(((b) obj).f13750e);
            return true;
        }
        if (obj instanceof c) {
            subscriber.m23640b(((c) obj).f13751e);
            return false;
        }
        subscriber.m23641c(obj);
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
        return ((a) obj).f13749e;
    }

    public static Throwable getError(Object obj) {
        return ((b) obj).f13750e;
    }

    public static Subscription getSubscription(Object obj) {
        return ((c) obj).f13751e;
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
            observer2.mo7680a();
            return true;
        }
        if (obj instanceof b) {
            observer2.onError(((b) obj).f13750e);
            return true;
        }
        observer2.mo7682c(obj);
        return false;
    }

    public static <T> boolean acceptFull(Object obj, Observer2<? super T> observer2) {
        if (obj == COMPLETE) {
            observer2.mo7680a();
            return true;
        }
        if (obj instanceof b) {
            observer2.onError(((b) obj).f13750e);
            return true;
        }
        if (obj instanceof a) {
            observer2.mo7681b(((a) obj).f13749e);
            return false;
        }
        observer2.mo7682c(obj);
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static <T> T getValue(Object obj) {
        return obj;
    }

    public static <T> Object next(T t9) {
        return t9;
    }
}
