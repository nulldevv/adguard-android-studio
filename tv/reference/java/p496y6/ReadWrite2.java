package p496y6;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.Reader;
import java.io.StringWriter;
import java.io.Writer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p188U7.C1583n;
import p188U7.Sequence2;
import p376m6.Unit;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: y6.o, reason: use source file name */
/* JADX INFO: compiled from: ReadWrite.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\u001a%\u0010\u0005\u001a\u00020\u0003*\u00020\u00002\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00020\u0007*\u00020\u0000¢\u0006\u0004\b\b\u0010\t\u001a\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00020\u000b*\u00020\n¢\u0006\u0004\b\f\u0010\r\u001a\u0011\u0010\u000e\u001a\u00020\u0002*\u00020\u0000¢\u0006\u0004\b\u000e\u0010\u000f\u001a#\u0010\u0015\u001a\u00020\u0014*\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m19802d2 = {"Ljava/io/Reader;", "Lkotlin/Function1;", "", "Lm6/E;", "action", "c", "(Ljava/io/Reader;Lkotlin/jvm/functions/Function1;)V", "", "e", "(Ljava/io/Reader;)Ljava/util/List;", "Ljava/io/BufferedReader;", "LU7/h;", DateTokenConverter.CONVERTER_KEY, "(Ljava/io/BufferedReader;)LU7/h;", "f", "(Ljava/io/Reader;)Ljava/lang/String;", "Ljava/io/Writer;", "out", "", "bufferSize", "", "a", "(Ljava/io/Reader;Ljava/io/Writer;I)J", "kotlin-stdlib"}, m19803k = 2, m19804mv = {1, 9, 0})
public final class ReadWrite2 {

    /* JADX INFO: renamed from: y6.o$a */
    /* JADX INFO: compiled from: ReadWrite.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"", "it", "Lm6/E;", "a", "(Ljava/lang/String;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class a extends Lambda implements Function1<String, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ ArrayList<String> f21861e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(ArrayList<String> arrayList) {
            super(1);
            this.f21861e = arrayList;
        }

        /* JADX INFO: renamed from: a */
        public final void m26252a(String it) {
            Intrinsics.m19859f(it, "it");
            this.f21861e.add(it);
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(String str) {
            m26252a(str);
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: a */
    public static final long m26246a(Reader reader, Writer out, int i9) throws IOException {
        Intrinsics.m19859f(reader, "<this>");
        Intrinsics.m19859f(out, "out");
        char[] cArr = new char[i9];
        int i10 = reader.read(cArr);
        long j9 = 0;
        while (i10 >= 0) {
            out.write(cArr, 0, i10);
            j9 += (long) i10;
            i10 = reader.read(cArr);
        }
        return j9;
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ long m26247b(Reader reader, Writer writer, int i9, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            i9 = 8192;
        }
        return m26246a(reader, writer, i9);
    }

    /* JADX INFO: renamed from: c */
    public static final void m26248c(Reader reader, Function1<? super String, Unit> action) {
        Intrinsics.m19859f(reader, "<this>");
        Intrinsics.m19859f(action, "action");
        BufferedReader bufferedReader = reader instanceof BufferedReader ? (BufferedReader) reader : new BufferedReader(reader, 8192);
        try {
            Iterator<String> it = m26249d(bufferedReader).iterator();
            while (it.hasNext()) {
                action.invoke(it.next());
            }
            Unit unit = Unit.f18551a;
            Closeable.m26207a(bufferedReader, null);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                Closeable.m26207a(bufferedReader, th);
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public static final Sequence2<String> m26249d(BufferedReader bufferedReader) {
        Intrinsics.m19859f(bufferedReader, "<this>");
        return C1583n.m6898d(new ReadWrite(bufferedReader));
    }

    /* JADX INFO: renamed from: e */
    public static final List<String> m26250e(Reader reader) {
        Intrinsics.m19859f(reader, "<this>");
        ArrayList arrayList = new ArrayList();
        m26248c(reader, new a(arrayList));
        return arrayList;
    }

    /* JADX INFO: renamed from: f */
    public static final String m26251f(Reader reader) {
        Intrinsics.m19859f(reader, "<this>");
        StringWriter stringWriter = new StringWriter();
        m26247b(reader, stringWriter, 0, 2, null);
        String string = stringWriter.toString();
        Intrinsics.m19858e(string, "toString(...)");
        return string;
    }
}
