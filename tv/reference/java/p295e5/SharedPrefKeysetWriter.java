package p295e5;

import android.content.Context;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import java.io.IOException;
import p212X4.KeysetWriter;
import p355k5.EncryptedKeyset;
import p355k5.Keyset;
import p375m5.Hex;

/* JADX INFO: renamed from: e5.d, reason: use source file name */
/* JADX INFO: compiled from: SharedPrefKeysetWriter.java */
/* JADX INFO: loaded from: classes2.dex */
public final class SharedPrefKeysetWriter implements KeysetWriter {

    /* JADX INFO: renamed from: a */
    public final SharedPreferences.Editor f12912a;

    /* JADX INFO: renamed from: b */
    public final String f12913b;

    public SharedPrefKeysetWriter(Context context, String str, String str2) {
        if (str == null) {
            throw new IllegalArgumentException("keysetName cannot be null");
        }
        this.f12913b = str;
        Context applicationContext = context.getApplicationContext();
        if (str2 == null) {
            this.f12912a = PreferenceManager.getDefaultSharedPreferences(applicationContext).edit();
        } else {
            this.f12912a = applicationContext.getSharedPreferences(str2, 0).edit();
        }
    }

    @Override // p212X4.KeysetWriter
    /* JADX INFO: renamed from: a */
    public void mo7615a(Keyset keyset) throws IOException {
        if (!this.f12912a.putString(this.f12913b, Hex.m21553b(keyset.mo13085h())).commit()) {
            throw new IOException("Failed to write to SharedPreferences");
        }
    }

    @Override // p212X4.KeysetWriter
    /* JADX INFO: renamed from: b */
    public void mo7616b(EncryptedKeyset encryptedKeyset) throws IOException {
        if (!this.f12912a.putString(this.f12913b, Hex.m21553b(encryptedKeyset.mo13085h())).commit()) {
            throw new IOException("Failed to write to SharedPreferences");
        }
    }
}
