package p397l4;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import com.fasterxml.jackson.core.JsonPointer;
import p139N8.Strings2;
import p139N8.StringsJVM;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: l4.f, reason: use source file name */
/* JADX INFO: compiled from: UrlImpl.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0013\b&\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\u0007\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000b\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u0002H&¢\u0006\u0004\b\u000b\u0010\bR\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\nR\u0014\u0010\u000f\u001a\u00020\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\nR\u0014\u0010\u0011\u001a\u00020\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\nR\u0016\u0010\u0014\u001a\u0004\u0018\u00010\u00018VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, m34209d2 = {"Ll4/f;", "Ll4/e;", "", "absoluteUrl", "<init>", "(Ljava/lang/String;)V", "path", "b", "(Ljava/lang/String;)Ll4/e;", "toString", "()Ljava/lang/String;", DateTokenConverter.CONVERTER_KEY, "a", "Ljava/lang/String;", "e", "absolutePath", "c", "fileName", "getParent", "()Ll4/e;", "parent", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public abstract class UrlImpl implements InterfaceC9496e {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final String absoluteUrl;

    public UrlImpl(String absoluteUrl) {
        Intrinsics3.m34267g(absoluteUrl, "absoluteUrl");
        this.absoluteUrl = absoluteUrl;
    }

    @Override // p397l4.InterfaceC9496e
    /* JADX INFO: renamed from: a */
    public String mo34366a() {
        String strM9021Q0 = Strings2.m9021Q0(getAbsoluteUrl(), "://", null, 2, null);
        if (StringsJVM.m8988K(strM9021Q0, "/", false, 2, null)) {
            return strM9021Q0;
        }
        return "/" + strM9021Q0;
    }

    @Override // p397l4.InterfaceC9496e
    /* JADX INFO: renamed from: b */
    public InterfaceC9496e mo34367b(String path) {
        String strMo34366a;
        Intrinsics3.m34267g(path, "path");
        String strM9053g1 = Strings2.m9053g1(path, JsonPointer.SEPARATOR);
        if (StringsJVM.m8995w(mo34366a(), "/", false, 2, null)) {
            strMo34366a = mo34366a();
        } else {
            strMo34366a = mo34366a() + "/";
        }
        return mo34369d(strMo34366a + strM9053g1);
    }

    @Override // p397l4.InterfaceC9496e
    /* JADX INFO: renamed from: c */
    public String mo34368c() {
        return Strings2.m9027T0(Strings2.m9049e1(mo34366a(), JsonPointer.SEPARATOR), JsonPointer.SEPARATOR, null, 2, null);
    }

    /* JADX INFO: renamed from: d */
    public abstract InterfaceC9496e mo34369d(String path);

    /* JADX INFO: renamed from: e, reason: from getter */
    public String getAbsoluteUrl() {
        return this.absoluteUrl;
    }

    @Override // p397l4.InterfaceC9496e
    public InterfaceC9496e getParent() {
        if (Intrinsics3.m34262b(mo34366a(), "/") || mo34366a().length() == 0) {
            return null;
        }
        String strM9049e1 = Strings2.m9049e1(mo34366a(), JsonPointer.SEPARATOR);
        int iM9052g0 = Strings2.m9052g0(strM9049e1, JsonPointer.SEPARATOR, 0, false, 6, null);
        if (iM9052g0 == -1) {
            return null;
        }
        String strSubstring = strM9049e1.substring(0, iM9052g0);
        Intrinsics3.m34266f(strSubstring, "substring(...)");
        return mo34369d(strSubstring);
    }

    public String toString() {
        return "[url='" + getAbsoluteUrl() + "']";
    }
}
