package com.adguard.android.timevariance.timeline_type.N86;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.functions.Function1;

/** DnsFilterMetaJsonDto_N86_4509e61d.kt */
public final class b implements X3.b {
    public static final a t = new a(null);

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
    public Boolean r; // enabled
    public Integer s; // rulesCount

    public b(int id, int displayOrder, String name, String description, String version,
             FilterGroup_N86_4509e61d group, String subscriptionUrl, String homepage,
             List<e> tags, Date lastTimeDownloaded, Boolean enabled, Integer rulesCount) {
        kotlin.jvm.internal.p.g(version, "version");
        kotlin.jvm.internal.p.g(homepage, "homepage");
        kotlin.jvm.internal.p.g(tags, "tags");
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
        this.r = enabled;
        this.s = rulesCount;
    }

    public final String a() { return k; }
    public final int b() { return i; }
    public final Boolean c() { return r; }
    public final FilterGroup_N86_4509e61d d() { return m; }
    public final String e() { return o; }
    public final int f() { return e; }
    public final Date g() { return q; }
    public final String h() { return j; }
    public final Integer i() { return s; }
    public final String j() { return n; }
    public final List<e> k() { return p; }
    public final String l() { return l; }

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
        view.p("tags", p);
        view.o("enabled", r);
        view.j("rulesCount", s);
        if (m != null) view.e("group", m.toJsonString());
        if (q != null) view.f("lastTimeDownloaded", q.getTime());
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) return true;
        if (!(other instanceof b)) return false;
        b that = (b) other;
        return e == that.e
                && i == that.i
                && Objects.equals(j, that.j)
                && Objects.equals(k, that.k)
                && Objects.equals(l, that.l)
                && m == that.m
                && Objects.equals(n, that.n)
                && Objects.equals(o, that.o)
                && Objects.equals(p, that.p)
                && Objects.equals(q, that.q)
                && Objects.equals(r, that.r)
                && Objects.equals(s, that.s);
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
        result = 31 * result + Objects.hashCode(r);
        result = 31 * result + Objects.hashCode(s);
        return result;
    }

    @Override
    public String toString() {
        return "DnsFilterMetaJsonDto_N86_4509e61d(id=" + e
                + ", displayOrder=" + i
                + ", name=" + j
                + ", description=" + k
                + ", version=" + l
                + ", group=" + m
                + ", subscriptionUrl=" + n
                + ", homepage=" + o
                + ", tags=" + p
                + ", lastTimeDownloaded=" + q
                + ", enabled=" + r
                + ", rulesCount=" + s + ")";
    }

    public static final class a implements X3.a<b> {
        public a() {}

        public a(kotlin.jvm.internal.h marker) {
            this();
        }

        @Override
        public b a(c4.a view) {
            return b(view);
        }

        public b b(c4.a view) {
            kotlin.jvm.internal.p.g(view, "view");
            Integer id = view.b("id");
            Integer order = view.b("displayOrder");
            String name = view.p("name");
            String description = view.p("description");
            String version = view.p("version");
            String groupName = view.p("group");
            FilterGroup_N86_4509e61d group = groupName == null ? null
                    : FilterGroup_N86_4509e61d.Companion.a(groupName);
            String url = view.p("subscriptionUrl");
            String homepage = view.p("homepage");
            Long downloaded = view.a("lastTimeDownloaded");
            Boolean enabled = view.g("enabled");
            Integer rules = view.b("rulesCount");
            List<e> items = view.m("tags", a$a.e);
            List<e> tags = items == null ? Collections.emptyList() : new ArrayList<>();
            if (items != null) {
                for (e tag : items) {
                    if (tag != null) tags.add(tag);
                }
            }
            return new b(id == null ? 0 : id, order == null ? 0 : order,
                    name, description, version == null ? "" : version,
                    group, url, homepage == null ? "" : homepage, tags,
                    downloaded == null ? null : new Date(downloaded), enabled, rules);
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
