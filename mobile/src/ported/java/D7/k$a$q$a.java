package D7;

/** KClassImpl.kt */
public final class k$a$q$a extends kotlin.jvm.internal.r implements t7.a {
    public final A8.G e;
    public final D7.k$a i;
    public final D7.k j;

    public k$a$q$a(A8.G item, D7.k$a item2, D7.k item3) {
        super(0);
        this.e = item;
        this.i = item2;
        this.j = item3;
    }

    public final java.lang.reflect.Type a() {
        A8.G item = this.e;
        A8.h0 item2 = item.J0();
        J7.h item3 = item2.r();
        boolean flag = item3 instanceof J7.e;
        if (!flag) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Supertype not a class: ");
            stringBuilder.append((Object) item3);
            String text = stringBuilder.toString();
            D7.F item4 = new D7.F(text);
            throw item4;
        }
        J7.e item5 = (J7.e) item3;
        Class type = D7.N.s(item5);
        if (type == null) {
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("Unsupported superclass of ");
            D7.k$a item6 = this.i;
            stringBuilder2.append((Object) item6);
            stringBuilder2.append(": ");
            stringBuilder2.append((Object) item3);
            String text2 = stringBuilder2.toString();
            D7.F item7 = new D7.F(text2);
            throw item7;
        }
        D7.k item8 = this.j;
        Class type2 = item8.k();
        Class type3 = type2.getSuperclass();
        boolean flag2 = kotlin.jvm.internal.p.b((Object) type3, (Object) type);
        if (!flag2) {
            D7.k item9 = this.j;
            Class type4 = item9.k();
            Class[] array = type4.getInterfaces();
            kotlin.jvm.internal.p.f((Object) array, "getInterfaces(...)");
            int value = f7.i.T((Object[]) array, (Object) type);
            if (value < 0) {
                StringBuilder stringBuilder3 = new StringBuilder();
                stringBuilder3.append("No superclass of ");
                D7.k$a item10 = this.i;
                stringBuilder3.append((Object) item10);
                stringBuilder3.append(" in Java reflection for ");
                stringBuilder3.append((Object) item3);
                String text3 = stringBuilder3.toString();
                D7.F item11 = new D7.F(text3);
                throw item11;
            }
            D7.k item12 = this.j;
            Class type5 = item12.k();
            java.lang.reflect.Type[] array2 = type5.getGenericInterfaces();
            java.lang.reflect.Type type6 = array2[value];
            kotlin.jvm.internal.p.d((Object) type6);
            return type6;
        }
        D7.k item13 = this.j;
        Class type7 = item13.k();
        java.lang.reflect.Type type8 = type7.getGenericSuperclass();
        kotlin.jvm.internal.p.d((Object) type8);
        return type8;
    }

    public Object invoke() {
        java.lang.reflect.Type type = this.a();
        return type;
    }
}
