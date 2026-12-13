package p552z7;

import java.lang.Comparable;
import p568kotlin.Metadata;

/* JADX INFO: renamed from: z7.d, reason: use source file name */
/* JADX INFO: compiled from: Ranges.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\bg\u0018\u0000*\u000e\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u00028\u00000\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00028\u00002\u0006\u0010\b\u001a\u00028\u0000H&¢\u0006\u0004\b\u0007\u0010\t¨\u0006\n"}, m34209d2 = {"Lz7/d;", "", "T", "Lz7/e;", "", "isEmpty", "()Z", "a", "b", "(Ljava/lang/Comparable;Ljava/lang/Comparable;)Z", "kotlin-stdlib"}, m34210k = 1, m34211mv = {1, 9, 0})
public interface Ranges<T extends Comparable<? super T>> extends Range3<T> {
    /* JADX INFO: renamed from: a */
    boolean m40778a(T a10, T b10);

    @Override // p552z7.Range3
    boolean isEmpty();
}
