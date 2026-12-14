package ch.qos.logback.core.pattern;

public abstract class Converter {
    ch.qos.logback.core.pattern.Converter next;

    public Converter() {}

    public abstract String convert(Object object);

    public final ch.qos.logback.core.pattern.Converter getNext() {
        return this.next;
    }

    public final void setNext(ch.qos.logback.core.pattern.Converter converter) {
        ch.qos.logback.core.pattern.Converter converter2 = this.next;
        if (converter2 != null) {
            IllegalStateException illegalStateException = new IllegalStateException("Next converter has been already set");
            throw illegalStateException;
        }
        this.next = converter;
    }

    public void write(StringBuilder stringBuilder, Object object) {
        String text = this.convert(object);
        stringBuilder.append(text);
    }
}
