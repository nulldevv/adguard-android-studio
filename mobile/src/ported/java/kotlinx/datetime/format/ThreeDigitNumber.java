package kotlinx.datetime.format;

/** DateTimeComponents.kt */
final class ThreeDigitNumber {
    private final A7.h reference;

    public ThreeDigitNumber(A7.h reference) {
        kotlin.jvm.internal.p.g((Object) reference, "reference");
        this.reference = reference;
    }

    public final Integer getValue(Object object, A7.k property) {
        kotlin.jvm.internal.p.g((Object) property, "property");
        A7.h item = this.reference;
        Object object2 = ((A7.l) item).get();
        return (Integer) object2;
    }

    public final void setValue(Object object, A7.k property, Integer integer) {
        kotlin.jvm.internal.p.g((Object) property, "property");
        if (integer == null) {
            A7.h item = this.reference;
            item.set((Object) integer);
            return;
        }
        z7.h item2 = new z7.h(0, 999);
        int value = integer.intValue();
        boolean flag = item2.h(value);
        if (!flag) {
            StringBuilder stringBuilder = new StringBuilder();
            String text = ((A7.c) property).getName();
            stringBuilder.append(text);
            stringBuilder.append(" must be a three-digit number, got \'");
            stringBuilder.append((Object) integer);
            stringBuilder.append((char) 39);
            String text2 = stringBuilder.toString();
            String text3 = text2.toString();
            IllegalArgumentException illegalArgumentException = new IllegalArgumentException(text3);
            throw illegalArgumentException;
        }
        A7.h item3 = this.reference;
        item3.set((Object) integer);
    }
}
