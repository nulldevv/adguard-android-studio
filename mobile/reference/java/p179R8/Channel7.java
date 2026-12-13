package p179R8;

import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.util.concurrent.CancellationException;
import p378j7.Continuation;
import p568kotlin.Metadata;

/* JADX INFO: renamed from: R8.t, reason: use source file name */
/* JADX INFO: compiled from: Channel.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00012\u00020\u0002J\"\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003H¦@ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002ø\u0001\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001e\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003H&ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0016\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\bH¦\u0002¢\u0006\u0004\b\t\u0010\nJ!\u0010\u000f\u001a\u00020\u000e2\u0010\b\u0002\u0010\r\u001a\n\u0018\u00010\u000bj\u0004\u0018\u0001`\fH&¢\u0006\u0004\b\u000f\u0010\u0010\u0082\u0002\u000f\n\u0002\b!\n\u0005\b¡\u001e0\u0001\n\u0002\b\u0019¨\u0006\u0011"}, m34209d2 = {"LR8/t;", "E", "", "LR8/h;", "c", "(Lj7/d;)Ljava/lang/Object;", "b", "()Ljava/lang/Object;", "LR8/f;", "iterator", "()LR8/f;", "Ljava/util/concurrent/CancellationException;", "Lkotlinx/coroutines/CancellationException;", "cause", "Le7/E;", IntegerTokenConverter.CONVERTER_KEY, "(Ljava/util/concurrent/CancellationException;)V", "kotlinx-coroutines-core"}, m34210k = 1, m34211mv = {1, 8, 0})
public interface Channel7<E> {
    /* JADX INFO: renamed from: b */
    Object mo10426b();

    /* JADX INFO: renamed from: c */
    Object mo10428c(Continuation<? super Channel4<? extends E>> continuation);

    /* JADX INFO: renamed from: i */
    void mo10436i(CancellationException cause);

    Channel2<E> iterator();
}
