package H8;

/** modifierChecks.kt */
public abstract class r implements H8.f {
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

    public String a(J7.y item) {
        return H8.f$a.a((H8.f) this, item);
    }

    public boolean b(J7.y functionDescriptor) {
        kotlin.jvm.internal.p.g((Object) functionDescriptor, "functionDescriptor");
        A8.G item = ((J7.a) functionDescriptor).getReturnType();
        kotlin.jvm.functions.Function1 function1 = this.b;
        G7.h item2 = q8.c.j((J7.m) functionDescriptor);
        Object object = function1.invoke((Object) item2);
        return kotlin.jvm.internal.p.b((Object) item, object);
    }

    public String getDescription() {
        return this.c;
    }
}
