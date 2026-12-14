package com.adguard.android.management.filtering;

/** FilteringManagerImpl.kt */
public final class b$j extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final com.adguard.android.management.filtering.b$j e;

    static {
        com.adguard.android.management.filtering.b$j item = new com.adguard.android.management.filtering.b$j();
        e = item;
    }

    public b$j() {
        super(1);
    }

    public final CharSequence a(String it) {
        kotlin.jvm.internal.p.f((Object) it, "it");
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("@@||");
        stringBuilder.append(it);
        stringBuilder.append("^$document");
        String text = stringBuilder.toString();
        return text;
    }

    public Object invoke(Object object) {
        String text = (String) object;
        CharSequence charSequence = this.a(text);
        return charSequence;
    }
}
