package p426r6;

import p376m6.Result2;
import p376m6.Unit;
import p436s6.IntrinsicsJvm;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.functions.Function2;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: r6.f, reason: use source file name */
/* JADX INFO: compiled from: Continuation.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000 \n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a=\u0010\u0006\u001a\u00020\u0005\"\u0004\b\u0000\u0010\u0000*\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0007¢\u0006\u0004\b\u0006\u0010\u0007\u001aQ\u0010\u000b\u001a\u00020\u0005\"\u0004\b\u0000\u0010\b\"\u0004\b\u0001\u0010\u0000*\u001e\b\u0001\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\t2\u0006\u0010\n\u001a\u00028\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00010\u0002H\u0007¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m19802d2 = {"T", "Lkotlin/Function1;", "Lr6/d;", "", "completion", "Lm6/E;", "a", "(Lkotlin/jvm/functions/Function1;Lr6/d;)V", "R", "Lkotlin/Function2;", "receiver", "b", "(Lkotlin/jvm/functions/Function2;Ljava/lang/Object;Lr6/d;)V", "kotlin-stdlib"}, m19803k = 2, m19804mv = {1, 9, 0})
public final class Continuation2 {
    /* JADX INFO: renamed from: a */
    public static final <T> void m23781a(Function1<? super Continuation<? super T>, ? extends Object> function1, Continuation<? super T> completion) {
        Intrinsics.m19859f(function1, "<this>");
        Intrinsics.m19859f(completion, "completion");
        Continuation continuationM23915c = IntrinsicsJvm.m23915c(IntrinsicsJvm.m23913a(function1, completion));
        Result2.Companion companion = Result2.INSTANCE;
        continuationM23915c.resumeWith(Result2.m21612a(Unit.f18551a));
    }

    /* JADX INFO: renamed from: b */
    public static final <R, T> void m23782b(Function2<? super R, ? super Continuation<? super T>, ? extends Object> function2, R r9, Continuation<? super T> completion) {
        Intrinsics.m19859f(function2, "<this>");
        Intrinsics.m19859f(completion, "completion");
        Continuation continuationM23915c = IntrinsicsJvm.m23915c(IntrinsicsJvm.m23914b(function2, r9, completion));
        Result2.Companion companion = Result2.INSTANCE;
        continuationM23915c.resumeWith(Result2.m21612a(Unit.f18551a));
    }
}
