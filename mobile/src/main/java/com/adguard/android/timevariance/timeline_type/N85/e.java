package com.adguard.android.timevariance.timeline_type.N85;

import java.util.Objects;

/** FilterTag_N85_7efee084.kt */
public final class e implements X3.b {
    public static final a j = new a(null);

    public Integer e; // id
    public final String i; // keyword

    public e(Integer id, String keyword) {
        this.e = id;
        this.i = keyword;
    }

    @Override
    public void serialize(c4.b view) {
        kotlin.jvm.internal.p.g(view, "view");
        view.j("id", e);
        view.e("keyword", i);
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) return true;
        if (!(other instanceof e)) return false;
        e that = (e) other;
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
        return "FilterTag_N85_7efee084(id=" + e
                + ", keyword=" + i + ")";
    }

    public static final class a implements X3.a<e> {
        public a() {}

        public a(kotlin.jvm.internal.h marker) {
            this();
        }

        @Override
        public e a(c4.a view) {
            return b(view);
        }

        public e b(c4.a view) {
            kotlin.jvm.internal.p.g(view, "view");
            return new e(view.b("id"), view.p("keyword"));
        }
    }
}
