package p494u2;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import androidx.core.text.HtmlCompat;
import java.util.Arrays;
import p315e.C7990f;
import p315e.C7991g;
import p315e.C7996l;
import p323e7.Unit;
import p343g5.Navigation2;
import p488t7.InterfaceC10191o;
import p557N4.AbstractC1350S;
import p557N4.RecyclerAdapter;
import p557N4.UniversalViewHolder;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: u2.b, reason: use source file name */
/* JADX INFO: compiled from: RelatedToAnnoyanceFiltersConsentExtensions.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m34209d2 = {"Lu2/b;", "LN4/S;", "", "filterPolicyLink", "<init>", "(Ljava/lang/String;)V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class RelatedToAnnoyanceFiltersConsentExtensions extends AbstractC1350S<RelatedToAnnoyanceFiltersConsentExtensions> {

    /* JADX INFO: renamed from: u2.b$a */
    /* JADX INFO: compiled from: RelatedToAnnoyanceFiltersConsentExtensions.kt */
    @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Landroid/view/View;", "view", "LN4/P$b;", "LN4/P;", "<anonymous parameter 1>", "Le7/E;", "b", "(LN4/e0$a;Landroid/view/View;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, View, RecyclerAdapter.b, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f40137e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str) {
            super(3);
            this.f40137e = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: c */
        public static final void m38279c(View view, String filterPolicyLink, View view2) {
            Intrinsics3.m34267g(view, "$view");
            Intrinsics3.m34267g(filterPolicyLink, "$filterPolicyLink");
            Navigation2 navigation2 = Navigation2.f32346a;
            Context context = view.getContext();
            Intrinsics3.m34266f(context, "getContext(...)");
            Navigation2.m29027F(navigation2, context, filterPolicyLink, null, false, 12, null);
        }

        /* JADX INFO: renamed from: b */
        public final void m38280b(UniversalViewHolder.a aVar, final View view, RecyclerAdapter.b bVar) {
            Intrinsics3.m34267g(aVar, "$this$null");
            Intrinsics3.m34267g(view, "view");
            Intrinsics3.m34267g(bVar, "<anonymous parameter 1>");
            TextView textView = (TextView) view.findViewById(C7990f.f27696M3);
            Context context = view.getContext();
            Intrinsics3.m34266f(context, "getContext(...)");
            int i10 = C7996l.f28623C1;
            textView.setText(i10 == 0 ? null : HtmlCompat.fromHtml(context.getString(i10, Arrays.copyOf(new Object[]{"filterPolicy"}, 1)), 63));
            final String str = this.f40137e;
            textView.setOnClickListener(new View.OnClickListener() { // from class: u2.a
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    RelatedToAnnoyanceFiltersConsentExtensions.a.m38279c(view, str, view2);
                }
            });
        }

        @Override // p488t7.InterfaceC10191o
        public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, View view, RecyclerAdapter.b bVar) {
            m38280b(aVar, view, bVar);
            return Unit.f31232a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RelatedToAnnoyanceFiltersConsentExtensions(String filterPolicyLink) {
        super(C7991g.f28293Z4, new a(filterPolicyLink), null, null, null, false, 60, null);
        Intrinsics3.m34267g(filterPolicyLink, "filterPolicyLink");
    }
}
