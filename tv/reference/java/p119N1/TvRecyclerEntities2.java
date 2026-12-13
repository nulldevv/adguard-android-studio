package p119N1;

import android.view.View;
import com.adguard.mobile.multikit.common.p274ui.view.construct.p276tv.TvConstructITC;
import p016B6.InterfaceC0107a;
import p016B6.InterfaceC0121o;
import p119N1.TvRecyclerEntities2;
import p289e.C5311f;
import p376m6.Unit;
import p511L3.RecyclerAdapter;
import p511L3.RecyclerEntities3;
import p511L3.UniversalViewHolder;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: N1.b, reason: use source file name */
/* JADX INFO: compiled from: TvRecyclerEntities.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0016\u0018\u0000*\u000e\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00002\b\u0012\u0004\u0012\u00028\u00000\u0002Bq\u0012&\u0010\n\u001a\"\u0012\b\u0012\u00060\u0004R\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0012\b\u0012\u00060\u0007R\u00020\b\u0012\u0004\u0012\u00020\t0\u0003\u0012\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u000b\u0012\u0016\b\u0002\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r\u0012\u0016\b\u0002\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, m19802d2 = {"LN1/b;", "T", "LL3/p;", "Lkotlin/Function3;", "LL3/v$a;", "LL3/v;", "Lcom/adguard/mobile/multikit/common/ui/view/construct/tv/TvConstructITC;", "LL3/n$b;", "LL3/n;", "Lm6/E;", "bindViewHolder", "Lkotlin/Function0;", "copy", "Lkotlin/Function1;", "", "areItemsTheSame", "areContentsTheSame", "<init>", "(LB6/o;LB6/a;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public class TvRecyclerEntities2<T extends TvRecyclerEntities2<T>> extends RecyclerEntities3<T> {

    /* JADX INFO: renamed from: N1.b$a */
    /* JADX INFO: compiled from: TvRecyclerEntities.kt */
    @Metadata(m19801d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\n\u001a\u00020\t\"\u000e\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u0000*\u00060\u0002R\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00042\n\u0010\b\u001a\u00060\u0006R\u00020\u0007H\n¢\u0006\u0004\b\n\u0010\u000b"}, m19802d2 = {"LN1/b;", "T", "LL3/v$a;", "LL3/v;", "Landroid/view/View;", "view", "LL3/n$b;", "LL3/n;", "assistant", "Lm6/E;", "a", "(LL3/v$a;Landroid/view/View;LL3/n$b;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class a extends Lambda implements InterfaceC0121o<UniversalViewHolder.a, View, RecyclerAdapter.b, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC0121o<UniversalViewHolder.a, TvConstructITC, RecyclerAdapter.b, Unit> f3767e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(InterfaceC0121o<? super UniversalViewHolder.a, ? super TvConstructITC, ? super RecyclerAdapter.b, Unit> interfaceC0121o) {
            super(3);
            this.f3767e = interfaceC0121o;
        }

        /* JADX INFO: renamed from: a */
        public final void m4507a(UniversalViewHolder.a aVar, View view, RecyclerAdapter.b assistant) {
            Intrinsics.m19859f(aVar, "$this$null");
            Intrinsics.m19859f(view, "view");
            Intrinsics.m19859f(assistant, "assistant");
            TvConstructITC tvConstructITC = view instanceof TvConstructITC ? (TvConstructITC) view : null;
            if (tvConstructITC != null) {
                this.f3767e.invoke(aVar, tvConstructITC, assistant);
            }
        }

        @Override // p016B6.InterfaceC0121o
        public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, View view, RecyclerAdapter.b bVar) {
            m4507a(aVar, view, bVar);
            return Unit.f18551a;
        }
    }

    public /* synthetic */ TvRecyclerEntities2(InterfaceC0121o interfaceC0121o, InterfaceC0107a interfaceC0107a, Function1 function1, Function1 function2, int i9, DefaultConstructorMarker defaultConstructorMarker) {
        this(interfaceC0121o, (i9 & 2) != 0 ? null : interfaceC0107a, (i9 & 4) != 0 ? null : function1, (i9 & 8) != 0 ? null : function2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TvRecyclerEntities2(InterfaceC0121o<? super UniversalViewHolder.a, ? super TvConstructITC, ? super RecyclerAdapter.b, Unit> bindViewHolder, InterfaceC0107a<? extends T> interfaceC0107a, Function1<? super T, Boolean> function1, Function1<? super T, Boolean> function2) {
        super(C5311f.f12448o0, new a(bindViewHolder), interfaceC0107a, function1, function2, false, 32, null);
        Intrinsics.m19859f(bindViewHolder, "bindViewHolder");
    }
}
