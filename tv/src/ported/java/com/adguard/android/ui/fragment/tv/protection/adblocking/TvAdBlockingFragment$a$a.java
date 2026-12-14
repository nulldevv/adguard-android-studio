package com.adguard.android.ui.fragment.tv.protection.adblocking;

/** TvAdBlockingFragment.kt */
public final class TvAdBlockingFragment$a$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.tv.protection.adblocking.TvAdBlockingFragment e;
    public final com.adguard.mobile.multikit.common.ui.view.construct.tv.TvConstructITS i;
    public final com.adguard.mobile.multikit.common.ui.view.construct.tv.TvConstructITS j;
    public final com.adguard.mobile.multikit.common.ui.view.construct.tv.TvConstructITS k;

    public TvAdBlockingFragment$a$a(com.adguard.android.ui.fragment.tv.protection.adblocking.TvAdBlockingFragment tvAdBlockingFragment, com.adguard.mobile.multikit.common.ui.view.construct.tv.TvConstructITS tvConstructITS, com.adguard.mobile.multikit.common.ui.view.construct.tv.TvConstructITS tvConstructITS2, com.adguard.mobile.multikit.common.ui.view.construct.tv.TvConstructITS tvConstructITS3) {
        super(1);
        this.e = tvAdBlockingFragment;
        this.i = tvConstructITS;
        this.j = tvConstructITS2;
        this.k = tvConstructITS3;
    }

    public final void a(boolean flag) {
        com.adguard.android.ui.fragment.tv.protection.adblocking.TvAdBlockingFragment tvAdBlockingFragment = this.e;
        b2.b item = com.adguard.android.ui.fragment.tv.protection.adblocking.TvAdBlockingFragment.n(tvAdBlockingFragment);
        item.d(flag);
        com.adguard.mobile.multikit.common.ui.view.construct.tv.TvConstructITS tvConstructITS = this.i;
        kotlin.jvm.internal.p.e((Object) tvConstructITS, "$basicProtectionSwitch");
        U3.a item2 = U3.b.d(flag);
        U3.b.b(tvConstructITS, item2);
        com.adguard.mobile.multikit.common.ui.view.construct.tv.TvConstructITS tvConstructITS2 = this.j;
        kotlin.jvm.internal.p.e((Object) tvConstructITS2, "$allowListSwitch");
        U3.a item3 = U3.b.d(flag);
        U3.b.b(tvConstructITS2, item3);
        com.adguard.mobile.multikit.common.ui.view.construct.tv.TvConstructITS tvConstructITS3 = this.k;
        kotlin.jvm.internal.p.e((Object) tvConstructITS3, "$userRulesSwitch");
        U3.a item4 = U3.b.d(flag);
        U3.b.b(tvConstructITS3, item4);
    }

    public Object invoke(Object object) {
        Boolean item = (Boolean) object;
        boolean flag = item.booleanValue();
        this.a(flag);
        m6.E item2 = m6.E.a;
        return item2;
    }
}
