package p159P8;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import p323e7.Unit;
import p378j7.Continuation;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: P8.l, reason: use source file name */
/* JADX INFO: compiled from: CancellableContinuation.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u00002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bf\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00002\b\u0012\u0004\u0012\u00028\u00000\u0002J9\u0010\n\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0003\u001a\u00028\u00002\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0014\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u0006H'¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u0004H'¢\u0006\u0004\b\r\u0010\u000eJ\u001b\u0010\u0011\u001a\u00020\u00102\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0007H&¢\u0006\u0004\b\u0011\u0010\u0012J)\u0010\u0015\u001a\u00020\b2\u0018\u0010\u0014\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0012\u0004\u0012\u00020\b0\u0006j\u0002`\u0013H&¢\u0006\u0004\b\u0015\u0010\u0016J-\u0010\u0017\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00028\u00002\u0014\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u0006H'¢\u0006\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, m34209d2 = {"LP8/l;", "T", "Lj7/d;", "value", "", "idempotent", "Lkotlin/Function1;", "", "Le7/E;", "onCancellation", "e", "(Ljava/lang/Object;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "token", "o", "(Ljava/lang/Object;)V", "cause", "", "j", "(Ljava/lang/Throwable;)Z", "Lkotlinx/coroutines/CompletionHandler;", "handler", DateTokenConverter.CONVERTER_KEY, "(Lkotlin/jvm/functions/Function1;)V", "h", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)V", "kotlinx-coroutines-core"}, m34210k = 1, m34211mv = {1, 8, 0})
public interface CancellableContinuation2<T> extends Continuation<T> {
    /* JADX INFO: renamed from: d */
    void mo9961d(Function1<? super Throwable, Unit> handler);

    /* JADX INFO: renamed from: e */
    Object mo9962e(T value, Object idempotent, Function1<? super Throwable, Unit> onCancellation);

    /* JADX INFO: renamed from: h */
    void mo9963h(T value, Function1<? super Throwable, Unit> onCancellation);

    /* JADX INFO: renamed from: j */
    boolean mo9964j(Throwable cause);

    /* JADX INFO: renamed from: o */
    void mo9965o(Object token);
}
