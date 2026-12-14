package com.adguard.android.management.filtering;

/** FilteringManagerImpl.kt */
public final class b$o extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final com.adguard.android.management.filtering.b$o e;

    static {
        com.adguard.android.management.filtering.b$o item = new com.adguard.android.management.filtering.b$o();
        e = item;
    }

    public b$o() {
        super(1);
    }

    public final CharSequence a(String it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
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
