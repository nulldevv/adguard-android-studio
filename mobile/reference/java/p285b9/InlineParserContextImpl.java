package p285b9;

import java.util.List;
import java.util.Map;
import p325e9.LinkReferenceDefinition;
import p336f9.InlineParserContext;
import p358h9.DelimiterProcessor;

/* JADX INFO: renamed from: b9.m, reason: use source file name */
/* JADX INFO: compiled from: InlineParserContextImpl.java */
/* JADX INFO: loaded from: classes3.dex */
public class InlineParserContextImpl implements InlineParserContext {

    /* JADX INFO: renamed from: a */
    public final List<DelimiterProcessor> f14494a;

    /* JADX INFO: renamed from: b */
    public final Map<String, LinkReferenceDefinition> f14495b;

    public InlineParserContextImpl(List<DelimiterProcessor> list, Map<String, LinkReferenceDefinition> map) {
        this.f14494a = list;
        this.f14495b = map;
    }

    @Override // p336f9.InlineParserContext
    /* JADX INFO: renamed from: a */
    public LinkReferenceDefinition mo15943a(String str) {
        return this.f14495b.get(str);
    }

    @Override // p336f9.InlineParserContext
    /* JADX INFO: renamed from: b */
    public List<DelimiterProcessor> mo15944b() {
        return this.f14494a;
    }
}
