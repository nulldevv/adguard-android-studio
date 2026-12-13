package p527x2;

import android.view.View;
import android.widget.TextView;
import p171R0.PromotionCampaign;
import p225W4.VisibilityExtensions;
import p315e.C7990f;
import p323e7.Unit;
import p488t7.InterfaceC10177a;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: x2.b, reason: use source file name */
/* JADX INFO: compiled from: PromotionBanner.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00052\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0014\u0010\u0012\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0013\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0011¨\u0006\u0014"}, m34209d2 = {"Lx2/b;", "", "Landroid/view/View;", "banner", "Lkotlin/Function0;", "Le7/E;", "onClose", "<init>", "(Landroid/view/View;Lt7/a;)V", "LR0/a;", "campaign", "c", "(LR0/a;)V", "a", "Landroid/view/View;", "Landroid/widget/TextView;", "b", "Landroid/widget/TextView;", "title", "subtitle", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class PromotionBanner {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final View banner;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final TextView title;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final TextView subtitle;

    public PromotionBanner(View banner, final InterfaceC10177a<Unit> onClose) {
        Intrinsics3.m34267g(banner, "banner");
        Intrinsics3.m34267g(onClose, "onClose");
        this.banner = banner;
        View viewFindViewById = banner.findViewById(C7990f.f28133z9);
        Intrinsics3.m34266f(viewFindViewById, "findViewById(...)");
        this.title = (TextView) viewFindViewById;
        View viewFindViewById2 = banner.findViewById(C7990f.f27946i9);
        Intrinsics3.m34266f(viewFindViewById2, "findViewById(...)");
        this.subtitle = (TextView) viewFindViewById2;
        banner.findViewById(C7990f.f27568A7).setOnClickListener(new View.OnClickListener() { // from class: x2.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PromotionBanner.m39789b(onClose, view);
            }
        });
    }

    /* JADX INFO: renamed from: b */
    public static final void m39789b(InterfaceC10177a onClose, View view) {
        Intrinsics3.m34267g(onClose, "$onClose");
        onClose.invoke();
    }

    /* JADX INFO: renamed from: c */
    public final void m39790c(PromotionCampaign campaign) {
        if (campaign == null) {
            VisibilityExtensions.m13035b(this.banner, false, 1, null);
            return;
        }
        this.title.setText(campaign.getTitle());
        this.subtitle.setText(campaign.getSubtitle());
        VisibilityExtensions.m13036c(this.banner);
    }
}
