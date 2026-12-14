package com.adguard.android.ui.fragment;

/** ImportSettingsByLinkFragment.kt */
public final class ImportSettingsByLinkFragment$b$a extends kotlin.jvm.internal.r implements t7.o {
    public final String e;
    public final String i;
    public final Integer j;

    public ImportSettingsByLinkFragment$b$a(String text, String text2, Integer integer) {
        super(3);
        this.e = text;
        this.i = text2;
        this.j = integer;
    }

    public final void a(N4.e0$a item, com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI view, N4.P$b item2) {
        kotlin.jvm.internal.p.g((Object) item, "$this$null");
        kotlin.jvm.internal.p.g((Object) view, "view");
        kotlin.jvm.internal.p.g((Object) item2, "<anonymous parameter 1>");
        String text = this.e;
        view.setMiddleTitle(text);
        String text2 = this.i;
        if (text2 == null) {
            view.setMiddleSummary((String) null);
            Integer integer = this.j;
            if (integer == null) {
                p5.l$a.b((p5.l) view, (android.graphics.drawable.Drawable) null, false, 2, (Object) null);
                return;
            }
            int value = integer.intValue();
            p5.l$a.a((p5.l) view, value, false, 2, (Object) null);
            return;
        }
        CharSequence charSequence = x3.v.e((CharSequence) text2);
        String text3 = (String) charSequence;
        view.setMiddleSummary(text3);
        Integer integer2 = this.j;
        if (integer2 == null) {
            p5.l$a.b((p5.l) view, (android.graphics.drawable.Drawable) null, false, 2, (Object) null);
            return;
        }
        int value2 = integer2.intValue();
        p5.l$a.a((p5.l) view, value2, false, 2, (Object) null);
    }

    public Object invoke(Object object, Object object2, Object object3) {
        N4.e0$a item = (N4.e0$a) object;
        com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI constructITI = (com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI) object2;
        N4.P$b item2 = (N4.P$b) object3;
        this.a(item, constructITI, item2);
        e7.E item3 = e7.E.a;
        return item3;
    }
}
