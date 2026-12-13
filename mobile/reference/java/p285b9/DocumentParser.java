package p285b9;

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
import p314d9.Parsing;
import p325e9.Block;
import p325e9.BlockQuote;
import p325e9.Document;
import p325e9.FencedCodeBlock;
import p325e9.Heading;
import p325e9.HtmlBlock;
import p325e9.IndentedCodeBlock;
import p325e9.LinkReferenceDefinition;
import p325e9.ListBlock;
import p325e9.Paragraph;
import p325e9.ThematicBreak;
import p336f9.InlineParser;
import p336f9.InlineParserFactory;
import p347g9.BlockContinue;
import p347g9.BlockParser;
import p347g9.BlockParserFactory;
import p347g9.BlockStart;
import p347g9.MatchedBlockParser;
import p347g9.ParserState2;
import p358h9.DelimiterProcessor;

/* JADX INFO: renamed from: b9.h, reason: use source file name */
/* JADX INFO: compiled from: DocumentParser.java */
/* JADX INFO: loaded from: classes3.dex */
public class DocumentParser implements ParserState2 {

    /* JADX INFO: renamed from: p */
    public static final Set<Class<? extends Block>> f14464p = new LinkedHashSet(Arrays.asList(BlockQuote.class, Heading.class, FencedCodeBlock.class, HtmlBlock.class, ThematicBreak.class, ListBlock.class, IndentedCodeBlock.class));

    /* JADX INFO: renamed from: q */
    public static final Map<Class<? extends Block>, BlockParserFactory> f14465q;

    /* JADX INFO: renamed from: a */
    public CharSequence f14466a;

    /* JADX INFO: renamed from: d */
    public boolean f14469d;

    /* JADX INFO: renamed from: h */
    public boolean f14473h;

    /* JADX INFO: renamed from: i */
    public final List<BlockParserFactory> f14474i;

    /* JADX INFO: renamed from: j */
    public final InlineParserFactory f14475j;

    /* JADX INFO: renamed from: k */
    public final List<DelimiterProcessor> f14476k;

    /* JADX INFO: renamed from: l */
    public final DocumentBlockParser f14477l;

    /* JADX INFO: renamed from: b */
    public int f14467b = 0;

    /* JADX INFO: renamed from: c */
    public int f14468c = 0;

    /* JADX INFO: renamed from: e */
    public int f14470e = 0;

    /* JADX INFO: renamed from: f */
    public int f14471f = 0;

    /* JADX INFO: renamed from: g */
    public int f14472g = 0;

    /* JADX INFO: renamed from: m */
    public final Map<String, LinkReferenceDefinition> f14478m = new LinkedHashMap();

    /* JADX INFO: renamed from: n */
    public List<BlockParser> f14479n = new ArrayList();

    /* JADX INFO: renamed from: o */
    public Set<BlockParser> f14480o = new LinkedHashSet();

    /* JADX INFO: renamed from: b9.h$a */
    /* JADX INFO: compiled from: DocumentParser.java */
    public static class a implements MatchedBlockParser {

        /* JADX INFO: renamed from: a */
        public final BlockParser f14481a;

        public a(BlockParser blockParser) {
            this.f14481a = blockParser;
        }

        @Override // p347g9.MatchedBlockParser
        /* JADX INFO: renamed from: a */
        public BlockParser mo15929a() {
            return this.f14481a;
        }

        @Override // p347g9.MatchedBlockParser
        /* JADX INFO: renamed from: b */
        public CharSequence mo15930b() {
            BlockParser blockParser = this.f14481a;
            if (!(blockParser instanceof ParagraphParser)) {
                return null;
            }
            CharSequence charSequenceM16002i = ((ParagraphParser) blockParser).m16002i();
            if (charSequenceM16002i.length() == 0) {
                return null;
            }
            return charSequenceM16002i;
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
        f14465q = Collections.unmodifiableMap(map);
    }

    public DocumentParser(List<BlockParserFactory> list, InlineParserFactory inlineParserFactory, List<DelimiterProcessor> list2) {
        this.f14474i = list;
        this.f14475j = inlineParserFactory;
        this.f14476k = list2;
        DocumentBlockParser documentBlockParser = new DocumentBlockParser();
        this.f14477l = documentBlockParser;
        m15912h(documentBlockParser);
    }

    /* JADX INFO: renamed from: m */
    public static List<BlockParserFactory> m15903m(List<BlockParserFactory> list, Set<Class<? extends Block>> set) {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(list);
        Iterator<Class<? extends Block>> it = set.iterator();
        while (it.hasNext()) {
            arrayList.add(f14465q.get(it.next()));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: t */
    public static Set<Class<? extends Block>> m15904t() {
        return f14464p;
    }

    @Override // p347g9.ParserState2
    /* JADX INFO: renamed from: a */
    public boolean mo15905a() {
        return this.f14473h;
    }

    @Override // p347g9.ParserState2
    /* JADX INFO: renamed from: b */
    public int mo15906b() {
        return this.f14472g;
    }

    @Override // p347g9.ParserState2
    /* JADX INFO: renamed from: c */
    public CharSequence mo15907c() {
        return this.f14466a;
    }

    @Override // p347g9.ParserState2
    /* JADX INFO: renamed from: d */
    public int mo15908d() {
        return this.f14470e;
    }

    @Override // p347g9.ParserState2
    /* JADX INFO: renamed from: e */
    public BlockParser mo15909e() {
        List<BlockParser> list = this.f14479n;
        return list.get(list.size() - 1);
    }

    @Override // p347g9.ParserState2
    /* JADX INFO: renamed from: f */
    public int mo15910f() {
        return this.f14467b;
    }

    @Override // p347g9.ParserState2
    /* JADX INFO: renamed from: g */
    public int mo15911g() {
        return this.f14468c;
    }

    /* JADX INFO: renamed from: h */
    public final void m15912h(BlockParser blockParser) {
        this.f14479n.add(blockParser);
        this.f14480o.add(blockParser);
    }

    /* JADX INFO: renamed from: i */
    public final <T extends BlockParser> T m15913i(T t10) {
        while (!mo15909e().mo15883b(t10.mo15886g())) {
            m15918o(mo15909e());
        }
        mo15909e().mo15886g().m27771b(t10.mo15886g());
        m15912h(t10);
        return t10;
    }

    /* JADX INFO: renamed from: j */
    public final void m15914j(ParagraphParser paragraphParser) {
        for (LinkReferenceDefinition linkReferenceDefinition : paragraphParser.m16003j()) {
            paragraphParser.mo15886g().m27777i(linkReferenceDefinition);
            String strM27767n = linkReferenceDefinition.m27767n();
            if (!this.f14478m.containsKey(strM27767n)) {
                this.f14478m.put(strM27767n, linkReferenceDefinition);
            }
        }
    }

    /* JADX INFO: renamed from: k */
    public final void m15915k() {
        CharSequence charSequenceSubSequence;
        if (this.f14469d) {
            int i10 = this.f14467b + 1;
            CharSequence charSequence = this.f14466a;
            CharSequence charSequenceSubSequence2 = charSequence.subSequence(i10, charSequence.length());
            int iM27534a = Parsing.m27534a(this.f14468c);
            StringBuilder sb = new StringBuilder(charSequenceSubSequence2.length() + iM27534a);
            for (int i11 = 0; i11 < iM27534a; i11++) {
                sb.append(' ');
            }
            sb.append(charSequenceSubSequence2);
            charSequenceSubSequence = sb.toString();
        } else {
            CharSequence charSequence2 = this.f14466a;
            charSequenceSubSequence = charSequence2.subSequence(this.f14467b, charSequence2.length());
        }
        mo15909e().mo15901h(charSequenceSubSequence);
    }

    /* JADX INFO: renamed from: l */
    public final void m15916l() {
        if (this.f14466a.charAt(this.f14467b) != '\t') {
            this.f14467b++;
            this.f14468c++;
        } else {
            this.f14467b++;
            int i10 = this.f14468c;
            this.f14468c = i10 + Parsing.m27534a(i10);
        }
    }

    /* JADX INFO: renamed from: n */
    public final void m15917n() {
        List<BlockParser> list = this.f14479n;
        list.remove(list.size() - 1);
    }

    /* JADX INFO: renamed from: o */
    public final void m15918o(BlockParser blockParser) {
        if (mo15909e() == blockParser) {
            m15917n();
        }
        if (blockParser instanceof ParagraphParser) {
            m15914j((ParagraphParser) blockParser);
        }
        blockParser.mo15934d();
    }

    /* JADX INFO: renamed from: p */
    public final Document m15919p() {
        m15920q(this.f14479n);
        m15926x();
        return this.f14477l.mo15886g();
    }

    /* JADX INFO: renamed from: q */
    public final void m15920q(List<BlockParser> list) {
        for (int size = list.size() - 1; size >= 0; size--) {
            m15918o(list.get(size));
        }
    }

    /* JADX INFO: renamed from: r */
    public final BlockStartImpl m15921r(BlockParser blockParser) {
        a aVar = new a(blockParser);
        Iterator<BlockParserFactory> it = this.f14474i.iterator();
        while (it.hasNext()) {
            BlockStart blockStartMo15888a = it.next().mo15888a(this, aVar);
            if (blockStartMo15888a instanceof BlockStartImpl) {
                return (BlockStartImpl) blockStartMo15888a;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: s */
    public final void m15922s() {
        int i10 = this.f14467b;
        int i11 = this.f14468c;
        this.f14473h = true;
        int length = this.f14466a.length();
        while (i10 < length) {
            char cCharAt = this.f14466a.charAt(i10);
            if (cCharAt == '\t') {
                i10++;
                i11 += 4 - (i11 % 4);
            } else if (cCharAt != ' ') {
                this.f14473h = false;
                break;
            } else {
                i10++;
                i11++;
            }
        }
        this.f14470e = i10;
        this.f14471f = i11;
        this.f14472g = i11 - this.f14468c;
    }

    /* JADX INFO: renamed from: u */
    public final void m15923u(CharSequence charSequence) {
        this.f14466a = Parsing.m27543j(charSequence);
        this.f14467b = 0;
        this.f14468c = 0;
        this.f14469d = false;
        List<BlockParser> list = this.f14479n;
        int i10 = 1;
        for (BlockParser blockParser : list.subList(1, list.size())) {
            m15922s();
            BlockContinue blockContinueMo15885e = blockParser.mo15885e(this);
            if (!(blockContinueMo15885e instanceof BlockContinueImpl)) {
                break;
            }
            BlockContinueImpl blockContinueImpl = (BlockContinueImpl) blockContinueMo15885e;
            if (blockContinueImpl.m15880g()) {
                m15918o(blockParser);
                return;
            }
            if (blockContinueImpl.m15879f() != -1) {
                m15928z(blockContinueImpl.m15879f());
            } else if (blockContinueImpl.m15878e() != -1) {
                m15927y(blockContinueImpl.m15878e());
            }
            i10++;
        }
        List<BlockParser> list2 = this.f14479n;
        ArrayList arrayList = new ArrayList(list2.subList(i10, list2.size()));
        BlockParser blockParser2 = this.f14479n.get(i10 - 1);
        boolean zIsEmpty = arrayList.isEmpty();
        boolean zMo15884c = (blockParser2.mo15886g() instanceof Paragraph) || blockParser2.mo15884c();
        while (zMo15884c) {
            m15922s();
            if (mo15905a() || (this.f14472g < Parsing.f27264a && Parsing.m27541h(this.f14466a, this.f14470e))) {
                m15928z(this.f14470e);
                break;
            }
            BlockStartImpl blockStartImplM15921r = m15921r(blockParser2);
            if (blockStartImplM15921r == null) {
                m15928z(this.f14470e);
                break;
            }
            if (!zIsEmpty) {
                m15920q(arrayList);
                zIsEmpty = true;
            }
            if (blockStartImplM15921r.m15894h() != -1) {
                m15928z(blockStartImplM15921r.m15894h());
            } else if (blockStartImplM15921r.m15893g() != -1) {
                m15927y(blockStartImplM15921r.m15893g());
            }
            if (blockStartImplM15921r.m15895i()) {
                m15925w();
            }
            BlockParser[] blockParserArrM15892f = blockStartImplM15921r.m15892f();
            int length = blockParserArrM15892f.length;
            int i11 = 0;
            while (i11 < length) {
                BlockParser blockParser3 = blockParserArrM15892f[i11];
                BlockParser blockParserM15913i = m15913i(blockParser3);
                i11++;
                zMo15884c = blockParser3.mo15884c();
                blockParser2 = blockParserM15913i;
            }
        }
        if (!zIsEmpty && !mo15905a() && mo15909e().mo16001f()) {
            m15915k();
            return;
        }
        if (!zIsEmpty) {
            m15920q(arrayList);
        }
        if (!blockParser2.mo15884c()) {
            m15915k();
        } else {
            if (mo15905a()) {
                return;
            }
            m15913i(new ParagraphParser());
            m15915k();
        }
    }

    /* JADX INFO: renamed from: v */
    public Document m15924v(String str) {
        int i10 = 0;
        while (true) {
            int iM27536c = Parsing.m27536c(str, i10);
            if (iM27536c == -1) {
                break;
            }
            m15923u(str.substring(i10, iM27536c));
            i10 = iM27536c + 1;
            if (i10 < str.length() && str.charAt(iM27536c) == '\r' && str.charAt(i10) == '\n') {
                i10 = iM27536c + 2;
            }
        }
        if (str.length() > 0 && (i10 == 0 || i10 < str.length())) {
            m15923u(str.substring(i10));
        }
        return m15919p();
    }

    /* JADX INFO: renamed from: w */
    public final void m15925w() {
        BlockParser blockParserMo15909e = mo15909e();
        m15917n();
        this.f14480o.remove(blockParserMo15909e);
        if (blockParserMo15909e instanceof ParagraphParser) {
            m15914j((ParagraphParser) blockParserMo15909e);
        }
        blockParserMo15909e.mo15886g().m27778l();
    }

    /* JADX INFO: renamed from: x */
    public final void m15926x() {
        InlineParser inlineParserMo28713a = this.f14475j.mo28713a(new InlineParserContextImpl(this.f14476k, this.f14478m));
        Iterator<BlockParser> it = this.f14480o.iterator();
        while (it.hasNext()) {
            it.next().mo15941a(inlineParserMo28713a);
        }
    }

    /* JADX INFO: renamed from: y */
    public final void m15927y(int i10) {
        int i11;
        int i12 = this.f14471f;
        if (i10 >= i12) {
            this.f14467b = this.f14470e;
            this.f14468c = i12;
        }
        int length = this.f14466a.length();
        while (true) {
            i11 = this.f14468c;
            if (i11 >= i10 || this.f14467b == length) {
                break;
            } else {
                m15916l();
            }
        }
        if (i11 <= i10) {
            this.f14469d = false;
            return;
        }
        this.f14467b--;
        this.f14468c = i10;
        this.f14469d = true;
    }

    /* JADX INFO: renamed from: z */
    public final void m15928z(int i10) {
        int i11 = this.f14470e;
        if (i10 >= i11) {
            this.f14467b = i11;
            this.f14468c = this.f14471f;
        }
        int length = this.f14466a.length();
        while (true) {
            int i12 = this.f14467b;
            if (i12 >= i10 || i12 == length) {
                break;
            } else {
                m15916l();
            }
        }
        this.f14469d = false;
    }
}
