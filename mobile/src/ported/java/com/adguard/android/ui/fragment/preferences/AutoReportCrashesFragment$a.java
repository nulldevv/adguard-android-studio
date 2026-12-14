package com.adguard.android.ui.fragment.preferences;

/** AutoReportCrashesFragment.kt */
public final class AutoReportCrashesFragment$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.preferences.AutoReportCrashesFragment e;
    public final android.widget.ImageView i;
    public final com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS j;

    public AutoReportCrashesFragment$a(com.adguard.android.ui.fragment.preferences.AutoReportCrashesFragment autoReportCrashesFragment, android.widget.ImageView imageView, com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS constructITS) {
        super(1);
        this.e = autoReportCrashesFragment;
        this.i = imageView;
        this.j = constructITS;
    }

    public final void a(boolean flag) {
        com.adguard.android.ui.fragment.preferences.AutoReportCrashesFragment autoReportCrashesFragment = this.e;
        a1.a item = com.adguard.android.ui.fragment.preferences.AutoReportCrashesFragment.B(autoReportCrashesFragment);
        item.h7(flag);
        com.adguard.android.ui.fragment.preferences.AutoReportCrashesFragment autoReportCrashesFragment2 = this.e;
        android.widget.ImageView imageView = this.i;
        kotlin.jvm.internal.p.f((Object) imageView, "$iconImageView");
        com.adguard.android.ui.fragment.preferences.AutoReportCrashesFragment.D(autoReportCrashesFragment2, imageView, flag);
        com.adguard.android.ui.fragment.preferences.AutoReportCrashesFragment autoReportCrashesFragment3 = this.e;
        com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS constructITS = this.j;
        kotlin.jvm.internal.p.f((Object) constructITS, "$mainSwitch");
        com.adguard.android.ui.fragment.preferences.AutoReportCrashesFragment.C(autoReportCrashesFragment3, constructITS, flag);
    }

    public Object invoke(Object object) {
        Boolean item = (Boolean) object;
        boolean flag = item.booleanValue();
        this.a(flag);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
