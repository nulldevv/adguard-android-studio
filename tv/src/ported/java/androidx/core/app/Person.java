package androidx.core.app;

/** Person.java */
public class Person {
    private static final String ICON_KEY = "icon";
    private static final String IS_BOT_KEY = "isBot";
    private static final String IS_IMPORTANT_KEY = "isImportant";
    private static final String KEY_KEY = "key";
    private static final String NAME_KEY = "name";
    private static final String URI_KEY = "uri";
    androidx.core.graphics.drawable.IconCompat mIcon;
    boolean mIsBot;
    boolean mIsImportant;
    String mKey;
    CharSequence mName;
    String mUri;

    public Person(androidx.core.app.Person$Builder builder) {
        CharSequence charSequence = builder.mName;
        this.mName = charSequence;
        androidx.core.graphics.drawable.IconCompat iconCompat = builder.mIcon;
        this.mIcon = iconCompat;
        String text = builder.mUri;
        this.mUri = text;
        String text2 = builder.mKey;
        this.mKey = text2;
        boolean flag = builder.mIsBot;
        this.mIsBot = flag;
        boolean flag2 = builder.mIsImportant;
        this.mIsImportant = flag2;
    }

    public static androidx.core.app.Person fromAndroidPerson(android.app.Person person) {
        return androidx.core.app.Person$Api28Impl.fromAndroidPerson(person);
    }

    public static androidx.core.app.Person fromBundle(android.os.Bundle bundle) {
        android.os.Bundle bundle2 = bundle.getBundle("icon");
        androidx.core.app.Person$Builder builder = new androidx.core.app.Person$Builder();
        CharSequence charSequence = bundle.getCharSequence("name");
        androidx.core.app.Person$Builder builder2 = builder.setName(charSequence);
        if (bundle2 == null) {
            androidx.core.app.Person$Builder builder3 = builder2.setIcon((androidx.core.graphics.drawable.IconCompat) null);
            String text = ((android.os.BaseBundle) bundle).getString("uri");
            androidx.core.app.Person$Builder builder4 = builder3.setUri(text);
            String text2 = ((android.os.BaseBundle) bundle).getString("key");
            androidx.core.app.Person$Builder builder5 = builder4.setKey(text2);
            boolean flag = ((android.os.BaseBundle) bundle).getBoolean("isBot");
            androidx.core.app.Person$Builder builder6 = builder5.setBot(flag);
            boolean flag2 = ((android.os.BaseBundle) bundle).getBoolean("isImportant");
            androidx.core.app.Person$Builder builder7 = builder6.setImportant(flag2);
            return builder7.build();
        }
        androidx.core.graphics.drawable.IconCompat iconCompat = androidx.core.graphics.drawable.IconCompat.createFromBundle(bundle2);
        androidx.core.app.Person$Builder builder8 = builder2.setIcon(iconCompat);
        String text3 = ((android.os.BaseBundle) bundle).getString("uri");
        androidx.core.app.Person$Builder builder9 = builder8.setUri(text3);
        String text4 = ((android.os.BaseBundle) bundle).getString("key");
        androidx.core.app.Person$Builder builder10 = builder9.setKey(text4);
        boolean flag3 = ((android.os.BaseBundle) bundle).getBoolean("isBot");
        androidx.core.app.Person$Builder builder11 = builder10.setBot(flag3);
        boolean flag4 = ((android.os.BaseBundle) bundle).getBoolean("isImportant");
        androidx.core.app.Person$Builder builder12 = builder11.setImportant(flag4);
        return builder12.build();
    }

    public static androidx.core.app.Person fromPersistableBundle(android.os.PersistableBundle persistableBundle) {
        return androidx.core.app.Person$Api22Impl.fromPersistableBundle(persistableBundle);
    }

    public boolean equals(Object object) {
        if (object != null) {
            boolean flag = object instanceof androidx.core.app.Person;
            if (flag) {
                androidx.core.app.Person person = (androidx.core.app.Person) object;
                String text = this.getKey();
                String text2 = person.getKey();
                if (text != null) {
                    return java.util.Objects.equals((Object) text, (Object) text2);
                }
                if (text2 == null) {
                    CharSequence charSequence = this.getName();
                    String text3 = java.util.Objects.toString((Object) charSequence);
                    CharSequence charSequence2 = person.getName();
                    String text4 = java.util.Objects.toString((Object) charSequence2);
                    boolean flag2 = java.util.Objects.equals((Object) text3, (Object) text4);
                    if (!flag2) {
                        return false;
                    }
                    String text5 = this.getUri();
                    String text6 = person.getUri();
                    boolean flag3 = java.util.Objects.equals((Object) text5, (Object) text6);
                    if (!flag3) {
                        return false;
                    }
                    boolean flag4 = this.isBot();
                    Boolean item = Boolean.valueOf(flag4);
                    boolean flag5 = person.isBot();
                    Boolean item2 = Boolean.valueOf(flag5);
                    boolean flag6 = item.equals((Object) item2);
                    if (!flag6) {
                        return false;
                    }
                    boolean flag7 = this.isImportant();
                    Boolean item3 = Boolean.valueOf(flag7);
                    boolean flag8 = person.isImportant();
                    Boolean item4 = Boolean.valueOf(flag8);
                    boolean flag9 = item3.equals((Object) item4);
                    if (!flag9) {
                        return false;
                    }
                    return true;
                }
                return java.util.Objects.equals((Object) text, (Object) text2);
            }
            return false;
        }
        return false;
    }

    public androidx.core.graphics.drawable.IconCompat getIcon() {
        return this.mIcon;
    }

    public String getKey() {
        return this.mKey;
    }

    public CharSequence getName() {
        return this.mName;
    }

    public String getUri() {
        return this.mUri;
    }

    public int hashCode() {
        String text = this.getKey();
        if (text == null) {
            CharSequence charSequence = this.getName();
            String text2 = this.getUri();
            boolean flag = this.isBot();
            Boolean item = Boolean.valueOf(flag);
            boolean flag2 = this.isImportant();
            Boolean item2 = Boolean.valueOf(flag2);
            Object[] array = new Object[] {charSequence, text2, item, item2};
            return java.util.Objects.hash(array);
        }
        return text.hashCode();
    }

    public boolean isBot() {
        return this.mIsBot;
    }

    public boolean isImportant() {
        return this.mIsImportant;
    }

    public String resolveToLegacyUri() {
        String text = this.mUri;
        if (text == null) {
            CharSequence charSequence = this.mName;
            if (charSequence == null) {
                return "";
            }
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("name:");
            CharSequence charSequence2 = this.mName;
            stringBuilder.append((Object) charSequence2);
            return stringBuilder.toString();
        }
        return text;
    }

    public android.app.Person toAndroidPerson() {
        return androidx.core.app.Person$Api28Impl.toAndroidPerson(this);
    }

    public androidx.core.app.Person$Builder toBuilder() {
        return new androidx.core.app.Person$Builder(this);
    }

    public android.os.Bundle toBundle() {
        android.os.Bundle bundle = new android.os.Bundle();
        CharSequence charSequence = this.mName;
        bundle.putCharSequence("name", charSequence);
        androidx.core.graphics.drawable.IconCompat iconCompat = this.mIcon;
        if (iconCompat == null) {
            bundle.putBundle("icon", (android.os.Bundle) null);
            String text = this.mUri;
            ((android.os.BaseBundle) bundle).putString("uri", text);
            String text2 = this.mKey;
            ((android.os.BaseBundle) bundle).putString("key", text2);
            boolean flag = this.mIsBot;
            ((android.os.BaseBundle) bundle).putBoolean("isBot", flag);
            boolean flag2 = this.mIsImportant;
            ((android.os.BaseBundle) bundle).putBoolean("isImportant", flag2);
            return bundle;
        }
        android.os.Bundle bundle2 = iconCompat.toBundle();
        bundle.putBundle("icon", bundle2);
        String text3 = this.mUri;
        ((android.os.BaseBundle) bundle).putString("uri", text3);
        String text4 = this.mKey;
        ((android.os.BaseBundle) bundle).putString("key", text4);
        boolean flag3 = this.mIsBot;
        ((android.os.BaseBundle) bundle).putBoolean("isBot", flag3);
        boolean flag4 = this.mIsImportant;
        ((android.os.BaseBundle) bundle).putBoolean("isImportant", flag4);
        return bundle;
    }

    public android.os.PersistableBundle toPersistableBundle() {
        return androidx.core.app.Person$Api22Impl.toPersistableBundle(this);
    }
}
