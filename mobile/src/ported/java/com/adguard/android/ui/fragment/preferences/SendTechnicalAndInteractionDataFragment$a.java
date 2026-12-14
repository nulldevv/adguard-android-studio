package com.adguard.android.ui.fragment.preferences;

/** SendTechnicalAndInteractionDataFragment.kt */
public final class SendTechnicalAndInteractionDataFragment$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.preferences.SendTechnicalAndInteractionDataFragment e;
    public final android.widget.ImageView i;
    public final com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS j;

    public SendTechnicalAndInteractionDataFragment$a(com.adguard.android.ui.fragment.preferences.SendTechnicalAndInteractionDataFragment sendTechnicalAndInteractionDataFragment, android.widget.ImageView imageView, com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS constructITS) {
        super(1);
        this.e = sendTechnicalAndInteractionDataFragment;
        this.i = imageView;
        this.j = constructITS;
    }

    public final void a(boolean flag) {
        com.adguard.android.ui.fragment.preferences.SendTechnicalAndInteractionDataFragment sendTechnicalAndInteractionDataFragment = this.e;
        a1.a item = com.adguard.android.ui.fragment.preferences.SendTechnicalAndInteractionDataFragment.C(sendTechnicalAndInteractionDataFragment);
        item.p6(flag);
        if (!flag) {
            com.adguard.android.ui.fragment.preferences.SendTechnicalAndInteractionDataFragment sendTechnicalAndInteractionDataFragment2 = this.e;
            android.widget.ImageView imageView = this.i;
            kotlin.jvm.internal.p.f((Object) imageView, "$iconImageView");
            com.adguard.android.ui.fragment.preferences.SendTechnicalAndInteractionDataFragment.E(sendTechnicalAndInteractionDataFragment2, imageView, flag);
            com.adguard.android.ui.fragment.preferences.SendTechnicalAndInteractionDataFragment sendTechnicalAndInteractionDataFragment3 = this.e;
            com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS constructITS = this.j;
            kotlin.jvm.internal.p.f((Object) constructITS, "$mainSwitch");
            com.adguard.android.ui.fragment.preferences.SendTechnicalAndInteractionDataFragment.D(sendTechnicalAndInteractionDataFragment3, constructITS, flag);
            return;
        }
        com.adguard.android.ui.fragment.preferences.SendTechnicalAndInteractionDataFragment sendTechnicalAndInteractionDataFragment4 = this.e;
        J3.t item2 = com.adguard.android.ui.fragment.preferences.SendTechnicalAndInteractionDataFragment.B(sendTechnicalAndInteractionDataFragment4);
        item2.a();
        com.adguard.android.ui.fragment.preferences.SendTechnicalAndInteractionDataFragment sendTechnicalAndInteractionDataFragment5 = this.e;
        android.widget.ImageView imageView2 = this.i;
        kotlin.jvm.internal.p.f((Object) imageView2, "$iconImageView");
        com.adguard.android.ui.fragment.preferences.SendTechnicalAndInteractionDataFragment.E(sendTechnicalAndInteractionDataFragment5, imageView2, flag);
        com.adguard.android.ui.fragment.preferences.SendTechnicalAndInteractionDataFragment sendTechnicalAndInteractionDataFragment6 = this.e;
        com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS constructITS2 = this.j;
        kotlin.jvm.internal.p.f((Object) constructITS2, "$mainSwitch");
        com.adguard.android.ui.fragment.preferences.SendTechnicalAndInteractionDataFragment.D(sendTechnicalAndInteractionDataFragment6, constructITS2, flag);
    }

    public Object invoke(Object object) {
        Boolean item = (Boolean) object;
        boolean flag = item.booleanValue();
        this.a(flag);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
