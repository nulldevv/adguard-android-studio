package com.adguard.android.ui.fragment.preferences.network.https;

/** HttpsExclusionsFragment.kt */
public final class HttpsExclusionsFragment$c$a$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.mobile.multikit.common.ui.view.construct.ConstructHTI e;
    public final C5.a i;

    public HttpsExclusionsFragment$c$a$b(com.adguard.mobile.multikit.common.ui.view.construct.ConstructHTI constructHTI, C5.a item) {
        super(1);
        this.e = constructHTI;
        this.i = item;
    }

    public final void a(boolean flag) {
        com.adguard.mobile.multikit.common.ui.view.construct.ConstructHTI constructHTI = this.e;
        if (flag) {
            if (!flag) {
                if (flag) {
                    com.adguard.mobile.multikit.common.ui.view.ConstructHybridCheckBox$c item = com.adguard.mobile.multikit.common.ui.view.ConstructHybridCheckBox$c.Checked;
                    constructHTI.setState(item);
                    return;
                }
                C5.a item2 = this.i;
                Object object = item2.a();
                Boolean item3 = (Boolean) object;
                boolean flag2 = item3.booleanValue();
                if (!flag2) {
                    com.adguard.mobile.multikit.common.ui.view.ConstructHybridCheckBox$c item4 = com.adguard.mobile.multikit.common.ui.view.ConstructHybridCheckBox$c.Checked;
                    constructHTI.setState(item4);
                    return;
                }
                com.adguard.mobile.multikit.common.ui.view.ConstructHybridCheckBox$c item5 = com.adguard.mobile.multikit.common.ui.view.ConstructHybridCheckBox$c.Indeterminate;
                constructHTI.setState(item5);
                return;
            }
            C5.a item6 = this.i;
            Object object2 = item6.a();
            Boolean item7 = (Boolean) object2;
            boolean flag3 = item7.booleanValue();
            if (flag3) {
                if (flag) {
                    com.adguard.mobile.multikit.common.ui.view.ConstructHybridCheckBox$c item8 = com.adguard.mobile.multikit.common.ui.view.ConstructHybridCheckBox$c.Checked;
                    constructHTI.setState(item8);
                    return;
                }
                C5.a item9 = this.i;
                Object object3 = item9.a();
                Boolean item10 = (Boolean) object3;
                boolean flag4 = item10.booleanValue();
                if (!flag4) {
                    com.adguard.mobile.multikit.common.ui.view.ConstructHybridCheckBox$c item11 = com.adguard.mobile.multikit.common.ui.view.ConstructHybridCheckBox$c.Checked;
                    constructHTI.setState(item11);
                    return;
                }
                com.adguard.mobile.multikit.common.ui.view.ConstructHybridCheckBox$c item12 = com.adguard.mobile.multikit.common.ui.view.ConstructHybridCheckBox$c.Indeterminate;
                constructHTI.setState(item12);
                return;
            }
            com.adguard.mobile.multikit.common.ui.view.ConstructHybridCheckBox$c item13 = com.adguard.mobile.multikit.common.ui.view.ConstructHybridCheckBox$c.Checked;
            constructHTI.setState(item13);
            return;
        }
        C5.a item14 = this.i;
        Object object4 = item14.a();
        Boolean item15 = (Boolean) object4;
        boolean flag5 = item15.booleanValue();
        if (flag5) {
            if (!flag) {
                if (flag) {
                    com.adguard.mobile.multikit.common.ui.view.ConstructHybridCheckBox$c item16 = com.adguard.mobile.multikit.common.ui.view.ConstructHybridCheckBox$c.Checked;
                    constructHTI.setState(item16);
                    return;
                }
                C5.a item17 = this.i;
                Object object5 = item17.a();
                Boolean item18 = (Boolean) object5;
                boolean flag6 = item18.booleanValue();
                if (!flag6) {
                    com.adguard.mobile.multikit.common.ui.view.ConstructHybridCheckBox$c item19 = com.adguard.mobile.multikit.common.ui.view.ConstructHybridCheckBox$c.Checked;
                    constructHTI.setState(item19);
                    return;
                }
                com.adguard.mobile.multikit.common.ui.view.ConstructHybridCheckBox$c item20 = com.adguard.mobile.multikit.common.ui.view.ConstructHybridCheckBox$c.Indeterminate;
                constructHTI.setState(item20);
                return;
            }
            C5.a item21 = this.i;
            Object object6 = item21.a();
            Boolean item22 = (Boolean) object6;
            boolean flag7 = item22.booleanValue();
            if (flag7) {
                if (flag) {
                    com.adguard.mobile.multikit.common.ui.view.ConstructHybridCheckBox$c item23 = com.adguard.mobile.multikit.common.ui.view.ConstructHybridCheckBox$c.Checked;
                    constructHTI.setState(item23);
                    return;
                }
                C5.a item24 = this.i;
                Object object7 = item24.a();
                Boolean item25 = (Boolean) object7;
                boolean flag8 = item25.booleanValue();
                if (!flag8) {
                    com.adguard.mobile.multikit.common.ui.view.ConstructHybridCheckBox$c item26 = com.adguard.mobile.multikit.common.ui.view.ConstructHybridCheckBox$c.Checked;
                    constructHTI.setState(item26);
                    return;
                }
                com.adguard.mobile.multikit.common.ui.view.ConstructHybridCheckBox$c item27 = com.adguard.mobile.multikit.common.ui.view.ConstructHybridCheckBox$c.Indeterminate;
                constructHTI.setState(item27);
                return;
            }
            com.adguard.mobile.multikit.common.ui.view.ConstructHybridCheckBox$c item28 = com.adguard.mobile.multikit.common.ui.view.ConstructHybridCheckBox$c.Checked;
            constructHTI.setState(item28);
            return;
        }
        com.adguard.mobile.multikit.common.ui.view.ConstructHybridCheckBox$c item29 = com.adguard.mobile.multikit.common.ui.view.ConstructHybridCheckBox$c.Unchecked;
        constructHTI.setState(item29);
    }

    public Object invoke(Object object) {
        Boolean item = (Boolean) object;
        boolean flag = item.booleanValue();
        this.a(flag);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
