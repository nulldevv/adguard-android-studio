package p233Z7;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import p376m6.Unit;
import p426r6.Continuation;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: Z7.u, reason: use source file name */
/* JADX INFO: compiled from: Channel.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m19801d1 = {"\u00002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\bf\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00002\u00020\u0002J\u001b\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00028\u0000H¦@ø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006J&\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u00072\u0006\u0010\u0003\u001a\u00028\u0000H&ø\u0001\u0001ø\u0001\u0002ø\u0001\u0000¢\u0006\u0004\b\b\u0010\tJ\u001b\u0010\r\u001a\u00020\f2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\nH&¢\u0006\u0004\b\r\u0010\u000eJ%\u0010\u0011\u001a\u00020\u00042\u0014\u0010\u0010\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\n\u0012\u0004\u0012\u00020\u00040\u000fH&¢\u0006\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0017\u001a\u00020\f8&X§\u0004¢\u0006\f\u0012\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0013\u0010\u0014\u0082\u0002\u000f\n\u0002\b\u0019\n\u0002\b!\n\u0005\b¡\u001e0\u0001¨\u0006\u0018"}, m19802d2 = {"LZ7/u;", "E", "", "element", "Lm6/E;", DateTokenConverter.CONVERTER_KEY, "(Ljava/lang/Object;Lr6/d;)Ljava/lang/Object;", "LZ7/h;", "l", "(Ljava/lang/Object;)Ljava/lang/Object;", "", "cause", "", "e", "(Ljava/lang/Throwable;)Z", "Lkotlin/Function1;", "handler", "k", "(Lkotlin/jvm/functions/Function1;)V", "n", "()Z", "isClosedForSend$annotations", "()V", "isClosedForSend", "kotlinx-coroutines-core"}, m19803k = 1, m19804mv = {1, 8, 0})
public interface Channel8<E> {

    /* JADX INFO: renamed from: Z7.u$a */
    /* JADX INFO: compiled from: Channel.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 8, 0}, m19806xi = 48)
    public static final class a {
        /* JADX INFO: renamed from: a */
        public static /* synthetic */ boolean m8657a(Channel8 channel8, Throwable th, int i9, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: close");
            }
            if ((i9 & 1) != 0) {
                th = null;
            }
            return channel8.mo8543e(th);
        }
    }

    /* JADX INFO: renamed from: d */
    Object mo8541d(E e9, Continuation<? super Unit> continuation);

    /* JADX INFO: renamed from: e */
    boolean mo8543e(Throwable cause);

    /* JADX INFO: renamed from: k */
    void mo8552k(Function1<? super Throwable, Unit> handler);

    /* JADX INFO: renamed from: l */
    Object mo8554l(E element);

    /* JADX INFO: renamed from: n */
    boolean mo8557n();
}
