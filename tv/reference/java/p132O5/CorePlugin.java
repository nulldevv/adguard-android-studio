package p132O5;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p123N5.AbstractMarkwonPlugin;
import p123N5.MarkwonConfiguration;
import p123N5.MarkwonSpansFactory;
import p123N5.MarkwonVisitor;
import p123N5.RenderProps;
import p123N5.SpanFactory2;
import p141P5.BlockQuoteSpanFactory;
import p141P5.CodeBlockSpanFactory;
import p141P5.CodeSpanFactory;
import p141P5.EmphasisSpanFactory;
import p141P5.HeadingSpanFactory;
import p141P5.LinkSpanFactory;
import p141P5.ListItemSpanFactory;
import p141P5.StrongEmphasisSpanFactory;
import p141P5.ThematicBreakSpanFactory;
import p159R5.ImageProps;
import p378m8.Block;
import p378m8.BlockQuote;
import p378m8.BulletList;
import p378m8.Code2;
import p378m8.Emphasis;
import p378m8.FencedCodeBlock;
import p378m8.HardLineBreak;
import p378m8.Heading;
import p378m8.Image;
import p378m8.IndentedCodeBlock;
import p378m8.Link;
import p378m8.ListBlock;
import p378m8.ListItem;
import p378m8.Node2;
import p378m8.OrderedList;
import p378m8.Paragraph;
import p378m8.SoftLineBreak;
import p378m8.StrongEmphasis;
import p378m8.Text;
import p378m8.ThematicBreak;

/* JADX INFO: renamed from: O5.a, reason: use source file name */
/* JADX INFO: compiled from: CorePlugin.java */
/* JADX INFO: loaded from: classes2.dex */
public class CorePlugin extends AbstractMarkwonPlugin {

    /* JADX INFO: renamed from: a */
    public final List<p> f3960a = new ArrayList(0);

    /* JADX INFO: renamed from: O5.a$a */
    /* JADX INFO: compiled from: CorePlugin.java */
    public class a implements MarkwonVisitor.c<ThematicBreak> {
        @Override // p123N5.MarkwonVisitor.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void mo4613a(@NonNull MarkwonVisitor markwonVisitor, @NonNull ThematicBreak thematicBreak) {
            markwonVisitor.mo4610w(thematicBreak);
            int length = markwonVisitor.length();
            markwonVisitor.builder().append((char) 160);
            markwonVisitor.mo4601C(thematicBreak, length);
            markwonVisitor.mo4608s(thematicBreak);
        }
    }

    /* JADX INFO: renamed from: O5.a$b */
    /* JADX INFO: compiled from: CorePlugin.java */
    public class b implements MarkwonVisitor.c<Heading> {
        @Override // p123N5.MarkwonVisitor.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void mo4613a(@NonNull MarkwonVisitor markwonVisitor, @NonNull Heading heading) {
            markwonVisitor.mo4610w(heading);
            int length = markwonVisitor.length();
            markwonVisitor.mo4604g(heading);
            CoreProps.f3965d.m4642d(markwonVisitor.mo4602D(), Integer.valueOf(heading.m21701n()));
            markwonVisitor.mo4601C(heading, length);
            markwonVisitor.mo4608s(heading);
        }
    }

    /* JADX INFO: renamed from: O5.a$c */
    /* JADX INFO: compiled from: CorePlugin.java */
    public class c implements MarkwonVisitor.c<SoftLineBreak> {
        @Override // p123N5.MarkwonVisitor.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void mo4613a(@NonNull MarkwonVisitor markwonVisitor, @NonNull SoftLineBreak softLineBreak) {
            markwonVisitor.builder().append(' ');
        }
    }

    /* JADX INFO: renamed from: O5.a$d */
    /* JADX INFO: compiled from: CorePlugin.java */
    public class d implements MarkwonVisitor.c<HardLineBreak> {
        @Override // p123N5.MarkwonVisitor.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void mo4613a(@NonNull MarkwonVisitor markwonVisitor, @NonNull HardLineBreak hardLineBreak) {
            markwonVisitor.mo4609v();
        }
    }

    /* JADX INFO: renamed from: O5.a$e */
    /* JADX INFO: compiled from: CorePlugin.java */
    public class e implements MarkwonVisitor.c<Paragraph> {
        @Override // p123N5.MarkwonVisitor.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void mo4613a(@NonNull MarkwonVisitor markwonVisitor, @NonNull Paragraph paragraph) {
            boolean zM4765w = CorePlugin.m4765w(paragraph);
            if (!zM4765w) {
                markwonVisitor.mo4610w(paragraph);
            }
            int length = markwonVisitor.length();
            markwonVisitor.mo4604g(paragraph);
            CoreProps.f3967f.m4642d(markwonVisitor.mo4602D(), Boolean.valueOf(zM4765w));
            markwonVisitor.mo4601C(paragraph, length);
            if (zM4765w) {
                return;
            }
            markwonVisitor.mo4608s(paragraph);
        }
    }

    /* JADX INFO: renamed from: O5.a$f */
    /* JADX INFO: compiled from: CorePlugin.java */
    public class f implements MarkwonVisitor.c<Link> {
        @Override // p123N5.MarkwonVisitor.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void mo4613a(@NonNull MarkwonVisitor markwonVisitor, @NonNull Link link) {
            int length = markwonVisitor.length();
            markwonVisitor.mo4604g(link);
            CoreProps.f3966e.m4642d(markwonVisitor.mo4602D(), link.m21709m());
            markwonVisitor.mo4601C(link, length);
        }
    }

    /* JADX INFO: renamed from: O5.a$g */
    /* JADX INFO: compiled from: CorePlugin.java */
    public class g implements MarkwonVisitor.c<Text> {
        public g() {
        }

        @Override // p123N5.MarkwonVisitor.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void mo4613a(@NonNull MarkwonVisitor markwonVisitor, @NonNull Text text) {
            String strM21727m = text.m21727m();
            markwonVisitor.builder().m4654d(strM21727m);
            if (CorePlugin.this.f3960a.isEmpty()) {
                return;
            }
            int length = markwonVisitor.length() - strM21727m.length();
            Iterator it = CorePlugin.this.f3960a.iterator();
            while (it.hasNext()) {
                ((p) it.next()).m4785a(markwonVisitor, strM21727m, length);
            }
        }
    }

    /* JADX INFO: renamed from: O5.a$h */
    /* JADX INFO: compiled from: CorePlugin.java */
    public class h implements MarkwonVisitor.c<StrongEmphasis> {
        @Override // p123N5.MarkwonVisitor.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void mo4613a(@NonNull MarkwonVisitor markwonVisitor, @NonNull StrongEmphasis strongEmphasis) {
            int length = markwonVisitor.length();
            markwonVisitor.mo4604g(strongEmphasis);
            markwonVisitor.mo4601C(strongEmphasis, length);
        }
    }

    /* JADX INFO: renamed from: O5.a$i */
    /* JADX INFO: compiled from: CorePlugin.java */
    public class i implements MarkwonVisitor.c<Emphasis> {
        @Override // p123N5.MarkwonVisitor.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void mo4613a(@NonNull MarkwonVisitor markwonVisitor, @NonNull Emphasis emphasis) {
            int length = markwonVisitor.length();
            markwonVisitor.mo4604g(emphasis);
            markwonVisitor.mo4601C(emphasis, length);
        }
    }

    /* JADX INFO: renamed from: O5.a$j */
    /* JADX INFO: compiled from: CorePlugin.java */
    public class j implements MarkwonVisitor.c<BlockQuote> {
        @Override // p123N5.MarkwonVisitor.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void mo4613a(@NonNull MarkwonVisitor markwonVisitor, @NonNull BlockQuote blockQuote) {
            markwonVisitor.mo4610w(blockQuote);
            int length = markwonVisitor.length();
            markwonVisitor.mo4604g(blockQuote);
            markwonVisitor.mo4601C(blockQuote, length);
            markwonVisitor.mo4608s(blockQuote);
        }
    }

    /* JADX INFO: renamed from: O5.a$k */
    /* JADX INFO: compiled from: CorePlugin.java */
    public class k implements MarkwonVisitor.c<Code2> {
        @Override // p123N5.MarkwonVisitor.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void mo4613a(@NonNull MarkwonVisitor markwonVisitor, @NonNull Code2 code2) {
            int length = markwonVisitor.length();
            markwonVisitor.builder().append((char) 160).m4654d(code2.m21689m()).append((char) 160);
            markwonVisitor.mo4601C(code2, length);
        }
    }

    /* JADX INFO: renamed from: O5.a$l */
    /* JADX INFO: compiled from: CorePlugin.java */
    public class l implements MarkwonVisitor.c<FencedCodeBlock> {
        @Override // p123N5.MarkwonVisitor.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void mo4613a(@NonNull MarkwonVisitor markwonVisitor, @NonNull FencedCodeBlock fencedCodeBlock) {
            CorePlugin.m4751G(markwonVisitor, fencedCodeBlock.m21694q(), fencedCodeBlock.m21695r(), fencedCodeBlock);
        }
    }

    /* JADX INFO: renamed from: O5.a$m */
    /* JADX INFO: compiled from: CorePlugin.java */
    public class m implements MarkwonVisitor.c<IndentedCodeBlock> {
        @Override // p123N5.MarkwonVisitor.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void mo4613a(@NonNull MarkwonVisitor markwonVisitor, @NonNull IndentedCodeBlock indentedCodeBlock) {
            CorePlugin.m4751G(markwonVisitor, null, indentedCodeBlock.m21707n(), indentedCodeBlock);
        }
    }

    /* JADX INFO: renamed from: O5.a$n */
    /* JADX INFO: compiled from: CorePlugin.java */
    public class n implements MarkwonVisitor.c<Image> {
        @Override // p123N5.MarkwonVisitor.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void mo4613a(@NonNull MarkwonVisitor markwonVisitor, @NonNull Image image) {
            SpanFactory2 spanFactory2 = markwonVisitor.mo4606p().m4589c().get(Image.class);
            if (spanFactory2 == null) {
                markwonVisitor.mo4604g(image);
                return;
            }
            int length = markwonVisitor.length();
            markwonVisitor.mo4604g(image);
            if (length == markwonVisitor.length()) {
                markwonVisitor.builder().append((char) 65532);
            }
            MarkwonConfiguration markwonConfigurationMo4606p = markwonVisitor.mo4606p();
            boolean z9 = image.mo21683f() instanceof Link;
            String strMo6134b = markwonConfigurationMo4606p.m4587a().mo6134b(image.m21706m());
            RenderProps renderPropsMo4602D = markwonVisitor.mo4602D();
            ImageProps.f5064a.m4642d(renderPropsMo4602D, strMo6134b);
            ImageProps.f5065b.m4642d(renderPropsMo4602D, Boolean.valueOf(z9));
            ImageProps.f5066c.m4642d(renderPropsMo4602D, null);
            markwonVisitor.mo4603e(length, spanFactory2.mo4647a(markwonConfigurationMo4606p, renderPropsMo4602D));
        }
    }

    /* JADX INFO: renamed from: O5.a$o */
    /* JADX INFO: compiled from: CorePlugin.java */
    public class o implements MarkwonVisitor.c<ListItem> {
        @Override // p123N5.MarkwonVisitor.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void mo4613a(@NonNull MarkwonVisitor markwonVisitor, @NonNull ListItem listItem) {
            int length = markwonVisitor.length();
            markwonVisitor.mo4604g(listItem);
            Block blockMo21683f = listItem.mo21683f();
            if (blockMo21683f instanceof OrderedList) {
                OrderedList orderedList = (OrderedList) blockMo21683f;
                int iM21724q = orderedList.m21724q();
                CoreProps.f3962a.m4642d(markwonVisitor.mo4602D(), CoreProps.a.ORDERED);
                CoreProps.f3964c.m4642d(markwonVisitor.mo4602D(), Integer.valueOf(iM21724q));
                orderedList.m21726s(orderedList.m21724q() + 1);
            } else {
                CoreProps.f3962a.m4642d(markwonVisitor.mo4602D(), CoreProps.a.BULLET);
                CoreProps.f3963b.m4642d(markwonVisitor.mo4602D(), Integer.valueOf(CorePlugin.m4768z(listItem)));
            }
            markwonVisitor.mo4601C(listItem, length);
            if (markwonVisitor.mo4605m(listItem)) {
                markwonVisitor.mo4609v();
            }
        }
    }

    /* JADX INFO: renamed from: O5.a$p */
    /* JADX INFO: compiled from: CorePlugin.java */
    public interface p {
        /* JADX INFO: renamed from: a */
        void m4785a(@NonNull MarkwonVisitor markwonVisitor, @NonNull String str, int i9);
    }

    /* JADX INFO: renamed from: A */
    public static void m4746A(@NonNull MarkwonVisitor.b bVar) {
        bVar.mo4611a(OrderedList.class, new SimpleBlockNodeVisitor());
    }

    /* JADX INFO: renamed from: B */
    public static void m4747B(@NonNull MarkwonVisitor.b bVar) {
        bVar.mo4611a(Paragraph.class, new e());
    }

    /* JADX INFO: renamed from: C */
    public static void m4748C(@NonNull MarkwonVisitor.b bVar) {
        bVar.mo4611a(SoftLineBreak.class, new c());
    }

    /* JADX INFO: renamed from: D */
    public static void m4749D(@NonNull MarkwonVisitor.b bVar) {
        bVar.mo4611a(StrongEmphasis.class, new h());
    }

    /* JADX INFO: renamed from: F */
    public static void m4750F(@NonNull MarkwonVisitor.b bVar) {
        bVar.mo4611a(ThematicBreak.class, new a());
    }

    @VisibleForTesting
    /* JADX INFO: renamed from: G */
    public static void m4751G(@NonNull MarkwonVisitor markwonVisitor, @Nullable String str, @NonNull String str2, @NonNull Node2 node2) {
        markwonVisitor.mo4610w(node2);
        int length = markwonVisitor.length();
        markwonVisitor.builder().append((char) 160).append('\n').append(markwonVisitor.mo4606p().m4590d().mo6382a(str, str2));
        markwonVisitor.mo4609v();
        markwonVisitor.builder().append((char) 160);
        CoreProps.f3968g.m4642d(markwonVisitor.mo4602D(), str);
        markwonVisitor.mo4601C(node2, length);
        markwonVisitor.mo4608s(node2);
    }

    /* JADX INFO: renamed from: m */
    public static void m4755m(@NonNull MarkwonVisitor.b bVar) {
        bVar.mo4611a(BlockQuote.class, new j());
    }

    /* JADX INFO: renamed from: n */
    public static void m4756n(@NonNull MarkwonVisitor.b bVar) {
        bVar.mo4611a(BulletList.class, new SimpleBlockNodeVisitor());
    }

    /* JADX INFO: renamed from: o */
    public static void m4757o(@NonNull MarkwonVisitor.b bVar) {
        bVar.mo4611a(Code2.class, new k());
    }

    @NonNull
    /* JADX INFO: renamed from: p */
    public static CorePlugin m4758p() {
        return new CorePlugin();
    }

    /* JADX INFO: renamed from: q */
    public static void m4759q(@NonNull MarkwonVisitor.b bVar) {
        bVar.mo4611a(Emphasis.class, new i());
    }

    /* JADX INFO: renamed from: r */
    public static void m4760r(@NonNull MarkwonVisitor.b bVar) {
        bVar.mo4611a(FencedCodeBlock.class, new l());
    }

    /* JADX INFO: renamed from: s */
    public static void m4761s(@NonNull MarkwonVisitor.b bVar) {
        bVar.mo4611a(HardLineBreak.class, new d());
    }

    /* JADX INFO: renamed from: t */
    public static void m4762t(@NonNull MarkwonVisitor.b bVar) {
        bVar.mo4611a(Heading.class, new b());
    }

    /* JADX INFO: renamed from: u */
    public static void m4763u(MarkwonVisitor.b bVar) {
        bVar.mo4611a(Image.class, new n());
    }

    /* JADX INFO: renamed from: v */
    public static void m4764v(@NonNull MarkwonVisitor.b bVar) {
        bVar.mo4611a(IndentedCodeBlock.class, new m());
    }

    /* JADX INFO: renamed from: w */
    public static boolean m4765w(@NonNull Paragraph paragraph) {
        Block blockMo21683f = paragraph.mo21683f();
        if (blockMo21683f == null) {
            return false;
        }
        Node2 node2Mo21683f = blockMo21683f.mo21683f();
        if (node2Mo21683f instanceof ListBlock) {
            return ((ListBlock) node2Mo21683f).m21713n();
        }
        return false;
    }

    /* JADX INFO: renamed from: x */
    public static void m4766x(@NonNull MarkwonVisitor.b bVar) {
        bVar.mo4611a(Link.class, new f());
    }

    /* JADX INFO: renamed from: y */
    public static void m4767y(@NonNull MarkwonVisitor.b bVar) {
        bVar.mo4611a(ListItem.class, new o());
    }

    /* JADX INFO: renamed from: z */
    public static int m4768z(@NonNull Node2 node2) {
        int i9 = 0;
        for (Node2 node2Mo21683f = node2.mo21683f(); node2Mo21683f != null; node2Mo21683f = node2Mo21683f.mo21683f()) {
            if (node2Mo21683f instanceof ListItem) {
                i9++;
            }
        }
        return i9;
    }

    /* JADX INFO: renamed from: E */
    public final void m4769E(@NonNull MarkwonVisitor.b bVar) {
        bVar.mo4611a(Text.class, new g());
    }

    @Override // p123N5.AbstractMarkwonPlugin, p123N5.MarkwonPlugin
    /* JADX INFO: renamed from: a */
    public void mo4569a(@NonNull MarkwonSpansFactory.a aVar) {
        CodeBlockSpanFactory codeBlockSpanFactory = new CodeBlockSpanFactory();
        aVar.mo4600a(StrongEmphasis.class, new StrongEmphasisSpanFactory()).mo4600a(Emphasis.class, new EmphasisSpanFactory()).mo4600a(BlockQuote.class, new BlockQuoteSpanFactory()).mo4600a(Code2.class, new CodeSpanFactory()).mo4600a(FencedCodeBlock.class, codeBlockSpanFactory).mo4600a(IndentedCodeBlock.class, codeBlockSpanFactory).mo4600a(ListItem.class, new ListItemSpanFactory()).mo4600a(Heading.class, new HeadingSpanFactory()).mo4600a(Link.class, new LinkSpanFactory()).mo4600a(ThematicBreak.class, new ThematicBreakSpanFactory());
    }

    @Override // p123N5.AbstractMarkwonPlugin, p123N5.MarkwonPlugin
    /* JADX INFO: renamed from: f */
    public void mo4574f(@NonNull MarkwonVisitor.b bVar) {
        m4769E(bVar);
        m4749D(bVar);
        m4759q(bVar);
        m4755m(bVar);
        m4757o(bVar);
        m4760r(bVar);
        m4764v(bVar);
        m4763u(bVar);
        m4756n(bVar);
        m4746A(bVar);
        m4767y(bVar);
        m4750F(bVar);
        m4762t(bVar);
        m4748C(bVar);
        m4761s(bVar);
        m4747B(bVar);
        m4766x(bVar);
    }
}
