package p378j7;

import p323e7.Result2;
import p323e7.Unit;
import p389k7.IntrinsicsJvm;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.functions.Function2;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: j7.f, reason: use source file name */
/* JADX INFO: compiled from: Continuation.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000 \n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a=\u0010\u0006\u001a\u00020\u0005\"\u0004\b\u0000\u0010\u0000*\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0007¢\u0006\u0004\b\u0006\u0010\u0007\u001aQ\u0010\u000b\u001a\u00020\u0005\"\u0004\b\u0000\u0010\b\"\u0004\b\u0001\u0010\u0000*\u001e\b\u0001\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\t2\u0006\u0010\n\u001a\u00028\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00010\u0002H\u0007¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m34209d2 = {"T", "Lkotlin/Function1;", "Lj7/d;", "", "completion", "Le7/E;", "a", "(Lkotlin/jvm/functions/Function1;Lj7/d;)V", "R", "Lkotlin/Function2;", "receiver", "b", "(Lkotlin/jvm/functions/Function2;Ljava/lang/Object;Lj7/d;)V", "kotlin-stdlib"}, m34210k = 2, m34211mv = {1, 9, 0})
public final class Continuation2 {
    /* JADX INFO: renamed from: a */
    public static final <T> void m33162a(Function1<? super Continuation<? super T>, ? extends Object> function1, Continuation<? super T> completion) {
        Intrinsics3.m34267g(function1, "<this>");
        Intrinsics3.m34267g(completion, "completion");
        Continuation continuationM33855c = IntrinsicsJvm.m33855c(IntrinsicsJvm.m33853a(function1, completion));
        Result2.Companion companion = Result2.INSTANCE;
        continuationM33855c.resumeWith(Result2.m27668a(Unit.f31232a));
    }

    /* JADX INFO: renamed from: b */
    public static final <R, T> void m33163b(Function2<? super R, ? super Continuation<? super T>, ? extends Object> function2, R r10, Continuation<? super T> completion) {
        Intrinsics3.m34267g(function2, "<this>");
        Intrinsics3.m34267g(completion, "completion");
        Continuation continuationM33855c = IntrinsicsJvm.m33855c(IntrinsicsJvm.m33854b(function2, r10, completion));
        Result2.Companion companion = Result2.INSTANCE;
        continuationM33855c.resumeWith(Result2.m27668a(Unit.f31232a));
    }
}
