package com.adguard.android.management.filtering;

/** FilteringManagerImpl.kt */
public final class b$i extends kotlin.jvm.internal.r implements B6.a {
    public final h1.d e;

    public b$i(h1.d item) {
        super(0);
        this.e = item;
    }

    public Object invoke() {
        String text = this.invokeTyped();
        return text;
    }

    public final String invokeTyped() {
        h1.d item = this.e;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Can\'t get available rules (because they don\'t exist) for the filter with meta ");
        stringBuilder.append((Object) item);
        return stringBuilder.toString();
    }
}
