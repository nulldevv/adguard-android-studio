package p263c4;

import java.io.IOException;
import java.util.regex.Pattern;
import p197V7.Strings2;
import p197V7.StringsJVM;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: c4.c, reason: use source file name */
/* JADX INFO: compiled from: FileValidator.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\b\u001a\u00020\u00072\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m19802d2 = {"Lc4/c;", "", "<init>", "()V", "", "fileName", "mimeType", "Lm6/E;", "a", "(Ljava/lang/String;Ljava/lang/String;)V", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class FileValidator {

    /* JADX INFO: renamed from: a */
    public static final FileValidator f8511a = new FileValidator();

    /* JADX INFO: renamed from: a */
    public final void m10253a(String fileName, String mimeType) throws IOException {
        Intrinsics.m19859f(mimeType, "mimeType");
        if (fileName == null) {
            throw new IOException("File name is null");
        }
        String strM7175U0 = Strings2.m7175U0(fileName, ".", null, 2, null);
        String strM7128E = StringsJVM.m7128E("^{}( \\(\\d+\\))?", "{}", mimeType, false, 4, null);
        if (StringsJVM.m7134K(fileName, "(invalid)", false, 2, null) || !Pattern.compile(strM7128E).matcher(strM7175U0).matches()) {
            throw new IOException("Invalid file name or mime-type");
        }
    }
}
