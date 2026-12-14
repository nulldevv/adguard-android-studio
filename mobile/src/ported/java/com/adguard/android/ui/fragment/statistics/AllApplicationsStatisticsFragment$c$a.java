package com.adguard.android.ui.fragment.statistics;

/** AllApplicationsStatisticsFragment.kt */
public final class AllApplicationsStatisticsFragment$c$a extends kotlin.jvm.internal.r implements t7.a {
    public final android.widget.TextView e;
    public final V2.a$b i;
    public final android.view.View j;
    public final android.view.View k;

    public AllApplicationsStatisticsFragment$c$a(android.widget.TextView textView, V2.a$b item, android.view.View view, android.view.View view2) {
        super(0);
        this.e = textView;
        this.i = item;
        this.j = view;
        this.k = view2;
    }

    public Object invoke() {
        this.invokeTyped();
        e7.E item = e7.E.a;
        return item;
    }

    public final void invokeTyped() {
        android.widget.TextView textView = this.e;
        V2.a$b item = this.i;
        com.adguard.android.storage.DatePeriod datePeriod = item.a();
        android.view.View view = this.j;
        android.content.Context context = view.getContext();
        kotlin.jvm.internal.p.f((Object) context, "getContext(...)");
        String text = g.e.a(datePeriod, context);
        textView.setText((CharSequence) text);
        android.view.View view2 = this.k;
        view2.setEnabled(true);
    }
}
