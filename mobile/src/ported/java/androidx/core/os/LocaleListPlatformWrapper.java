package androidx.core.os;

/** LocaleListPlatformWrapper.java */
final class LocaleListPlatformWrapper implements androidx.core.os.LocaleListInterface {
    private final android.os.LocaleList mLocaleList;

    public LocaleListPlatformWrapper(Object object) {
        android.os.LocaleList localeList = (android.os.LocaleList) object;
        this.mLocaleList = localeList;
    }

    public boolean equals(Object object) {
        android.os.LocaleList localeList = this.mLocaleList;
        androidx.core.os.LocaleListInterface localeListInterface = (androidx.core.os.LocaleListInterface) object;
        Object object2 = localeListInterface.getLocaleList();
        return localeList.equals(object2);
    }

    public java.util.Locale get(int value) {
        android.os.LocaleList localeList = this.mLocaleList;
        return localeList.get(value);
    }

    public java.util.Locale getFirstMatch(String[] array) {
        android.os.LocaleList localeList = this.mLocaleList;
        return localeList.getFirstMatch(array);
    }

    public Object getLocaleList() {
        android.os.LocaleList localeList = this.mLocaleList;
        return localeList;
    }

    public int hashCode() {
        android.os.LocaleList localeList = this.mLocaleList;
        return localeList.hashCode();
    }

    public int indexOf(java.util.Locale locale) {
        android.os.LocaleList localeList = this.mLocaleList;
        return localeList.indexOf(locale);
    }

    public boolean isEmpty() {
        android.os.LocaleList localeList = this.mLocaleList;
        return localeList.isEmpty();
    }

    public int size() {
        android.os.LocaleList localeList = this.mLocaleList;
        return localeList.size();
    }

    public String toLanguageTags() {
        android.os.LocaleList localeList = this.mLocaleList;
        return localeList.toLanguageTags();
    }

    public String toString() {
        android.os.LocaleList localeList = this.mLocaleList;
        return localeList.toString();
    }
}
