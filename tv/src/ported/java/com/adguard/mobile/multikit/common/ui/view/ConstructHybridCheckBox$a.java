package com.adguard.mobile.multikit.common.ui.view;

/** ConstructHybridCheckBox.kt */
public final class ConstructHybridCheckBox$a extends kotlin.jvm.internal.r implements B6.a {
    public final com.adguard.mobile.multikit.common.ui.view.ConstructHybridCheckBox e;

    public ConstructHybridCheckBox$a(com.adguard.mobile.multikit.common.ui.view.ConstructHybridCheckBox constructHybridCheckBox) {
        super(0);
        this.e = constructHybridCheckBox;
    }

    public Object invoke() {
        this.invokeTyped();
        m6.E item = m6.E.a;
        return item;
    }

    public final void invokeTyped() {
        com.adguard.mobile.multikit.common.ui.view.ConstructHybridCheckBox constructHybridCheckBox = this.e;
        boolean flag = com.adguard.mobile.multikit.common.ui.view.ConstructHybridCheckBox.a(constructHybridCheckBox);
        if (!flag) {
            com.adguard.mobile.multikit.common.ui.view.ConstructHybridCheckBox constructHybridCheckBox2 = this.e;
            boolean flag2 = ((com.google.android.material.checkbox.MaterialCheckBox) constructHybridCheckBox2).isChecked();
            if (!flag2) {
                com.adguard.mobile.multikit.common.ui.view.ConstructHybridCheckBox constructHybridCheckBox3 = this.e;
                constructHybridCheckBox3.setChecked(true);
                return;
            }
            com.adguard.mobile.multikit.common.ui.view.ConstructHybridCheckBox constructHybridCheckBox4 = this.e;
            constructHybridCheckBox4.setIndeterminate(true);
            return;
        }
        com.adguard.mobile.multikit.common.ui.view.ConstructHybridCheckBox constructHybridCheckBox5 = this.e;
        constructHybridCheckBox5.setChecked(false);
    }
}
