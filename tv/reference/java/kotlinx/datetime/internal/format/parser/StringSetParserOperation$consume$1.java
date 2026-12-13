package kotlinx.datetime.internal.format.parser;

import p016B6.InterfaceC0107a;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Lambda;
import p522kotlin.jvm.internal.Ref2;

/* JADX INFO: compiled from: ParserOperation.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m19801d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002H\n¢\u0006\u0002\b\u0003"}, m19802d2 = {"<anonymous>", "", "Output", "invoke"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
public final class StringSetParserOperation$consume$1 extends Lambda implements InterfaceC0107a<String> {
    final /* synthetic */ Ref2 $index;
    final /* synthetic */ CharSequence $input;
    final /* synthetic */ int $startIndex;
    final /* synthetic */ StringSetParserOperation<Output> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StringSetParserOperation$consume$1(StringSetParserOperation<Output> stringSetParserOperation, CharSequence charSequence, int i9, Ref2 ref2) {
        super(0);
        this.this$0 = stringSetParserOperation;
        this.$input = charSequence;
        this.$startIndex = i9;
        this.$index = ref2;
    }

    @Override // p016B6.InterfaceC0107a
    public final String invoke() {
        return "Expected " + ((StringSetParserOperation) this.this$0).whatThisExpects + " but got " + this.$input.subSequence(this.$startIndex, this.$index.f16744e).toString();
    }
}
