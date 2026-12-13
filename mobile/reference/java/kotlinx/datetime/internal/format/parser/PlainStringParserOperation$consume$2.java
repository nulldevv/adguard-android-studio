package kotlinx.datetime.internal.format.parser;

import p488t7.InterfaceC10177a;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: ParserOperation.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002H\n¢\u0006\u0002\b\u0003"}, m34209d2 = {"<anonymous>", "", "Output", "invoke"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
public final class PlainStringParserOperation$consume$2 extends Lambda implements InterfaceC10177a<String> {

    /* JADX INFO: renamed from: $i */
    final /* synthetic */ int f36741$i;
    final /* synthetic */ CharSequence $input;
    final /* synthetic */ int $startIndex;
    final /* synthetic */ PlainStringParserOperation<Output> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlainStringParserOperation$consume$2(PlainStringParserOperation<Output> plainStringParserOperation, CharSequence charSequence, int i10, int i11) {
        super(0);
        this.this$0 = plainStringParserOperation;
        this.$input = charSequence;
        this.$startIndex = i10;
        this.f36741$i = i11;
    }

    @Override // p488t7.InterfaceC10177a
    public final String invoke() {
        StringBuilder sb = new StringBuilder();
        sb.append("Expected ");
        sb.append(this.this$0.getString());
        sb.append(" but got ");
        CharSequence charSequence = this.$input;
        int i10 = this.$startIndex;
        sb.append(charSequence.subSequence(i10, this.f36741$i + i10 + 1).toString());
        return sb.toString();
    }
}
