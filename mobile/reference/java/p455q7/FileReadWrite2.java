package p455q7;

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
import p139N8.Charsets;
import p323e7.Unit;
import p334f7._ArraysJvm;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: q7.k, reason: use source file name */
/* JADX INFO: compiled from: FileReadWrite.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0019\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0001¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u001b\u0010\u000b\u001a\u00020\n*\u00020\u00002\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\f\u001a#\u0010\u000e\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\r\u001a\u00020\n2\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000e\u0010\u000f\u001a/\u0010\u0012\u001a\u00020\u0005*\u00020\u00002\b\b\u0002\u0010\t\u001a\u00020\b2\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00050\u0010¢\u0006\u0004\b\u0012\u0010\u0013\u001a!\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\n0\u0014*\u00020\u00002\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m34209d2 = {"Ljava/io/File;", "", "b", "(Ljava/io/File;)[B", "array", "Le7/E;", "g", "(Ljava/io/File;[B)V", "Ljava/nio/charset/Charset;", "charset", "", "e", "(Ljava/io/File;Ljava/nio/charset/Charset;)Ljava/lang/String;", "text", "h", "(Ljava/io/File;Ljava/lang/String;Ljava/nio/charset/Charset;)V", "Lkotlin/Function1;", "action", "a", "(Ljava/io/File;Ljava/nio/charset/Charset;Lkotlin/jvm/functions/Function1;)V", "", "c", "(Ljava/io/File;Ljava/nio/charset/Charset;)Ljava/util/List;", "kotlin-stdlib"}, m34210k = 5, m34211mv = {1, 9, 0}, m34214xs = "kotlin/io/FilesKt")
public class FileReadWrite2 extends FilePathComponents {

    /* JADX INFO: renamed from: q7.k$a */
    /* JADX INFO: compiled from: FileReadWrite.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "Le7/E;", "a", "(Ljava/lang/String;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class a extends Lambda implements Function1<String, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ ArrayList<String> f39465e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(ArrayList<String> arrayList) {
            super(1);
            this.f39465e = arrayList;
        }

        /* JADX INFO: renamed from: a */
        public final void m37613a(String it) {
            Intrinsics3.m34267g(it, "it");
            this.f39465e.add(it);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(String str) {
            m37613a(str);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: a */
    public static final void m37604a(File file, Charset charset, Function1<? super String, Unit> action) {
        Intrinsics3.m34267g(file, "<this>");
        Intrinsics3.m34267g(charset, "charset");
        Intrinsics3.m34267g(action, "action");
        ReadWrite2.m37623c(new BufferedReader(new InputStreamReader(SentryFileInputStream.b.m31775a(new FileInputStream(file), file), charset)), action);
    }

    /* JADX INFO: renamed from: b */
    public static byte[] m37605b(File file) throws IOException {
        Intrinsics3.m34267g(file, "<this>");
        FileInputStream fileInputStreamM31775a = SentryFileInputStream.b.m31775a(new FileInputStream(file), file);
        try {
            long length = file.length();
            if (length > 2147483647L) {
                throw new OutOfMemoryError("File " + file + " is too big (" + length + " bytes) to fit in memory.");
            }
            int i10 = (int) length;
            byte[] bArrM28431g = new byte[i10];
            int i11 = i10;
            int i12 = 0;
            while (i11 > 0) {
                int i13 = fileInputStreamM31775a.read(bArrM28431g, i12, i11);
                if (i13 < 0) {
                    break;
                }
                i11 -= i13;
                i12 += i13;
            }
            if (i11 > 0) {
                bArrM28431g = Arrays.copyOf(bArrM28431g, i12);
                Intrinsics3.m34266f(bArrM28431g, "copyOf(...)");
            } else {
                int i14 = fileInputStreamM31775a.read();
                if (i14 != -1) {
                    FileReadWrite fileReadWrite = new FileReadWrite(8193);
                    fileReadWrite.write(i14);
                    IOStreams.m37579b(fileInputStreamM31775a, fileReadWrite, 0, 2, null);
                    int size = fileReadWrite.size() + i10;
                    if (size < 0) {
                        throw new OutOfMemoryError("File " + file + " is too big to fit in memory.");
                    }
                    byte[] bArrM37584f = fileReadWrite.m37584f();
                    byte[] bArrCopyOf = Arrays.copyOf(bArrM28431g, size);
                    Intrinsics3.m34266f(bArrCopyOf, "copyOf(...)");
                    bArrM28431g = _ArraysJvm.m28431g(bArrM37584f, bArrCopyOf, i10, 0, fileReadWrite.size());
                }
            }
            Closeable.m37581a(fileInputStreamM31775a, null);
            return bArrM28431g;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                Closeable.m37581a(fileInputStreamM31775a, th);
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public static final List<String> m37606c(File file, Charset charset) {
        Intrinsics3.m34267g(file, "<this>");
        Intrinsics3.m34267g(charset, "charset");
        ArrayList arrayList = new ArrayList();
        m37604a(file, charset, new a(arrayList));
        return arrayList;
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ List m37607d(File file, Charset charset, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            charset = Charsets.UTF_8;
        }
        return m37606c(file, charset);
    }

    /* JADX INFO: renamed from: e */
    public static String m37608e(File file, Charset charset) throws IOException {
        Intrinsics3.m34267g(file, "<this>");
        Intrinsics3.m34267g(charset, "charset");
        InputStreamReader inputStreamReader = new InputStreamReader(SentryFileInputStream.b.m31775a(new FileInputStream(file), file), charset);
        try {
            String strM37626f = ReadWrite2.m37626f(inputStreamReader);
            Closeable.m37581a(inputStreamReader, null);
            return strM37626f;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                Closeable.m37581a(inputStreamReader, th);
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: f */
    public static /* synthetic */ String m37609f(File file, Charset charset, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            charset = Charsets.UTF_8;
        }
        return m37608e(file, charset);
    }

    /* JADX INFO: renamed from: g */
    public static void m37610g(File file, byte[] array) throws IOException {
        Intrinsics3.m34267g(file, "<this>");
        Intrinsics3.m34267g(array, "array");
        FileOutputStream fileOutputStreamM31789a = SentryFileOutputStream.b.m31789a(new FileOutputStream(file), file);
        try {
            fileOutputStreamM31789a.write(array);
            Unit unit = Unit.f31232a;
            Closeable.m37581a(fileOutputStreamM31789a, null);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                Closeable.m37581a(fileOutputStreamM31789a, th);
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: h */
    public static final void m37611h(File file, String text, Charset charset) throws IOException {
        Intrinsics3.m34267g(file, "<this>");
        Intrinsics3.m34267g(text, "text");
        Intrinsics3.m34267g(charset, "charset");
        byte[] bytes = text.getBytes(charset);
        Intrinsics3.m34266f(bytes, "getBytes(...)");
        m37610g(file, bytes);
    }

    /* JADX INFO: renamed from: i */
    public static /* synthetic */ void m37612i(File file, String str, Charset charset, int i10, Object obj) throws IOException {
        if ((i10 & 2) != 0) {
            charset = Charsets.UTF_8;
        }
        m37611h(file, str, charset);
    }
}
