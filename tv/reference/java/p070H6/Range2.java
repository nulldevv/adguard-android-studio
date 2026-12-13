package p070H6;

import java.lang.Comparable;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: H6.e, reason: use source file name */
/* JADX INFO: compiled from: Range.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0000\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\b\bf\u0018\u0000*\u000e\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u00028\u00000\u00012\u00020\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\t\u001a\u00028\u00008&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\u000b\u001a\u00028\u00008&X¦\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\b¨\u0006\f"}, m19802d2 = {"LH6/e;", "", "T", "", "", "isEmpty", "()Z", "getStart", "()Ljava/lang/Comparable;", "start", "getEndInclusive", "endInclusive", "kotlin-stdlib"}, m19803k = 1, m19804mv = {1, 9, 0})
public interface Range2<T extends Comparable<? super T>> {

    /* JADX INFO: renamed from: H6.e$a */
    /* JADX INFO: compiled from: Range.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public static final class a {
        /* JADX INFO: renamed from: a */
        public static <T extends Comparable<? super T>> boolean m2241a(Range2<T> range2, T value) {
            Intrinsics.m19859f(value, "value");
            return value.compareTo(range2.getStart()) >= 0 && value.compareTo(range2.getEndInclusive()) <= 0;
        }

        /* JADX INFO: renamed from: b */
        public static <T extends Comparable<? super T>> boolean m2242b(Range2<T> range2) {
            return range2.getStart().compareTo(range2.getEndInclusive()) > 0;
        }
    }

    T getEndInclusive();

    T getStart();

    boolean isEmpty();
}
