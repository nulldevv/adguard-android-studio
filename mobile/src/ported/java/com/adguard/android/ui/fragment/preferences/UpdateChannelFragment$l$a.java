package com.adguard.android.ui.fragment.preferences;
import e.l;

/** UpdateChannelFragment.kt */
public final class UpdateChannelFragment$l$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final String e;

    public UpdateChannelFragment$l$a(String text) {
        super(1);
        this.e = text;
    }

    public final CharSequence a(android.content.Context context) {
        kotlin.jvm.internal.p.g((Object) context, "$this$null");
        int value = l.cE;
        String text = this.e;
        Object[] array = new Object[] {text};
        String text2 = context.getString(value, array);
        kotlin.jvm.internal.p.f((Object) text2, "getString(...)");
        return text2;
    }

    public Object invoke(Object object) {
        android.content.Context context = (android.content.Context) object;
        CharSequence charSequence = this.a(context);
        return charSequence;
    }
}
