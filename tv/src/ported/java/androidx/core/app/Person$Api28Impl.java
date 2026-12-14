package androidx.core.app;

/** Person.java */
class Person$Api28Impl {
    private Person$Api28Impl() {}

    public static androidx.core.app.Person fromAndroidPerson(android.app.Person person) {
        androidx.core.app.Person$Builder builder = new androidx.core.app.Person$Builder();
        CharSequence charSequence = person.getName();
        androidx.core.app.Person$Builder builder2 = builder.setName(charSequence);
        android.graphics.drawable.Icon icon = person.getIcon();
        if (icon == null) {
            androidx.core.app.Person$Builder builder3 = builder2.setIcon((androidx.core.graphics.drawable.IconCompat) null);
            String text = person.getUri();
            androidx.core.app.Person$Builder builder4 = builder3.setUri(text);
            String text2 = person.getKey();
            androidx.core.app.Person$Builder builder5 = builder4.setKey(text2);
            boolean flag = person.isBot();
            androidx.core.app.Person$Builder builder6 = builder5.setBot(flag);
            boolean flag2 = person.isImportant();
            androidx.core.app.Person$Builder builder7 = builder6.setImportant(flag2);
            return builder7.build();
        }
        android.graphics.drawable.Icon icon2 = person.getIcon();
        androidx.core.graphics.drawable.IconCompat iconCompat = androidx.core.graphics.drawable.IconCompat.createFromIcon(icon2);
        androidx.core.app.Person$Builder builder8 = builder2.setIcon(iconCompat);
        String text3 = person.getUri();
        androidx.core.app.Person$Builder builder9 = builder8.setUri(text3);
        String text4 = person.getKey();
        androidx.core.app.Person$Builder builder10 = builder9.setKey(text4);
        boolean flag3 = person.isBot();
        androidx.core.app.Person$Builder builder11 = builder10.setBot(flag3);
        boolean flag4 = person.isImportant();
        androidx.core.app.Person$Builder builder12 = builder11.setImportant(flag4);
        return builder12.build();
    }

    public static android.app.Person toAndroidPerson(androidx.core.app.Person person) {
        android.app.Person.Builder builder = new android.app.Person.Builder();
        CharSequence charSequence = person.getName();
        android.app.Person.Builder builder2 = builder.setName(charSequence);
        androidx.core.graphics.drawable.IconCompat iconCompat = person.getIcon();
        if (iconCompat == null) {
            android.app.Person.Builder builder3 = builder2.setIcon((android.graphics.drawable.Icon) null);
            String text = person.getUri();
            android.app.Person.Builder builder4 = builder3.setUri(text);
            String text2 = person.getKey();
            android.app.Person.Builder builder5 = builder4.setKey(text2);
            boolean flag = person.isBot();
            android.app.Person.Builder builder6 = builder5.setBot(flag);
            boolean flag2 = person.isImportant();
            android.app.Person.Builder builder7 = builder6.setImportant(flag2);
            return builder7.build();
        }
        androidx.core.graphics.drawable.IconCompat iconCompat2 = person.getIcon();
        android.graphics.drawable.Icon icon = iconCompat2.toIcon();
        android.app.Person.Builder builder8 = builder2.setIcon(icon);
        String text3 = person.getUri();
        android.app.Person.Builder builder9 = builder8.setUri(text3);
        String text4 = person.getKey();
        android.app.Person.Builder builder10 = builder9.setKey(text4);
        boolean flag3 = person.isBot();
        android.app.Person.Builder builder11 = builder10.setBot(flag3);
        boolean flag4 = person.isImportant();
        android.app.Person.Builder builder12 = builder11.setImportant(flag4);
        return builder12.build();
    }
}
