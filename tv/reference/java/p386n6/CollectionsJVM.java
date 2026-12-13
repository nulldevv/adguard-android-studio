package p386n6;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import p396o6.ListBuilder;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: n6.r, reason: use source file name */
/* JADX INFO: compiled from: CollectionsJVM.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000:\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u001c\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\u001a!\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0001\u001a\u00028\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u001b\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006\"\u0004\b\u0000\u0010\u0005H\u0001¢\u0006\u0004\b\u0007\u0010\b\u001a#\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006\"\u0004\b\u0000\u0010\u00052\u0006\u0010\n\u001a\u00020\tH\u0001¢\u0006\u0004\b\u000b\u0010\f\u001a)\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\u0004\b\u0000\u0010\u00052\f\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006H\u0001¢\u0006\u0004\b\u000e\u0010\u000f\u001a%\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0010H\u0007¢\u0006\u0004\b\u0011\u0010\u0012\u001a1\u0010\u0016\u001a\b\u0012\u0004\u0012\u00028\u00000\u0014\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0013\u001a\u00020\t2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00028\u00000\u0014H\u0000¢\u0006\u0004\b\u0016\u0010\u0017\u001a3\u0010\u001b\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u001a0\u0014\"\u0004\b\u0000\u0010\u0000*\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u00142\u0006\u0010\u0019\u001a\u00020\u0018H\u0000¢\u0006\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, m19802d2 = {"T", "element", "", "e", "(Ljava/lang/Object;)Ljava/util/List;", "E", "", "c", "()Ljava/util/List;", "", "capacity", DateTokenConverter.CONVERTER_KEY, "(I)Ljava/util/List;", "builder", "a", "(Ljava/util/List;)Ljava/util/List;", "", "f", "(Ljava/lang/Iterable;)Ljava/util/List;", "collectionSize", "", "array", "g", "(I[Ljava/lang/Object;)[Ljava/lang/Object;", "", "isVarargs", "", "b", "([Ljava/lang/Object;Z)[Ljava/lang/Object;", "kotlin-stdlib"}, m19803k = 5, m19804mv = {1, 9, 0}, m19807xs = "kotlin/collections/CollectionsKt")
public class CollectionsJVM {
    /* JADX INFO: renamed from: a */
    public static <E> List<E> m22313a(List<E> builder) {
        Intrinsics.m19859f(builder, "builder");
        return ((ListBuilder) builder).m22653k();
    }

    /* JADX INFO: renamed from: b */
    public static final <T> Object[] m22314b(T[] tArr, boolean z9) {
        Intrinsics.m19859f(tArr, "<this>");
        if (z9 && Intrinsics.m19854a(tArr.getClass(), Object[].class)) {
            return tArr;
        }
        Object[] objArrCopyOf = Arrays.copyOf(tArr, tArr.length, Object[].class);
        Intrinsics.m19858e(objArrCopyOf, "copyOf(...)");
        return objArrCopyOf;
    }

    /* JADX INFO: renamed from: c */
    public static <E> List<E> m22315c() {
        return new ListBuilder();
    }

    /* JADX INFO: renamed from: d */
    public static <E> List<E> m22316d(int i9) {
        return new ListBuilder(i9);
    }

    /* JADX INFO: renamed from: e */
    public static <T> List<T> m22317e(T t9) {
        List<T> listSingletonList = Collections.singletonList(t9);
        Intrinsics.m19858e(listSingletonList, "singletonList(...)");
        return listSingletonList;
    }

    /* JADX INFO: renamed from: f */
    public static <T> List<T> m22318f(Iterable<? extends T> iterable) {
        Intrinsics.m19859f(iterable, "<this>");
        List<T> listM21904a1 = _Collections.m21904a1(iterable);
        Collections.shuffle(listM21904a1);
        return listM21904a1;
    }

    /* JADX INFO: renamed from: g */
    public static <T> T[] m22319g(int i9, T[] array) {
        Intrinsics.m19859f(array, "array");
        if (i9 < array.length) {
            array[i9] = null;
        }
        return array;
    }
}
