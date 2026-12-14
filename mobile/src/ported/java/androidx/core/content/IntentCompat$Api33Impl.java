package androidx.core.content;

/** IntentCompat.java */
class IntentCompat$Api33Impl {
    private IntentCompat$Api33Impl() {}

    public static Object[] getParcelableArrayExtra(android.content.Intent intent, String text, Class type) {
        return intent.getParcelableArrayExtra(text, type);
    }

    public static java.util.ArrayList getParcelableArrayListExtra(android.content.Intent intent, String text, Class type) {
        return intent.getParcelableArrayListExtra(text, type);
    }

    public static Object getParcelableExtra(android.content.Intent intent, String text, Class type) {
        return intent.getParcelableExtra(text, type);
    }

    public static java.io.Serializable getSerializableExtra(android.content.Intent intent, String text, Class type) {
        return intent.getSerializableExtra(text, type);
    }
}
