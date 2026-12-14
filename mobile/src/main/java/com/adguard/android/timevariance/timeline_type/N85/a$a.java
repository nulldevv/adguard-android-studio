package com.adguard.android.timevariance.timeline_type.N85;

/** Reader for DnsFilterJsonDto_N85_7efee084. */
public final class a$a implements X3.a<a> {
    public a$a() {}

    public a$a(kotlin.jvm.internal.h marker) {
        this();
    }

    @Override
    public a a(c4.a view) {
        return b(view);
    }

    public a b(c4.a view) {
        kotlin.jvm.internal.p.g(view, "view");
        return new a(view.q("meta", b.t), view.p("relativePathToFilteringRules"));
    }
}
