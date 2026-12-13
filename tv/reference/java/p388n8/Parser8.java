package p388n8;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import p348j8.DocumentParser;
import p348j8.InlineParserContextImpl;
import p348j8.InlineParserImpl;
import p378m8.Block;
import p378m8.Node2;
import p398o8.BlockParserFactory;
import p408p8.DelimiterProcessor;

/* JADX INFO: renamed from: n8.d, reason: use source file name */
/* JADX INFO: compiled from: Parser.java */
/* JADX INFO: loaded from: classes3.dex */
public class Parser8 {

    /* JADX INFO: renamed from: a */
    public final List<BlockParserFactory> f18888a;

    /* JADX INFO: renamed from: b */
    public final List<DelimiterProcessor> f18889b;

    /* JADX INFO: renamed from: c */
    public final InlineParserFactory f18890c;

    /* JADX INFO: renamed from: d */
    public final List<PostProcessor> f18891d;

    /* JADX INFO: renamed from: n8.d$b */
    /* JADX INFO: compiled from: Parser.java */
    public static class b {

        /* JADX INFO: renamed from: a */
        public final List<BlockParserFactory> f18892a = new ArrayList();

        /* JADX INFO: renamed from: b */
        public final List<DelimiterProcessor> f18893b = new ArrayList();

        /* JADX INFO: renamed from: c */
        public final List<PostProcessor> f18894c = new ArrayList();

        /* JADX INFO: renamed from: d */
        public Set<Class<? extends Block>> f18895d = DocumentParser.m19061t();

        /* JADX INFO: renamed from: e */
        public InlineParserFactory f18896e;

        /* JADX INFO: renamed from: n8.d$b$a */
        /* JADX INFO: compiled from: Parser.java */
        public class a implements InlineParserFactory {
            public a() {
            }

            @Override // p388n8.InlineParserFactory
            /* JADX INFO: renamed from: a */
            public InlineParser mo22414a(InlineParserContext inlineParserContext) {
                return new InlineParserImpl(inlineParserContext);
            }
        }

        /* JADX INFO: renamed from: f */
        public Parser8 m22423f() {
            return new Parser8(this);
        }

        /* JADX INFO: renamed from: g */
        public final InlineParserFactory m22424g() {
            InlineParserFactory inlineParserFactory = this.f18896e;
            return inlineParserFactory != null ? inlineParserFactory : new a();
        }
    }

    /* JADX INFO: renamed from: a */
    public final DocumentParser m22415a() {
        return new DocumentParser(this.f18888a, this.f18890c, this.f18889b);
    }

    /* JADX INFO: renamed from: b */
    public Node2 m22416b(String str) {
        if (str != null) {
            return m22417c(m22415a().m19081v(str));
        }
        throw new NullPointerException("input must not be null");
    }

    /* JADX INFO: renamed from: c */
    public final Node2 m22417c(Node2 node2) {
        Iterator<PostProcessor> it = this.f18891d.iterator();
        while (it.hasNext()) {
            node2 = it.next().m22425a(node2);
        }
        return node2;
    }

    public Parser8(b bVar) {
        this.f18888a = DocumentParser.m19060m(bVar.f18892a, bVar.f18895d);
        InlineParserFactory inlineParserFactoryM22424g = bVar.m22424g();
        this.f18890c = inlineParserFactoryM22424g;
        this.f18891d = bVar.f18894c;
        List<DelimiterProcessor> list = bVar.f18893b;
        this.f18889b = list;
        inlineParserFactoryM22424g.mo22414a(new InlineParserContextImpl(list, Collections.emptyMap()));
    }
}
