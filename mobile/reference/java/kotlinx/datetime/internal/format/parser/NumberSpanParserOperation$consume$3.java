package kotlinx.datetime.internal.format.parser;

import p488t7.InterfaceC10177a;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: ParserOperation.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002H\n¢\u0006\u0002\b\u0003"}, m34209d2 = {"<anonymous>", "", "Output", "invoke"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
public final class NumberSpanParserOperation$consume$3 extends Lambda implements InterfaceC10177a<String> {
    final /* synthetic */ NumberConsumer5 $error;

    /* JADX INFO: renamed from: $i */
    final /* synthetic */ int f36740$i;
    final /* synthetic */ String $numberString;
    final /* synthetic */ NumberSpanParserOperation<Output> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NumberSpanParserOperation$consume$3(String str, NumberSpanParserOperation<Output> numberSpanParserOperation, int i10, NumberConsumer5 numberConsumer5) {
        super(0);
        this.$numberString = str;
        this.this$0 = numberSpanParserOperation;
        this.f36740$i = i10;
        this.$error = numberConsumer5;
    }

    @Override // p488t7.InterfaceC10177a
    public final String invoke() {
        return "Can not interpret the string '" + this.$numberString + "' as " + ((NumberConsumer) this.this$0.getConsumers().get(this.f36740$i)).getWhatThisExpects() + ": " + this.$error.errorMessage();
    }
}
