package p110L;

import ch.qos.logback.core.joran.action.Action;
import com.fasterxml.jackson.core.JsonPointer;
import p139N8.Strings2;
import p139N8.StringsJVM;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: L.p, reason: use source file name */
/* JADX INFO: compiled from: LegacyImpExStoragePaths.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\u0007\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\t\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\bJ)\u0010\u000b\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m34209d2 = {"LL/p;", "", "<init>", "()V", "", "storedPath", Action.NAME_ATTRIBUTE, "a", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "c", "extension", "b", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class LegacyImpExStoragePaths {

    /* JADX INFO: renamed from: a */
    public static final LegacyImpExStoragePaths f6215a = new LegacyImpExStoragePaths();

    /* JADX INFO: renamed from: a */
    public final String m7328a(String storedPath, String name) {
        Intrinsics3.m34267g(name, "name");
        return m7329b(storedPath, name, "meta");
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0020  */
    /* JADX WARN: Instruction removed from duplicated block: B:12:0x0020, please report this as an issue */
    /* JADX INFO: renamed from: b */
    public final String m7329b(String storedPath, String name, String extension) {
        String strM9053g1;
        if (storedPath == null) {
            strM9053g1 = "userscripts/" + name + "." + extension;
        } else {
            if (!(!StringsJVM.m8997y(storedPath))) {
                storedPath = null;
            }
            if (storedPath == null || (strM9053g1 = Strings2.m9053g1(storedPath, JsonPointer.SEPARATOR)) == null) {
                strM9053g1 = "userscripts/" + name + "." + extension;
            }
        }
        if (StringsJVM.m8988K(strM9053g1, "files/", false, 2, null)) {
            return "/" + strM9053g1;
        }
        if (StringsJVM.m8988K(strM9053g1, "userscripts/", false, 2, null)) {
            return "/files/" + strM9053g1;
        }
        return "/files/userscripts/" + strM9053g1;
    }

    /* JADX INFO: renamed from: c */
    public final String m7330c(String storedPath, String name) {
        Intrinsics3.m34267g(name, "name");
        return m7329b(storedPath, name, "source");
    }
}
