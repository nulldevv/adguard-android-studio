package kotlinx.datetime.internal.format.parser;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.h;
import kotlin.jvm.internal.p;

/** ParserOperation.kt */
@kotlin.Metadata(
    d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0002\u0018\u00002\u00020\u0001B-\u0012\u001a\b\u0002\u0010\u0005\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00000\u00030\u0002\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u00a2\u0006\u0004\b\b\u0010\tR)\u0010\u0005\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00000\u00030\u00028\u0006\u00a2\u0006\f\n\u0004\b\u0005\u0010\n\u001a\u0004\b\u000b\u0010\fR\"\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0007\u0010\r\u001a\u0004\b\u0007\u0010\u000e\"\u0004\b\u000f\u0010\u0010\u00a8\u0006\u0011"},
    d2 = {"Lkotlinx/datetime/internal/format/parser/StringSetParserOperation$TrieNode;", "", "", "Le7/n;", "", "children", "", "isTerminal", "<init>", "(Ljava/util/List;Z)V", "Ljava/util/List;", "getChildren", "()Ljava/util/List;", "Z", "()Z", "setTerminal", "(Z)V", "kotlinx-datetime"},
    k = 1,
    mv = {1, 9, 0}
)
final class StringSetParserOperation$TrieNode {
    private final List children;
    private boolean isTerminal;

    public StringSetParserOperation$TrieNode() {
        this(null, false, 3, null);
    }

    public StringSetParserOperation$TrieNode(List children2, boolean isTerminal) {
        p.g(children2, "children");
        this.children = children2;
        this.isTerminal = isTerminal;
    }

    public StringSetParserOperation$TrieNode(List list, boolean flag, int number, h value) {
        this((List)((number & 1) != 0 ? new ArrayList() : list), ((number & 2) != 0 ? false : flag));
    }

    public final List getChildren() {
        return this.children;
    }

    public final boolean isTerminal() {
        return this.isTerminal;
    }

    public final void setTerminal(boolean isTerminal) {
        this.isTerminal = isTerminal;
    }
}
