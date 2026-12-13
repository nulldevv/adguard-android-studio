package p325e9;

/* JADX INFO: renamed from: e9.y, reason: use source file name */
/* JADX INFO: compiled from: Visitor.java */
/* JADX INFO: loaded from: classes3.dex */
public interface Visitor {
    /* JADX INFO: renamed from: B */
    void mo3245B(Document document);

    /* JADX INFO: renamed from: C */
    void mo3246C(Emphasis emphasis);

    /* JADX INFO: renamed from: D */
    void mo3247D(HtmlInline htmlInline);

    /* JADX INFO: renamed from: a */
    void mo3250a(StrongEmphasis strongEmphasis);

    /* JADX INFO: renamed from: b */
    void mo3251b(LinkReferenceDefinition linkReferenceDefinition);

    /* JADX INFO: renamed from: c */
    void mo3252c(Text text);

    /* JADX INFO: renamed from: e */
    void mo3253e(FencedCodeBlock fencedCodeBlock);

    /* JADX INFO: renamed from: f */
    void mo3254f(Heading heading);

    /* JADX INFO: renamed from: h */
    void mo3255h(ListItem listItem);

    /* JADX INFO: renamed from: i */
    void mo3256i(BulletList bulletList);

    /* JADX INFO: renamed from: j */
    void mo3257j(Image image);

    /* JADX INFO: renamed from: k */
    void mo3258k(Link link);

    /* JADX INFO: renamed from: n */
    void mo3259n(Code2 code2);

    /* JADX INFO: renamed from: o */
    void mo3260o(ThematicBreak thematicBreak);

    /* JADX INFO: renamed from: p */
    void mo3261p(Paragraph paragraph);

    /* JADX INFO: renamed from: q */
    void mo3262q(HardLineBreak hardLineBreak);

    /* JADX INFO: renamed from: r */
    void mo3263r(HtmlBlock htmlBlock);

    /* JADX INFO: renamed from: u */
    void mo3264u(BlockQuote blockQuote);

    /* JADX INFO: renamed from: v */
    void mo3265v(SoftLineBreak softLineBreak);

    /* JADX INFO: renamed from: w */
    void mo3266w(OrderedList orderedList);

    /* JADX INFO: renamed from: y */
    void mo3267y(IndentedCodeBlock indentedCodeBlock);
}
