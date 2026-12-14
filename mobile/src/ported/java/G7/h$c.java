package G7;

/** KotlinBuiltIns.java */
public class h$c implements kotlin.jvm.functions.Function1 {
    public final G7.h e;

    public h$c(G7.h item) {
        this.e = item;
    }

    public J7.e a(i8.f item) {
        G7.h item2 = this.e;
        t8.h item3 = item2.s();
        R7.d item4 = R7.d.FROM_BUILTINS;
        J7.h item5 = ((t8.k) item3).e(item, (R7.b) item4);
        if (item5 == null) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Built-in class ");
            i8.c item6 = G7.k.y;
            i8.c item7 = item6.c(item);
            stringBuilder.append((Object) item7);
            stringBuilder.append(" is not found");
            String text = stringBuilder.toString();
            AssertionError assertionError = new AssertionError((Object) text);
            throw assertionError;
        }
        boolean flag = item5 instanceof J7.e;
        if (!flag) {
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("Must be a class descriptor ");
            stringBuilder2.append((Object) item);
            stringBuilder2.append(", but was ");
            stringBuilder2.append((Object) item5);
            String text2 = stringBuilder2.toString();
            AssertionError assertionError2 = new AssertionError((Object) text2);
            throw assertionError2;
        }
        return (J7.e) item5;
    }

    public Object invoke(Object object) {
        i8.f item = (i8.f) object;
        J7.e item2 = this.a(item);
        return item2;
    }
}
