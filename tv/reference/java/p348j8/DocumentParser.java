package p348j8;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import p368l8.Parsing;
import p378m8.Block;
import p378m8.BlockQuote;
import p378m8.Document;
import p378m8.FencedCodeBlock;
import p378m8.Heading;
import p378m8.HtmlBlock;
import p378m8.IndentedCodeBlock;
import p378m8.LinkReferenceDefinition;
import p378m8.ListBlock;
import p378m8.Paragraph;
import p378m8.ThematicBreak;
import p388n8.InlineParser;
import p388n8.InlineParserFactory;
import p398o8.BlockContinue;
import p398o8.BlockParser;
import p398o8.BlockParserFactory;
import p398o8.BlockStart;
import p398o8.MatchedBlockParser;
import p398o8.ParserState2;
import p408p8.DelimiterProcessor;

/* JADX INFO: renamed from: j8.h, reason: use source file name */
/* JADX INFO: compiled from: DocumentParser.java */
/* JADX INFO: loaded from: classes3.dex */
public class DocumentParser implements ParserState2 {

    /* JADX INFO: renamed from: p */
    public static final Set<Class<? extends Block>> f16429p = new LinkedHashSet(Arrays.asList(BlockQuote.class, Heading.class, FencedCodeBlock.class, HtmlBlock.class, ThematicBreak.class, ListBlock.class, IndentedCodeBlock.class));

    /* JADX INFO: renamed from: q */
    public static final Map<Class<? extends Block>, BlockParserFactory> f16430q;

    /* JADX INFO: renamed from: a */
    public CharSequence f16431a;

    /* JADX INFO: renamed from: d */
    public boolean f16434d;

    /* JADX INFO: renamed from: h */
    public boolean f16438h;

    /* JADX INFO: renamed from: i */
    public final List<BlockParserFactory> f16439i;

    /* JADX INFO: renamed from: j */
    public final InlineParserFactory f16440j;

    /* JADX INFO: renamed from: k */
    public final List<DelimiterProcessor> f16441k;

    /* JADX INFO: renamed from: l */
    public final DocumentBlockParser f16442l;

    /* JADX INFO: renamed from: b */
    public int f16432b = 0;

    /* JADX INFO: renamed from: c */
    public int f16433c = 0;

    /* JADX INFO: renamed from: e */
    public int f16435e = 0;

    /* JADX INFO: renamed from: f */
    public int f16436f = 0;

    /* JADX INFO: renamed from: g */
    public int f16437g = 0;

    /* JADX INFO: renamed from: m */
    public final Map<String, LinkReferenceDefinition> f16443m = new LinkedHashMap();

    /* JADX INFO: renamed from: n */
    public List<BlockParser> f16444n = new ArrayList();

    /* JADX INFO: renamed from: o */
    public Set<BlockParser> f16445o = new LinkedHashSet();

    /* JADX INFO: renamed from: j8.h$a */
    /* JADX INFO: compiled from: DocumentParser.java */
    public static class a implements MatchedBlockParser {

        /* JADX INFO: renamed from: a */
        public final BlockParser f16446a;

        public a(BlockParser blockParser) {
            this.f16446a = blockParser;
        }

        @Override // p398o8.MatchedBlockParser
        /* JADX INFO: renamed from: a */
        public BlockParser mo19086a() {
            return this.f16446a;
        }

        @Override // p398o8.MatchedBlockParser
        /* JADX INFO: renamed from: b */
        public CharSequence mo19087b() {
            BlockParser blockParser = this.f16446a;
            if (!(blockParser instanceof ParagraphParser)) {
                return null;
            }
            CharSequence charSequenceM19159i = ((ParagraphParser) blockParser).m19159i();
            if (charSequenceM19159i.length() == 0) {
                return null;
            }
            return charSequenceM19159i;
        }
    }

    static {
        HashMap map = new HashMap();
        map.put(BlockQuote.class, new BlockQuoteParser.a());
        map.put(Heading.class, new HeadingParser.a());
        map.put(FencedCodeBlock.class, new FencedCodeBlockParser.a());
        map.put(HtmlBlock.class, new HtmlBlockParser.b());
        map.put(ThematicBreak.class, new ThematicBreakParser.a());
        map.put(ListBlock.class, new ListBlockParser.a());
        map.put(IndentedCodeBlock.class, new IndentedCodeBlockParser.a());
        f16430q = Collections.unmodifiableMap(map);
    }

    public DocumentParser(List<BlockParserFactory> list, InlineParserFactory inlineParserFactory, List<DelimiterProcessor> list2) {
        this.f16439i = list;
        this.f16440j = inlineParserFactory;
        this.f16441k = list2;
        DocumentBlockParser documentBlockParser = new DocumentBlockParser();
        this.f16442l = documentBlockParser;
        m19069h(documentBlockParser);
    }

    /* JADX INFO: renamed from: m */
    public static List<BlockParserFactory> m19060m(List<BlockParserFactory> list, Set<Class<? extends Block>> set) {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(list);
        Iterator<Class<? extends Block>> it = set.iterator();
        while (it.hasNext()) {
            arrayList.add(f16430q.get(it.next()));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: t */
    public static Set<Class<? extends Block>> m19061t() {
        return f16429p;
    }

    @Override // p398o8.ParserState2
    /* JADX INFO: renamed from: a */
    public boolean mo19062a() {
        return this.f16438h;
    }

    @Override // p398o8.ParserState2
    /* JADX INFO: renamed from: b */
    public int mo19063b() {
        return this.f16437g;
    }

    @Override // p398o8.ParserState2
    /* JADX INFO: renamed from: c */
    public CharSequence mo19064c() {
        return this.f16431a;
    }

    @Override // p398o8.ParserState2
    /* JADX INFO: renamed from: d */
    public int mo19065d() {
        return this.f16435e;
    }

    @Override // p398o8.ParserState2
    /* JADX INFO: renamed from: e */
    public BlockParser mo19066e() {
        List<BlockParser> list = this.f16444n;
        return list.get(list.size() - 1);
    }

    @Override // p398o8.ParserState2
    /* JADX INFO: renamed from: f */
    public int mo19067f() {
        return this.f16432b;
    }

    @Override // p398o8.ParserState2
    /* JADX INFO: renamed from: g */
    public int mo19068g() {
        return this.f16433c;
    }

    /* JADX INFO: renamed from: h */
    public final void m19069h(BlockParser blockParser) {
        this.f16444n.add(blockParser);
        this.f16445o.add(blockParser);
    }

    /* JADX INFO: renamed from: i */
    public final <T extends BlockParser> T m19070i(T t9) {
        while (!mo19066e().mo19042f(t9.mo19043g())) {
            m19075o(mo19066e());
        }
        mo19066e().mo19043g().m21715b(t9.mo19043g());
        m19069h(t9);
        return t9;
    }

    /* JADX INFO: renamed from: j */
    public final void m19071j(ParagraphParser paragraphParser) {
        for (LinkReferenceDefinition linkReferenceDefinition : paragraphParser.m19160j()) {
            paragraphParser.mo19043g().m21721i(linkReferenceDefinition);
            String strM21711n = linkReferenceDefinition.m21711n();
            if (!this.f16443m.containsKey(strM21711n)) {
                this.f16443m.put(strM21711n, linkReferenceDefinition);
            }
        }
    }

    /* JADX INFO: renamed from: k */
    public final void m19072k() {
        CharSequence charSequenceSubSequence;
        if (this.f16434d) {
            int i9 = this.f16432b + 1;
            CharSequence charSequence = this.f16431a;
            CharSequence charSequenceSubSequence2 = charSequence.subSequence(i9, charSequence.length());
            int iM21147a = Parsing.m21147a(this.f16433c);
            StringBuilder sb = new StringBuilder(charSequenceSubSequence2.length() + iM21147a);
            for (int i10 = 0; i10 < iM21147a; i10++) {
                sb.append(' ');
            }
            sb.append(charSequenceSubSequence2);
            charSequenceSubSequence = sb.toString();
        } else {
            CharSequence charSequence2 = this.f16431a;
            charSequenceSubSequence = charSequence2.subSequence(this.f16432b, charSequence2.length());
        }
        mo19066e().mo19058h(charSequenceSubSequence);
    }

    /* JADX INFO: renamed from: l */
    public final void m19073l() {
        if (this.f16431a.charAt(this.f16432b) != '\t') {
            this.f16432b++;
            this.f16433c++;
        } else {
            this.f16432b++;
            int i9 = this.f16433c;
            this.f16433c = i9 + Parsing.m21147a(i9);
        }
    }

    /* JADX INFO: renamed from: n */
    public final void m19074n() {
        List<BlockParser> list = this.f16444n;
        list.remove(list.size() - 1);
    }

    /* JADX INFO: renamed from: o */
    public final void m19075o(BlockParser blockParser) {
        if (mo19066e() == blockParser) {
            m19074n();
        }
        if (blockParser instanceof ParagraphParser) {
            m19071j((ParagraphParser) blockParser);
        }
        blockParser.mo19091b();
    }

    /* JADX INFO: renamed from: p */
    public final Document m19076p() {
        m19077q(this.f16444n);
        m19083x();
        return this.f16442l.mo19043g();
    }

    /* JADX INFO: renamed from: q */
    public final void m19077q(List<BlockParser> list) {
        for (int size = list.size() - 1; size >= 0; size--) {
            m19075o(list.get(size));
        }
    }

    /* JADX INFO: renamed from: r */
    public final BlockStartImpl m19078r(BlockParser blockParser) {
        a aVar = new a(blockParser);
        Iterator<BlockParserFactory> it = this.f16439i.iterator();
        while (it.hasNext()) {
            BlockStart blockStartMo19045a = it.next().mo19045a(this, aVar);
            if (blockStartMo19045a instanceof BlockStartImpl) {
                return (BlockStartImpl) blockStartMo19045a;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: s */
    public final void m19079s() {
        int i9 = this.f16432b;
        int i10 = this.f16433c;
        this.f16438h = true;
        int length = this.f16431a.length();
        while (i9 < length) {
            char cCharAt = this.f16431a.charAt(i9);
            if (cCharAt == '\t') {
                i9++;
                i10 += 4 - (i10 % 4);
            } else if (cCharAt != ' ') {
                this.f16438h = false;
                break;
            } else {
                i9++;
                i10++;
            }
        }
        this.f16435e = i9;
        this.f16436f = i10;
        this.f16437g = i10 - this.f16433c;
    }

    /* JADX INFO: renamed from: u */
    public final void m19080u(CharSequence charSequence) {
        this.f16431a = Parsing.m21156j(charSequence);
        this.f16432b = 0;
        this.f16433c = 0;
        this.f16434d = false;
        List<BlockParser> list = this.f16444n;
        int i9 = 1;
        for (BlockParser blockParser : list.subList(1, list.size())) {
            m19079s();
            BlockContinue blockContinueMo19041d = blockParser.mo19041d(this);
            if (!(blockContinueMo19041d instanceof BlockContinueImpl)) {
                break;
            }
            BlockContinueImpl blockContinueImpl = (BlockContinueImpl) blockContinueMo19041d;
            if (blockContinueImpl.m19037g()) {
                m19075o(blockParser);
                return;
            }
            if (blockContinueImpl.m19036f() != -1) {
                m19085z(blockContinueImpl.m19036f());
            } else if (blockContinueImpl.m19035e() != -1) {
                m19084y(blockContinueImpl.m19035e());
            }
            i9++;
        }
        List<BlockParser> list2 = this.f16444n;
        ArrayList arrayList = new ArrayList(list2.subList(i9, list2.size()));
        BlockParser blockParser2 = this.f16444n.get(i9 - 1);
        boolean zIsEmpty = arrayList.isEmpty();
        boolean zMo19040a = (blockParser2.mo19043g() instanceof Paragraph) || blockParser2.mo19040a();
        while (zMo19040a) {
            m19079s();
            if (mo19062a() || (this.f16437g < Parsing.f18053a && Parsing.m21154h(this.f16431a, this.f16435e))) {
                m19085z(this.f16435e);
                break;
            }
            BlockStartImpl blockStartImplM19078r = m19078r(blockParser2);
            if (blockStartImplM19078r == null) {
                m19085z(this.f16435e);
                break;
            }
            if (!zIsEmpty) {
                m19077q(arrayList);
                zIsEmpty = true;
            }
            if (blockStartImplM19078r.m19051h() != -1) {
                m19085z(blockStartImplM19078r.m19051h());
            } else if (blockStartImplM19078r.m19050g() != -1) {
                m19084y(blockStartImplM19078r.m19050g());
            }
            if (blockStartImplM19078r.m19052i()) {
                m19082w();
            }
            BlockParser[] blockParserArrM19049f = blockStartImplM19078r.m19049f();
            int length = blockParserArrM19049f.length;
            int i10 = 0;
            while (i10 < length) {
                BlockParser blockParser3 = blockParserArrM19049f[i10];
                BlockParser blockParserM19070i = m19070i(blockParser3);
                i10++;
                zMo19040a = blockParser3.mo19040a();
                blockParser2 = blockParserM19070i;
            }
        }
        if (!zIsEmpty && !mo19062a() && mo19066e().mo19158e()) {
            m19072k();
            return;
        }
        if (!zIsEmpty) {
            m19077q(arrayList);
        }
        if (!blockParser2.mo19040a()) {
            m19072k();
        } else {
            if (mo19062a()) {
                return;
            }
            m19070i(new ParagraphParser());
            m19072k();
        }
    }

    /* JADX INFO: renamed from: v */
    public Document m19081v(String str) {
        int i9 = 0;
        while (true) {
            int iM21149c = Parsing.m21149c(str, i9);
            if (iM21149c == -1) {
                break;
            }
            m19080u(str.substring(i9, iM21149c));
            i9 = iM21149c + 1;
            if (i9 < str.length() && str.charAt(iM21149c) == '\r' && str.charAt(i9) == '\n') {
                i9 = iM21149c + 2;
            }
        }
        if (str.length() > 0 && (i9 == 0 || i9 < str.length())) {
            m19080u(str.substring(i9));
        }
        return m19076p();
    }

    /* JADX INFO: renamed from: w */
    public final void m19082w() {
        BlockParser blockParserMo19066e = mo19066e();
        m19074n();
        this.f16445o.remove(blockParserMo19066e);
        if (blockParserMo19066e instanceof ParagraphParser) {
            m19071j((ParagraphParser) blockParserMo19066e);
        }
        blockParserMo19066e.mo19043g().m21722l();
    }

    /* JADX INFO: renamed from: x */
    public final void m19083x() {
        InlineParser inlineParserMo22414a = this.f16440j.mo22414a(new InlineParserContextImpl(this.f16441k, this.f16443m));
        Iterator<BlockParser> it = this.f16445o.iterator();
        while (it.hasNext()) {
            it.next().mo19098c(inlineParserMo22414a);
        }
    }

    /* JADX INFO: renamed from: y */
    public final void m19084y(int i9) {
        int i10;
        int i11 = this.f16436f;
        if (i9 >= i11) {
            this.f16432b = this.f16435e;
            this.f16433c = i11;
        }
        int length = this.f16431a.length();
        while (true) {
            i10 = this.f16433c;
            if (i10 >= i9 || this.f16432b == length) {
                break;
            } else {
                m19073l();
            }
        }
        if (i10 <= i9) {
            this.f16434d = false;
            return;
        }
        this.f16432b--;
        this.f16433c = i9;
        this.f16434d = true;
    }

    /* JADX INFO: renamed from: z */
    public final void m19085z(int i9) {
        int i10 = this.f16435e;
        if (i9 >= i10) {
            this.f16432b = i10;
            this.f16433c = this.f16436f;
        }
        int length = this.f16431a.length();
        while (true) {
            int i11 = this.f16432b;
            if (i11 >= i9 || i11 == length) {
                break;
            } else {
                m19073l();
            }
        }
        this.f16434d = false;
    }
}
