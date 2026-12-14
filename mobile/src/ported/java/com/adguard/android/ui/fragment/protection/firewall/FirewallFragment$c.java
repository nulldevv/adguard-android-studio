package com.adguard.android.ui.fragment.protection.firewall;

/** FirewallFragment.kt */
public final class FirewallFragment$c extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.protection.firewall.FirewallFragment e;
    public final android.widget.TextView i;
    public final com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS j;
    public final com.adguard.mobile.multikit.common.ui.view.construct.ConstructITDSIIIII k;
    public final com.adguard.mobile.multikit.common.ui.view.construct.ConstructITDS l;
    public final com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI m;
    public final com.adguard.mobile.multikit.common.ui.view.construct.ConstructITDS n;
    public final android.widget.ImageView o;
    public final com.adguard.mobile.multikit.common.ui.view.AnimationView p;
    public final java.util.List q;

    public FirewallFragment$c(com.adguard.android.ui.fragment.protection.firewall.FirewallFragment firewallFragment, android.widget.TextView textView, com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS constructITS, com.adguard.mobile.multikit.common.ui.view.construct.ConstructITDSIIIII constructITDSIIIII, com.adguard.mobile.multikit.common.ui.view.construct.ConstructITDS constructITDS, com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI constructITI, com.adguard.mobile.multikit.common.ui.view.construct.ConstructITDS constructITDS2, android.widget.ImageView imageView, com.adguard.mobile.multikit.common.ui.view.AnimationView animationView, java.util.List list) {
        super(1);
        this.e = firewallFragment;
        this.i = textView;
        this.j = constructITS;
        this.k = constructITDSIIIII;
        this.l = constructITDS;
        this.m = constructITI;
        this.n = constructITDS2;
        this.o = imageView;
        this.p = animationView;
        this.q = list;
    }

    public final void a(C5.b item) {
        Object object = item.a();
        I2.F$b item2 = (I2.F$b) object;
        if (item2 != null) {
            com.adguard.android.ui.fragment.protection.firewall.FirewallFragment firewallFragment = this.e;
            kotlin.jvm.internal.p.d((Object) item);
            com.adguard.android.ui.fragment.protection.firewall.FirewallFragment.D(firewallFragment, item);
            com.adguard.android.ui.fragment.protection.firewall.FirewallFragment firewallFragment2 = this.e;
            android.widget.TextView textView = this.i;
            kotlin.jvm.internal.p.f((Object) textView, "$summary");
            com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS constructITS = this.j;
            kotlin.jvm.internal.p.f((Object) constructITS, "$mainFirewallSwitch");
            com.adguard.mobile.multikit.common.ui.view.construct.ConstructITDSIIIII constructITDSIIIII = this.k;
            com.adguard.mobile.multikit.common.ui.view.construct.ConstructITDS constructITDS = this.l;
            com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI constructITI = this.m;
            com.adguard.mobile.multikit.common.ui.view.construct.ConstructITDS constructITDS2 = this.n;
            android.widget.ImageView imageView = this.o;
            kotlin.jvm.internal.p.f((Object) imageView, "$firewallIcon");
            com.adguard.android.ui.fragment.protection.firewall.FirewallFragment.E(firewallFragment2, item2, textView, constructITS, constructITDSIIIII, constructITDS, constructITI, constructITDS2, imageView);
            h5.a item3 = h5.a.a;
            com.adguard.mobile.multikit.common.ui.view.AnimationView animationView = this.p;
            android.view.View[] array = new android.view.View[1];
            array[0] = animationView;
            kotlin.jvm.internal.K item4 = new kotlin.jvm.internal.K(7);
            android.widget.TextView textView2 = this.i;
            item4.a((Object) textView2);
            com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS constructITS2 = this.j;
            item4.a((Object) constructITS2);
            com.adguard.mobile.multikit.common.ui.view.construct.ConstructITDSIIIII constructITDSIIIII2 = this.k;
            item4.a((Object) constructITDSIIIII2);
            com.adguard.mobile.multikit.common.ui.view.construct.ConstructITDS constructITDS3 = this.l;
            item4.a((Object) constructITDS3);
            com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI constructITI2 = this.m;
            item4.a((Object) constructITI2);
            com.adguard.mobile.multikit.common.ui.view.construct.ConstructITDS constructITDS4 = this.n;
            item4.a((Object) constructITDS4);
            java.util.List list = this.q;
            android.view.View[] array2 = new android.view.View[0];
            Object[] array3 = ((java.util.Collection) list).toArray((Object[]) array2);
            item4.b((Object) array3);
            int value = item4.c();
            android.view.View[] array4 = new android.view.View[value];
            Object[] array5 = item4.d((Object[]) array4);
            android.view.View[] array6 = (android.view.View[]) array5;
            h5.a.r(item3, array, true, array6, false, (t7.a) null, 24, (Object) null);
            return;
        }
    }

    public Object invoke(Object object) {
        C5.b item = (C5.b) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
