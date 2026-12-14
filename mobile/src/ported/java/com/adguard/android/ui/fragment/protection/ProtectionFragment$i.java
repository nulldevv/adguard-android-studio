package com.adguard.android.ui.fragment.protection;

/** ProtectionFragment.kt */
public final class ProtectionFragment$i extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final android.view.View e;

    public ProtectionFragment$i(android.view.View view) {
        super(1);
        this.e = view;
    }

    public final void a(I2.U$c effect) {
        kotlin.jvm.internal.p.g((Object) effect, "effect");
        boolean flag = effect instanceof I2.U$c$a;
        if (!flag) {
            boolean flag2 = effect instanceof I2.U$c$b;
            if (!flag2) {
                return;
            }
            g5.k item = g5.k.a;
            android.view.View view = this.e;
            android.content.Context context = view.getContext();
            kotlin.jvm.internal.p.f((Object) context, "getContext(...)");
            I2.U$c$b item2 = (I2.U$c$b) effect;
            String text = item2.a();
            g5.k.F(item, context, text, (android.view.View) null, false, 12, (Object) null);
            return;
        }
        g5.k item3 = g5.k.a;
        android.view.View view2 = this.e;
        android.content.Context context2 = view2.getContext();
        kotlin.jvm.internal.p.f((Object) context2, "getContext(...)");
        I2.U$c$a item4 = (I2.U$c$a) effect;
        String text2 = item4.b();
        g5.d item5 = item4.a();
        item3.C(context2, text2, item5);
    }

    public Object invoke(Object object) {
        I2.U$c item = (I2.U$c) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
