package kotlinx.datetime.format;

/** DateTimeComponents.kt */
final class ThreeDigitNumber {
    private final I6.h reference;

    public ThreeDigitNumber(I6.h reference) {
        kotlin.jvm.internal.p.f((Object) reference, "reference");
        this.reference = reference;
    }

    public final Integer getValue(Object object, I6.k property) {
        kotlin.jvm.internal.p.f((Object) property, "property");
        I6.h item = this.reference;
        Object object2 = ((I6.l) item).get();
        return (Integer) object2;
    }

    public final void setValue(Object object, I6.k property, Integer integer) {
        kotlin.jvm.internal.p.f((Object) property, "property");
        if (integer == null) {
            I6.h item = this.reference;
            item.set((Object) integer);
            return;
        }
        H6.h item2 = new H6.h(0, 999);
        int value = integer.intValue();
        boolean flag = item2.h(value);
        if (!flag) {
            StringBuilder stringBuilder = new StringBuilder();
            String text = ((I6.c) property).getName();
            stringBuilder.append(text);
            stringBuilder.append(" must be a three-digit number, got \'");
            stringBuilder.append((Object) integer);
            stringBuilder.append((char) 39);
            String text2 = stringBuilder.toString();
            String text3 = text2.toString();
            IllegalArgumentException illegalArgumentException = new IllegalArgumentException(text3);
            throw illegalArgumentException;
        }
        I6.h item3 = this.reference;
        item3.set((Object) integer);
    }
}
