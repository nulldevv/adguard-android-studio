package p343g5;

import java.io.IOException;
import java.util.regex.Pattern;
import p139N8.Strings2;
import p139N8.StringsJVM;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: g5.c, reason: use source file name */
/* JADX INFO: compiled from: FileValidator.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\b\u001a\u00020\u00072\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m34209d2 = {"Lg5/c;", "", "<init>", "()V", "", "fileName", "mimeType", "Le7/E;", "a", "(Ljava/lang/String;Ljava/lang/String;)V", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class FileValidator {

    /* JADX INFO: renamed from: a */
    public static final FileValidator f32340a = new FileValidator();

    /* JADX INFO: renamed from: a */
    public final void m29013a(String fileName, String mimeType) throws IOException {
        Intrinsics3.m34267g(mimeType, "mimeType");
        if (fileName == null) {
            throw new IOException("File name is null");
        }
        String strM9029U0 = Strings2.m9029U0(fileName, ".", null, 2, null);
        String strM8982E = StringsJVM.m8982E("^{}( \\(\\d+\\))?", "{}", mimeType, false, 4, null);
        if (StringsJVM.m8988K(fileName, "(invalid)", false, 2, null) || !Pattern.compile(strM8982E).matcher(strM9029U0).matches()) {
            throw new IOException("Invalid file name or mime-type");
        }
    }
}
