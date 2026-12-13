package p243a8;

import p233Z7.Produce3;
import p376m6.Unit;
import p426r6.Continuation;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function2;

/* JADX INFO: renamed from: a8.h, reason: use source file name */
/* JADX INFO: compiled from: Builders.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m19801d1 = {"\u0000(\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001aH\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007\"\u0004\b\u0000\u0010\u00002*\b\u0001\u0010\u0006\u001a$\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0001ø\u0001\u0000¢\u0006\u0004\b\b\u0010\t\u001aH\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007\"\u0004\b\u0000\u0010\u00002*\b\u0001\u0010\u0006\u001a$\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0001ø\u0001\u0000¢\u0006\u0004\b\u000b\u0010\t\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\f"}, m19802d2 = {"T", "Lkotlin/Function2;", "La8/f;", "Lr6/d;", "Lm6/E;", "", "block", "La8/e;", "b", "(Lkotlin/jvm/functions/Function2;)La8/e;", "LZ7/r;", "a", "kotlinx-coroutines-core"}, m19803k = 5, m19804mv = {1, 8, 0}, m19807xs = "kotlinx/coroutines/flow/FlowKt")
public final /* synthetic */ class Builders5 {
    /* JADX INFO: renamed from: a */
    public static final <T> Flow3<T> m8915a(Function2<? super Produce3<? super T>, ? super Continuation<? super Unit>, ? extends Object> function2) {
        return new Builders3(function2, null, 0, null, 14, null);
    }

    /* JADX INFO: renamed from: b */
    public static final <T> Flow3<T> m8916b(Function2<? super FlowCollector<? super T>, ? super Continuation<? super Unit>, ? extends Object> function2) {
        return new Builders6(function2);
    }
}
