package com.adguard.android.timevariance.timeline_type.N85;

import java.util.Objects;

/** DnsFilterJsonDto_N85_7efee084.kt */
public final class a implements X3.b {
    public static final a$a j = new a$a(null);

    public final b e; // meta
    public final String i; // relativePathToFilteringRules

    public a(b meta, String relativePathToFilteringRules) {
        this.e = meta;
        this.i = relativePathToFilteringRules;
    }

    public final b a() { return e; }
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
        if (!(other instanceof a)) return false;
        a that = (a) other;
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
        return "DnsFilterJsonDto_N85_7efee084(meta=" + e
                + ", relativePathToFilteringRules=" + i + ")";
    }
}
