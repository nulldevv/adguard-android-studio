package org.jsoup.parser;

import java.io.Reader;
import java.io.StringReader;
import p402l9.Document2;

/* JADX INFO: renamed from: org.jsoup.parser.g */
/* JADX INFO: compiled from: Parser.java */
/* JADX INFO: loaded from: classes3.dex */
public class C9907g {

    /* JADX INFO: renamed from: a */
    public TreeBuilder f38952a;

    /* JADX INFO: renamed from: b */
    public ParseErrorList f38953b = ParseErrorList.m36981b();

    /* JADX INFO: renamed from: c */
    public ParseSettings f38954c;

    public C9907g(TreeBuilder treeBuilder) {
        this.f38952a = treeBuilder;
        this.f38954c = treeBuilder.mo36936b();
    }

    /* JADX INFO: renamed from: b */
    public static C9907g m36988b() {
        return new C9907g(new HtmlTreeBuilder());
    }

    /* JADX INFO: renamed from: f */
    public static C9907g m36989f() {
        return new C9907g(new XmlTreeBuilder());
    }

    /* JADX INFO: renamed from: a */
    public ParseErrorList m36990a() {
        return this.f38953b;
    }

    /* JADX INFO: renamed from: c */
    public Document2 m36991c(Reader reader, String str) {
        return this.f38952a.m37096e(reader, str, this);
    }

    /* JADX INFO: renamed from: d */
    public Document2 m36992d(String str, String str2) {
        return this.f38952a.m37096e(new StringReader(str), str2, this);
    }

    /* JADX INFO: renamed from: e */
    public ParseSettings m36993e() {
        return this.f38954c;
    }
}
