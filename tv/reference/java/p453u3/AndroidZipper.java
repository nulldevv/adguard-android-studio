package p453u3;

import android.net.Uri;
import java.util.List;
import p376m6.Unit;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: u3.a, reason: use source file name */
/* JADX INFO: compiled from: AndroidZipper.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001JG\u0010\u000e\u001a\u00020\r2\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\u0016\b\u0002\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\tH&¢\u0006\u0004\b\u000e\u0010\u000fJK\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0012\u001a\u00020\u00102\b\b\u0002\u0010\b\u001a\u00020\u00072\u0016\b\u0002\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\tH&¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m19802d2 = {"Lu3/a;", "Lu3/j;", "", "Lu3/h;", "zippables", "Landroid/net/Uri;", "destination", "Lu3/f;", "compression", "Lkotlin/Function1;", "", "Lm6/E;", "onProgress", "", "b", "(Ljava/util/List;Landroid/net/Uri;Lu3/f;Lkotlin/jvm/functions/Function1;)Z", "", "directoryPath", "pathInZip", "a", "(Ljava/lang/String;Landroid/net/Uri;Ljava/lang/String;Lu3/f;Lkotlin/jvm/functions/Function1;)Z", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public interface AndroidZipper extends Zipper {

    /* JADX INFO: renamed from: u3.a$a */
    /* JADX INFO: compiled from: AndroidZipper.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public static final class a {
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: a */
        public static /* synthetic */ boolean m25105a(AndroidZipper androidZipper, List list, Uri uri, ZipCompression zipCompression, Function1 function1, int i9, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: zip");
            }
            if ((i9 & 4) != 0) {
                zipCompression = ZipCompression.Default;
            }
            if ((i9 & 8) != 0) {
                function1 = null;
            }
            return androidZipper.mo25104b(list, uri, zipCompression, function1);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: b */
        public static /* synthetic */ boolean m25106b(AndroidZipper androidZipper, String str, Uri uri, String str2, ZipCompression zipCompression, Function1 function1, int i9, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: zipDirectory");
            }
            if ((i9 & 4) != 0) {
                str2 = "";
            }
            String str3 = str2;
            if ((i9 & 8) != 0) {
                zipCompression = ZipCompression.Default;
            }
            ZipCompression zipCompression2 = zipCompression;
            if ((i9 & 16) != 0) {
                function1 = null;
            }
            return androidZipper.mo25103a(str, uri, str3, zipCompression2, function1);
        }
    }

    /* JADX INFO: renamed from: a */
    boolean mo25103a(String directoryPath, Uri destination, String pathInZip, ZipCompression compression, Function1<? super Double, Unit> onProgress);

    /* JADX INFO: renamed from: b */
    boolean mo25104b(List<? extends Zippable> zippables, Uri destination, ZipCompression compression, Function1<? super Double, Unit> onProgress);
}
