package p123N5;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import p378m8.BlockQuote;
import p378m8.BulletList;
import p378m8.Code2;
import p378m8.Document;
import p378m8.Emphasis;
import p378m8.FencedCodeBlock;
import p378m8.HardLineBreak;
import p378m8.Heading;
import p378m8.HtmlBlock;
import p378m8.HtmlInline;
import p378m8.Image;
import p378m8.IndentedCodeBlock;
import p378m8.Link;
import p378m8.LinkReferenceDefinition;
import p378m8.ListItem;
import p378m8.Node2;
import p378m8.OrderedList;
import p378m8.Paragraph;
import p378m8.SoftLineBreak;
import p378m8.StrongEmphasis;
import p378m8.Text;
import p378m8.ThematicBreak;

/* JADX INFO: renamed from: N5.n, reason: use source file name */
/* JADX INFO: compiled from: MarkwonVisitorImpl.java */
/* JADX INFO: loaded from: classes2.dex */
public class MarkwonVisitorImpl implements MarkwonVisitor {

    /* JADX INFO: renamed from: a */
    public final MarkwonConfiguration f3864a;

    /* JADX INFO: renamed from: b */
    public final RenderProps f3865b;

    /* JADX INFO: renamed from: c */
    public final SpannableBuilder2 f3866c;

    /* JADX INFO: renamed from: d */
    public final Map<Class<? extends Node2>, MarkwonVisitor.c<? extends Node2>> f3867d;

    /* JADX INFO: renamed from: e */
    public final MarkwonVisitor.a f3868e;

    /* JADX INFO: renamed from: N5.n$a */
    /* JADX INFO: compiled from: MarkwonVisitorImpl.java */
    public static class a implements MarkwonVisitor.b {

        /* JADX INFO: renamed from: a */
        public final Map<Class<? extends Node2>, MarkwonVisitor.c<? extends Node2>> f3869a = new HashMap();

        /* JADX INFO: renamed from: b */
        public MarkwonVisitor.a f3870b;

        @Override // p123N5.MarkwonVisitor.b
        @NonNull
        /* JADX INFO: renamed from: a */
        public <N extends Node2> MarkwonVisitor.b mo4611a(@NonNull Class<N> cls, @Nullable MarkwonVisitor.c<? super N> cVar) {
            if (cVar == null) {
                this.f3869a.remove(cls);
            } else {
                this.f3869a.put(cls, cVar);
            }
            return this;
        }

        @Override // p123N5.MarkwonVisitor.b
        @NonNull
        /* JADX INFO: renamed from: b */
        public MarkwonVisitor mo4612b(@NonNull MarkwonConfiguration markwonConfiguration, @NonNull RenderProps renderProps) {
            MarkwonVisitor.a blockHandlerDef = this.f3870b;
            if (blockHandlerDef == null) {
                blockHandlerDef = new BlockHandlerDef();
            }
            return new MarkwonVisitorImpl(markwonConfiguration, renderProps, new SpannableBuilder2(), Collections.unmodifiableMap(this.f3869a), blockHandlerDef);
        }
    }

    public MarkwonVisitorImpl(@NonNull MarkwonConfiguration markwonConfiguration, @NonNull RenderProps renderProps, @NonNull SpannableBuilder2 spannableBuilder2, @NonNull Map<Class<? extends Node2>, MarkwonVisitor.c<? extends Node2>> map, @NonNull MarkwonVisitor.a aVar) {
        this.f3864a = markwonConfiguration;
        this.f3865b = renderProps;
        this.f3866c = spannableBuilder2;
        this.f3867d = map;
        this.f3868e = aVar;
    }

    @Override // p378m8.Visitor
    /* JADX INFO: renamed from: A */
    public void mo4616A(OrderedList orderedList) {
        m4620G(orderedList);
    }

    @Override // p378m8.Visitor
    /* JADX INFO: renamed from: B */
    public void mo4617B(Emphasis emphasis) {
        m4620G(emphasis);
    }

    @Override // p123N5.MarkwonVisitor
    /* JADX INFO: renamed from: C */
    public <N extends Node2> void mo4601C(@NonNull N n9, int i9) {
        m4619F(n9.getClass(), i9);
    }

    @Override // p123N5.MarkwonVisitor
    @NonNull
    /* JADX INFO: renamed from: D */
    public RenderProps mo4602D() {
        return this.f3865b;
    }

    @Override // p378m8.Visitor
    /* JADX INFO: renamed from: E */
    public void mo4618E(Document document) {
        m4620G(document);
    }

    /* JADX INFO: renamed from: F */
    public <N extends Node2> void m4619F(@NonNull Class<N> cls, int i9) {
        SpanFactory2 spanFactory2 = this.f3864a.m4589c().get(cls);
        if (spanFactory2 != null) {
            mo4603e(i9, spanFactory2.mo4647a(this.f3864a, this.f3865b));
        }
    }

    /* JADX INFO: renamed from: G */
    public final void m4620G(@NonNull Node2 node2) {
        MarkwonVisitor.c<? extends Node2> cVar = this.f3867d.get(node2.getClass());
        if (cVar != null) {
            cVar.mo4613a(this, node2);
        } else {
            mo4604g(node2);
        }
    }

    @Override // p378m8.Visitor
    /* JADX INFO: renamed from: a */
    public void mo4621a(HtmlInline htmlInline) {
        m4620G(htmlInline);
    }

    @Override // p378m8.Visitor
    /* JADX INFO: renamed from: b */
    public void mo4622b(BulletList bulletList) {
        m4620G(bulletList);
    }

    @Override // p123N5.MarkwonVisitor
    @NonNull
    public SpannableBuilder2 builder() {
        return this.f3866c;
    }

    @Override // p378m8.Visitor
    /* JADX INFO: renamed from: c */
    public void mo4623c(LinkReferenceDefinition linkReferenceDefinition) {
        m4620G(linkReferenceDefinition);
    }

    @Override // p378m8.Visitor
    /* JADX INFO: renamed from: d */
    public void mo4624d(Image image) {
        m4620G(image);
    }

    @Override // p123N5.MarkwonVisitor
    /* JADX INFO: renamed from: e */
    public void mo4603e(int i9, @Nullable Object obj) {
        SpannableBuilder2 spannableBuilder2 = this.f3866c;
        SpannableBuilder2.m4649j(spannableBuilder2, obj, i9, spannableBuilder2.length());
    }

    @Override // p378m8.Visitor
    /* JADX INFO: renamed from: f */
    public void mo4625f(StrongEmphasis strongEmphasis) {
        m4620G(strongEmphasis);
    }

    @Override // p123N5.MarkwonVisitor
    /* JADX INFO: renamed from: g */
    public void mo4604g(@NonNull Node2 node2) {
        Node2 node2M21716c = node2.m21716c();
        while (node2M21716c != null) {
            Node2 node2M21718e = node2M21716c.m21718e();
            node2M21716c.mo21686a(this);
            node2M21716c = node2M21718e;
        }
    }

    @Override // p378m8.Visitor
    /* JADX INFO: renamed from: h */
    public void mo4626h(FencedCodeBlock fencedCodeBlock) {
        m4620G(fencedCodeBlock);
    }

    @Override // p378m8.Visitor
    /* JADX INFO: renamed from: i */
    public void mo4627i(ThematicBreak thematicBreak) {
        m4620G(thematicBreak);
    }

    @Override // p378m8.Visitor
    /* JADX INFO: renamed from: j */
    public void mo4628j(Code2 code2) {
        m4620G(code2);
    }

    @Override // p378m8.Visitor
    /* JADX INFO: renamed from: k */
    public void mo4629k(Paragraph paragraph) {
        m4620G(paragraph);
    }

    @Override // p378m8.Visitor
    /* JADX INFO: renamed from: l */
    public void mo4630l(HtmlBlock htmlBlock) {
        m4620G(htmlBlock);
    }

    @Override // p123N5.MarkwonVisitor
    public int length() {
        return this.f3866c.length();
    }

    @Override // p123N5.MarkwonVisitor
    /* JADX INFO: renamed from: m */
    public boolean mo4605m(@NonNull Node2 node2) {
        return node2.m21718e() != null;
    }

    @Override // p378m8.Visitor
    /* JADX INFO: renamed from: n */
    public void mo4631n(ListItem listItem) {
        m4620G(listItem);
    }

    @Override // p378m8.Visitor
    /* JADX INFO: renamed from: o */
    public void mo4632o(SoftLineBreak softLineBreak) {
        m4620G(softLineBreak);
    }

    @Override // p123N5.MarkwonVisitor
    @NonNull
    /* JADX INFO: renamed from: p */
    public MarkwonConfiguration mo4606p() {
        return this.f3864a;
    }

    @Override // p123N5.MarkwonVisitor
    /* JADX INFO: renamed from: q */
    public void mo4607q() {
        this.f3866c.append('\n');
    }

    @Override // p378m8.Visitor
    /* JADX INFO: renamed from: r */
    public void mo4633r(HardLineBreak hardLineBreak) {
        m4620G(hardLineBreak);
    }

    @Override // p123N5.MarkwonVisitor
    /* JADX INFO: renamed from: s */
    public void mo4608s(@NonNull Node2 node2) {
        this.f3868e.mo4578a(this, node2);
    }

    @Override // p378m8.Visitor
    /* JADX INFO: renamed from: t */
    public void mo4634t(IndentedCodeBlock indentedCodeBlock) {
        m4620G(indentedCodeBlock);
    }

    @Override // p378m8.Visitor
    /* JADX INFO: renamed from: u */
    public void mo4635u(Text text) {
        m4620G(text);
    }

    @Override // p123N5.MarkwonVisitor
    /* JADX INFO: renamed from: v */
    public void mo4609v() {
        if (this.f3866c.length() <= 0 || '\n' == this.f3866c.m4657h()) {
            return;
        }
        this.f3866c.append('\n');
    }

    @Override // p123N5.MarkwonVisitor
    /* JADX INFO: renamed from: w */
    public void mo4610w(@NonNull Node2 node2) {
        this.f3868e.mo4579b(this, node2);
    }

    @Override // p378m8.Visitor
    /* JADX INFO: renamed from: x */
    public void mo4636x(Heading heading) {
        m4620G(heading);
    }

    @Override // p378m8.Visitor
    /* JADX INFO: renamed from: y */
    public void mo4637y(BlockQuote blockQuote) {
        m4620G(blockQuote);
    }

    @Override // p378m8.Visitor
    /* JADX INFO: renamed from: z */
    public void mo4638z(Link link) {
        m4620G(link);
    }
}
