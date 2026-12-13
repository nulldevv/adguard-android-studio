package androidx.core.view;

import android.view.View;
import android.view.ViewGroup;
import p188U7.Sequence2;
import p188U7.SequenceBuilder2;
import p376m6.Result3;
import p376m6.Unit;
import p426r6.Continuation;
import p436s6.Intrinsics3;
import p446t6.ContinuationImpl5;
import p446t6.DebugMetadata;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: View.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"LU7/j;", "Landroid/view/View;", "Lm6/E;", "<anonymous>", "(LU7/j;)V"}, m19803k = 3, m19804mv = {1, 8, 0})
@DebugMetadata(m24784c = "androidx.core.view.ViewKt$allViews$1", m24785f = "View.kt", m24786l = {409, 411}, m24787m = "invokeSuspend")
public final class ViewKt$allViews$1 extends ContinuationImpl5 implements Function2<SequenceBuilder2<? super View>, Continuation<? super Unit>, Object> {
    final /* synthetic */ View $this_allViews;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ViewKt$allViews$1(View view, Continuation<? super ViewKt$allViews$1> continuation) {
        super(2, continuation);
        this.$this_allViews = view;
    }

    @Override // p446t6.ContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        ViewKt$allViews$1 viewKt$allViews$1 = new ViewKt$allViews$1(this.$this_allViews, continuation);
        viewKt$allViews$1.L$0 = obj;
        return viewKt$allViews$1;
    }

    @Override // p522kotlin.jvm.functions.Function2
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public final Object mo26418invoke(SequenceBuilder2<? super View> sequenceBuilder2, Continuation<? super Unit> continuation) {
        return ((ViewKt$allViews$1) create(sequenceBuilder2, continuation)).invokeSuspend(Unit.f18551a);
    }

    @Override // p446t6.ContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        SequenceBuilder2 sequenceBuilder2;
        Object objM23916d = Intrinsics3.m23916d();
        int i9 = this.label;
        if (i9 != 0) {
            if (i9 == 1) {
                sequenceBuilder2 = (SequenceBuilder2) this.L$0;
                Result3.m21617b(obj);
            } else {
                if (i9 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Result3.m21617b(obj);
            }
            return Unit.f18551a;
        }
        Result3.m21617b(obj);
        sequenceBuilder2 = (SequenceBuilder2) this.L$0;
        View view = this.$this_allViews;
        this.L$0 = sequenceBuilder2;
        this.label = 1;
        if (sequenceBuilder2.mo6863a(view, this) == objM23916d) {
            return objM23916d;
        }
        View view2 = this.$this_allViews;
        if (view2 instanceof ViewGroup) {
            Sequence2<View> descendants = ViewGroup2.getDescendants((ViewGroup) view2);
            this.L$0 = null;
            this.label = 2;
            if (sequenceBuilder2.m6868d(descendants, this) == objM23916d) {
                return objM23916d;
            }
        }
        return Unit.f18551a;
    }
}
