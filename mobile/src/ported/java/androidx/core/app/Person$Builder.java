package androidx.core.app;

/** Person.java */
public class Person$Builder {
    androidx.core.graphics.drawable.IconCompat mIcon;
    boolean mIsBot;
    boolean mIsImportant;
    String mKey;
    CharSequence mName;
    String mUri;

    public Person$Builder() {}

    public Person$Builder(androidx.core.app.Person person) {
        CharSequence charSequence = person.mName;
        this.mName = charSequence;
        androidx.core.graphics.drawable.IconCompat iconCompat = person.mIcon;
        this.mIcon = iconCompat;
        String text = person.mUri;
        this.mUri = text;
        String text2 = person.mKey;
        this.mKey = text2;
        boolean flag = person.mIsBot;
        this.mIsBot = flag;
        boolean flag2 = person.mIsImportant;
        this.mIsImportant = flag2;
    }

    public androidx.core.app.Person build() {
        return new androidx.core.app.Person(this);
    }

    public androidx.core.app.Person$Builder setBot(boolean flag) {
        this.mIsBot = flag;
        return this;
    }

    public androidx.core.app.Person$Builder setIcon(androidx.core.graphics.drawable.IconCompat iconCompat) {
        this.mIcon = iconCompat;
        return this;
    }

    public androidx.core.app.Person$Builder setImportant(boolean flag) {
        this.mIsImportant = flag;
        return this;
    }

    public androidx.core.app.Person$Builder setKey(String text) {
        this.mKey = text;
        return this;
    }

    public androidx.core.app.Person$Builder setName(CharSequence charSequence) {
        this.mName = charSequence;
        return this;
    }

    public androidx.core.app.Person$Builder setUri(String text) {
        this.mUri = text;
        return this;
    }
}
