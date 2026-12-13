package p455q7;

import ch.qos.logback.core.joran.action.Action;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.io.File;
import java.io.IOException;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: q7.f */
/* JADX INFO: compiled from: Exceptions.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000e\b\u0016\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\n\u001a\u0004\b\u000e\u0010\fR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, m34209d2 = {"Lq7/f;", "Ljava/io/IOException;", "Ljava/io/File;", Action.FILE_ATTRIBUTE, "other", "", "reason", "<init>", "(Ljava/io/File;Ljava/io/File;Ljava/lang/String;)V", "e", "Ljava/io/File;", "getFile", "()Ljava/io/File;", IntegerTokenConverter.CONVERTER_KEY, "getOther", "j", "Ljava/lang/String;", "getReason", "()Ljava/lang/String;", "kotlin-stdlib"}, m34210k = 1, m34211mv = {1, 9, 0})
public class C10017f extends IOException {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final File file;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final File other;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final String reason;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C10017f(File file, File file2, String str) {
        super(C10015d.m37583b(file, file2, str));
        Intrinsics3.m34267g(file, "file");
        this.file = file;
        this.other = file2;
        this.reason = str;
    }
}
