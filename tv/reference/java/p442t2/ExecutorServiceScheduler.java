package p442t2;

import p016B6.InterfaceC0107a;
import p376m6.Unit;
import p402p2.WorkExecutor;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.FunctionReferenceImpl;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: t2.a, reason: use source file name */
/* JADX INFO: compiled from: ExecutorServiceScheduler.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B#\b\u0002\u0012\u0018\u0010\u0005\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0004\u0012\u00020\u00040\u0002¢\u0006\u0004\b\u0006\u0010\u0007B\u0011\b\u0016\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u0006\u0010\nJ\u001d\u0010\f\u001a\u00020\u00042\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u0016¢\u0006\u0004\b\f\u0010\rR&\u0010\u0005\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0004\u0012\u00020\u00040\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u000e¨\u0006\u000f"}, m19802d2 = {"Lt2/a;", "Lt2/b;", "Lkotlin/Function1;", "Lkotlin/Function0;", "Lm6/E;", "run", "<init>", "(Lkotlin/jvm/functions/Function1;)V", "Lp2/O;", "executor", "(Lp2/O;)V", "block", "a", "(LB6/a;)V", "Lkotlin/jvm/functions/Function1;", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class ExecutorServiceScheduler implements Scheduler3 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Function1<InterfaceC0107a<Unit>, Unit> run;

    /* JADX INFO: renamed from: t2.a$a */
    /* JADX INFO: compiled from: ExecutorServiceScheduler.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public /* synthetic */ class a extends FunctionReferenceImpl implements Function1<InterfaceC0107a<? extends Unit>, Unit> {
        public a(Object obj) {
            super(1, obj, WorkExecutor.class, "execute", "execute(Lkotlin/jvm/functions/Function0;)V", 0);
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC0107a<? extends Unit> interfaceC0107a) {
            m24696t(interfaceC0107a);
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: t */
        public final void m24696t(InterfaceC0107a<Unit> p9) {
            Intrinsics.m19859f(p9, "p0");
            ((WorkExecutor) this.receiver).mo22949a(p9);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ExecutorServiceScheduler(Function1<? super InterfaceC0107a<Unit>, Unit> function1) {
        this.run = function1;
    }

    @Override // p442t2.Scheduler3
    /* JADX INFO: renamed from: a */
    public void mo24695a(InterfaceC0107a<Unit> block) {
        Intrinsics.m19859f(block, "block");
        this.run.invoke(block);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ExecutorServiceScheduler(WorkExecutor executor) {
        this(new a(executor));
        Intrinsics.m19859f(executor, "executor");
    }
}
