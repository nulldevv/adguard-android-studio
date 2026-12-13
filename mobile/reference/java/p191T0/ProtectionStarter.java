package p191T0;

import android.content.Context;
import p026C5.C0280c;
import p568kotlin.Metadata;

/* JADX INFO: renamed from: T0.h, reason: use source file name */
/* JADX INFO: compiled from: ProtectionStarter.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J!\u0010\u0006\u001a\u00020\u00052\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002H&¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m34209d2 = {"LT0/h;", "", "LC5/c;", "Landroid/content/Context;", "startContextHolder", "Le7/E;", "a", "(LC5/c;)V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public interface ProtectionStarter {

    /* JADX INFO: renamed from: T0.h$a */
    /* JADX INFO: compiled from: ProtectionStarter.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class a {
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: a */
        public static /* synthetic */ void m11396a(ProtectionStarter protectionStarter, C0280c c0280c, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: start");
            }
            if ((i10 & 1) != 0) {
                c0280c = null;
            }
            protectionStarter.mo11299a(c0280c);
        }
    }

    /* JADX INFO: renamed from: a */
    void mo11299a(C0280c<Context> startContextHolder);
}
