package p496y6;

import io.sentry.instrumentation.file.SentryFileInputStream;
import io.sentry.instrumentation.file.SentryFileOutputStream;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import p197V7.Charsets;
import p376m6.Unit;
import p386n6._ArraysJvm;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: y6.k, reason: use source file name */
/* JADX INFO: compiled from: FileReadWrite.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0019\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0001¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u001b\u0010\u000b\u001a\u00020\n*\u00020\u00002\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\f\u001a#\u0010\u000e\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\r\u001a\u00020\n2\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000e\u0010\u000f\u001a/\u0010\u0012\u001a\u00020\u0005*\u00020\u00002\b\b\u0002\u0010\t\u001a\u00020\b2\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00050\u0010¢\u0006\u0004\b\u0012\u0010\u0013\u001a!\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\n0\u0014*\u00020\u00002\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m19802d2 = {"Ljava/io/File;", "", "b", "(Ljava/io/File;)[B", "array", "Lm6/E;", "g", "(Ljava/io/File;[B)V", "Ljava/nio/charset/Charset;", "charset", "", "e", "(Ljava/io/File;Ljava/nio/charset/Charset;)Ljava/lang/String;", "text", "h", "(Ljava/io/File;Ljava/lang/String;Ljava/nio/charset/Charset;)V", "Lkotlin/Function1;", "action", "a", "(Ljava/io/File;Ljava/nio/charset/Charset;Lkotlin/jvm/functions/Function1;)V", "", "c", "(Ljava/io/File;Ljava/nio/charset/Charset;)Ljava/util/List;", "kotlin-stdlib"}, m19803k = 5, m19804mv = {1, 9, 0}, m19807xs = "kotlin/io/FilesKt")
public class FileReadWrite2 extends FilePathComponents {

    /* JADX INFO: renamed from: y6.k$a */
    /* JADX INFO: compiled from: FileReadWrite.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"", "it", "Lm6/E;", "a", "(Ljava/lang/String;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class a extends Lambda implements Function1<String, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ ArrayList<String> f21856e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(ArrayList<String> arrayList) {
            super(1);
            this.f21856e = arrayList;
        }

        /* JADX INFO: renamed from: a */
        public final void m26238a(String it) {
            Intrinsics.m19859f(it, "it");
            this.f21856e.add(it);
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(String str) {
            m26238a(str);
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: a */
    public static final void m26229a(File file, Charset charset, Function1<? super String, Unit> action) {
        Intrinsics.m19859f(file, "<this>");
        Intrinsics.m19859f(charset, "charset");
        Intrinsics.m19859f(action, "action");
        ReadWrite2.m26248c(new BufferedReader(new InputStreamReader(SentryFileInputStream.b.m17595a(new FileInputStream(file), file), charset)), action);
    }

    /* JADX INFO: renamed from: b */
    public static byte[] m26230b(File file) throws IOException {
        Intrinsics.m19859f(file, "<this>");
        FileInputStream fileInputStreamM17595a = SentryFileInputStream.b.m17595a(new FileInputStream(file), file);
        try {
            long length = file.length();
            if (length > 2147483647L) {
                throw new OutOfMemoryError("File " + file + " is too big (" + length + " bytes) to fit in memory.");
            }
            int i9 = (int) length;
            byte[] bArrM22137g = new byte[i9];
            int i10 = i9;
            int i11 = 0;
            while (i10 > 0) {
                int i12 = fileInputStreamM17595a.read(bArrM22137g, i11, i10);
                if (i12 < 0) {
                    break;
                }
                i10 -= i12;
                i11 += i12;
            }
            if (i10 > 0) {
                bArrM22137g = Arrays.copyOf(bArrM22137g, i11);
                Intrinsics.m19858e(bArrM22137g, "copyOf(...)");
            } else {
                int i13 = fileInputStreamM17595a.read();
                if (i13 != -1) {
                    FileReadWrite fileReadWrite = new FileReadWrite(8193);
                    fileReadWrite.write(i13);
                    IOStreams.m26205b(fileInputStreamM17595a, fileReadWrite, 0, 2, null);
                    int size = fileReadWrite.size() + i9;
                    if (size < 0) {
                        throw new OutOfMemoryError("File " + file + " is too big to fit in memory.");
                    }
                    byte[] bArrM26210f = fileReadWrite.m26210f();
                    byte[] bArrCopyOf = Arrays.copyOf(bArrM22137g, size);
                    Intrinsics.m19858e(bArrCopyOf, "copyOf(...)");
                    bArrM22137g = _ArraysJvm.m22137g(bArrM26210f, bArrCopyOf, i9, 0, fileReadWrite.size());
                }
            }
            Closeable.m26207a(fileInputStreamM17595a, null);
            return bArrM22137g;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                Closeable.m26207a(fileInputStreamM17595a, th);
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public static final List<String> m26231c(File file, Charset charset) {
        Intrinsics.m19859f(file, "<this>");
        Intrinsics.m19859f(charset, "charset");
        ArrayList arrayList = new ArrayList();
        m26229a(file, charset, new a(arrayList));
        return arrayList;
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ List m26232d(File file, Charset charset, int i9, Object obj) {
        if ((i9 & 1) != 0) {
            charset = Charsets.UTF_8;
        }
        return m26231c(file, charset);
    }

    /* JADX INFO: renamed from: e */
    public static final String m26233e(File file, Charset charset) throws IOException {
        Intrinsics.m19859f(file, "<this>");
        Intrinsics.m19859f(charset, "charset");
        InputStreamReader inputStreamReader = new InputStreamReader(SentryFileInputStream.b.m17595a(new FileInputStream(file), file), charset);
        try {
            String strM26251f = ReadWrite2.m26251f(inputStreamReader);
            Closeable.m26207a(inputStreamReader, null);
            return strM26251f;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                Closeable.m26207a(inputStreamReader, th);
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: f */
    public static /* synthetic */ String m26234f(File file, Charset charset, int i9, Object obj) {
        if ((i9 & 1) != 0) {
            charset = Charsets.UTF_8;
        }
        return m26233e(file, charset);
    }

    /* JADX INFO: renamed from: g */
    public static void m26235g(File file, byte[] array) throws IOException {
        Intrinsics.m19859f(file, "<this>");
        Intrinsics.m19859f(array, "array");
        FileOutputStream fileOutputStreamM17609a = SentryFileOutputStream.b.m17609a(new FileOutputStream(file), file);
        try {
            fileOutputStreamM17609a.write(array);
            Unit unit = Unit.f18551a;
            Closeable.m26207a(fileOutputStreamM17609a, null);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                Closeable.m26207a(fileOutputStreamM17609a, th);
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: h */
    public static final void m26236h(File file, String text, Charset charset) throws IOException {
        Intrinsics.m19859f(file, "<this>");
        Intrinsics.m19859f(text, "text");
        Intrinsics.m19859f(charset, "charset");
        byte[] bytes = text.getBytes(charset);
        Intrinsics.m19858e(bytes, "getBytes(...)");
        m26235g(file, bytes);
    }

    /* JADX INFO: renamed from: i */
    public static /* synthetic */ void m26237i(File file, String str, Charset charset, int i9, Object obj) throws IOException {
        if ((i9 & 2) != 0) {
            charset = Charsets.UTF_8;
        }
        m26236h(file, str, charset);
    }
}
