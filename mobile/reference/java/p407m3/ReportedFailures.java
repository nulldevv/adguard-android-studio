package p407m3;

import p488t7.InterfaceC10177a;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: m3.F, reason: use source file name */
/* JADX INFO: compiled from: ReportedFailures.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u001e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a+\u0010\u0005\u001a\u00028\u0000\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u00020\u00022\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003H\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a1\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\b\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u00020\u00072\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003H\u0000¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m34209d2 = {"", "T", "Lm3/L;", "Lkotlin/Function0;", "block", "a", "(Lm3/L;Lt7/a;)Ljava/lang/Object;", "Lm3/P;", "Lm3/s;", "b", "(Lm3/P;Lt7/a;)Lm3/s;", "common_release"}, m34210k = 2, m34211mv = {1, 9, 0})
public final class ReportedFailures {

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: m3.F$a */
    /* JADX INFO: compiled from: ReportedFailures.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u0000\u001a\u0002H\u0001\"\b\b\u0000\u0010\u0001*\u00020\u0002H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"<anonymous>", "T", "", "invoke", "()Ljava/lang/Object;"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class a<T> extends Lambda implements InterfaceC10177a<T> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC10177a<T> f37247e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(InterfaceC10177a<? extends T> interfaceC10177a) {
            super(0);
            this.f37247e = interfaceC10177a;
        }

        @Override // p488t7.InterfaceC10177a
        public final T invoke() throws Throwable {
            try {
                return this.f37247e.invoke();
            } catch (Throwable th) {
                C9570G.m34942d(th);
                throw C9570G.m34940b(th);
            }
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: m3.F$b */
    /* JADX INFO: compiled from: ReportedFailures.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u0000\u001a\u0002H\u0001\"\b\b\u0000\u0010\u0001*\u00020\u0002H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"<anonymous>", "T", "", "invoke", "()Ljava/lang/Object;"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class b<T> extends Lambda implements InterfaceC10177a<T> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC10177a<T> f37248e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(InterfaceC10177a<? extends T> interfaceC10177a) {
            super(0);
            this.f37248e = interfaceC10177a;
        }

        @Override // p488t7.InterfaceC10177a
        public final T invoke() throws Throwable {
            try {
                return this.f37248e.invoke();
            } catch (Throwable th) {
                C9570G.m34942d(th);
                throw C9570G.m34940b(th);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static final <T> T m34937a(SerialWorkExecutor serialWorkExecutor, InterfaceC10177a<? extends T> block) {
        Intrinsics3.m34267g(serialWorkExecutor, "<this>");
        Intrinsics3.m34267g(block, "block");
        return (T) serialWorkExecutor.mo34949b(new a(block));
    }

    /* JADX INFO: renamed from: b */
    public static final <T> Future<T> m34938b(WorkExecutor workExecutor, InterfaceC10177a<? extends T> block) {
        Intrinsics3.m34267g(workExecutor, "<this>");
        Intrinsics3.m34267g(block, "block");
        return WorkExecutor2.m34992a(workExecutor, new b(block));
    }
}
