package p451q3;

import p323e7.Unit;
import p407m3.WorkExecutor;
import p488t7.InterfaceC10177a;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.FunctionReferenceImpl;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: q3.a, reason: use source file name */
/* JADX INFO: compiled from: ExecutorServiceScheduler.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B#\b\u0002\u0012\u0018\u0010\u0005\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0004\u0012\u00020\u00040\u0002¢\u0006\u0004\b\u0006\u0010\u0007B\u0011\b\u0016\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u0006\u0010\nJ\u001d\u0010\f\u001a\u00020\u00042\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u0016¢\u0006\u0004\b\f\u0010\rR&\u0010\u0005\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0004\u0012\u00020\u00040\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u000e¨\u0006\u000f"}, m34209d2 = {"Lq3/a;", "Lq3/b;", "Lkotlin/Function1;", "Lkotlin/Function0;", "Le7/E;", "run", "<init>", "(Lkotlin/jvm/functions/Function1;)V", "Lm3/P;", "executor", "(Lm3/P;)V", "block", "a", "(Lt7/a;)V", "Lkotlin/jvm/functions/Function1;", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class ExecutorServiceScheduler implements Scheduler3 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Function1<InterfaceC10177a<Unit>, Unit> run;

    /* JADX INFO: renamed from: q3.a$a */
    /* JADX INFO: compiled from: ExecutorServiceScheduler.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class a extends FunctionReferenceImpl implements Function1<InterfaceC10177a<? extends Unit>, Unit> {
        public a(Object obj) {
            super(1, obj, WorkExecutor.class, "execute", "execute(Lkotlin/jvm/functions/Function0;)V", 0);
        }

        /* JADX INFO: renamed from: b */
        public final void m37469b(InterfaceC10177a<Unit> p10) {
            Intrinsics3.m34267g(p10, "p0");
            ((WorkExecutor) this.receiver).mo34931d(p10);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC10177a<? extends Unit> interfaceC10177a) {
            m37469b(interfaceC10177a);
            return Unit.f31232a;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ExecutorServiceScheduler(Function1<? super InterfaceC10177a<Unit>, Unit> function1) {
        this.run = function1;
    }

    @Override // p451q3.Scheduler3
    /* JADX INFO: renamed from: a */
    public void mo37468a(InterfaceC10177a<Unit> block) {
        Intrinsics3.m34267g(block, "block");
        this.run.invoke(block);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ExecutorServiceScheduler(WorkExecutor executor) {
        this(new a(executor));
        Intrinsics3.m34267g(executor, "executor");
    }
}
