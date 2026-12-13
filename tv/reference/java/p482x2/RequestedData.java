package p482x2;

import p376m6.NoWhenBranchMatchedException;
import p402p2.Future;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: x2.f, reason: use source file name */
/* JADX INFO: compiled from: RequestedData.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000*\n\b\u0000\u0010\u0002 \u0001*\u00020\u00012\u00020\u0001:\u0002\u0005\u0007B\t\b\u0004¢\u0006\u0004\b\u0003\u0010\u0004J\r\u0010\u0005\u001a\u00028\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u0082\u0001\u0002\b\t¨\u0006\n"}, m19802d2 = {"Lx2/f;", "", "T", "<init>", "()V", "a", "()Ljava/lang/Object;", "b", "Lx2/f$a;", "Lx2/f$b;", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public abstract class RequestedData<T> {

    /* JADX INFO: renamed from: x2.f$a */
    /* JADX INFO: compiled from: RequestedData.kt */
    @Metadata(m19801d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000*\b\b\u0001\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00010\u0003B\u0015\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u001d\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00010\u00048\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, m19802d2 = {"Lx2/f$a;", "", "T", "Lx2/f;", "Lp2/r;", "future", "<init>", "(Lp2/r;)V", "a", "Lp2/r;", "b", "()Lp2/r;", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class a<T> extends RequestedData<T> {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final Future<T> future;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Future<T> future) {
            super(null);
            Intrinsics.m19859f(future, "future");
            this.future = future;
        }

        /* JADX INFO: renamed from: b */
        public final Future<T> m25743b() {
            return this.future;
        }
    }

    /* JADX INFO: renamed from: x2.f$b */
    /* JADX INFO: compiled from: RequestedData.kt */
    @Metadata(m19801d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000*\b\b\u0001\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00010\u0003B\u000f\u0012\u0006\u0010\u0004\u001a\u00028\u0001¢\u0006\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0004\u001a\u00028\u00018\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, m19802d2 = {"Lx2/f$b;", "", "T", "Lx2/f;", "data", "<init>", "(Ljava/lang/Object;)V", "a", "Ljava/lang/Object;", "b", "()Ljava/lang/Object;", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class b<T> extends RequestedData<T> {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final T data;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(T data) {
            super(null);
            Intrinsics.m19859f(data, "data");
            this.data = data;
        }

        /* JADX INFO: renamed from: b */
        public final T m25744b() {
            return this.data;
        }
    }

    public RequestedData() {
    }

    /* JADX INFO: renamed from: a */
    public final T m25742a() {
        if (this instanceof b) {
            return (T) ((b) this).m25744b();
        }
        if (this instanceof a) {
            return ((a) this).m25743b().m23065c();
        }
        throw new NoWhenBranchMatchedException();
    }

    public /* synthetic */ RequestedData(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
