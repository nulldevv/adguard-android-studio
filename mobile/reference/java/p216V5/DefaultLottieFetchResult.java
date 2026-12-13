package p216V5;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import p246Y5.Logger3;

/* JADX INFO: renamed from: V5.a, reason: use source file name */
/* JADX INFO: compiled from: DefaultLottieFetchResult.java */
/* JADX INFO: loaded from: classes2.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public class DefaultLottieFetchResult implements LottieFetchResult {

    /* JADX INFO: renamed from: e */
    @NonNull
    public final HttpURLConnection f11241e;

    public DefaultLottieFetchResult(@NonNull HttpURLConnection httpURLConnection) {
        this.f11241e = httpURLConnection;
    }

    @Override // p216V5.LottieFetchResult
    @Nullable
    /* JADX INFO: renamed from: c0 */
    public String mo12685c0() {
        try {
            if (mo12689w0()) {
                return null;
            }
            return "Unable to fetch " + this.f11241e.getURL() + ". Failed with " + this.f11241e.getResponseCode() + "\n" + m12686f(this.f11241e);
        } catch (IOException e10) {
            Logger3.m13825d("get error failed ", e10);
            return e10.getMessage();
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f11241e.disconnect();
    }

    /* JADX INFO: renamed from: f */
    public final String m12686f(HttpURLConnection httpURLConnection) {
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

    @Override // p216V5.LottieFetchResult
    @NonNull
    /* JADX INFO: renamed from: g0 */
    public InputStream mo12687g0() {
        return this.f11241e.getInputStream();
    }

    @Override // p216V5.LottieFetchResult
    @Nullable
    /* JADX INFO: renamed from: j */
    public String mo12688j() {
        return this.f11241e.getContentType();
    }

    @Override // p216V5.LottieFetchResult
    /* JADX INFO: renamed from: w0 */
    public boolean mo12689w0() {
        try {
            return this.f11241e.getResponseCode() / 100 == 2;
        } catch (IOException unused) {
            return false;
        }
    }
}
