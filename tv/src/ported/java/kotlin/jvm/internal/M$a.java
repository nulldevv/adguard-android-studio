package kotlin.jvm.internal;

/** TypeParameterReference.kt */
public final class M$a {
    public M$a() {}

    public M$a(kotlin.jvm.internal.h item) {
        this();
    }

    public final String a(I6.o typeParameter) {
        kotlin.jvm.internal.p.f((Object) typeParameter, "typeParameter");
        StringBuilder stringBuilder = new StringBuilder();
        I6.q item = typeParameter.m();
        int[] array = kotlin.jvm.internal.M$a$a.a;
        int value = ((Enum) item).ordinal();
        int value2 = array[value];
        if (value2 == 2) {
            stringBuilder.append("in ");
            String text = typeParameter.getName();
            stringBuilder.append(text);
            String text2 = stringBuilder.toString();
            kotlin.jvm.internal.p.e((Object) text2, "toString(...)");
            return text2;
        }
        if (value2 == 3) {
            stringBuilder.append("out ");
            String text3 = typeParameter.getName();
            stringBuilder.append(text3);
            String text4 = stringBuilder.toString();
            kotlin.jvm.internal.p.e((Object) text4, "toString(...)");
            return text4;
        }
        String text5 = typeParameter.getName();
        stringBuilder.append(text5);
        String text6 = stringBuilder.toString();
        kotlin.jvm.internal.p.e((Object) text6, "toString(...)");
        return text6;
    }
}
