package com.adguard.android.ui.fragment.preferences.network.https;

/** SecurityCertificateFragment.kt */
public final class SecurityCertificateFragment$P extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final y4.p e;
    public final int i;
    public final t7.a j;
    public final t7.a k;

    public SecurityCertificateFragment$P(y4.p item, int value, t7.a item2, t7.a item3) {
        super(1);
        this.e = item;
        this.i = value;
        this.j = item2;
        this.k = item3;
    }

    public final void a(J.g it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        boolean flag = it instanceof J.g$a;
        if (!flag) {
            boolean flag2 = it instanceof J.g$c;
            if (!flag2) {
                boolean flag3 = it instanceof J.g$d;
                if (!flag3) {
                    boolean flag4 = it instanceof J.g$e;
                    if (!flag4) {
                        boolean flag5 = it instanceof J.g$b;
                        if (!flag5) {
                            J.g$f item = J.g$f.b;
                            boolean flag6 = kotlin.jvm.internal.p.b((Object) it, (Object) item);
                            if (!flag6) {
                                return;
                            }
                            t7.a item2 = this.k;
                            item2.invoke();
                            return;
                        }
                        t7.a item3 = this.j;
                        item3.invoke();
                        return;
                    }
                    y4.p item4 = this.e;
                    int value = this.i;
                    item4.e(value);
                    return;
                }
                y4.p item5 = this.e;
                int value2 = this.i;
                item5.e(value2);
                return;
            }
            y4.p item6 = this.e;
            int value3 = this.i;
            item6.e(value3);
            return;
        }
        y4.p item7 = this.e;
        int value4 = this.i;
        item7.e(value4);
    }

    public Object invoke(Object object) {
        J.g item = (J.g) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
