package io.sentry.android.replay.capture;

/** BaseCaptureStrategy.kt */
public final class a$g$b extends kotlin.jvm.internal.r implements t7.a {
    public final String e;
    public final Object i;
    public final Object j;
    public final io.sentry.android.replay.capture.a k;

    public a$g$b(String text, Object object, Object object2, io.sentry.android.replay.capture.a item) {
        super(0);
        this.e = text;
        this.i = object;
        this.j = object2;
        this.k = item;
    }

    public Object invoke() {
        this.invokeTyped();
        e7.E item = e7.E.a;
        return item;
    }

    public final void invokeTyped() {
        Object object = this.i;
        Object object2 = this.j;
        io.sentry.android.replay.s item = (io.sentry.android.replay.s) object2;
        io.sentry.android.replay.s item2 = (io.sentry.android.replay.s) object;
        if (item != null) {
            io.sentry.android.replay.capture.a item3 = this.k;
            io.sentry.android.replay.h item4 = item3.q();
            if (item4 == null) {
                io.sentry.android.replay.capture.a item5 = this.k;
                io.sentry.android.replay.h item6 = item5.q();
                if (item6 == null) {
                    io.sentry.android.replay.capture.a item7 = this.k;
                    io.sentry.android.replay.h item8 = item7.q();
                    if (item8 == null) {
                        io.sentry.android.replay.capture.a item9 = this.k;
                        io.sentry.android.replay.h item10 = item9.q();
                        if (item10 == null) {
                            return;
                        }
                        int value = item.a();
                        String text = String.valueOf(value);
                        item10.s0("config.bit-rate", text);
                        return;
                    }
                    int value2 = item.b();
                    String text2 = String.valueOf(value2);
                    item8.s0("config.frame-rate", text2);
                    io.sentry.android.replay.capture.a item11 = this.k;
                    io.sentry.android.replay.h item12 = item11.q();
                    if (item12 == null) {
                        return;
                    }
                    int value3 = item.a();
                    String text3 = String.valueOf(value3);
                    item12.s0("config.bit-rate", text3);
                    return;
                }
                int value4 = item.d();
                String text4 = String.valueOf(value4);
                item6.s0("config.width", text4);
                io.sentry.android.replay.capture.a item13 = this.k;
                io.sentry.android.replay.h item14 = item13.q();
                if (item14 == null) {
                    io.sentry.android.replay.capture.a item15 = this.k;
                    io.sentry.android.replay.h item16 = item15.q();
                    if (item16 == null) {
                        return;
                    }
                    int value5 = item.a();
                    String text5 = String.valueOf(value5);
                    item16.s0("config.bit-rate", text5);
                    return;
                }
                int value6 = item.b();
                String text6 = String.valueOf(value6);
                item14.s0("config.frame-rate", text6);
                io.sentry.android.replay.capture.a item17 = this.k;
                io.sentry.android.replay.h item18 = item17.q();
                if (item18 == null) {
                    return;
                }
                int value7 = item.a();
                String text7 = String.valueOf(value7);
                item18.s0("config.bit-rate", text7);
                return;
            }
            int value8 = item.c();
            String text8 = String.valueOf(value8);
            item4.s0("config.height", text8);
            io.sentry.android.replay.capture.a item19 = this.k;
            io.sentry.android.replay.h item20 = item19.q();
            if (item20 == null) {
                io.sentry.android.replay.capture.a item21 = this.k;
                io.sentry.android.replay.h item22 = item21.q();
                if (item22 == null) {
                    io.sentry.android.replay.capture.a item23 = this.k;
                    io.sentry.android.replay.h item24 = item23.q();
                    if (item24 == null) {
                        return;
                    }
                    int value9 = item.a();
                    String text9 = String.valueOf(value9);
                    item24.s0("config.bit-rate", text9);
                    return;
                }
                int value10 = item.b();
                String text10 = String.valueOf(value10);
                item22.s0("config.frame-rate", text10);
                io.sentry.android.replay.capture.a item25 = this.k;
                io.sentry.android.replay.h item26 = item25.q();
                if (item26 == null) {
                    return;
                }
                int value11 = item.a();
                String text11 = String.valueOf(value11);
                item26.s0("config.bit-rate", text11);
                return;
            }
            int value12 = item.d();
            String text12 = String.valueOf(value12);
            item20.s0("config.width", text12);
            io.sentry.android.replay.capture.a item27 = this.k;
            io.sentry.android.replay.h item28 = item27.q();
            if (item28 == null) {
                io.sentry.android.replay.capture.a item29 = this.k;
                io.sentry.android.replay.h item30 = item29.q();
                if (item30 == null) {
                    return;
                }
                int value13 = item.a();
                String text13 = String.valueOf(value13);
                item30.s0("config.bit-rate", text13);
                return;
            }
            int value14 = item.b();
            String text14 = String.valueOf(value14);
            item28.s0("config.frame-rate", text14);
            io.sentry.android.replay.capture.a item31 = this.k;
            io.sentry.android.replay.h item32 = item31.q();
            if (item32 == null) {
                return;
            }
            int value15 = item.a();
            String text15 = String.valueOf(value15);
            item32.s0("config.bit-rate", text15);
            return;
        }
    }
}
