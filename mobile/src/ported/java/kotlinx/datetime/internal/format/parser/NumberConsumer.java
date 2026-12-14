package kotlinx.datetime.internal.format.parser;

/** NumberConsumer.kt */
public abstract class NumberConsumer {
    private final Integer length;
    private final String whatThisExpects;

    private NumberConsumer(Integer integer, String text) {
        this.length = integer;
        this.whatThisExpects = text;
    }

    public NumberConsumer(Integer integer, String text, kotlin.jvm.internal.h item) {
        this(integer, text);
    }

    public abstract kotlinx.datetime.internal.format.parser.NumberConsumptionError consume(Object object, CharSequence charSequence, int value, int value2);

    public Integer getLength() {
        return this.length;
    }

    public final String getWhatThisExpects() {
        return this.whatThisExpects;
    }
}
