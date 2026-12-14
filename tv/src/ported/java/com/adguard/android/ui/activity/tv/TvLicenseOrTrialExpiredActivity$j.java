package com.adguard.android.ui.activity.tv;

/** ActivityViewModelLazy.kt */
public final class TvLicenseOrTrialExpiredActivity$j extends kotlin.jvm.internal.r implements B6.a {
    public final B6.a e;
    public final androidx.activity.ComponentActivity i;

    public TvLicenseOrTrialExpiredActivity$j(B6.a item, androidx.activity.ComponentActivity componentActivity) {
        super(0);
        this.e = item;
        this.i = componentActivity;
    }

    public final androidx.lifecycle.viewmodel.CreationExtras invokeTyped() {
        B6.a item = this.e;
        if (item == null) {
            androidx.activity.ComponentActivity componentActivity = this.i;
            return componentActivity.getDefaultViewModelCreationExtras();
        }
        Object object = item.invoke();
        androidx.lifecycle.viewmodel.CreationExtras creationExtras = (androidx.lifecycle.viewmodel.CreationExtras) object;
        if (creationExtras != null) {
            return creationExtras;
        }
        androidx.activity.ComponentActivity componentActivity2 = this.i;
        return componentActivity2.getDefaultViewModelCreationExtras();
    }

    public Object invoke() {
        androidx.lifecycle.viewmodel.CreationExtras creationExtras = this.invokeTyped();
        return creationExtras;
    }
}
