package p057F6;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import p325e9.BlockQuote;
import p325e9.BulletList;
import p325e9.Code2;
import p325e9.Document;
import p325e9.Emphasis;
import p325e9.FencedCodeBlock;
import p325e9.HardLineBreak;
import p325e9.Heading;
import p325e9.HtmlBlock;
import p325e9.HtmlInline;
import p325e9.Image;
import p325e9.IndentedCodeBlock;
import p325e9.Link;
import p325e9.LinkReferenceDefinition;
import p325e9.ListItem;
import p325e9.Node2;
import p325e9.OrderedList;
import p325e9.Paragraph;
import p325e9.SoftLineBreak;
import p325e9.StrongEmphasis;
import p325e9.Text;
import p325e9.ThematicBreak;

/* JADX INFO: renamed from: F6.n, reason: use source file name */
/* JADX INFO: compiled from: MarkwonVisitorImpl.java */
/* JADX INFO: loaded from: classes3.dex */
public class MarkwonVisitorImpl implements MarkwonVisitor {

    /* JADX INFO: renamed from: a */
    public final MarkwonConfiguration f2124a;

    /* JADX INFO: renamed from: b */
    public final RenderProps f2125b;

    /* JADX INFO: renamed from: c */
    public final SpannableBuilder2 f2126c;

    /* JADX INFO: renamed from: d */
    public final Map<Class<? extends Node2>, MarkwonVisitor.c<? extends Node2>> f2127d;

    /* JADX INFO: renamed from: e */
    public final MarkwonVisitor.a f2128e;

    /* JADX INFO: renamed from: F6.n$a */
    /* JADX INFO: compiled from: MarkwonVisitorImpl.java */
    public static class a implements MarkwonVisitor.b {

        /* JADX INFO: renamed from: a */
        public final Map<Class<? extends Node2>, MarkwonVisitor.c<? extends Node2>> f2129a = new HashMap();

        /* JADX INFO: renamed from: b */
        public MarkwonVisitor.a f2130b;

        @Override // p057F6.MarkwonVisitor.b
        @NonNull
        /* JADX INFO: renamed from: a */
        public <N extends Node2> MarkwonVisitor.b mo3240a(@NonNull Class<N> cls, @Nullable MarkwonVisitor.c<? super N> cVar) {
            if (cVar == null) {
                this.f2129a.remove(cls);
            } else {
                this.f2129a.put(cls, cVar);
            }
            return this;
        }

        @Override // p057F6.MarkwonVisitor.b
        @NonNull
        /* JADX INFO: renamed from: b */
        public MarkwonVisitor mo3241b(@NonNull MarkwonConfiguration markwonConfiguration, @NonNull RenderProps renderProps) {
            MarkwonVisitor.a blockHandlerDef = this.f2130b;
            if (blockHandlerDef == null) {
                blockHandlerDef = new BlockHandlerDef();
            }
            return new MarkwonVisitorImpl(markwonConfiguration, renderProps, new SpannableBuilder2(), Collections.unmodifiableMap(this.f2129a), blockHandlerDef);
        }
    }

    public MarkwonVisitorImpl(@NonNull MarkwonConfiguration markwonConfiguration, @NonNull RenderProps renderProps, @NonNull SpannableBuilder2 spannableBuilder2, @NonNull Map<Class<? extends Node2>, MarkwonVisitor.c<? extends Node2>> map, @NonNull MarkwonVisitor.a aVar) {
        this.f2124a = markwonConfiguration;
        this.f2125b = renderProps;
        this.f2126c = spannableBuilder2;
        this.f2127d = map;
        this.f2128e = aVar;
    }

    @Override // p057F6.MarkwonVisitor
    @NonNull
    /* JADX INFO: renamed from: A */
    public RenderProps mo3230A() {
        return this.f2125b;
    }

    @Override // p325e9.Visitor
    /* JADX INFO: renamed from: B */
    public void mo3245B(Document document) {
        m3249G(document);
    }

    @Override // p325e9.Visitor
    /* JADX INFO: renamed from: C */
    public void mo3246C(Emphasis emphasis) {
        m3249G(emphasis);
    }

    @Override // p325e9.Visitor
    /* JADX INFO: renamed from: D */
    public void mo3247D(HtmlInline htmlInline) {
        m3249G(htmlInline);
    }

    @Override // p057F6.MarkwonVisitor
    /* JADX INFO: renamed from: E */
    public void mo3231E(@NonNull Node2 node2) {
        Node2 node2M27772c = node2.m27772c();
        while (node2M27772c != null) {
            Node2 node2M27774e = node2M27772c.m27774e();
            node2M27772c.mo27742a(this);
            node2M27772c = node2M27774e;
        }
    }

    /* JADX INFO: renamed from: F */
    public <N extends Node2> void m3248F(@NonNull Class<N> cls, int i10) {
        SpanFactory2 spanFactory2 = this.f2124a.m3218c().get(cls);
        if (spanFactory2 != null) {
            mo3232d(i10, spanFactory2.mo3276a(this.f2124a, this.f2125b));
        }
    }

    /* JADX INFO: renamed from: G */
    public final void m3249G(@NonNull Node2 node2) {
        MarkwonVisitor.c<? extends Node2> cVar = this.f2127d.get(node2.getClass());
        if (cVar != null) {
            cVar.mo3242a(this, node2);
        } else {
            mo3231E(node2);
        }
    }

    @Override // p325e9.Visitor
    /* JADX INFO: renamed from: a */
    public void mo3250a(StrongEmphasis strongEmphasis) {
        m3249G(strongEmphasis);
    }

    @Override // p325e9.Visitor
    /* JADX INFO: renamed from: b */
    public void mo3251b(LinkReferenceDefinition linkReferenceDefinition) {
        m3249G(linkReferenceDefinition);
    }

    @Override // p057F6.MarkwonVisitor
    @NonNull
    public SpannableBuilder2 builder() {
        return this.f2126c;
    }

    @Override // p325e9.Visitor
    /* JADX INFO: renamed from: c */
    public void mo3252c(Text text) {
        m3249G(text);
    }

    @Override // p057F6.MarkwonVisitor
    /* JADX INFO: renamed from: d */
    public void mo3232d(int i10, @Nullable Object obj) {
        SpannableBuilder2 spannableBuilder2 = this.f2126c;
        SpannableBuilder2.m3278j(spannableBuilder2, obj, i10, spannableBuilder2.length());
    }

    @Override // p325e9.Visitor
    /* JADX INFO: renamed from: e */
    public void mo3253e(FencedCodeBlock fencedCodeBlock) {
        m3249G(fencedCodeBlock);
    }

    @Override // p325e9.Visitor
    /* JADX INFO: renamed from: f */
    public void mo3254f(Heading heading) {
        m3249G(heading);
    }

    @Override // p057F6.MarkwonVisitor
    /* JADX INFO: renamed from: g */
    public void mo3233g(@NonNull Node2 node2) {
        this.f2128e.mo3207a(this, node2);
    }

    @Override // p325e9.Visitor
    /* JADX INFO: renamed from: h */
    public void mo3255h(ListItem listItem) {
        m3249G(listItem);
    }

    @Override // p325e9.Visitor
    /* JADX INFO: renamed from: i */
    public void mo3256i(BulletList bulletList) {
        m3249G(bulletList);
    }

    @Override // p325e9.Visitor
    /* JADX INFO: renamed from: j */
    public void mo3257j(Image image) {
        m3249G(image);
    }

    @Override // p325e9.Visitor
    /* JADX INFO: renamed from: k */
    public void mo3258k(Link link) {
        m3249G(link);
    }

    @Override // p057F6.MarkwonVisitor
    @NonNull
    /* JADX INFO: renamed from: l */
    public MarkwonConfiguration mo3234l() {
        return this.f2124a;
    }

    @Override // p057F6.MarkwonVisitor
    public int length() {
        return this.f2126c.length();
    }

    @Override // p057F6.MarkwonVisitor
    /* JADX INFO: renamed from: m */
    public void mo3235m() {
        this.f2126c.append('\n');
    }

    @Override // p325e9.Visitor
    /* JADX INFO: renamed from: n */
    public void mo3259n(Code2 code2) {
        m3249G(code2);
    }

    @Override // p325e9.Visitor
    /* JADX INFO: renamed from: o */
    public void mo3260o(ThematicBreak thematicBreak) {
        m3249G(thematicBreak);
    }

    @Override // p325e9.Visitor
    /* JADX INFO: renamed from: p */
    public void mo3261p(Paragraph paragraph) {
        m3249G(paragraph);
    }

    @Override // p325e9.Visitor
    /* JADX INFO: renamed from: q */
    public void mo3262q(HardLineBreak hardLineBreak) {
        m3249G(hardLineBreak);
    }

    @Override // p325e9.Visitor
    /* JADX INFO: renamed from: r */
    public void mo3263r(HtmlBlock htmlBlock) {
        m3249G(htmlBlock);
    }

    @Override // p057F6.MarkwonVisitor
    /* JADX INFO: renamed from: s */
    public void mo3236s(@NonNull Node2 node2) {
        this.f2128e.mo3208b(this, node2);
    }

    @Override // p057F6.MarkwonVisitor
    /* JADX INFO: renamed from: t */
    public void mo3237t() {
        if (this.f2126c.length() <= 0 || '\n' == this.f2126c.m3286h()) {
            return;
        }
        this.f2126c.append('\n');
    }

    @Override // p325e9.Visitor
    /* JADX INFO: renamed from: u */
    public void mo3264u(BlockQuote blockQuote) {
        m3249G(blockQuote);
    }

    @Override // p325e9.Visitor
    /* JADX INFO: renamed from: v */
    public void mo3265v(SoftLineBreak softLineBreak) {
        m3249G(softLineBreak);
    }

    @Override // p325e9.Visitor
    /* JADX INFO: renamed from: w */
    public void mo3266w(OrderedList orderedList) {
        m3249G(orderedList);
    }

    @Override // p057F6.MarkwonVisitor
    /* JADX INFO: renamed from: x */
    public boolean mo3238x(@NonNull Node2 node2) {
        return node2.m27774e() != null;
    }

    @Override // p325e9.Visitor
    /* JADX INFO: renamed from: y */
    public void mo3267y(IndentedCodeBlock indentedCodeBlock) {
        m3249G(indentedCodeBlock);
    }

    @Override // p057F6.MarkwonVisitor
    /* JADX INFO: renamed from: z */
    public <N extends Node2> void mo3239z(@NonNull N n10, int i10) {
        m3248F(n10.getClass(), i10);
    }
}
