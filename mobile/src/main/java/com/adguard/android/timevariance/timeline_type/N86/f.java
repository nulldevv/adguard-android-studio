package com.adguard.android.timevariance.timeline_type.N86;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.functions.Function1;

/** Filter_N86_4509e61d.kt */
public final class f implements X3.b {
    public static final a r = new a(null);

    public int e; // id
    public int i; // displayOrder
    public String j; // name
    public String k; // description
    public String l; // version
    public FilterGroup_N86_4509e61d m; // group
    public String n; // subscriptionUrl
    public String o; // homepage
    public List<e> p; // tags
    public Date q; // lastTimeDownloaded

    public f(int id, int displayOrder, String name, String description, String version,
             FilterGroup_N86_4509e61d group, String subscriptionUrl, String homepage,
             List<e> tags, Date lastTimeDownloaded) {
        kotlin.jvm.internal.p.g(name, "name");
        kotlin.jvm.internal.p.g(version, "version");
        kotlin.jvm.internal.p.g(homepage, "homepage");
        this.e = id;
        this.i = displayOrder;
        this.j = name;
        this.k = description;
        this.l = version;
        this.m = group;
        this.n = subscriptionUrl;
        this.o = homepage;
        this.p = tags;
        this.q = lastTimeDownloaded;
    }

    @Override
    public void serialize(c4.b view) {
        kotlin.jvm.internal.p.g(view, "view");
        view.j("id", e);
        view.j("displayOrder", i);
        view.e("name", j);
        view.e("description", k);
        view.e("version", l);
        view.e("subscriptionUrl", n);
        view.e("homepage", o);
        if (m != null) view.e("group", m.toJsonString());
        if (p != null) view.p("tags", p);
        if (q != null) view.f("lastTimeDownloaded", q.getTime());
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) return true;
        if (!(other instanceof f)) return false;
        f that = (f) other;
        return e == that.e
                && i == that.i
                && Objects.equals(j, that.j)
                && Objects.equals(k, that.k)
                && Objects.equals(l, that.l)
                && m == that.m
                && Objects.equals(n, that.n)
                && Objects.equals(o, that.o)
                && Objects.equals(p, that.p)
                && Objects.equals(q, that.q);
    }

    @Override
    public int hashCode() {
        int result = Objects.hashCode(e);
        result = 31 * result + Objects.hashCode(i);
        result = 31 * result + Objects.hashCode(j);
        result = 31 * result + Objects.hashCode(k);
        result = 31 * result + Objects.hashCode(l);
        result = 31 * result + Objects.hashCode(m);
        result = 31 * result + Objects.hashCode(n);
        result = 31 * result + Objects.hashCode(o);
        result = 31 * result + Objects.hashCode(p);
        result = 31 * result + Objects.hashCode(q);
        return result;
    }

    @Override
    public String toString() {
        return "Filter_N86_4509e61d(id=" + e
                + ", displayOrder=" + i
                + ", name=" + j
                + ", description=" + k
                + ", version=" + l
                + ", group=" + m
                + ", subscriptionUrl=" + n
                + ", homepage=" + o
                + ", tags=" + p
                + ", lastTimeDownloaded=" + q + ")";
    }

    public static final class a implements X3.a<f> {
        public a() {}

        public a(kotlin.jvm.internal.h marker) {
            this();
        }

        @Override
        public f a(c4.a view) {
            return b(view);
        }

        public f b(c4.a view) {
            kotlin.jvm.internal.p.g(view, "view");
            Integer id = view.b("id");
            Integer order = view.b("displayOrder");
            String name = view.p("name");
            String description = view.p("description");
            String version = view.p("version");
            String groupName = view.p("group");
            FilterGroup_N86_4509e61d group = FilterGroup_N86_4509e61d.Companion.a(groupName);
            String url = view.p("subscriptionUrl");
            String homepage = view.p("homepage");
            Long downloaded = view.a("lastTimeDownloaded");
            List<e> items = view.m("tags", a$a.e);
            List<e> tags = items == null ? Collections.emptyList() : new ArrayList<>();
            if (items != null) {
                for (e tag : items) {
                    if (tag != null) tags.add(tag);
                }
            }
            return new f(id == null ? 0 : id, order == null ? 0 : order,
                    name == null ? "" : name, description, version == null ? "" : version,
                    group, url, homepage == null ? "" : homepage, tags,
                    downloaded == null ? null : new Date(downloaded));
        }
    }

    /** Decodes a single entry in the tags array. */
    public static final class a$a extends kotlin.jvm.internal.r implements Function1 {
        public static final a$a e = new a$a();

        public a$a() {
            super(1);
        }

        public final e a(c4.a arrayView) {
            kotlin.jvm.internal.p.g(arrayView, "arrayView");
            return arrayView.o(com.adguard.android.timevariance.timeline_type.N86.e.j);
        }

        @Override
        public Object invoke(Object arrayView) {
            return a((c4.a) arrayView);
        }
    }
}
