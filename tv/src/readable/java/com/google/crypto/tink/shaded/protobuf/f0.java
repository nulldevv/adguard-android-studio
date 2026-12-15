package com.google.crypto.tink.shaded.protobuf;

/** RawMessageInfo.java */
public final class f0 implements P {
    public final S a;
    public final String b;
    public final Object[] c;
    public final int d;

    public f0(S value, String text, Object[] items) {
        this.a = value;
        this.b = text;
        this.c = items;
        int number = text.charAt(0);
        if (number < 55296) {
            this.d = number;
        } else {
            int number2 = number & 8191;
            byte octet = 13;
            number = 1;

            while (true) {
                char character = text.charAt(number);
                if (character < '\ud800') {
                    this.d = number2 | character << octet;
                    break;
                }

                number2 |= (character & 8191) << octet;
                octet += 13;
                number++;
            }
        }
    }

    public boolean a() {
        boolean flag = (this.d & 2) == 2;

        return flag;
    }

    public S b() {
        return this.a;
    }

    public c0 c() {
        c0 value;
        if ((this.d & 1) == 1) {
            value = c0.PROTO2;
        } else {
            value = c0.PROTO3;
        }

        return value;
    }

    public Object[] d() {
        return this.c;
    }

    public String e() {
        return this.b;
    }
}
