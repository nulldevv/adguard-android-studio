package androidx.core.os;

/** LocaleListInterface.java */
interface LocaleListInterface {
    java.util.Locale get(int value);

    java.util.Locale getFirstMatch(String[] array);

    Object getLocaleList();

    int indexOf(java.util.Locale locale);

    boolean isEmpty();

    int size();

    String toLanguageTags();
}
