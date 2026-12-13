package p511L3;

import android.view.View;
import androidx.annotation.LayoutRes;
import com.adguard.mobile.multikit.common.p274ui.view.construct.ConstructITI;
import p016B6.InterfaceC0107a;
import p016B6.InterfaceC0121o;
import p376m6.Unit;
import p511L3.RecyclerEntities2;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: L3.h, reason: use source file name */
/* JADX INFO: compiled from: RecyclerEntities.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0016\u0018\u0000*\u000e\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00002\b\u0012\u0004\u0012\u00028\u00000\u0002B\u0085\u0001\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0003\u0012&\u0010\f\u001a\"\u0012\b\u0012\u00060\u0006R\u00020\u0007\u0012\u0004\u0012\u00020\b\u0012\b\u0012\u00060\tR\u00020\n\u0012\u0004\u0012\u00020\u000b0\u0005\u0012\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\r\u0012\u0016\b\u0002\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000f\u0012\u0016\b\u0002\u0010\u0012\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000f\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0010¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, m19802d2 = {"LL3/h;", "T", "LL3/p;", "", "layoutId", "Lkotlin/Function3;", "LL3/v$a;", "LL3/v;", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;", "LL3/n$b;", "LL3/n;", "Lm6/E;", "bindViewHolder", "Lkotlin/Function0;", "copy", "Lkotlin/Function1;", "", "areItemsTheSame", "areContentsTheSame", "isVisibleForTalkBack", "<init>", "(ILB6/o;LB6/a;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Z)V", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public class RecyclerEntities2<T extends RecyclerEntities2<T>> extends RecyclerEntities3<T> {

    /* JADX INFO: renamed from: L3.h$a */
    /* JADX INFO: compiled from: RecyclerEntities.kt */
    @Metadata(m19801d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\n\u001a\u00020\t\"\u000e\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u0000*\u00060\u0002R\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00042\n\u0010\b\u001a\u00060\u0006R\u00020\u0007H\n¢\u0006\u0004\b\n\u0010\u000b"}, m19802d2 = {"LL3/h;", "T", "LL3/v$a;", "LL3/v;", "Landroid/view/View;", "view", "LL3/n$b;", "LL3/n;", "assistant", "Lm6/E;", "a", "(LL3/v$a;Landroid/view/View;LL3/n$b;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class a extends Lambda implements InterfaceC0121o<UniversalViewHolder.a, View, RecyclerAdapter.b, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC0121o<UniversalViewHolder.a, ConstructITI, RecyclerAdapter.b, Unit> f2889e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(InterfaceC0121o<? super UniversalViewHolder.a, ? super ConstructITI, ? super RecyclerAdapter.b, Unit> interfaceC0121o) {
            super(3);
            this.f2889e = interfaceC0121o;
        }

        /* JADX INFO: renamed from: a */
        public final void m3538a(UniversalViewHolder.a aVar, View view, RecyclerAdapter.b assistant) {
            Intrinsics.m19859f(aVar, "$this$null");
            Intrinsics.m19859f(view, "view");
            Intrinsics.m19859f(assistant, "assistant");
            ConstructITI constructITI = view instanceof ConstructITI ? (ConstructITI) view : null;
            if (constructITI != null) {
                this.f2889e.invoke(aVar, constructITI, assistant);
            }
        }

        @Override // p016B6.InterfaceC0121o
        public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, View view, RecyclerAdapter.b bVar) {
            m3538a(aVar, view, bVar);
            return Unit.f18551a;
        }
    }

    public /* synthetic */ RecyclerEntities2(int i9, InterfaceC0121o interfaceC0121o, InterfaceC0107a interfaceC0107a, Function1 function1, Function1 function2, boolean z9, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(i9, interfaceC0121o, (i10 & 4) != 0 ? null : interfaceC0107a, (i10 & 8) != 0 ? null : function1, (i10 & 16) != 0 ? null : function2, (i10 & 32) != 0 ? true : z9);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecyclerEntities2(@LayoutRes int i9, InterfaceC0121o<? super UniversalViewHolder.a, ? super ConstructITI, ? super RecyclerAdapter.b, Unit> bindViewHolder, InterfaceC0107a<? extends T> interfaceC0107a, Function1<? super T, Boolean> function1, Function1<? super T, Boolean> function2, boolean z9) {
        super(i9, new a(bindViewHolder), interfaceC0107a, function1, function2, z9);
        Intrinsics.m19859f(bindViewHolder, "bindViewHolder");
    }
}
