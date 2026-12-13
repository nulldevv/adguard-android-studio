package p402l9;

import org.jsoup.parser.C9907g;
import org.jsoup.parser.HtmlTreeBuilder;

/* JADX INFO: renamed from: l9.n, reason: use source file name */
/* JADX INFO: compiled from: NodeUtils.java */
/* JADX INFO: loaded from: classes3.dex */
public final class NodeUtils {
    /* JADX INFO: renamed from: a */
    public static Document2.a m34826a(Node3 node3) {
        Document2 document2M34805A = node3.m34805A();
        if (document2M34805A == null) {
            document2M34805A = new Document2("");
        }
        return document2M34805A.m34714R0();
    }

    /* JADX INFO: renamed from: b */
    public static C9907g m34827b(Node3 node3) {
        Document2 document2M34805A = node3.m34805A();
        return (document2M34805A == null || document2M34805A.m34716T0() == null) ? new C9907g(new HtmlTreeBuilder()) : document2M34805A.m34716T0();
    }
}
