package p067G6;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p057F6.AbstractMarkwonPlugin;
import p057F6.MarkwonConfiguration;
import p057F6.MarkwonSpansFactory;
import p057F6.MarkwonVisitor;
import p057F6.RenderProps;
import p057F6.SpanFactory2;
import p077H6.BlockQuoteSpanFactory;
import p077H6.CodeBlockSpanFactory;
import p077H6.CodeSpanFactory;
import p077H6.EmphasisSpanFactory;
import p077H6.HeadingSpanFactory;
import p077H6.LinkSpanFactory;
import p077H6.ListItemSpanFactory;
import p077H6.StrongEmphasisSpanFactory;
import p077H6.ThematicBreakSpanFactory;
import p097J6.ImageProps;
import p325e9.Block;
import p325e9.BlockQuote;
import p325e9.BulletList;
import p325e9.Code2;
import p325e9.Emphasis;
import p325e9.FencedCodeBlock;
import p325e9.HardLineBreak;
import p325e9.Heading;
import p325e9.Image;
import p325e9.IndentedCodeBlock;
import p325e9.Link;
import p325e9.ListBlock;
import p325e9.ListItem;
import p325e9.Node2;
import p325e9.OrderedList;
import p325e9.Paragraph;
import p325e9.SoftLineBreak;
import p325e9.StrongEmphasis;
import p325e9.Text;
import p325e9.ThematicBreak;

/* JADX INFO: renamed from: G6.a, reason: use source file name */
/* JADX INFO: compiled from: CorePlugin.java */
/* JADX INFO: loaded from: classes3.dex */
public class CorePlugin extends AbstractMarkwonPlugin {

    /* JADX INFO: renamed from: a */
    public final List<p> f2626a = new ArrayList(0);

    /* JADX INFO: renamed from: G6.a$a */
    /* JADX INFO: compiled from: CorePlugin.java */
    public class a implements MarkwonVisitor.c<ThematicBreak> {
        @Override // p057F6.MarkwonVisitor.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void mo3242a(@NonNull MarkwonVisitor markwonVisitor, @NonNull ThematicBreak thematicBreak) {
            markwonVisitor.mo3233g(thematicBreak);
            int length = markwonVisitor.length();
            markwonVisitor.builder().append((char) 160);
            markwonVisitor.mo3239z(thematicBreak, length);
            markwonVisitor.mo3236s(thematicBreak);
        }
    }

    /* JADX INFO: renamed from: G6.a$b */
    /* JADX INFO: compiled from: CorePlugin.java */
    public class b implements MarkwonVisitor.c<Heading> {
        @Override // p057F6.MarkwonVisitor.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void mo3242a(@NonNull MarkwonVisitor markwonVisitor, @NonNull Heading heading) {
            markwonVisitor.mo3233g(heading);
            int length = markwonVisitor.length();
            markwonVisitor.mo3231E(heading);
            CoreProps.f2631d.m3271d(markwonVisitor.mo3230A(), Integer.valueOf(heading.m27757n()));
            markwonVisitor.mo3239z(heading, length);
            markwonVisitor.mo3236s(heading);
        }
    }

    /* JADX INFO: renamed from: G6.a$c */
    /* JADX INFO: compiled from: CorePlugin.java */
    public class c implements MarkwonVisitor.c<SoftLineBreak> {
        @Override // p057F6.MarkwonVisitor.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void mo3242a(@NonNull MarkwonVisitor markwonVisitor, @NonNull SoftLineBreak softLineBreak) {
            markwonVisitor.builder().append(' ');
        }
    }

    /* JADX INFO: renamed from: G6.a$d */
    /* JADX INFO: compiled from: CorePlugin.java */
    public class d implements MarkwonVisitor.c<HardLineBreak> {
        @Override // p057F6.MarkwonVisitor.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void mo3242a(@NonNull MarkwonVisitor markwonVisitor, @NonNull HardLineBreak hardLineBreak) {
            markwonVisitor.mo3237t();
        }
    }

    /* JADX INFO: renamed from: G6.a$e */
    /* JADX INFO: compiled from: CorePlugin.java */
    public class e implements MarkwonVisitor.c<Paragraph> {
        @Override // p057F6.MarkwonVisitor.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void mo3242a(@NonNull MarkwonVisitor markwonVisitor, @NonNull Paragraph paragraph) {
            boolean zM3823w = CorePlugin.m3823w(paragraph);
            if (!zM3823w) {
                markwonVisitor.mo3233g(paragraph);
            }
            int length = markwonVisitor.length();
            markwonVisitor.mo3231E(paragraph);
            CoreProps.f2633f.m3271d(markwonVisitor.mo3230A(), Boolean.valueOf(zM3823w));
            markwonVisitor.mo3239z(paragraph, length);
            if (zM3823w) {
                return;
            }
            markwonVisitor.mo3236s(paragraph);
        }
    }

    /* JADX INFO: renamed from: G6.a$f */
    /* JADX INFO: compiled from: CorePlugin.java */
    public class f implements MarkwonVisitor.c<Link> {
        @Override // p057F6.MarkwonVisitor.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void mo3242a(@NonNull MarkwonVisitor markwonVisitor, @NonNull Link link) {
            int length = markwonVisitor.length();
            markwonVisitor.mo3231E(link);
            CoreProps.f2632e.m3271d(markwonVisitor.mo3230A(), link.m27765m());
            markwonVisitor.mo3239z(link, length);
        }
    }

    /* JADX INFO: renamed from: G6.a$g */
    /* JADX INFO: compiled from: CorePlugin.java */
    public class g implements MarkwonVisitor.c<Text> {
        public g() {
        }

        @Override // p057F6.MarkwonVisitor.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void mo3242a(@NonNull MarkwonVisitor markwonVisitor, @NonNull Text text) {
            String strM27783m = text.m27783m();
            markwonVisitor.builder().m3283d(strM27783m);
            if (CorePlugin.this.f2626a.isEmpty()) {
                return;
            }
            int length = markwonVisitor.length() - strM27783m.length();
            Iterator it = CorePlugin.this.f2626a.iterator();
            while (it.hasNext()) {
                ((p) it.next()).m3843a(markwonVisitor, strM27783m, length);
            }
        }
    }

    /* JADX INFO: renamed from: G6.a$h */
    /* JADX INFO: compiled from: CorePlugin.java */
    public class h implements MarkwonVisitor.c<StrongEmphasis> {
        @Override // p057F6.MarkwonVisitor.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void mo3242a(@NonNull MarkwonVisitor markwonVisitor, @NonNull StrongEmphasis strongEmphasis) {
            int length = markwonVisitor.length();
            markwonVisitor.mo3231E(strongEmphasis);
            markwonVisitor.mo3239z(strongEmphasis, length);
        }
    }

    /* JADX INFO: renamed from: G6.a$i */
    /* JADX INFO: compiled from: CorePlugin.java */
    public class i implements MarkwonVisitor.c<Emphasis> {
        @Override // p057F6.MarkwonVisitor.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void mo3242a(@NonNull MarkwonVisitor markwonVisitor, @NonNull Emphasis emphasis) {
            int length = markwonVisitor.length();
            markwonVisitor.mo3231E(emphasis);
            markwonVisitor.mo3239z(emphasis, length);
        }
    }

    /* JADX INFO: renamed from: G6.a$j */
    /* JADX INFO: compiled from: CorePlugin.java */
    public class j implements MarkwonVisitor.c<BlockQuote> {
        @Override // p057F6.MarkwonVisitor.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void mo3242a(@NonNull MarkwonVisitor markwonVisitor, @NonNull BlockQuote blockQuote) {
            markwonVisitor.mo3233g(blockQuote);
            int length = markwonVisitor.length();
            markwonVisitor.mo3231E(blockQuote);
            markwonVisitor.mo3239z(blockQuote, length);
            markwonVisitor.mo3236s(blockQuote);
        }
    }

    /* JADX INFO: renamed from: G6.a$k */
    /* JADX INFO: compiled from: CorePlugin.java */
    public class k implements MarkwonVisitor.c<Code2> {
        @Override // p057F6.MarkwonVisitor.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void mo3242a(@NonNull MarkwonVisitor markwonVisitor, @NonNull Code2 code2) {
            int length = markwonVisitor.length();
            markwonVisitor.builder().append((char) 160).m3283d(code2.m27745m()).append((char) 160);
            markwonVisitor.mo3239z(code2, length);
        }
    }

    /* JADX INFO: renamed from: G6.a$l */
    /* JADX INFO: compiled from: CorePlugin.java */
    public class l implements MarkwonVisitor.c<FencedCodeBlock> {
        @Override // p057F6.MarkwonVisitor.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void mo3242a(@NonNull MarkwonVisitor markwonVisitor, @NonNull FencedCodeBlock fencedCodeBlock) {
            CorePlugin.m3809G(markwonVisitor, fencedCodeBlock.m27750q(), fencedCodeBlock.m27751r(), fencedCodeBlock);
        }
    }

    /* JADX INFO: renamed from: G6.a$m */
    /* JADX INFO: compiled from: CorePlugin.java */
    public class m implements MarkwonVisitor.c<IndentedCodeBlock> {
        @Override // p057F6.MarkwonVisitor.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void mo3242a(@NonNull MarkwonVisitor markwonVisitor, @NonNull IndentedCodeBlock indentedCodeBlock) {
            CorePlugin.m3809G(markwonVisitor, null, indentedCodeBlock.m27763n(), indentedCodeBlock);
        }
    }

    /* JADX INFO: renamed from: G6.a$n */
    /* JADX INFO: compiled from: CorePlugin.java */
    public class n implements MarkwonVisitor.c<Image> {
        @Override // p057F6.MarkwonVisitor.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void mo3242a(@NonNull MarkwonVisitor markwonVisitor, @NonNull Image image) {
            SpanFactory2 spanFactory2 = markwonVisitor.mo3234l().m3218c().get(Image.class);
            if (spanFactory2 == null) {
                markwonVisitor.mo3231E(image);
                return;
            }
            int length = markwonVisitor.length();
            markwonVisitor.mo3231E(image);
            if (length == markwonVisitor.length()) {
                markwonVisitor.builder().append((char) 65532);
            }
            MarkwonConfiguration markwonConfigurationMo3234l = markwonVisitor.mo3234l();
            boolean z9 = image.mo27739f() instanceof Link;
            String strMo7206b = markwonConfigurationMo3234l.m3216a().mo7206b(image.m27762m());
            RenderProps renderPropsMo3230A = markwonVisitor.mo3230A();
            ImageProps.f5827a.m3271d(renderPropsMo3230A, strMo7206b);
            ImageProps.f5828b.m3271d(renderPropsMo3230A, Boolean.valueOf(z9));
            ImageProps.f5829c.m3271d(renderPropsMo3230A, null);
            markwonVisitor.mo3232d(length, spanFactory2.mo3276a(markwonConfigurationMo3234l, renderPropsMo3230A));
        }
    }

    /* JADX INFO: renamed from: G6.a$o */
    /* JADX INFO: compiled from: CorePlugin.java */
    public class o implements MarkwonVisitor.c<ListItem> {
        @Override // p057F6.MarkwonVisitor.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void mo3242a(@NonNull MarkwonVisitor markwonVisitor, @NonNull ListItem listItem) {
            int length = markwonVisitor.length();
            markwonVisitor.mo3231E(listItem);
            Block blockMo27739f = listItem.mo27739f();
            if (blockMo27739f instanceof OrderedList) {
                OrderedList orderedList = (OrderedList) blockMo27739f;
                int iM27780q = orderedList.m27780q();
                CoreProps.f2628a.m3271d(markwonVisitor.mo3230A(), CoreProps.a.ORDERED);
                CoreProps.f2630c.m3271d(markwonVisitor.mo3230A(), Integer.valueOf(iM27780q));
                orderedList.m27782s(orderedList.m27780q() + 1);
            } else {
                CoreProps.f2628a.m3271d(markwonVisitor.mo3230A(), CoreProps.a.BULLET);
                CoreProps.f2629b.m3271d(markwonVisitor.mo3230A(), Integer.valueOf(CorePlugin.m3826z(listItem)));
            }
            markwonVisitor.mo3239z(listItem, length);
            if (markwonVisitor.mo3238x(listItem)) {
                markwonVisitor.mo3237t();
            }
        }
    }

    /* JADX INFO: renamed from: G6.a$p */
    /* JADX INFO: compiled from: CorePlugin.java */
    public interface p {
        /* JADX INFO: renamed from: a */
        void m3843a(@NonNull MarkwonVisitor markwonVisitor, @NonNull String str, int i10);
    }

    /* JADX INFO: renamed from: A */
    public static void m3804A(@NonNull MarkwonVisitor.b bVar) {
        bVar.mo3240a(OrderedList.class, new SimpleBlockNodeVisitor());
    }

    /* JADX INFO: renamed from: B */
    public static void m3805B(@NonNull MarkwonVisitor.b bVar) {
        bVar.mo3240a(Paragraph.class, new e());
    }

    /* JADX INFO: renamed from: C */
    public static void m3806C(@NonNull MarkwonVisitor.b bVar) {
        bVar.mo3240a(SoftLineBreak.class, new c());
    }

    /* JADX INFO: renamed from: D */
    public static void m3807D(@NonNull MarkwonVisitor.b bVar) {
        bVar.mo3240a(StrongEmphasis.class, new h());
    }

    /* JADX INFO: renamed from: F */
    public static void m3808F(@NonNull MarkwonVisitor.b bVar) {
        bVar.mo3240a(ThematicBreak.class, new a());
    }

    @VisibleForTesting
    /* JADX INFO: renamed from: G */
    public static void m3809G(@NonNull MarkwonVisitor markwonVisitor, @Nullable String str, @NonNull String str2, @NonNull Node2 node2) {
        markwonVisitor.mo3233g(node2);
        int length = markwonVisitor.length();
        markwonVisitor.builder().append((char) 160).append('\n').append(markwonVisitor.mo3234l().m3219d().mo7725a(str, str2));
        markwonVisitor.mo3237t();
        markwonVisitor.builder().append((char) 160);
        CoreProps.f2634g.m3271d(markwonVisitor.mo3230A(), str);
        markwonVisitor.mo3239z(node2, length);
        markwonVisitor.mo3236s(node2);
    }

    /* JADX INFO: renamed from: m */
    public static void m3813m(@NonNull MarkwonVisitor.b bVar) {
        bVar.mo3240a(BlockQuote.class, new j());
    }

    /* JADX INFO: renamed from: n */
    public static void m3814n(@NonNull MarkwonVisitor.b bVar) {
        bVar.mo3240a(BulletList.class, new SimpleBlockNodeVisitor());
    }

    /* JADX INFO: renamed from: o */
    public static void m3815o(@NonNull MarkwonVisitor.b bVar) {
        bVar.mo3240a(Code2.class, new k());
    }

    @NonNull
    /* JADX INFO: renamed from: p */
    public static CorePlugin m3816p() {
        return new CorePlugin();
    }

    /* JADX INFO: renamed from: q */
    public static void m3817q(@NonNull MarkwonVisitor.b bVar) {
        bVar.mo3240a(Emphasis.class, new i());
    }

    /* JADX INFO: renamed from: r */
    public static void m3818r(@NonNull MarkwonVisitor.b bVar) {
        bVar.mo3240a(FencedCodeBlock.class, new l());
    }

    /* JADX INFO: renamed from: s */
    public static void m3819s(@NonNull MarkwonVisitor.b bVar) {
        bVar.mo3240a(HardLineBreak.class, new d());
    }

    /* JADX INFO: renamed from: t */
    public static void m3820t(@NonNull MarkwonVisitor.b bVar) {
        bVar.mo3240a(Heading.class, new b());
    }

    /* JADX INFO: renamed from: u */
    public static void m3821u(MarkwonVisitor.b bVar) {
        bVar.mo3240a(Image.class, new n());
    }

    /* JADX INFO: renamed from: v */
    public static void m3822v(@NonNull MarkwonVisitor.b bVar) {
        bVar.mo3240a(IndentedCodeBlock.class, new m());
    }

    /* JADX INFO: renamed from: w */
    public static boolean m3823w(@NonNull Paragraph paragraph) {
        Block blockMo27739f = paragraph.mo27739f();
        if (blockMo27739f == null) {
            return false;
        }
        Node2 node2Mo27739f = blockMo27739f.mo27739f();
        if (node2Mo27739f instanceof ListBlock) {
            return ((ListBlock) node2Mo27739f).m27769n();
        }
        return false;
    }

    /* JADX INFO: renamed from: x */
    public static void m3824x(@NonNull MarkwonVisitor.b bVar) {
        bVar.mo3240a(Link.class, new f());
    }

    /* JADX INFO: renamed from: y */
    public static void m3825y(@NonNull MarkwonVisitor.b bVar) {
        bVar.mo3240a(ListItem.class, new o());
    }

    /* JADX INFO: renamed from: z */
    public static int m3826z(@NonNull Node2 node2) {
        int i10 = 0;
        for (Node2 node2Mo27739f = node2.mo27739f(); node2Mo27739f != null; node2Mo27739f = node2Mo27739f.mo27739f()) {
            if (node2Mo27739f instanceof ListItem) {
                i10++;
            }
        }
        return i10;
    }

    /* JADX INFO: renamed from: E */
    public final void m3827E(@NonNull MarkwonVisitor.b bVar) {
        bVar.mo3240a(Text.class, new g());
    }

    @Override // p057F6.AbstractMarkwonPlugin, p057F6.MarkwonPlugin
    /* JADX INFO: renamed from: a */
    public void mo3198a(@NonNull MarkwonVisitor.b bVar) {
        m3827E(bVar);
        m3807D(bVar);
        m3817q(bVar);
        m3813m(bVar);
        m3815o(bVar);
        m3818r(bVar);
        m3822v(bVar);
        m3821u(bVar);
        m3814n(bVar);
        m3804A(bVar);
        m3825y(bVar);
        m3808F(bVar);
        m3820t(bVar);
        m3806C(bVar);
        m3819s(bVar);
        m3805B(bVar);
        m3824x(bVar);
    }

    @Override // p057F6.AbstractMarkwonPlugin, p057F6.MarkwonPlugin
    /* JADX INFO: renamed from: f */
    public void mo3203f(@NonNull MarkwonSpansFactory.a aVar) {
        CodeBlockSpanFactory codeBlockSpanFactory = new CodeBlockSpanFactory();
        aVar.mo3229a(StrongEmphasis.class, new StrongEmphasisSpanFactory()).mo3229a(Emphasis.class, new EmphasisSpanFactory()).mo3229a(BlockQuote.class, new BlockQuoteSpanFactory()).mo3229a(Code2.class, new CodeSpanFactory()).mo3229a(FencedCodeBlock.class, codeBlockSpanFactory).mo3229a(IndentedCodeBlock.class, codeBlockSpanFactory).mo3229a(ListItem.class, new ListItemSpanFactory()).mo3229a(Heading.class, new HeadingSpanFactory()).mo3229a(Link.class, new LinkSpanFactory()).mo3229a(ThematicBreak.class, new ThematicBreakSpanFactory());
    }
}
