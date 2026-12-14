package s7;

/** AbstractMessageLite.java */
public abstract class a$a implements s7.q$a {
    public a$a() {}

    public static s7.w i(s7.q item) {
        return new s7.w(item);
    }

    public s7.q$a W(s7.e item, s7.g item2) {
        s7.a$a item3 = this.h(item, item2);
        return item3;
    }

    public Object clone() {
        s7.a$a item = this.g();
        return item;
    }

    public abstract s7.a$a g();

    public abstract s7.a$a h(s7.e item, s7.g item2);
}
