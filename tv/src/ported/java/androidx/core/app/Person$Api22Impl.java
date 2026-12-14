package androidx.core.app;

/** Person.java */
class Person$Api22Impl {
    private Person$Api22Impl() {}

    public static androidx.core.app.Person fromPersistableBundle(android.os.PersistableBundle persistableBundle) {
        androidx.core.app.Person$Builder builder = new androidx.core.app.Person$Builder();
        String text = ((android.os.BaseBundle) persistableBundle).getString("name");
        androidx.core.app.Person$Builder builder2 = builder.setName((CharSequence) text);
        String text2 = ((android.os.BaseBundle) persistableBundle).getString("uri");
        androidx.core.app.Person$Builder builder3 = builder2.setUri(text2);
        String text3 = ((android.os.BaseBundle) persistableBundle).getString("key");
        androidx.core.app.Person$Builder builder4 = builder3.setKey(text3);
        boolean flag = ((android.os.BaseBundle) persistableBundle).getBoolean("isBot");
        androidx.core.app.Person$Builder builder5 = builder4.setBot(flag);
        boolean flag2 = ((android.os.BaseBundle) persistableBundle).getBoolean("isImportant");
        androidx.core.app.Person$Builder builder6 = builder5.setImportant(flag2);
        return builder6.build();
    }

    public static android.os.PersistableBundle toPersistableBundle(androidx.core.app.Person person) {
        android.os.PersistableBundle persistableBundle = new android.os.PersistableBundle();
        CharSequence charSequence = person.mName;
        if (charSequence == null) {
            ((android.os.BaseBundle) persistableBundle).putString("name", (String) null);
            String text = person.mUri;
            ((android.os.BaseBundle) persistableBundle).putString("uri", text);
            String text2 = person.mKey;
            ((android.os.BaseBundle) persistableBundle).putString("key", text2);
            boolean flag = person.mIsBot;
            ((android.os.BaseBundle) persistableBundle).putBoolean("isBot", flag);
            boolean flag2 = person.mIsImportant;
            ((android.os.BaseBundle) persistableBundle).putBoolean("isImportant", flag2);
            return persistableBundle;
        }
        String text3 = charSequence.toString();
        ((android.os.BaseBundle) persistableBundle).putString("name", text3);
        String text4 = person.mUri;
        ((android.os.BaseBundle) persistableBundle).putString("uri", text4);
        String text5 = person.mKey;
        ((android.os.BaseBundle) persistableBundle).putString("key", text5);
        boolean flag3 = person.mIsBot;
        ((android.os.BaseBundle) persistableBundle).putBoolean("isBot", flag3);
        boolean flag4 = person.mIsImportant;
        ((android.os.BaseBundle) persistableBundle).putBoolean("isImportant", flag4);
        return persistableBundle;
    }
}
