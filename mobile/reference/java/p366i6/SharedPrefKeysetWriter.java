package p366i6;

import android.content.Context;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import java.io.IOException;
import p282b6.KeysetWriter;
import p432o6.EncryptedKeyset;
import p432o6.Keyset;
import p454q6.Hex;

/* JADX INFO: renamed from: i6.d, reason: use source file name */
/* JADX INFO: compiled from: SharedPrefKeysetWriter.java */
/* JADX INFO: loaded from: classes3.dex */
public final class SharedPrefKeysetWriter implements KeysetWriter {

    /* JADX INFO: renamed from: a */
    public final SharedPreferences.Editor f33743a;

    /* JADX INFO: renamed from: b */
    public final String f33744b;

    public SharedPrefKeysetWriter(Context context, String str, String str2) {
        if (str == null) {
            throw new IllegalArgumentException("keysetName cannot be null");
        }
        this.f33744b = str;
        Context applicationContext = context.getApplicationContext();
        if (str2 == null) {
            this.f33743a = PreferenceManager.getDefaultSharedPreferences(applicationContext).edit();
        } else {
            this.f33743a = applicationContext.getSharedPreferences(str2, 0).edit();
        }
    }

    @Override // p282b6.KeysetWriter
    /* JADX INFO: renamed from: a */
    public void mo15623a(EncryptedKeyset encryptedKeyset) throws IOException {
        if (!this.f33743a.putString(this.f33744b, Hex.m37558b(encryptedKeyset.mo25064h())).commit()) {
            throw new IOException("Failed to write to SharedPreferences");
        }
    }

    @Override // p282b6.KeysetWriter
    /* JADX INFO: renamed from: b */
    public void mo15624b(Keyset keyset) throws IOException {
        if (!this.f33743a.putString(this.f33744b, Hex.m37558b(keyset.mo25064h())).commit()) {
            throw new IOException("Failed to write to SharedPreferences");
        }
    }
}
