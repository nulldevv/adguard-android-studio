package p463r4;

import ch.qos.logback.classic.pattern.CallerDataConverter;
import ch.qos.logback.core.CoreConstants;
import com.fasterxml.jackson.core.JsonPointer;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Logger2;
import kotlin.LoggerFactory;
import p139N8.Strings2;
import p139N8.StringsJVM;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: r4.l, reason: use source file name */
/* JADX INFO: compiled from: ZippableValidator.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\f\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\r"}, m34209d2 = {"Lr4/l;", "", "<init>", "()V", "", "path", "", "a", "(Ljava/lang/String;)Z", "LC3/n;", "b", "LC3/n;", "log", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class ZippableValidator {

    /* JADX INFO: renamed from: a */
    public static final ZippableValidator f39572a = new ZippableValidator();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final Logger2 log = LoggerFactory.f756a.m1215b(Reflection.m34216b(ZippableValidator.class));

    /* JADX INFO: renamed from: a */
    public final boolean m37763a(String path) {
        String str;
        boolean z9 = false;
        Intrinsics3.m34267g(path, "path");
        if (path.length() == 0) {
            return true;
        }
        if (StringsJVM.m8997y(path)) {
            return false;
        }
        if (Strings2.m9008J0(path, JsonPointer.SEPARATOR, false, 2, null) || Strings2.m9008J0(path, CoreConstants.ESCAPE_CHAR, false, 2, null)) {
            log.warn("Skipping absolute path: " + path);
            return false;
        }
        if (Strings2.m9016O(path, CoreConstants.ESCAPE_CHAR, false, 2, null)) {
            log.warn("Skipping path with backslashes: " + path);
            return false;
        }
        for (int i10 = 0; i10 < path.length(); i10++) {
            char cCharAt = path.charAt(i10);
            if (Intrinsics3.m34269i(cCharAt, 32) < 0 && cCharAt != '\t') {
                log.warn("Skipping path with control characters: " + path);
                return false;
            }
        }
        if (Strings2.m9018P(path, "../", false, 2, null) || Strings2.m9018P(path, "..\\", false, 2, null) || StringsJVM.m8995w(path, "/..", false, 2, null) || Intrinsics3.m34262b(path, CallerDataConverter.DEFAULT_RANGE_DELIMITER)) {
            log.warn("Skipping path with path traversal attempts: " + path);
            return false;
        }
        List listM9001C0 = Strings2.m9001C0(path, new char[]{JsonPointer.SEPARATOR}, false, 0, 6, null);
        if (!(listM9001C0 instanceof Collection) || !listM9001C0.isEmpty()) {
            Iterator it = listM9001C0.iterator();
            do {
                if (!it.hasNext()) {
                    z9 = true;
                    break;
                }
                str = (String) it.next();
                if (StringsJVM.m8993u(str).length > 255) {
                    break;
                }
            } while (!Intrinsics3.m34262b(str, CallerDataConverter.DEFAULT_RANGE_DELIMITER));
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
