package androidx.core.animation;

import android.animation.Animator;
import p323e7.Unit;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: androidx.core.animation.AnimatorKt, reason: use source file name */
/* JADX INFO: compiled from: Animator.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000e\u001a*\u0010\u0005\u001a\u00020\u0004*\u00020\u00002\u0014\b\u0004\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001H\u0086\b¢\u0006\u0004\b\u0005\u0010\u0006\u001a*\u0010\u0007\u001a\u00020\u0004*\u00020\u00002\u0014\b\u0004\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001H\u0086\b¢\u0006\u0004\b\u0007\u0010\u0006\u001a*\u0010\b\u001a\u00020\u0004*\u00020\u00002\u0014\b\u0004\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001H\u0086\b¢\u0006\u0004\b\b\u0010\u0006\u001a*\u0010\t\u001a\u00020\u0004*\u00020\u00002\u0014\b\u0004\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001H\u0086\b¢\u0006\u0004\b\t\u0010\u0006\u001a%\u0010\u000b\u001a\u00020\n*\u00020\u00002\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001¢\u0006\u0004\b\u000b\u0010\f\u001a%\u0010\r\u001a\u00020\n*\u00020\u00002\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001¢\u0006\u0004\b\r\u0010\f\u001al\u0010\u0012\u001a\u00020\u0004*\u00020\u00002\u0014\b\u0006\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u00012\u0014\b\u0006\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u00012\u0014\b\u0006\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u00012\u0014\b\u0006\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001H\u0086\b¢\u0006\u0004\b\u0012\u0010\u0013\u001a=\u0010\u0016\u001a\u00020\n*\u00020\u00002\u0014\b\u0002\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u00012\u0014\b\u0002\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001¢\u0006\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m34209d2 = {"Landroid/animation/Animator;", "Lkotlin/Function1;", "Le7/E;", "action", "Landroid/animation/Animator$AnimatorListener;", "doOnEnd", "(Landroid/animation/Animator;Lkotlin/jvm/functions/Function1;)Landroid/animation/Animator$AnimatorListener;", "doOnStart", "doOnCancel", "doOnRepeat", "Landroid/animation/Animator$AnimatorPauseListener;", "doOnResume", "(Landroid/animation/Animator;Lkotlin/jvm/functions/Function1;)Landroid/animation/Animator$AnimatorPauseListener;", "doOnPause", "onEnd", "onStart", "onCancel", "onRepeat", "addListener", "(Landroid/animation/Animator;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Landroid/animation/Animator$AnimatorListener;", "onResume", "onPause", "addPauseListener", "(Landroid/animation/Animator;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Landroid/animation/Animator$AnimatorPauseListener;", "core-ktx_release"}, m34210k = 2, m34211mv = {1, 8, 0})
public final class Animator {

    /* JADX INFO: renamed from: androidx.core.animation.AnimatorKt$addListener$1 */
    /* JADX INFO: compiled from: Animator.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Landroid/animation/Animator;", "it", "Le7/E;", "invoke", "(Landroid/animation/Animator;)V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 8, 0})
    public static final class C31071 extends Lambda implements Function1<android.animation.Animator, Unit> {
        public static final C31071 INSTANCE = new C31071();

        public C31071() {
            super(1);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(android.animation.Animator animator) {
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(android.animation.Animator animator) {
            invoke2(animator);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: androidx.core.animation.AnimatorKt$addListener$2 */
    /* JADX INFO: compiled from: Animator.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Landroid/animation/Animator;", "it", "Le7/E;", "invoke", "(Landroid/animation/Animator;)V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 8, 0})
    public static final class C31082 extends Lambda implements Function1<android.animation.Animator, Unit> {
        public static final C31082 INSTANCE = new C31082();

        public C31082() {
            super(1);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(android.animation.Animator animator) {
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(android.animation.Animator animator) {
            invoke2(animator);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: androidx.core.animation.AnimatorKt$addListener$3 */
    /* JADX INFO: compiled from: Animator.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Landroid/animation/Animator;", "it", "Le7/E;", "invoke", "(Landroid/animation/Animator;)V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 8, 0})
    public static final class C31093 extends Lambda implements Function1<android.animation.Animator, Unit> {
        public static final C31093 INSTANCE = new C31093();

        public C31093() {
            super(1);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(android.animation.Animator animator) {
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(android.animation.Animator animator) {
            invoke2(animator);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: androidx.core.animation.AnimatorKt$addListener$4 */
    /* JADX INFO: compiled from: Animator.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Landroid/animation/Animator;", "it", "Le7/E;", "invoke", "(Landroid/animation/Animator;)V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 8, 0})
    public static final class C31104 extends Lambda implements Function1<android.animation.Animator, Unit> {
        public static final C31104 INSTANCE = new C31104();

        public C31104() {
            super(1);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(android.animation.Animator animator) {
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(android.animation.Animator animator) {
            invoke2(animator);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: androidx.core.animation.AnimatorKt$addPauseListener$1 */
    /* JADX INFO: compiled from: Animator.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Landroid/animation/Animator;", "it", "Le7/E;", "invoke", "(Landroid/animation/Animator;)V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 8, 0})
    public static final class C31111 extends Lambda implements Function1<android.animation.Animator, Unit> {
        public static final C31111 INSTANCE = new C31111();

        public C31111() {
            super(1);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(android.animation.Animator animator) {
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(android.animation.Animator animator) {
            invoke2(animator);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: androidx.core.animation.AnimatorKt$addPauseListener$2 */
    /* JADX INFO: compiled from: Animator.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Landroid/animation/Animator;", "it", "Le7/E;", "invoke", "(Landroid/animation/Animator;)V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 8, 0})
    public static final class C31122 extends Lambda implements Function1<android.animation.Animator, Unit> {
        public static final C31122 INSTANCE = new C31122();

        public C31122() {
            super(1);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(android.animation.Animator animator) {
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(android.animation.Animator animator) {
            invoke2(animator);
            return Unit.f31232a;
        }
    }

    public static final android.animation.Animator.AnimatorListener addListener(android.animation.Animator animator, Function1<? super android.animation.Animator, Unit> function1, Function1<? super android.animation.Animator, Unit> function2, Function1<? super android.animation.Animator, Unit> function3, Function1<? super android.animation.Animator, Unit> function4) {
        Animator2 animator2 = new Animator2(function4, function1, function3, function2);
        animator.addListener(animator2);
        return animator2;
    }

    public static /* synthetic */ android.animation.Animator.AnimatorListener addListener$default(android.animation.Animator animator, Function1 function1, Function1 function2, Function1 function3, Function1 function4, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            function1 = C31071.INSTANCE;
        }
        if ((i10 & 2) != 0) {
            function2 = C31082.INSTANCE;
        }
        if ((i10 & 4) != 0) {
            function3 = C31093.INSTANCE;
        }
        if ((i10 & 8) != 0) {
            function4 = C31104.INSTANCE;
        }
        Animator2 animator2 = new Animator2(function4, function1, function3, function2);
        animator.addListener(animator2);
        return animator2;
    }

    public static final android.animation.Animator.AnimatorPauseListener addPauseListener(android.animation.Animator animator, final Function1<? super android.animation.Animator, Unit> function1, final Function1<? super android.animation.Animator, Unit> function2) {
        android.animation.Animator.AnimatorPauseListener animatorPauseListener = new android.animation.Animator.AnimatorPauseListener() { // from class: androidx.core.animation.AnimatorKt$addPauseListener$listener$1
            @Override // android.animation.Animator.AnimatorPauseListener
            public void onAnimationPause(Animator animator2) {
                function2.invoke(animator2);
            }

            @Override // android.animation.Animator.AnimatorPauseListener
            public void onAnimationResume(Animator animator2) {
                function1.invoke(animator2);
            }
        };
        animator.addPauseListener(animatorPauseListener);
        return animatorPauseListener;
    }

    public static /* synthetic */ android.animation.Animator.AnimatorPauseListener addPauseListener$default(android.animation.Animator animator, Function1 function1, Function1 function2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            function1 = C31111.INSTANCE;
        }
        if ((i10 & 2) != 0) {
            function2 = C31122.INSTANCE;
        }
        return addPauseListener(animator, function1, function2);
    }

    public static final android.animation.Animator.AnimatorListener doOnCancel(android.animation.Animator animator, final Function1<? super android.animation.Animator, Unit> function1) {
        android.animation.Animator.AnimatorListener animatorListener = new android.animation.Animator.AnimatorListener() { // from class: androidx.core.animation.AnimatorKt$doOnCancel$$inlined$addListener$default$1
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator2) {
                function1.invoke(animator2);
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator2) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator2) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator2) {
            }
        };
        animator.addListener(animatorListener);
        return animatorListener;
    }

    public static final android.animation.Animator.AnimatorListener doOnEnd(android.animation.Animator animator, final Function1<? super android.animation.Animator, Unit> function1) {
        android.animation.Animator.AnimatorListener animatorListener = new android.animation.Animator.AnimatorListener() { // from class: androidx.core.animation.AnimatorKt$doOnEnd$$inlined$addListener$default$1
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator2) {
                function1.invoke(animator2);
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator2) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator2) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator2) {
            }
        };
        animator.addListener(animatorListener);
        return animatorListener;
    }

    public static final android.animation.Animator.AnimatorPauseListener doOnPause(android.animation.Animator animator, Function1<? super android.animation.Animator, Unit> function1) {
        return addPauseListener$default(animator, null, function1, 1, null);
    }

    public static final android.animation.Animator.AnimatorListener doOnRepeat(android.animation.Animator animator, final Function1<? super android.animation.Animator, Unit> function1) {
        android.animation.Animator.AnimatorListener animatorListener = new android.animation.Animator.AnimatorListener() { // from class: androidx.core.animation.AnimatorKt$doOnRepeat$$inlined$addListener$default$1
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator2) {
                function1.invoke(animator2);
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator2) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator2) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator2) {
            }
        };
        animator.addListener(animatorListener);
        return animatorListener;
    }

    public static final android.animation.Animator.AnimatorPauseListener doOnResume(android.animation.Animator animator, Function1<? super android.animation.Animator, Unit> function1) {
        return addPauseListener$default(animator, function1, null, 2, null);
    }

    public static final android.animation.Animator.AnimatorListener doOnStart(android.animation.Animator animator, final Function1<? super android.animation.Animator, Unit> function1) {
        android.animation.Animator.AnimatorListener animatorListener = new android.animation.Animator.AnimatorListener() { // from class: androidx.core.animation.AnimatorKt$doOnStart$$inlined$addListener$default$1
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator2) {
                function1.invoke(animator2);
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator2) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator2) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator2) {
            }
        };
        animator.addListener(animatorListener);
        return animatorListener;
    }
}
