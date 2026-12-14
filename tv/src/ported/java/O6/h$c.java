package O6;

/** KotlinBuiltIns.java */
public class h$c implements kotlin.jvm.functions.Function1 {
    public final O6.h e;

    public h$c(O6.h item) {
        this.e = item;
    }

    public R6.e a(q7.f item) {
        O6.h item2 = this.e;
        B7.h item3 = item2.s();
        Z6.d item4 = Z6.d.FROM_BUILTINS;
        R6.h item5 = ((B7.k) item3).e(item, (Z6.b) item4);
        if (item5 == null) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Built-in class ");
            q7.c item6 = O6.k.y;
            q7.c item7 = item6.c(item);
            stringBuilder.append((Object) item7);
            stringBuilder.append(" is not found");
            String text = stringBuilder.toString();
            AssertionError assertionError = new AssertionError((Object) text);
            throw assertionError;
        }
        boolean flag = item5 instanceof R6.e;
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
        return (R6.e) item5;
    }

    public Object invoke(Object object) {
        q7.f item = (q7.f) object;
        R6.e item2 = this.a(item);
        return item2;
    }
}
