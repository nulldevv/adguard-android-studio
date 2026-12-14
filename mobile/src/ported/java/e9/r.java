package e9;

/** Node.java */
public abstract class r {
    public e9.r a;
    public e9.r b;
    public e9.r c;
    public e9.r d;
    public e9.r e;

    public r() {
        this.a = null;
        this.b = null;
        this.c = null;
        this.d = null;
        this.e = null;
    }

    public abstract void a(e9.y item);

    public void b(e9.r item) {
        item.l();
        item.j(this);
        e9.r item2 = this.c;
        if (item2 == null) {
            this.b = item;
            this.c = item;
            return;
        }
        item2.e = item;
        item.d = item2;
        this.c = item;
    }

    public e9.r c() {
        return this.b;
    }

    public e9.r d() {
        return this.c;
    }

    public e9.r e() {
        return this.e;
    }

    public e9.r f() {
        return this.a;
    }

    public e9.r g() {
        return this.d;
    }

    public void h(e9.r item) {
        item.l();
        e9.r item2 = this.e;
        item.e = item2;
        if (item2 == null) {
            item.d = this;
            this.e = item;
            e9.r item3 = this.a;
            item.a = item3;
            e9.r item4 = item.e;
            if (item4 != null) {
                return;
            }
            item3.c = item;
            return;
        }
        item2.d = item;
        item.d = this;
        this.e = item;
        e9.r item5 = this.a;
        item.a = item5;
        e9.r item6 = item.e;
        if (item6 != null) {
            return;
        }
        item5.c = item;
    }

    public void i(e9.r item) {
        item.l();
        e9.r item2 = this.d;
        item.d = item2;
        if (item2 == null) {
            item.e = this;
            this.d = item;
            e9.r item3 = this.a;
            item.a = item3;
            e9.r item4 = item.d;
            if (item4 != null) {
                return;
            }
            item3.b = item;
            return;
        }
        item2.e = item;
        item.e = this;
        this.d = item;
        e9.r item5 = this.a;
        item.a = item5;
        e9.r item6 = item.d;
        if (item6 != null) {
            return;
        }
        item5.b = item;
    }

    public void j(e9.r item) {
        this.a = item;
    }

    public String k() {
        return "";
    }

    public void l() {
        e9.r item = this.d;
        if (item == null) {
            e9.r item2 = this.a;
            if (item2 == null) {
                e9.r item3 = this.e;
                if (item3 == null) {
                    e9.r item4 = this.a;
                    if (item4 == null) {
                        this.a = null;
                        this.e = null;
                        this.d = null;
                        return;
                    }
                    item4.c = item;
                    this.a = null;
                    this.e = null;
                    this.d = null;
                    return;
                }
                item3.d = item;
                this.a = null;
                this.e = null;
                this.d = null;
                return;
            }
            e9.r item5 = this.e;
            item2.b = item5;
            e9.r item6 = this.e;
            if (item6 == null) {
                e9.r item7 = this.a;
                if (item7 == null) {
                    this.a = null;
                    this.e = null;
                    this.d = null;
                    return;
                }
                item7.c = item;
                this.a = null;
                this.e = null;
                this.d = null;
                return;
            }
            item6.d = item;
            this.a = null;
            this.e = null;
            this.d = null;
            return;
        }
        e9.r item8 = this.e;
        item.e = item8;
        e9.r item9 = this.e;
        if (item9 == null) {
            e9.r item10 = this.a;
            if (item10 == null) {
                this.a = null;
                this.e = null;
                this.d = null;
                return;
            }
            item10.c = item;
            this.a = null;
            this.e = null;
            this.d = null;
            return;
        }
        item9.d = item;
        this.a = null;
        this.e = null;
        this.d = null;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        Class type = this.getClass();
        String text = type.getSimpleName();
        stringBuilder.append(text);
        stringBuilder.append("{");
        String text2 = this.k();
        stringBuilder.append(text2);
        stringBuilder.append("}");
        return stringBuilder.toString();
    }
}
