package com.adguard.mobile.multikit.common.ui.view.construct.tv;

/** TvConstructITC.kt */
public final class TvConstructITC$d extends kotlin.jvm.internal.r implements B6.a {
    public final com.adguard.mobile.multikit.common.ui.view.construct.tv.TvConstructITC e;

    public TvConstructITC$d(com.adguard.mobile.multikit.common.ui.view.construct.tv.TvConstructITC tvConstructITC) {
        super(0);
        this.e = tvConstructITC;
    }

    public final Boolean invokeTyped() {
        com.adguard.mobile.multikit.common.ui.view.construct.tv.TvConstructITC tvConstructITC = this.e;
        boolean flag = ((android.view.View) tvConstructITC).isEnabled();
        return Boolean.valueOf(flag);
    }

    public Object invoke() {
        Boolean item = this.invokeTyped();
        return item;
    }
}
