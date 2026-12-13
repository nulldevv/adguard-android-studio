package kotlinx.datetime.internal.format.parser;

import p323e7.Tuples;
import p367i7.Comparisons;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: kotlinx.datetime.internal.format.parser.StringSetParserOperation$special$$inlined$binarySearchBy$default$1, reason: use source file name */
/* JADX INFO: compiled from: Collections.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u000f\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000\"\u000e\b\u0001\u0010\u0002*\b\u0012\u0004\u0012\u00028\u00010\u00012\u0006\u0010\u0003\u001a\u00028\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"T", "", "K", "it", "", "invoke", "(Ljava/lang/Object;)Ljava/lang/Integer;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
public final class Collections5 extends Lambda implements Function1<Tuples<? extends String, ? extends StringSetParserOperation.TrieNode>, Integer> {
    final /* synthetic */ Comparable $key;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Collections5(Comparable comparable) {
        super(1);
        this.$key = comparable;
    }

    @Override // p568kotlin.jvm.functions.Function1
    public final Integer invoke(Tuples<? extends String, ? extends StringSetParserOperation.TrieNode> tuples) {
        return Integer.valueOf(Comparisons.m29845d(tuples.m27666c(), this.$key));
    }
}
