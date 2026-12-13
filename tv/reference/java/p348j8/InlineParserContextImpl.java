package p348j8;

import java.util.List;
import java.util.Map;
import p378m8.LinkReferenceDefinition;
import p388n8.InlineParserContext;
import p408p8.DelimiterProcessor;

/* JADX INFO: renamed from: j8.m, reason: use source file name */
/* JADX INFO: compiled from: InlineParserContextImpl.java */
/* JADX INFO: loaded from: classes3.dex */
public class InlineParserContextImpl implements InlineParserContext {

    /* JADX INFO: renamed from: a */
    public final List<DelimiterProcessor> f16459a;

    /* JADX INFO: renamed from: b */
    public final Map<String, LinkReferenceDefinition> f16460b;

    public InlineParserContextImpl(List<DelimiterProcessor> list, Map<String, LinkReferenceDefinition> map) {
        this.f16459a = list;
        this.f16460b = map;
    }

    @Override // p388n8.InlineParserContext
    /* JADX INFO: renamed from: a */
    public LinkReferenceDefinition mo19100a(String str) {
        return this.f16460b.get(str);
    }

    @Override // p388n8.InlineParserContext
    /* JADX INFO: renamed from: b */
    public List<DelimiterProcessor> mo19101b() {
        return this.f16459a;
    }
}
