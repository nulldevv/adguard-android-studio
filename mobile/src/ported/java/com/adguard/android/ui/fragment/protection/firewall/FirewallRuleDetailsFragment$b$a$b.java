package com.adguard.android.ui.fragment.protection.firewall;

/** FirewallRuleDetailsFragment.kt */
public final class FirewallRuleDetailsFragment$b$a$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function2 {
    public final java.util.List e;

    public FirewallRuleDetailsFragment$b$a$b(java.util.List list) {
        super(2);
        this.e = list;
    }

    public final void a(android.widget.TextView textView, int value) {
        kotlin.jvm.internal.p.g((Object) textView, "$this$null");
        android.content.Context context = ((android.view.View) textView).getContext();
        java.util.List list = this.e;
        int value2 = list.size();
        Integer integer = Integer.valueOf(value2);
        Object[] array = new Object[] {integer};
        String text = context.getString(value, array);
        textView.setText((CharSequence) text);
    }

    public Object invoke(Object object, Object object2) {
        android.widget.TextView textView = (android.widget.TextView) object;
        Number number = (Number) object2;
        int value = number.intValue();
        this.a(textView, value);
        e7.E item = e7.E.a;
        return item;
    }
}
