package p209U8;

import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import p568kotlin.Metadata;

/* JADX INFO: renamed from: U8.O, reason: use source file name */
/* JADX INFO: compiled from: ThreadSafeHeap.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0006\bg\u0018\u00002\u00020\u0001R\"\u0010\u0007\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00028&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u0003\u0010\u0004\"\u0004\b\u0005\u0010\u0006R\u001c\u0010\r\u001a\u00020\b8&@&X¦\u000e¢\u0006\f\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\f¨\u0006\u000e"}, m34209d2 = {"LU8/O;", "", "LU8/N;", "e", "()LU8/N;", "c", "(LU8/N;)V", "heap", "", "f", "()I", IntegerTokenConverter.CONVERTER_KEY, "(I)V", "index", "kotlinx-coroutines-core"}, m34210k = 1, m34211mv = {1, 8, 0})
public interface ThreadSafeHeap2 {
    /* JADX INFO: renamed from: c */
    void mo9916c(ThreadSafeHeap<?> threadSafeHeap);

    /* JADX INFO: renamed from: e */
    ThreadSafeHeap<?> mo9917e();

    /* JADX INFO: renamed from: f */
    int mo9918f();

    /* JADX INFO: renamed from: i */
    void mo9919i(int i10);
}
