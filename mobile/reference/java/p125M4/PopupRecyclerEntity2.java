package p125M4;

import com.adguard.mobile.multikit.common.p300ui.view.construct.ConstructITS;
import p323e7.Unit;
import p488t7.InterfaceC10191o;
import p557N4.C1386x;
import p557N4.RecyclerAdapter;
import p557N4.UniversalViewHolder;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: M4.b, reason: use source file name */
/* JADX INFO: compiled from: PopupRecyclerEntity.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001BG\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002\u0012\u0014\b\u0002\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00060\u0002\u0012\u0014\b\u0002\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00060\u0002¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m34209d2 = {"LM4/b;", "LN4/x;", "Lkotlin/Function1;", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;", "Le7/E;", "block", "", "areItemsTheSame", "areContentsTheSame", "<init>", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class PopupRecyclerEntity2 extends C1386x<PopupRecyclerEntity2> {

    /* JADX INFO: renamed from: M4.b$a */
    /* JADX INFO: compiled from: PopupRecyclerEntity.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"LM4/b;", "it", "", "a", "(LM4/b;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class a extends Lambda implements Function1<PopupRecyclerEntity2, Boolean> {

        /* JADX INFO: renamed from: e */
        public static final a f6785e = new a();

        public a() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(PopupRecyclerEntity2 it) {
            Intrinsics3.m34267g(it, "it");
            return Boolean.FALSE;
        }
    }

    /* JADX INFO: renamed from: M4.b$b */
    /* JADX INFO: compiled from: PopupRecyclerEntity.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"LM4/b;", "it", "", "a", "(LM4/b;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class b extends Lambda implements Function1<PopupRecyclerEntity2, Boolean> {

        /* JADX INFO: renamed from: e */
        public static final b f6786e = new b();

        public b() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(PopupRecyclerEntity2 it) {
            Intrinsics3.m34267g(it, "it");
            return Boolean.FALSE;
        }
    }

    /* JADX INFO: renamed from: M4.b$c */
    /* JADX INFO: compiled from: PopupRecyclerEntity.kt */
    @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;", "view", "LN4/P$b;", "LN4/P;", "<anonymous parameter 1>", "Le7/E;", "a", "(LN4/e0$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class c extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, ConstructITS, RecyclerAdapter.b, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Function1<ConstructITS, Unit> f6787e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public c(Function1<? super ConstructITS, Unit> function1) {
            super(3);
            this.f6787e = function1;
        }

        /* JADX INFO: renamed from: a */
        public final void m7862a(UniversalViewHolder.a aVar, ConstructITS view, RecyclerAdapter.b bVar) {
            Intrinsics3.m34267g(aVar, "$this$null");
            Intrinsics3.m34267g(view, "view");
            Intrinsics3.m34267g(bVar, "<anonymous parameter 1>");
            this.f6787e.invoke(view);
        }

        @Override // p488t7.InterfaceC10191o
        public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, ConstructITS constructITS, RecyclerAdapter.b bVar) {
            m7862a(aVar, constructITS, bVar);
            return Unit.f31232a;
        }
    }

    public /* synthetic */ PopupRecyclerEntity2(Function1 function1, Function1 function2, Function1 function3, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(function1, (i10 & 2) != 0 ? a.f6785e : function2, (i10 & 4) != 0 ? b.f6786e : function3);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PopupRecyclerEntity2(Function1<? super ConstructITS, Unit> block, Function1<? super PopupRecyclerEntity2, Boolean> areItemsTheSame, Function1<? super PopupRecyclerEntity2, Boolean> areContentsTheSame) {
        super(new c(block), null, areItemsTheSame, areContentsTheSame, false, 18, null);
        Intrinsics3.m34267g(block, "block");
        Intrinsics3.m34267g(areItemsTheSame, "areItemsTheSame");
        Intrinsics3.m34267g(areContentsTheSame, "areContentsTheSame");
    }
}
