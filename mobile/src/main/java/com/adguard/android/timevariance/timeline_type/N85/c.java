package com.adguard.android.timevariance.timeline_type.N85;

import java.util.Objects;

/** FilterJsonDto_N85_7efee084.kt */
public final class c implements X3.b {
    public static final a j = new a(null);

    public final d e; // meta
    public final String i; // relativePathToFilteringRules

    public c(d meta, String relativePathToFilteringRules) {
        this.e = meta;
        this.i = relativePathToFilteringRules;
    }

    public final d a() { return e; }
    public final String b() { return i; }

    @Override
    public void serialize(c4.b view) {
        kotlin.jvm.internal.p.g(view, "view");
        if (e != null) view.c("meta", e);
        view.e("relativePathToFilteringRules", i);
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) return true;
        if (!(other instanceof c)) return false;
        c that = (c) other;
        return Objects.equals(e, that.e)
                && Objects.equals(i, that.i);
    }

    @Override
    public int hashCode() {
        int result = Objects.hashCode(e);
        result = 31 * result + Objects.hashCode(i);
        return result;
    }

    @Override
    public String toString() {
        return "FilterJsonDto_N85_7efee084(meta=" + e
                + ", relativePathToFilteringRules=" + i + ")";
    }

    public static final class a implements X3.a<c> {
        public a() {}

        public a(kotlin.jvm.internal.h marker) {
            this();
        }

        @Override
        public c a(c4.a view) {
            return b(view);
        }

        public c b(c4.a view) {
            kotlin.jvm.internal.p.g(view, "view");
            return new c(view.q("meta", d.t), view.p("relativePathToFilteringRules"));
        }
    }
}
