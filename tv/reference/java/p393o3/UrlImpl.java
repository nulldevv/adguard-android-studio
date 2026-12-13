package p393o3;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import com.fasterxml.jackson.core.JsonPointer;
import p197V7.Strings2;
import p197V7.StringsJVM;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: o3.d, reason: use source file name */
/* JADX INFO: compiled from: UrlImpl.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0013\b&\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\u0007\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000b\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u0002H&¢\u0006\u0004\b\u000b\u0010\bR\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\nR\u0014\u0010\u000f\u001a\u00020\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\nR\u0014\u0010\u0011\u001a\u00020\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\nR\u0016\u0010\u0014\u001a\u0004\u0018\u00010\u00018VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, m19802d2 = {"Lo3/d;", "Lo3/c;", "", "absoluteUrl", "<init>", "(Ljava/lang/String;)V", "path", "b", "(Ljava/lang/String;)Lo3/c;", "toString", "()Ljava/lang/String;", DateTokenConverter.CONVERTER_KEY, "a", "Ljava/lang/String;", "e", "absolutePath", "c", "fileName", "getParent", "()Lo3/c;", "parent", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public abstract class UrlImpl implements InterfaceC6792c {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final String absoluteUrl;

    public UrlImpl(String absoluteUrl) {
        Intrinsics.m19859f(absoluteUrl, "absoluteUrl");
        this.absoluteUrl = absoluteUrl;
    }

    @Override // p393o3.InterfaceC6792c
    /* JADX INFO: renamed from: a */
    public String mo22545a() {
        String strM7167Q0 = Strings2.m7167Q0(getAbsoluteUrl(), "://", null, 2, null);
        if (StringsJVM.m7134K(strM7167Q0, "/", false, 2, null)) {
            return strM7167Q0;
        }
        return "/" + strM7167Q0;
    }

    @Override // p393o3.InterfaceC6792c
    /* JADX INFO: renamed from: b */
    public InterfaceC6792c mo22546b(String path) {
        String strMo22545a;
        Intrinsics.m19859f(path, "path");
        String strM7199g1 = Strings2.m7199g1(path, JsonPointer.SEPARATOR);
        if (StringsJVM.m7141w(mo22545a(), "/", false, 2, null)) {
            strMo22545a = mo22545a();
        } else {
            strMo22545a = mo22545a() + "/";
        }
        return mo22548d(strMo22545a + strM7199g1);
    }

    @Override // p393o3.InterfaceC6792c
    /* JADX INFO: renamed from: c */
    public String mo22547c() {
        return Strings2.m7173T0(Strings2.m7195e1(mo22545a(), JsonPointer.SEPARATOR), JsonPointer.SEPARATOR, null, 2, null);
    }

    /* JADX INFO: renamed from: d */
    public abstract InterfaceC6792c mo22548d(String path);

    /* JADX INFO: renamed from: e, reason: from getter */
    public String getAbsoluteUrl() {
        return this.absoluteUrl;
    }

    @Override // p393o3.InterfaceC6792c
    public InterfaceC6792c getParent() {
        if (Intrinsics.m19854a(mo22545a(), "/") || mo22545a().length() == 0) {
            return null;
        }
        String strM7195e1 = Strings2.m7195e1(mo22545a(), JsonPointer.SEPARATOR);
        int iM7198g0 = Strings2.m7198g0(strM7195e1, JsonPointer.SEPARATOR, 0, false, 6, null);
        if (iM7198g0 == -1) {
            return null;
        }
        String strSubstring = strM7195e1.substring(0, iM7198g0);
        Intrinsics.m19858e(strSubstring, "substring(...)");
        return mo22548d(strSubstring);
    }

    public String toString() {
        return "[url='" + getAbsoluteUrl() + "']";
    }
}
