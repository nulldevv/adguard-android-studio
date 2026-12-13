package androidx.p516lifecycle;

import p215X7.C1827i;
import p215X7.CoroutineScope;
import p215X7.Job3;
import p376m6.Result3;
import p376m6.Unit;
import p426r6.Continuation;
import p426r6.CoroutineContext4;
import p436s6.Intrinsics3;
import p446t6.ContinuationImpl6;
import p446t6.DebugMetadata;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function2;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: androidx.lifecycle.LifecycleCoroutineScope, reason: use source file name */
/* JADX INFO: compiled from: Lifecycle.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b&\u0018\u00002\u00020\u0001B\t\b\u0000¢\u0006\u0004\b\u0002\u0010\u0003J6\u0010\n\u001a\u00020\t2\"\u0010\b\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0004H\u0007ø\u0001\u0000¢\u0006\u0004\b\n\u0010\u000bJ6\u0010\f\u001a\u00020\t2\"\u0010\b\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0004H\u0007ø\u0001\u0000¢\u0006\u0004\b\f\u0010\u000bJ6\u0010\r\u001a\u00020\t2\"\u0010\b\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0004H\u0007ø\u0001\u0000¢\u0006\u0004\b\r\u0010\u000bR\u0014\u0010\u0011\u001a\u00020\u000e8 X \u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0012"}, m19802d2 = {"Landroidx/lifecycle/LifecycleCoroutineScope;", "LX7/G;", "<init>", "()V", "Lkotlin/Function2;", "Lr6/d;", "Lm6/E;", "", "block", "LX7/n0;", "launchWhenCreated", "(Lkotlin/jvm/functions/Function2;)LX7/n0;", "launchWhenStarted", "launchWhenResumed", "Landroidx/lifecycle/Lifecycle;", "getLifecycle$lifecycle_common", "()Landroidx/lifecycle/Lifecycle;", "lifecycle", "lifecycle-common"}, m19803k = 1, m19804mv = {1, 8, 0})
public abstract class Lifecycle2 implements CoroutineScope {

    /* JADX INFO: renamed from: androidx.lifecycle.LifecycleCoroutineScope$launchWhenCreated$1 */
    /* JADX INFO: compiled from: Lifecycle.kt */
    @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m19802d2 = {"LX7/G;", "Lm6/E;", "<anonymous>", "(LX7/G;)V"}, m19803k = 3, m19804mv = {1, 8, 0})
    @DebugMetadata(m24784c = "androidx.lifecycle.LifecycleCoroutineScope$launchWhenCreated$1", m24785f = "Lifecycle.kt", m24786l = {337}, m24787m = "invokeSuspend")
    public static final class C28121 extends ContinuationImpl6 implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function2<CoroutineScope, Continuation<? super Unit>, Object> $block;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C28121(Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super C28121> continuation) {
            super(2, continuation);
            this.$block = function2;
        }

        @Override // p446t6.ContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return Lifecycle2.this.new C28121(this.$block, continuation);
        }

        @Override // p522kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo26418invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C28121) create(coroutineScope, continuation)).invokeSuspend(Unit.f18551a);
        }

        @Override // p446t6.ContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM23916d = Intrinsics3.m23916d();
            int i9 = this.label;
            if (i9 == 0) {
                Result3.m21617b(obj);
                Lifecycle lifecycle$lifecycle_common = Lifecycle2.this.getLifecycle();
                Function2<CoroutineScope, Continuation<? super Unit>, Object> function2 = this.$block;
                this.label = 1;
                if (PausingDispatcher2.whenCreated(lifecycle$lifecycle_common, function2, this) == objM23916d) {
                    return objM23916d;
                }
            } else {
                if (i9 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Result3.m21617b(obj);
            }
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: androidx.lifecycle.LifecycleCoroutineScope$launchWhenResumed$1 */
    /* JADX INFO: compiled from: Lifecycle.kt */
    @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m19802d2 = {"LX7/G;", "Lm6/E;", "<anonymous>", "(LX7/G;)V"}, m19803k = 3, m19804mv = {1, 8, 0})
    @DebugMetadata(m24784c = "androidx.lifecycle.LifecycleCoroutineScope$launchWhenResumed$1", m24785f = "Lifecycle.kt", m24786l = {375}, m24787m = "invokeSuspend")
    public static final class C28131 extends ContinuationImpl6 implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function2<CoroutineScope, Continuation<? super Unit>, Object> $block;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C28131(Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super C28131> continuation) {
            super(2, continuation);
            this.$block = function2;
        }

        @Override // p446t6.ContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return Lifecycle2.this.new C28131(this.$block, continuation);
        }

        @Override // p522kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo26418invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C28131) create(coroutineScope, continuation)).invokeSuspend(Unit.f18551a);
        }

        @Override // p446t6.ContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM23916d = Intrinsics3.m23916d();
            int i9 = this.label;
            if (i9 == 0) {
                Result3.m21617b(obj);
                Lifecycle lifecycle$lifecycle_common = Lifecycle2.this.getLifecycle();
                Function2<CoroutineScope, Continuation<? super Unit>, Object> function2 = this.$block;
                this.label = 1;
                if (PausingDispatcher2.whenResumed(lifecycle$lifecycle_common, function2, this) == objM23916d) {
                    return objM23916d;
                }
            } else {
                if (i9 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Result3.m21617b(obj);
            }
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: androidx.lifecycle.LifecycleCoroutineScope$launchWhenStarted$1 */
    /* JADX INFO: compiled from: Lifecycle.kt */
    @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m19802d2 = {"LX7/G;", "Lm6/E;", "<anonymous>", "(LX7/G;)V"}, m19803k = 3, m19804mv = {1, 8, 0})
    @DebugMetadata(m24784c = "androidx.lifecycle.LifecycleCoroutineScope$launchWhenStarted$1", m24785f = "Lifecycle.kt", m24786l = {356}, m24787m = "invokeSuspend")
    public static final class C28141 extends ContinuationImpl6 implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function2<CoroutineScope, Continuation<? super Unit>, Object> $block;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C28141(Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super C28141> continuation) {
            super(2, continuation);
            this.$block = function2;
        }

        @Override // p446t6.ContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return Lifecycle2.this.new C28141(this.$block, continuation);
        }

        @Override // p522kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo26418invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C28141) create(coroutineScope, continuation)).invokeSuspend(Unit.f18551a);
        }

        @Override // p446t6.ContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM23916d = Intrinsics3.m23916d();
            int i9 = this.label;
            if (i9 == 0) {
                Result3.m21617b(obj);
                Lifecycle lifecycle$lifecycle_common = Lifecycle2.this.getLifecycle();
                Function2<CoroutineScope, Continuation<? super Unit>, Object> function2 = this.$block;
                this.label = 1;
                if (PausingDispatcher2.whenStarted(lifecycle$lifecycle_common, function2, this) == objM23916d) {
                    return objM23916d;
                }
            } else {
                if (i9 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Result3.m21617b(obj);
            }
            return Unit.f18551a;
        }
    }

    @Override // p215X7.CoroutineScope
    public abstract /* synthetic */ CoroutineContext4 getCoroutineContext();

    /* JADX INFO: renamed from: getLifecycle$lifecycle_common */
    public abstract Lifecycle getLifecycle();

    public final Job3 launchWhenCreated(Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object> block) {
        Intrinsics.m19859f(block, "block");
        return C1827i.m7948b(this, null, null, new C28121(block, null), 3, null);
    }

    public final Job3 launchWhenResumed(Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object> block) {
        Intrinsics.m19859f(block, "block");
        return C1827i.m7948b(this, null, null, new C28131(block, null), 3, null);
    }

    public final Job3 launchWhenStarted(Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object> block) {
        Intrinsics.m19859f(block, "block");
        return C1827i.m7948b(this, null, null, new C28141(block, null), 3, null);
    }
}
