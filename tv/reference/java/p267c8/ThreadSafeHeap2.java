package p267c8;

import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import p522kotlin.Metadata;

/* JADX INFO: renamed from: c8.O, reason: use source file name */
/* JADX INFO: compiled from: ThreadSafeHeap.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m19801d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0006\bg\u0018\u00002\u00020\u0001R\"\u0010\u0007\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00028&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u0003\u0010\u0004\"\u0004\b\u0005\u0010\u0006R\u001c\u0010\r\u001a\u00020\b8&@&X¦\u000e¢\u0006\f\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\f¨\u0006\u000e"}, m19802d2 = {"Lc8/O;", "", "Lc8/N;", "g", "()Lc8/N;", "e", "(Lc8/N;)V", "heap", "", "f", "()I", IntegerTokenConverter.CONVERTER_KEY, "(I)V", "index", "kotlinx-coroutines-core"}, m19803k = 1, m19804mv = {1, 8, 0})
public interface ThreadSafeHeap2 {
    /* JADX INFO: renamed from: e */
    void mo7905e(ThreadSafeHeap<?> threadSafeHeap);

    /* JADX INFO: renamed from: f */
    int mo7906f();

    /* JADX INFO: renamed from: g */
    ThreadSafeHeap<?> mo7907g();

    /* JADX INFO: renamed from: i */
    void mo7908i(int i9);
}
