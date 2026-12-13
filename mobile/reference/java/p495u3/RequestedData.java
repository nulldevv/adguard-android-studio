package p495u3;

import p323e7.NoWhenBranchMatchedException;
import p407m3.Future;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: u3.f, reason: use source file name */
/* JADX INFO: compiled from: RequestedData.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000*\n\b\u0000\u0010\u0002 \u0001*\u00020\u00012\u00020\u0001:\u0002\u0005\u0007B\t\b\u0004¢\u0006\u0004\b\u0003\u0010\u0004J\r\u0010\u0005\u001a\u00028\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u0082\u0001\u0002\b\t¨\u0006\n"}, m34209d2 = {"Lu3/f;", "", "T", "<init>", "()V", "a", "()Ljava/lang/Object;", "b", "Lu3/f$a;", "Lu3/f$b;", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public abstract class RequestedData<T> {

    /* JADX INFO: renamed from: u3.f$a */
    /* JADX INFO: compiled from: RequestedData.kt */
    @Metadata(m34208d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000*\b\b\u0001\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00010\u0003B\u0015\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u001d\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00010\u00048\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, m34209d2 = {"Lu3/f$a;", "", "T", "Lu3/f;", "Lm3/s;", "future", "<init>", "(Lm3/s;)V", "a", "Lm3/s;", "b", "()Lm3/s;", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class a<T> extends RequestedData<T> {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final Future<T> future;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Future<T> future) {
            super(null);
            Intrinsics3.m34267g(future, "future");
            this.future = future;
        }

        /* JADX INFO: renamed from: b */
        public final Future<T> m38327b() {
            return this.future;
        }
    }

    /* JADX INFO: renamed from: u3.f$b */
    /* JADX INFO: compiled from: RequestedData.kt */
    @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000*\b\b\u0001\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00010\u0003B\u000f\u0012\u0006\u0010\u0004\u001a\u00028\u0001¢\u0006\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0004\u001a\u00028\u00018\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, m34209d2 = {"Lu3/f$b;", "", "T", "Lu3/f;", "data", "<init>", "(Ljava/lang/Object;)V", "a", "Ljava/lang/Object;", "b", "()Ljava/lang/Object;", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class b<T> extends RequestedData<T> {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final T data;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(T data) {
            super(null);
            Intrinsics3.m34267g(data, "data");
            this.data = data;
        }

        /* JADX INFO: renamed from: b */
        public final T m38328b() {
            return this.data;
        }
    }

    public RequestedData() {
    }

    /* JADX INFO: renamed from: a */
    public final T m38326a() {
        if (this instanceof b) {
            return (T) ((b) this).m38328b();
        }
        if (this instanceof a) {
            return ((a) this).m38327b().m35048c();
        }
        throw new NoWhenBranchMatchedException();
    }

    public /* synthetic */ RequestedData(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
