package androidx.preference;

/** PreferenceDataStore.java */
public abstract class PreferenceDataStore {
    public PreferenceDataStore() {}

    public boolean getBoolean(String text, boolean flag) {
        return flag;
    }

    public float getFloat(String text, float value) {
        return value;
    }

    public int getInt(String text, int value) {
        return value;
    }

    public long getLong(String text, long value) {
        return value;
    }

    public String getString(String text, String text2) {
        return text2;
    }

    public java.util.Set getStringSet(String text, java.util.Set set) {
        return set;
    }

    public void putBoolean(String text, boolean flag) {
        UnsupportedOperationException unsupportedOperationException = new UnsupportedOperationException("Not implemented on this data store");
        throw unsupportedOperationException;
    }

    public void putFloat(String text, float value) {
        UnsupportedOperationException unsupportedOperationException = new UnsupportedOperationException("Not implemented on this data store");
        throw unsupportedOperationException;
    }

    public void putInt(String text, int value) {
        UnsupportedOperationException unsupportedOperationException = new UnsupportedOperationException("Not implemented on this data store");
        throw unsupportedOperationException;
    }

    public void putLong(String text, long value) {
        UnsupportedOperationException unsupportedOperationException = new UnsupportedOperationException("Not implemented on this data store");
        throw unsupportedOperationException;
    }

    public void putString(String text, String text2) {
        UnsupportedOperationException unsupportedOperationException = new UnsupportedOperationException("Not implemented on this data store");
        throw unsupportedOperationException;
    }

    public void putStringSet(String text, java.util.Set set) {
        UnsupportedOperationException unsupportedOperationException = new UnsupportedOperationException("Not implemented on this data store");
        throw unsupportedOperationException;
    }
}
