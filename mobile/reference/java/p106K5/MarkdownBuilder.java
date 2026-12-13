package p106K5;

import java.util.Iterator;
import java.util.List;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: K5.a, reason: use source file name */
/* JADX INFO: compiled from: MarkdownBuilder.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\b\u0005\b\u0016\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\t\b\u0016¢\u0006\u0004\b\u0004\u0010\u0006J\u0015\u0010\b\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\tJ\u001b\u0010\f\u001a\u00020\u00002\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\u000e\u0010\t¨\u0006\u000f"}, m34209d2 = {"LK5/a;", "LK5/c;", "", "initialString", "<init>", "(Ljava/lang/String;)V", "()V", "text", "e", "(Ljava/lang/String;)LK5/a;", "", "textList", "f", "(Ljava/util/List;)LK5/a;", "g", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public class MarkdownBuilder extends StringBuilderBase {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MarkdownBuilder(String initialString) {
        super(initialString);
        Intrinsics3.m34267g(initialString, "initialString");
    }

    /* JADX INFO: renamed from: e */
    public final MarkdownBuilder m7196e(String text) {
        Intrinsics3.m34267g(text, "text");
        m7202b();
        m7201a("# " + text);
        m7202b();
        return this;
    }

    /* JADX INFO: renamed from: f */
    public final MarkdownBuilder m7197f(List<String> textList) {
        Intrinsics3.m34267g(textList, "textList");
        Iterator<T> it = textList.iterator();
        while (it.hasNext()) {
            m7201a("* " + ((String) it.next()));
            m7202b();
        }
        return this;
    }

    /* JADX INFO: renamed from: g */
    public final MarkdownBuilder m7198g(String text) {
        Intrinsics3.m34267g(text, "text");
        m7201a("* " + text);
        m7202b();
        return this;
    }

    public MarkdownBuilder() {
        this("");
    }
}
