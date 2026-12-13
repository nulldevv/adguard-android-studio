package kotlinx.datetime.internal.format.parser;

import p016B6.InterfaceC0107a;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: ParserOperation.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m19801d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002H\n¢\u0006\u0002\b\u0003"}, m19802d2 = {"<anonymous>", "", "Output", "invoke"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
public final class PlainStringParserOperation$consume$2 extends Lambda implements InterfaceC0107a<String> {

    /* JADX INFO: renamed from: $i */
    final /* synthetic */ int f16779$i;
    final /* synthetic */ CharSequence $input;
    final /* synthetic */ int $startIndex;
    final /* synthetic */ PlainStringParserOperation<Output> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlainStringParserOperation$consume$2(PlainStringParserOperation<Output> plainStringParserOperation, CharSequence charSequence, int i9, int i10) {
        super(0);
        this.this$0 = plainStringParserOperation;
        this.$input = charSequence;
        this.$startIndex = i9;
        this.f16779$i = i10;
    }

    @Override // p016B6.InterfaceC0107a
    public final String invoke() {
        StringBuilder sb = new StringBuilder();
        sb.append("Expected ");
        sb.append(this.this$0.getString());
        sb.append(" but got ");
        CharSequence charSequence = this.$input;
        int i9 = this.$startIndex;
        sb.append(charSequence.subSequence(i9, this.f16779$i + i9 + 1).toString());
        return sb.toString();
    }
}
