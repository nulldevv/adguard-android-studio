package P7;

/** modifierChecks.kt */
public abstract class r implements P7.f {
    public final String a;
    public final kotlin.jvm.functions.Function1 b;
    public final String c;

    public r(String text, kotlin.jvm.functions.Function1 function1) {
        this.a = text;
        this.b = function1;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("must return ");
        stringBuilder.append(text);
        String text2 = stringBuilder.toString();
        this.c = text2;
    }

    public r(String text, kotlin.jvm.functions.Function1 function1, kotlin.jvm.internal.h item) {
        this(text, function1);
    }

    public boolean a(R6.y functionDescriptor) {
        kotlin.jvm.internal.p.f((Object) functionDescriptor, "functionDescriptor");
        I7.G item = ((R6.a) functionDescriptor).getReturnType();
        kotlin.jvm.functions.Function1 function1 = this.b;
        O6.h item2 = y7.c.j((R6.m) functionDescriptor);
        Object object = function1.invoke((Object) item2);
        return kotlin.jvm.internal.p.a((Object) item, object);
    }

    public String b(R6.y item) {
        return P7.f$a.a((P7.f) this, item);
    }

    public String getDescription() {
        return this.c;
    }
}
