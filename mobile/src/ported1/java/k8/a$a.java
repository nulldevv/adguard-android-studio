package k8;

/** AbstractMessageLite.java */
public abstract class a$a implements k8.q$a {
    public a$a() {}

    public static k8.w i(k8.q item) {
        return new k8.w(item);
    }

    public k8.q$a X(k8.e item, k8.g item2) {
        k8.a$a item3 = this.h(item, item2);
        return item3;
    }

    public Object clone() {
        k8.a$a item = this.g();
        return item;
    }

    public abstract k8.a$a g();

    public abstract k8.a$a h(k8.e item, k8.g item2);
}
