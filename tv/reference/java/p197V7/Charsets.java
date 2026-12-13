package p197V7;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import java.nio.charset.Charset;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: V7.d, reason: use source file name */
/* JADX INFO: compiled from: Charsets.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m19801d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0007\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\t\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0006R\u0014\u0010\u000b\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u0006R\u0014\u0010\r\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0006R\u0014\u0010\u000f\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0006R\u0014\u0010\u0011\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0006¨\u0006\u0012"}, m19802d2 = {"LV7/d;", "", "<init>", "()V", "Ljava/nio/charset/Charset;", "b", "Ljava/nio/charset/Charset;", "UTF_8", "c", "UTF_16", DateTokenConverter.CONVERTER_KEY, "UTF_16BE", "e", "UTF_16LE", "f", "US_ASCII", "g", "ISO_8859_1", "kotlin-stdlib"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class Charsets {

    /* JADX INFO: renamed from: a */
    public static final Charsets f5953a = new Charsets();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final Charset UTF_8;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public static final Charset UTF_16;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public static final Charset UTF_16BE;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public static final Charset UTF_16LE;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public static final Charset US_ASCII;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public static final Charset ISO_8859_1;

    static {
        Charset charsetForName = Charset.forName("UTF-8");
        Intrinsics.m19858e(charsetForName, "forName(...)");
        UTF_8 = charsetForName;
        Charset charsetForName2 = Charset.forName("UTF-16");
        Intrinsics.m19858e(charsetForName2, "forName(...)");
        UTF_16 = charsetForName2;
        Charset charsetForName3 = Charset.forName("UTF-16BE");
        Intrinsics.m19858e(charsetForName3, "forName(...)");
        UTF_16BE = charsetForName3;
        Charset charsetForName4 = Charset.forName("UTF-16LE");
        Intrinsics.m19858e(charsetForName4, "forName(...)");
        UTF_16LE = charsetForName4;
        Charset charsetForName5 = Charset.forName("US-ASCII");
        Intrinsics.m19858e(charsetForName5, "forName(...)");
        US_ASCII = charsetForName5;
        Charset charsetForName6 = Charset.forName("ISO-8859-1");
        Intrinsics.m19858e(charsetForName6, "forName(...)");
        ISO_8859_1 = charsetForName6;
    }
}
