package p402p2;

import p016B6.InterfaceC0107a;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: p2.E, reason: use source file name */
/* JADX INFO: compiled from: ReportedFailures.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000\u001e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a+\u0010\u0005\u001a\u00028\u0000\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u00020\u00022\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003H\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a1\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\b\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u00020\u00072\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003H\u0000¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m19802d2 = {"", "T", "Lp2/K;", "Lkotlin/Function0;", "block", "a", "(Lp2/K;LB6/a;)Ljava/lang/Object;", "Lp2/O;", "Lp2/r;", "b", "(Lp2/O;LB6/a;)Lp2/r;", "common_release"}, m19803k = 2, m19804mv = {1, 9, 0})
public final class ReportedFailures {

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: p2.E$a */
    /* JADX INFO: compiled from: ReportedFailures.kt */
    @Metadata(m19801d1 = {"\u0000\f\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u0000\u001a\u0002H\u0001\"\b\b\u0000\u0010\u0001*\u00020\u0002H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"<anonymous>", "T", "", "invoke", "()Ljava/lang/Object;"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public static final class a<T> extends Lambda implements InterfaceC0107a<T> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC0107a<T> f19312e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(InterfaceC0107a<? extends T> interfaceC0107a) {
            super(0);
            this.f19312e = interfaceC0107a;
        }

        @Override // p016B6.InterfaceC0107a
        public final T invoke() throws Throwable {
            try {
                return this.f19312e.invoke();
            } catch (Throwable th) {
                C6849F.m22961d(th);
                throw C6849F.m22959b(th);
            }
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: p2.E$b */
    /* JADX INFO: compiled from: ReportedFailures.kt */
    @Metadata(m19801d1 = {"\u0000\f\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u0000\u001a\u0002H\u0001\"\b\b\u0000\u0010\u0001*\u00020\u0002H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"<anonymous>", "T", "", "invoke", "()Ljava/lang/Object;"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public static final class b<T> extends Lambda implements InterfaceC0107a<T> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC0107a<T> f19313e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(InterfaceC0107a<? extends T> interfaceC0107a) {
            super(0);
            this.f19313e = interfaceC0107a;
        }

        @Override // p016B6.InterfaceC0107a
        public final T invoke() throws Throwable {
            try {
                return this.f19313e.invoke();
            } catch (Throwable th) {
                C6849F.m22961d(th);
                throw C6849F.m22959b(th);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static final <T> T m22956a(SerialWorkExecutor serialWorkExecutor, InterfaceC0107a<? extends T> block) {
        Intrinsics.m19859f(serialWorkExecutor, "<this>");
        Intrinsics.m19859f(block, "block");
        return (T) serialWorkExecutor.mo22968b(new a(block));
    }

    /* JADX INFO: renamed from: b */
    public static final <T> Future<T> m22957b(WorkExecutor workExecutor, InterfaceC0107a<? extends T> block) {
        Intrinsics.m19859f(workExecutor, "<this>");
        Intrinsics.m19859f(block, "block");
        return WorkExecutor2.m23010a(workExecutor, new b(block));
    }
}
