package p494u2;

import android.view.View;
import android.widget.TextView;
import p315e.C7990f;
import p315e.C7991g;
import p315e.C7996l;
import p323e7.Unit;
import p488t7.InterfaceC10191o;
import p557N4.AbstractC1350S;
import p557N4.RecyclerAdapter;
import p557N4.UniversalViewHolder;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: u2.c, reason: use source file name */
/* JADX INFO: compiled from: RelatedToAnnoyanceFiltersConsentExtensions.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m34209d2 = {"Lu2/c;", "LN4/S;", "", "filtersCount", "<init>", "(I)V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class RelatedToAnnoyanceFiltersConsentExtensions2 extends AbstractC1350S<RelatedToAnnoyanceFiltersConsentExtensions2> {

    /* JADX INFO: renamed from: u2.c$a */
    /* JADX INFO: compiled from: RelatedToAnnoyanceFiltersConsentExtensions.kt */
    @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Landroid/view/View;", "view", "LN4/P$b;", "LN4/P;", "<anonymous parameter 1>", "Le7/E;", "a", "(LN4/e0$a;Landroid/view/View;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, View, RecyclerAdapter.b, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ int f40138e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(int i10) {
            super(3);
            this.f40138e = i10;
        }

        /* JADX INFO: renamed from: a */
        public final void m38281a(UniversalViewHolder.a aVar, View view, RecyclerAdapter.b bVar) {
            Intrinsics3.m34267g(aVar, "$this$null");
            Intrinsics3.m34267g(view, "view");
            Intrinsics3.m34267g(bVar, "<anonymous parameter 1>");
            ((TextView) view.findViewById(C7990f.f27665J5)).setText(view.getContext().getString(this.f40138e == 1 ? C7996l.f28709E1 : C7996l.f28666D1));
        }

        @Override // p488t7.InterfaceC10191o
        public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, View view, RecyclerAdapter.b bVar) {
            m38281a(aVar, view, bVar);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: u2.c$b */
    /* JADX INFO: compiled from: RelatedToAnnoyanceFiltersConsentExtensions.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lu2/c;", "it", "", "a", "(Lu2/c;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class b extends Lambda implements Function1<RelatedToAnnoyanceFiltersConsentExtensions2, Boolean> {

        /* JADX INFO: renamed from: e */
        public static final b f40139e = new b();

        public b() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(RelatedToAnnoyanceFiltersConsentExtensions2 it) {
            Intrinsics3.m34267g(it, "it");
            return Boolean.TRUE;
        }
    }

    /* JADX INFO: renamed from: u2.c$c */
    /* JADX INFO: compiled from: RelatedToAnnoyanceFiltersConsentExtensions.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lu2/c;", "it", "", "a", "(Lu2/c;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class c extends Lambda implements Function1<RelatedToAnnoyanceFiltersConsentExtensions2, Boolean> {

        /* JADX INFO: renamed from: e */
        public static final c f40140e = new c();

        public c() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(RelatedToAnnoyanceFiltersConsentExtensions2 it) {
            Intrinsics3.m34267g(it, "it");
            return Boolean.TRUE;
        }
    }

    public RelatedToAnnoyanceFiltersConsentExtensions2(int i10) {
        super(C7991g.f28287Y4, new a(i10), null, b.f40139e, c.f40140e, false, 36, null);
    }
}
