package kotlin.jvm.internal;

/** TypeParameterReference.kt */
public final class N$a {
    public N$a() {}

    public N$a(kotlin.jvm.internal.h item) {
        this();
    }

    public final String a(A7.o typeParameter) {
        kotlin.jvm.internal.p.g((Object) typeParameter, "typeParameter");
        StringBuilder stringBuilder = new StringBuilder();
        A7.q item = typeParameter.n();
        int[] array = kotlin.jvm.internal.N$a$a.a;
        int value = ((Enum) item).ordinal();
        int value2 = array[value];
        if (value2 == 2) {
            stringBuilder.append("in ");
            String text = typeParameter.getName();
            stringBuilder.append(text);
            String text2 = stringBuilder.toString();
            kotlin.jvm.internal.p.f((Object) text2, "toString(...)");
            return text2;
        }
        if (value2 == 3) {
            stringBuilder.append("out ");
            String text3 = typeParameter.getName();
            stringBuilder.append(text3);
            String text4 = stringBuilder.toString();
            kotlin.jvm.internal.p.f((Object) text4, "toString(...)");
            return text4;
        }
        String text5 = typeParameter.getName();
        stringBuilder.append(text5);
        String text6 = stringBuilder.toString();
        kotlin.jvm.internal.p.f((Object) text6, "toString(...)");
        return text6;
    }
}
