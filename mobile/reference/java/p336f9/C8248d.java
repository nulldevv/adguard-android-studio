package p336f9;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import p285b9.DocumentParser;
import p285b9.InlineParserContextImpl;
import p285b9.InlineParserImpl;
import p325e9.Block;
import p325e9.Node2;
import p347g9.BlockParserFactory;
import p358h9.DelimiterProcessor;

/* JADX INFO: renamed from: f9.d */
/* JADX INFO: compiled from: Parser.java */
/* JADX INFO: loaded from: classes3.dex */
public class C8248d {

    /* JADX INFO: renamed from: a */
    public final List<BlockParserFactory> f31998a;

    /* JADX INFO: renamed from: b */
    public final List<DelimiterProcessor> f31999b;

    /* JADX INFO: renamed from: c */
    public final InlineParserFactory f32000c;

    /* JADX INFO: renamed from: d */
    public final List<PostProcessor> f32001d;

    /* JADX INFO: renamed from: f9.d$b */
    /* JADX INFO: compiled from: Parser.java */
    public static class b {

        /* JADX INFO: renamed from: a */
        public final List<BlockParserFactory> f32002a = new ArrayList();

        /* JADX INFO: renamed from: b */
        public final List<DelimiterProcessor> f32003b = new ArrayList();

        /* JADX INFO: renamed from: c */
        public final List<PostProcessor> f32004c = new ArrayList();

        /* JADX INFO: renamed from: d */
        public Set<Class<? extends Block>> f32005d = DocumentParser.m15904t();

        /* JADX INFO: renamed from: e */
        public InlineParserFactory f32006e;

        /* JADX INFO: renamed from: f9.d$b$a */
        /* JADX INFO: compiled from: Parser.java */
        public class a implements InlineParserFactory {
            public a() {
            }

            @Override // p336f9.InlineParserFactory
            /* JADX INFO: renamed from: a */
            public InlineParser mo28713a(InlineParserContext inlineParserContext) {
                return new InlineParserImpl(inlineParserContext);
            }
        }

        /* JADX INFO: renamed from: f */
        public C8248d m28722f() {
            return new C8248d(this);
        }

        /* JADX INFO: renamed from: g */
        public final InlineParserFactory m28723g() {
            InlineParserFactory inlineParserFactory = this.f32006e;
            return inlineParserFactory != null ? inlineParserFactory : new a();
        }
    }

    /* JADX INFO: renamed from: a */
    public final DocumentParser m28714a() {
        return new DocumentParser(this.f31998a, this.f32000c, this.f31999b);
    }

    /* JADX INFO: renamed from: b */
    public Node2 m28715b(String str) {
        if (str != null) {
            return m28716c(m28714a().m15924v(str));
        }
        throw new NullPointerException("input must not be null");
    }

    /* JADX INFO: renamed from: c */
    public final Node2 m28716c(Node2 node2) {
        Iterator<PostProcessor> it = this.f32001d.iterator();
        while (it.hasNext()) {
            node2 = it.next().m28724a(node2);
        }
        return node2;
    }

    public C8248d(b bVar) {
        this.f31998a = DocumentParser.m15903m(bVar.f32002a, bVar.f32005d);
        InlineParserFactory inlineParserFactoryM28723g = bVar.m28723g();
        this.f32000c = inlineParserFactoryM28723g;
        this.f32001d = bVar.f32004c;
        List<DelimiterProcessor> list = bVar.f32003b;
        this.f31999b = list;
        inlineParserFactoryM28723g.mo28713a(new InlineParserContextImpl(list, Collections.emptyMap()));
    }
}
