package p047E6;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: E6.m */
/* JADX INFO: compiled from: -Platform.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u00002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001f\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005*\n\u0010\u0007\"\u00020\u00062\u00020\u0006*\n\u0010\b\"\u00020\u00062\u00020\u0006*\n\u0010\n\"\u00020\t2\u00020\t*\n\u0010\u000b\"\u00020\u00062\u00020\u0006*\n\u0010\r\"\u00020\f2\u00020\f*\n\u0010\u000f\"\u00020\u000e2\u00020\u000e*\n\u0010\u0011\"\u00020\u00102\u00020\u0010*\n\u0010\u0012\"\u00020\u00062\u00020\u0006¨\u0006\u0013"}, m34209d2 = {"", TypedValues.Custom.S_STRING, "", "upperCamel", "a", "(Ljava/lang/String;Z)Ljava/lang/String;", "", "JvmDefaultWithCompatibility", "JvmField", "Ls7/b;", "JvmStatic", "JvmSynthetic", "Ljava/io/ObjectStreamException;", "ObjectStreamException", "Ljava/net/ProtocolException;", "ProtocolException", "Ljava/io/Serializable;", "Serializable", "Throws", "wire-runtime"}, m34210k = 2, m34211mv = {1, 9, 0})
public final class C0491m {
    /* JADX INFO: renamed from: a */
    public static final String m2996a(String string, boolean z9) {
        Intrinsics3.m34267g(string, "string");
        StringBuilder sb = new StringBuilder(string.length());
        int iCharCount = 0;
        while (iCharCount < string.length()) {
            int iCodePointAt = string.codePointAt(iCharCount);
            iCharCount += Character.charCount(iCodePointAt);
            if (iCodePointAt == 95) {
                z9 = true;
            } else {
                if (z9 && 97 <= iCodePointAt && iCodePointAt < 123) {
                    iCodePointAt -= 32;
                }
                sb.appendCodePoint(iCodePointAt);
                z9 = false;
            }
        }
        String string2 = sb.toString();
        Intrinsics3.m34266f(string2, "toString(...)");
        return string2;
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ String m2997b(String str, boolean z9, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z9 = false;
        }
        return m2996a(str, z9);
    }
}
