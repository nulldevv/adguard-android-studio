package Z8;

/** PeekSource.kt */
public final class l implements Z8.s {
    public final Z8.d e;
    public final Z8.b i;
    public Z8.o j;
    public int k;
    public boolean l;
    public long m;

    public l(Z8.d upstream) {
        kotlin.jvm.internal.p.g((Object) upstream, "upstream");
        this.e = upstream;
        Z8.b item = upstream.G();
        this.i = item;
        Z8.o item2 = item.e;
        this.j = item2;
        if (item2 == null) {
            this.k = -1;
            return;
        }
        int value = item2.b;
        this.k = value;
    }

    public void close() {
        this.l = true;
    }

    public long t0(Z8.b sink, long value) {
        kotlin.jvm.internal.p.g((Object) sink, "sink");
        int value2 = Long.compare(value, 0L);
        if (value2 < 0) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("byteCount < 0: ");
            stringBuilder.append(value);
            String text = stringBuilder.toString();
            String text2 = text.toString();
            IllegalArgumentException illegalArgumentException = new IllegalArgumentException(text2);
            throw illegalArgumentException;
        }
        boolean flag = this.l;
        boolean flag2 = (flag ^ true);
        if (!flag2) {
            String text3 = "closed".toString();
            IllegalStateException illegalStateException = new IllegalStateException(text3);
            throw illegalStateException;
        }
        Z8.o item = this.j;
        if (item == null) {
            if (value2 != 0) {
                Z8.d item2 = this.e;
                long value3 = this.m;
                long value4 = (value3 + 1L);
                boolean flag3 = item2.l(value4);
                if (flag3) {
                    Z8.o item3 = this.j;
                    if (item3 != null) {
                        Z8.b item4 = this.i;
                        long value5 = item4.V0();
                        long value6 = this.m;
                        long value7 = (value5 - value6);
                        long value8 = Math.min(value, value7);
                        Z8.b item5 = this.i;
                        long value9 = this.m;
                        item5.v(sink, value9, value8);
                        long value10 = this.m;
                        long value11 = (value10 + value8);
                        this.m = value11;
                        return value8;
                    }
                    Z8.b item6 = this.i;
                    Z8.o item7 = item6.e;
                    if (item7 == null) {
                        Z8.b item8 = this.i;
                        long value12 = item8.V0();
                        long value13 = this.m;
                        long value14 = (value12 - value13);
                        long value15 = Math.min(value, value14);
                        Z8.b item9 = this.i;
                        long value16 = this.m;
                        item9.v(sink, value16, value15);
                        long value17 = this.m;
                        long value18 = (value17 + value15);
                        this.m = value18;
                        return value15;
                    }
                    this.j = item7;
                    kotlin.jvm.internal.p.d((Object) item7);
                    int value19 = item7.b;
                    this.k = value19;
                    Z8.b item10 = this.i;
                    long value20 = item10.V0();
                    long value21 = this.m;
                    long value22 = (value20 - value21);
                    long value23 = Math.min(value, value22);
                    Z8.b item11 = this.i;
                    long value24 = this.m;
                    item11.v(sink, value24, value23);
                    long value25 = this.m;
                    long value26 = (value25 + value23);
                    this.m = value26;
                    return value23;
                }
                return -1L;
            }
            return 0L;
        }
        Z8.b item12 = this.i;
        Z8.o item13 = item12.e;
        if (item != item13) {
            String text4 = "Peek source is invalid because upstream source was used".toString();
            IllegalStateException illegalStateException2 = new IllegalStateException(text4);
            throw illegalStateException2;
        }
        int value27 = this.k;
        kotlin.jvm.internal.p.d((Object) item13);
        int value28 = item13.b;
        if (value27 != value28) {
            String text5 = "Peek source is invalid because upstream source was used".toString();
            IllegalStateException illegalStateException3 = new IllegalStateException(text5);
            throw illegalStateException3;
        }
        if (value2 != 0) {
            Z8.d item14 = this.e;
            long value29 = this.m;
            long value30 = (value29 + 1L);
            boolean flag4 = item14.l(value30);
            if (flag4) {
                Z8.o item15 = this.j;
                if (item15 != null) {
                    Z8.b item16 = this.i;
                    long value31 = item16.V0();
                    long value32 = this.m;
                    long value33 = (value31 - value32);
                    long value34 = Math.min(value, value33);
                    Z8.b item17 = this.i;
                    long value35 = this.m;
                    item17.v(sink, value35, value34);
                    long value36 = this.m;
                    long value37 = (value36 + value34);
                    this.m = value37;
                    return value34;
                }
                Z8.b item18 = this.i;
                Z8.o item19 = item18.e;
                if (item19 == null) {
                    Z8.b item20 = this.i;
                    long value38 = item20.V0();
                    long value39 = this.m;
                    long value40 = (value38 - value39);
                    long value41 = Math.min(value, value40);
                    Z8.b item21 = this.i;
                    long value42 = this.m;
                    item21.v(sink, value42, value41);
                    long value43 = this.m;
                    long value44 = (value43 + value41);
                    this.m = value44;
                    return value41;
                }
                this.j = item19;
                kotlin.jvm.internal.p.d((Object) item19);
                int value45 = item19.b;
                this.k = value45;
                Z8.b item22 = this.i;
                long value46 = item22.V0();
                long value47 = this.m;
                long value48 = (value46 - value47);
                long value49 = Math.min(value, value48);
                Z8.b item23 = this.i;
                long value50 = this.m;
                item23.v(sink, value50, value49);
                long value51 = this.m;
                long value52 = (value51 + value49);
                this.m = value52;
                return value49;
            }
            return -1L;
        }
        return 0L;
    }
}
