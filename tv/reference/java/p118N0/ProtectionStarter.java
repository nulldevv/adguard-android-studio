package p118N0;

import android.content.Context;
import p494y4.C7577c;
import p522kotlin.Metadata;

/* JADX INFO: renamed from: N0.h, reason: use source file name */
/* JADX INFO: compiled from: ProtectionStarter.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J!\u0010\u0006\u001a\u00020\u00052\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002H&¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m19802d2 = {"LN0/h;", "", "Ly4/c;", "Landroid/content/Context;", "startContextHolder", "Lm6/E;", "b", "(Ly4/c;)V", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public interface ProtectionStarter {

    /* JADX INFO: renamed from: N0.h$a */
    /* JADX INFO: compiled from: ProtectionStarter.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public static final class a {
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: a */
        public static /* synthetic */ void m4492a(ProtectionStarter protectionStarter, C7577c c7577c, int i9, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: start");
            }
            if ((i9 & 1) != 0) {
                c7577c = null;
            }
            protectionStarter.mo4397b(c7577c);
        }
    }

    /* JADX INFO: renamed from: b */
    void mo4397b(C7577c<Context> startContextHolder);
}
