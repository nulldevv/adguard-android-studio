package g5;

import N8.o;
import java.io.IOException;
import java.util.regex.Pattern;
import kotlin.jvm.internal.p;

/** FileValidator.kt */
@kotlin.Metadata(
    d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\b\u001a\u00020\u00072\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0006\u001a\u00020\u0004\u00a2\u0006\u0004\b\b\u0010\t\u00a8\u0006\n"},
    d2 = {"Lg5/c;", "", "<init>", "()V", "", "fileName", "mimeType", "Le7/E;", "a", "(Ljava/lang/String;Ljava/lang/String;)V", "common_release"},
    k = 1,
    mv = {1, 9, 0}
)
public final class c {
    public static final c a = new c();

    public final void a(String fileName, String mimeType) throws java.io.IOException {
        p.g(mimeType, "mimeType");
        if (fileName != null) {
            String text = o.U0(fileName, ".", null, 2, null);
            mimeType = o.E("^{}( \\(\\d+\\))?", "{}", mimeType, false, 4, null);
            if (o.K(fileName, "(invalid)", false, 2, null) || !Pattern.compile(mimeType).matcher(text).matches()) {
                throw new IOException("Invalid file name or mime-type");
            }
        } else {
            throw new IOException("File name is null");
        }
    }
}
