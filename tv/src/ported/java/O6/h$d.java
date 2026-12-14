package O6;

/** KotlinBuiltIns.java */
public class h$d implements B6.a {
    public final U6.x e;
    public final O6.h i;

    public h$d(O6.h item, U6.x item2) {
        this.i = item;
        this.e = item2;
    }

    public Void a() {
        O6.h item = this.i;
        U6.x item2 = O6.h.c(item);
        if (item2 != null) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Built-ins module is already set: ");
            O6.h item3 = this.i;
            U6.x item4 = O6.h.c(item3);
            stringBuilder.append((Object) item4);
            stringBuilder.append(" (attempting to reset to ");
            U6.x item5 = this.e;
            stringBuilder.append((Object) item5);
            stringBuilder.append(")");
            String text = stringBuilder.toString();
            AssertionError assertionError = new AssertionError((Object) text);
            throw assertionError;
        }
        O6.h item6 = this.i;
        U6.x item7 = this.e;
        O6.h.d(item6, item7);
        return null;
    }

    public Object invoke() {
        Void item = this.a();
        return item;
    }
}
