package com.adguard.android.p298ui.fragment.paywall;

import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.ScrollView;
import androidx.fragment.app.FragmentActivity;
import com.adguard.android.p298ui.fragment.paywall.PaywallAllFeaturesFragment;
import p171R0.PromotionCampaign;
import p212V1.BasePaywallFragment;
import p225W4.ShadowExtensions2;
import p225W4.VisibilityExtensions;
import p315e.C7990f;
import p315e.C7991g;
import p315e.C7996l;
import p323e7.Unit;
import p354h5.Animation;
import p488t7.InterfaceC10177a;
import p527x2.PromotionBanner;
import p544z.EventName2;
import p554I2.PromoViewModel;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: PaywallAllFeaturesFragment.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\u000b\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0014¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\r\u0010\u0003J\u0017\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u000e\u0010\bJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0014¢\u0006\u0004\b\u0010\u0010\u0011J/\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0017\u0010\u0018R\u0018\u0010\u001c\u001a\u0004\u0018\u00010\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0018\u0010 \u001a\u0004\u0018\u00010\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001f¨\u0006!"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/paywall/PaywallAllFeaturesFragment;", "LV1/e;", "<init>", "()V", "Landroid/view/View;", "view", "Le7/E;", "M", "(Landroid/view/View;)V", "LI2/T$c;", "promotion", "B", "(LI2/T$c;)V", "onDestroyView", "L", "", "w", "()I", "Landroid/widget/Button;", "positiveButton", "neutralButton", "alreadyPurchasedButton", "preloader", "A", "(Landroid/widget/Button;Landroid/widget/Button;Landroid/widget/Button;Landroid/view/View;)V", "Landroid/widget/ScrollView;", "p", "Landroid/widget/ScrollView;", "scrollView", "Lx2/b;", "q", "Lx2/b;", "promotionBanner", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class PaywallAllFeaturesFragment extends BasePaywallFragment {

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public ScrollView scrollView;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public PromotionBanner promotionBanner;

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.paywall.PaywallAllFeaturesFragment$a */
    /* JADX INFO: compiled from: PaywallAllFeaturesFragment.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4997a extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Button f17500i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ Button f17501j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ Button f17502k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4997a(Button button, Button button2, Button button3) {
            super(0);
            this.f17500i = button;
            this.f17501j = button2;
            this.f17502k = button3;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            PaywallAllFeaturesFragment paywallAllFeaturesFragment = PaywallAllFeaturesFragment.this;
            paywallAllFeaturesFragment.m12131J(this.f17500i, paywallAllFeaturesFragment.mo12138w());
            VisibilityExtensions.m13035b(this.f17501j, false, 1, null);
            PaywallAllFeaturesFragment.this.m12128E(this.f17502k);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.paywall.PaywallAllFeaturesFragment$b */
    /* JADX INFO: compiled from: PaywallAllFeaturesFragment.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4998b extends Lambda implements InterfaceC10177a<Unit> {
        public C4998b() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            PaywallAllFeaturesFragment.this.m12139x().m5202m();
        }
    }

    public PaywallAllFeaturesFragment() {
        super(C7991g.f28387n1);
    }

    /* JADX INFO: renamed from: R */
    public static final void m18508R(PaywallAllFeaturesFragment this$0, View view) {
        Intrinsics3.m34267g(this$0, "this$0");
        this$0.m12139x().m7880a(EventName2.CloseSellingScreen, this$0.m12136u());
        FragmentActivity activity = this$0.getActivity();
        if (activity != null) {
            activity.finish();
        }
    }

    @Override // p212V1.BasePaywallFragment
    /* JADX INFO: renamed from: A */
    public void mo12124A(Button positiveButton, Button neutralButton, Button alreadyPurchasedButton, View preloader) {
        Intrinsics3.m34267g(positiveButton, "positiveButton");
        Intrinsics3.m34267g(neutralButton, "neutralButton");
        Intrinsics3.m34267g(alreadyPurchasedButton, "alreadyPurchasedButton");
        Intrinsics3.m34267g(preloader, "preloader");
        Animation.f32811a.m29574o(new View[]{preloader}, true, new View[]{positiveButton, neutralButton, alreadyPurchasedButton}, true, new C4997a(positiveButton, neutralButton, alreadyPurchasedButton));
    }

    @Override // p212V1.BasePaywallFragment
    /* JADX INFO: renamed from: B */
    public void mo12125B(PromoViewModel.PromotionConfig promotion) {
        PromotionCampaign campaign;
        PromotionBanner promotionBanner = this.promotionBanner;
        if (promotionBanner != null) {
            PromotionCampaign promotionCampaign = null;
            if (promotion != null && (campaign = promotion.getCampaign()) != null && !promotion.getBannerClosed()) {
                promotionCampaign = campaign;
            }
            promotionBanner.m39790c(promotionCampaign);
        }
    }

    @Override // p212V1.BasePaywallFragment
    /* JADX INFO: renamed from: L */
    public void mo12132L(View view) {
        Intrinsics3.m34267g(view, "view");
        Button button = (Button) view.findViewById(C7990f.f28065t7);
        Button button2 = (Button) view.findViewById(C7990f.f27776T6);
        Button button3 = (Button) view.findViewById(C7990f.f27748R0);
        View viewFindViewById = view.findViewById(C7990f.f28109x7);
        Intrinsics3.m34264d(button);
        Intrinsics3.m34264d(button2);
        Intrinsics3.m34264d(button3);
        Intrinsics3.m34264d(viewFindViewById);
        m12129G(button, button2, button3, viewFindViewById);
    }

    @Override // p212V1.BasePaywallFragment
    /* JADX INFO: renamed from: M */
    public void mo12133M(View view) {
        Intrinsics3.m34267g(view, "view");
        ScrollView scrollView = (ScrollView) view.findViewById(C7990f.f28121y8);
        this.scrollView = scrollView;
        if (scrollView != null) {
            ShadowExtensions2.m13023f(scrollView, new View[0], null, 2, null);
        }
        View viewFindViewById = view.findViewById(C7990f.f28131z7);
        Intrinsics3.m34266f(viewFindViewById, "findViewById(...)");
        this.promotionBanner = new PromotionBanner(viewFindViewById, new C4998b());
        ((ImageView) view.findViewById(C7990f.f27939i2)).setOnClickListener(new View.OnClickListener() { // from class: V1.f
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                PaywallAllFeaturesFragment.m18508R(this.f10724e, view2);
            }
        });
    }

    @Override // p212V1.BasePaywallFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        this.promotionBanner = null;
        super.onDestroyView();
    }

    @Override // p212V1.BasePaywallFragment
    /* JADX INFO: renamed from: w */
    public int mo12138w() {
        return C7996l.f28571At;
    }
}
