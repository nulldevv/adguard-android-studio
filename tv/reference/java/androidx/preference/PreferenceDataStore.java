package androidx.preference;

import androidx.annotation.Nullable;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public abstract class PreferenceDataStore {
    public void putBoolean(String str, boolean z9) {
        throw new UnsupportedOperationException("Not implemented on this data store");
    }

    public void putFloat(String str, float f9) {
        throw new UnsupportedOperationException("Not implemented on this data store");
    }

    public void putInt(String str, int i9) {
        throw new UnsupportedOperationException("Not implemented on this data store");
    }

    public void putLong(String str, long j9) {
        throw new UnsupportedOperationException("Not implemented on this data store");
    }

    public void putString(String str, @Nullable String str2) {
        throw new UnsupportedOperationException("Not implemented on this data store");
    }

    public void putStringSet(String str, @Nullable Set<String> set) {
        throw new UnsupportedOperationException("Not implemented on this data store");
    }

    public boolean getBoolean(String str, boolean z9) {
        return z9;
    }

    public float getFloat(String str, float f9) {
        return f9;
    }

    public int getInt(String str, int i9) {
        return i9;
    }

    public long getLong(String str, long j9) {
        return j9;
    }

    @Nullable
    public String getString(String str, @Nullable String str2) {
        return str2;
    }

    @Nullable
    public Set<String> getStringSet(String str, @Nullable Set<String> set) {
        return set;
    }
}
