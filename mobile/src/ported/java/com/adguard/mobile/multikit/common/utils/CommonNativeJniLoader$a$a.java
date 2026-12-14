package com.adguard.mobile.multikit.common.utils;

/** CommonNativeJniLoader.kt */
public final class CommonNativeJniLoader$a$a extends kotlin.jvm.internal.r implements t7.a {
    public final String e;

    public CommonNativeJniLoader$a$a(String text) {
        super(0);
        this.e = text;
    }

    public Object invoke() {
        String text = this.invokeTyped();
        return text;
    }

    public final String invokeTyped() {
        String text = this.e;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Native JNI error: ");
        stringBuilder.append(text);
        return stringBuilder.toString();
    }
}
