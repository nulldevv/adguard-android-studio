package p552z7;

import java.lang.Comparable;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: z7.e, reason: use source file name */
/* JADX INFO: compiled from: Range.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\bf\u0018\u0000*\u000e\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u00028\u00000\u00012\u00020\u0003J\u0018\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\b\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\f\u001a\u00028\u00008&X¦\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\u000e\u001a\u00028\u00008&X¦\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000b¨\u0006\u000f"}, m34209d2 = {"Lz7/e;", "", "T", "", "value", "", "contains", "(Ljava/lang/Comparable;)Z", "isEmpty", "()Z", "getStart", "()Ljava/lang/Comparable;", "start", "getEndInclusive", "endInclusive", "kotlin-stdlib"}, m34210k = 1, m34211mv = {1, 9, 0})
public interface Range3<T extends Comparable<? super T>> {

    /* JADX INFO: renamed from: z7.e$a */
    /* JADX INFO: compiled from: Range.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class a {
        /* JADX INFO: renamed from: a */
        public static <T extends Comparable<? super T>> boolean m40779a(Range3<T> range3, T value) {
            Intrinsics3.m34267g(value, "value");
            return value.compareTo(range3.getStart()) >= 0 && value.compareTo(range3.getEndInclusive()) <= 0;
        }

        /* JADX INFO: renamed from: b */
        public static <T extends Comparable<? super T>> boolean m40780b(Range3<T> range3) {
            return range3.getStart().compareTo(range3.getEndInclusive()) > 0;
        }
    }

    boolean contains(T value);

    T getEndInclusive();

    T getStart();

    boolean isEmpty();
}
