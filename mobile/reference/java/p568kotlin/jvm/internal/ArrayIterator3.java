package p568kotlin.jvm.internal;

import java.util.Iterator;
import p568kotlin.Metadata;

/* JADX INFO: renamed from: kotlin.jvm.internal.c, reason: use source file name */
/* JADX INFO: compiled from: ArrayIterator.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010(\n\u0002\b\u0003\u001a'\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\"\u0004\b\u0000\u0010\u00002\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m34209d2 = {"T", "", "array", "", "a", "([Ljava/lang/Object;)Ljava/util/Iterator;", "kotlin-stdlib"}, m34210k = 2, m34211mv = {1, 9, 0})
public final class ArrayIterator3 {
    /* JADX INFO: renamed from: a */
    public static final <T> Iterator<T> m34249a(T[] array) {
        Intrinsics3.m34267g(array, "array");
        return new ArrayIterator2(array);
    }
}
