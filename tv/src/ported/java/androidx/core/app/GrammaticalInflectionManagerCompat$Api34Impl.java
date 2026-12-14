package androidx.core.app;

/** GrammaticalInflectionManagerCompat.java */
class GrammaticalInflectionManagerCompat$Api34Impl {
    private GrammaticalInflectionManagerCompat$Api34Impl() {}

    public static int getApplicationGrammaticalGender(android.content.Context context) {
        android.app.GrammaticalInflectionManager grammaticalInflectionManager = androidx.core.app.GrammaticalInflectionManagerCompat$Api34Impl.getGrammaticalInflectionManager(context);
        return grammaticalInflectionManager.getApplicationGrammaticalGender();
    }

    private static android.app.GrammaticalInflectionManager getGrammaticalInflectionManager(android.content.Context context) {
        Class type = android.app.GrammaticalInflectionManager.class;
        Object object = context.getSystemService(type);
        return (android.app.GrammaticalInflectionManager) object;
    }

    public static void setRequestedApplicationGrammaticalGender(android.content.Context context, int value) {
        android.app.GrammaticalInflectionManager grammaticalInflectionManager = androidx.core.app.GrammaticalInflectionManagerCompat$Api34Impl.getGrammaticalInflectionManager(context);
        grammaticalInflectionManager.setRequestedApplicationGrammaticalGender(value);
    }
}
