package p453u3;

import ch.qos.logback.classic.pattern.CallerDataConverter;
import ch.qos.logback.core.CoreConstants;
import com.fasterxml.jackson.core.JsonPointer;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import p197V7.Strings2;
import p197V7.StringsJVM;
import p509F2.Logger2;
import p509F2.LoggerFactory;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: u3.i, reason: use source file name */
/* JADX INFO: compiled from: ZippableValidator.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\f\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\r"}, m19802d2 = {"Lu3/i;", "", "<init>", "()V", "", "path", "", "a", "(Ljava/lang/String;)Z", "LF2/n;", "b", "LF2/n;", "log", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class ZippableValidator {

    /* JADX INFO: renamed from: a */
    public static final ZippableValidator f20961a = new ZippableValidator();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final Logger2 log = LoggerFactory.f1319a.m1582b(Reflection.m19809b(ZippableValidator.class));

    /* JADX INFO: renamed from: a */
    public final boolean m25121a(String path) {
        String str;
        boolean z9 = false;
        Intrinsics.m19859f(path, "path");
        if (path.length() == 0) {
            return true;
        }
        if (StringsJVM.m7143y(path)) {
            return false;
        }
        if (Strings2.m7154J0(path, JsonPointer.SEPARATOR, false, 2, null) || Strings2.m7154J0(path, CoreConstants.ESCAPE_CHAR, false, 2, null)) {
            log.warn("Skipping absolute path: " + path);
            return false;
        }
        if (Strings2.m7162O(path, CoreConstants.ESCAPE_CHAR, false, 2, null)) {
            log.warn("Skipping path with backslashes: " + path);
            return false;
        }
        for (int i9 = 0; i9 < path.length(); i9++) {
            char cCharAt = path.charAt(i9);
            if (Intrinsics.m19861h(cCharAt, 32) < 0 && cCharAt != '\t') {
                log.warn("Skipping path with control characters: " + path);
                return false;
            }
        }
        if (Strings2.m7164P(path, "../", false, 2, null) || Strings2.m7164P(path, "..\\", false, 2, null) || StringsJVM.m7141w(path, "/..", false, 2, null) || Intrinsics.m19854a(path, CallerDataConverter.DEFAULT_RANGE_DELIMITER)) {
            log.warn("Skipping path with path traversal attempts: " + path);
            return false;
        }
        List listM7147C0 = Strings2.m7147C0(path, new char[]{JsonPointer.SEPARATOR}, false, 0, 6, null);
        if (!(listM7147C0 instanceof Collection) || !listM7147C0.isEmpty()) {
            Iterator it = listM7147C0.iterator();
            do {
                if (!it.hasNext()) {
                    z9 = true;
                    break;
                }
                str = (String) it.next();
                if (StringsJVM.m7139u(str).length > 255) {
                    break;
                }
            } while (!Intrinsics.m19854a(str, CallerDataConverter.DEFAULT_RANGE_DELIMITER));
        } else {
            z9 = true;
            break;
        }
        if (!z9) {
            log.warn("Skipping path with unsafe components: " + path);
        }
        return z9;
    }
}
