package com.squareup.wire;

/** KotlinConstructorBuilder.kt */
public final class i {
    private i() {}

    public static final boolean a(com.squareup.wire.A item) {
        return com.squareup.wire.i.b(item);
    }

    public static final boolean b(com.squareup.wire.A item) {
        String text = item.keyAdapter();
        int value = ((CharSequence) text).length();
        if (value <= 0) {
            return false;
        }
        return true;
    }
}
