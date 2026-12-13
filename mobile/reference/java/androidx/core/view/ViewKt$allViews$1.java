package androidx.core.view;

import android.view.View;
import android.view.ViewGroup;
import p129M8.Sequence2;
import p129M8.SequenceBuilder2;
import p323e7.Result3;
import p323e7.Unit;
import p378j7.Continuation;
import p389k7.Intrinsics2;
import p400l7.ContinuationImpl5;
import p400l7.DebugMetadata;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: View.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"LM8/j;", "Landroid/view/View;", "Le7/E;", "<anonymous>", "(LM8/j;)V"}, m34210k = 3, m34211mv = {1, 8, 0})
@DebugMetadata(m34385c = "androidx.core.view.ViewKt$allViews$1", m34386f = "View.kt", m34387l = {409, 411}, m34388m = "invokeSuspend")
public final class ViewKt$allViews$1 extends ContinuationImpl5 implements Function2<SequenceBuilder2<? super View>, Continuation<? super Unit>, Object> {
    final /* synthetic */ View $this_allViews;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ViewKt$allViews$1(View view, Continuation<? super ViewKt$allViews$1> continuation) {
        super(2, continuation);
        this.$this_allViews = view;
    }

    @Override // p400l7.ContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        ViewKt$allViews$1 viewKt$allViews$1 = new ViewKt$allViews$1(this.$this_allViews, continuation);
        viewKt$allViews$1.L$0 = obj;
        return viewKt$allViews$1;
    }

    @Override // p568kotlin.jvm.functions.Function2
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public final Object mo40893invoke(SequenceBuilder2<? super View> sequenceBuilder2, Continuation<? super Unit> continuation) {
        return ((ViewKt$allViews$1) create(sequenceBuilder2, continuation)).invokeSuspend(Unit.f31232a);
    }

    @Override // p400l7.ContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        SequenceBuilder2 sequenceBuilder2;
        Object objM33856d = Intrinsics2.m33856d();
        int i10 = this.label;
        if (i10 != 0) {
            if (i10 == 1) {
                sequenceBuilder2 = (SequenceBuilder2) this.L$0;
                Result3.m27673b(obj);
            } else {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Result3.m27673b(obj);
            }
            return Unit.f31232a;
        }
        Result3.m27673b(obj);
        sequenceBuilder2 = (SequenceBuilder2) this.L$0;
        View view = this.$this_allViews;
        this.L$0 = sequenceBuilder2;
        this.label = 1;
        if (sequenceBuilder2.mo8173a(view, this) == objM33856d) {
            return objM33856d;
        }
        View view2 = this.$this_allViews;
        if (view2 instanceof ViewGroup) {
            Sequence2<View> descendants = ViewGroup2.getDescendants((ViewGroup) view2);
            this.L$0 = null;
            this.label = 2;
            if (sequenceBuilder2.m8178b(descendants, this) == objM33856d) {
                return objM33856d;
            }
        }
        return Unit.f31232a;
    }
}
