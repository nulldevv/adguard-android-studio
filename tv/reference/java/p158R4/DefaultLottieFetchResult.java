package p158R4;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import p185U4.Logger3;

/* JADX INFO: renamed from: R4.a, reason: use source file name */
/* JADX INFO: compiled from: DefaultLottieFetchResult.java */
/* JADX INFO: loaded from: classes2.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public class DefaultLottieFetchResult implements LottieFetchResult {

    /* JADX INFO: renamed from: e */
    @NonNull
    public final HttpURLConnection f5060e;

    public DefaultLottieFetchResult(@NonNull HttpURLConnection httpURLConnection) {
        this.f5060e = httpURLConnection;
    }

    @Override // p158R4.LottieFetchResult
    @Nullable
    /* JADX INFO: renamed from: a0 */
    public String mo5728a0() {
        return this.f5060e.getContentType();
    }

    @Override // p158R4.LottieFetchResult
    @Nullable
    /* JADX INFO: renamed from: c0 */
    public String mo5729c0() {
        try {
            if (mo5732u0()) {
                return null;
            }
            return "Unable to fetch " + this.f5060e.getURL() + ". Failed with " + this.f5060e.getResponseCode() + "\n" + m5730f(this.f5060e);
        } catch (IOException e9) {
            Logger3.m6534d("get error failed ", e9);
            return e9.getMessage();
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f5060e.disconnect();
    }

    /* JADX INFO: renamed from: f */
    public final String m5730f(HttpURLConnection httpURLConnection) {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(httpURLConnection.getErrorStream()));
        StringBuilder sb = new StringBuilder();
        while (true) {
            try {
                String line = bufferedReader.readLine();
                if (line != null) {
                    sb.append(line);
                    sb.append('\n');
                } else {
                    try {
                        break;
                    } catch (Exception unused) {
                    }
                }
            } catch (Throwable th) {
                try {
                    bufferedReader.close();
                } catch (Exception unused2) {
                }
                throw th;
            }
        }
        bufferedReader.close();
        return sb.toString();
    }

    @Override // p158R4.LottieFetchResult
    @NonNull
    /* JADX INFO: renamed from: h0 */
    public InputStream mo5731h0() {
        return this.f5060e.getInputStream();
    }

    @Override // p158R4.LottieFetchResult
    /* JADX INFO: renamed from: u0 */
    public boolean mo5732u0() {
        try {
            return this.f5060e.getResponseCode() / 100 == 2;
        } catch (IOException unused) {
            return false;
        }
    }
}
