package com.adguard.mobile.multikit.common.ui.view.construct;

/** ConstructLEIT.kt */
public final class ConstructLEIT$e extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function2 {
    public final com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT e;

    public ConstructLEIT$e(com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT constructLEIT) {
        super(2);
        this.e = constructLEIT;
    }

    public final void a(int value, int value2) {
        if (value != 1) {
            if (value == 1) {
                return;
            }
            if (value2 != 1) {
                return;
            }
            com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT constructLEIT = this.e;
            q4.d item = com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT.k(constructLEIT);
            if (item == null) {
                return;
            }
            item.i();
            return;
        }
        if (value2 == 1) {
            if (value == 1) {
                return;
            }
            if (value2 != 1) {
                return;
            }
            com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT constructLEIT2 = this.e;
            q4.d item2 = com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT.k(constructLEIT2);
            if (item2 == null) {
                return;
            }
            item2.i();
            return;
        }
        com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT constructLEIT3 = this.e;
        q4.d item3 = com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT.k(constructLEIT3);
        if (item3 == null) {
            return;
        }
        item3.h();
    }

    public Object invoke(Object object, Object object2) {
        Number number = (Number) object;
        int value = number.intValue();
        Number number2 = (Number) object2;
        int value2 = number2.intValue();
        this.a(value, value2);
        m6.E item = m6.E.a;
        return item;
    }
}
