package p059G4;

import java.util.Iterator;
import java.util.List;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: G4.a, reason: use source file name */
/* JADX INFO: compiled from: MarkdownBuilder.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\b\u0005\b\u0016\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\t\b\u0016¢\u0006\u0004\b\u0004\u0010\u0006J\u0015\u0010\b\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\tJ\u001b\u0010\f\u001a\u00020\u00002\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\u000e\u0010\t¨\u0006\u000f"}, m19802d2 = {"LG4/a;", "LG4/c;", "", "initialString", "<init>", "(Ljava/lang/String;)V", "()V", "text", "e", "(Ljava/lang/String;)LG4/a;", "", "textList", "f", "(Ljava/util/List;)LG4/a;", "g", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public class MarkdownBuilder extends StringBuilderBase {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MarkdownBuilder(String initialString) {
        super(initialString);
        Intrinsics.m19859f(initialString, "initialString");
    }

    /* JADX INFO: renamed from: e */
    public final MarkdownBuilder m1735e(String text) {
        Intrinsics.m19859f(text, "text");
        m1741b();
        m1740a("# " + text);
        m1741b();
        return this;
    }

    /* JADX INFO: renamed from: f */
    public final MarkdownBuilder m1736f(List<String> textList) {
        Intrinsics.m19859f(textList, "textList");
        Iterator<T> it = textList.iterator();
        while (it.hasNext()) {
            m1740a("* " + ((String) it.next()));
            m1741b();
        }
        return this;
    }

    /* JADX INFO: renamed from: g */
    public final MarkdownBuilder m1737g(String text) {
        Intrinsics.m19859f(text, "text");
        m1740a("* " + text);
        m1741b();
        return this;
    }

    public MarkdownBuilder() {
        this("");
    }
}
