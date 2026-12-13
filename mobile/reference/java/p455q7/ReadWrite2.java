package p455q7;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.Reader;
import java.io.StringWriter;
import java.io.Writer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p129M8.C1287n;
import p129M8.Sequence2;
import p323e7.Unit;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: q7.o, reason: use source file name */
/* JADX INFO: compiled from: ReadWrite.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\u001a%\u0010\u0005\u001a\u00020\u0003*\u00020\u00002\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00020\u0007*\u00020\u0000¢\u0006\u0004\b\b\u0010\t\u001a\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00020\u000b*\u00020\n¢\u0006\u0004\b\f\u0010\r\u001a\u0011\u0010\u000e\u001a\u00020\u0002*\u00020\u0000¢\u0006\u0004\b\u000e\u0010\u000f\u001a#\u0010\u0015\u001a\u00020\u0014*\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m34209d2 = {"Ljava/io/Reader;", "Lkotlin/Function1;", "", "Le7/E;", "action", "c", "(Ljava/io/Reader;Lkotlin/jvm/functions/Function1;)V", "", "e", "(Ljava/io/Reader;)Ljava/util/List;", "Ljava/io/BufferedReader;", "LM8/h;", DateTokenConverter.CONVERTER_KEY, "(Ljava/io/BufferedReader;)LM8/h;", "f", "(Ljava/io/Reader;)Ljava/lang/String;", "Ljava/io/Writer;", "out", "", "bufferSize", "", "a", "(Ljava/io/Reader;Ljava/io/Writer;I)J", "kotlin-stdlib"}, m34210k = 2, m34211mv = {1, 9, 0})
public final class ReadWrite2 {

    /* JADX INFO: renamed from: q7.o$a */
    /* JADX INFO: compiled from: ReadWrite.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "Le7/E;", "a", "(Ljava/lang/String;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class a extends Lambda implements Function1<String, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ ArrayList<String> f39470e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(ArrayList<String> arrayList) {
            super(1);
            this.f39470e = arrayList;
        }

        /* JADX INFO: renamed from: a */
        public final void m37627a(String it) {
            Intrinsics3.m34267g(it, "it");
            this.f39470e.add(it);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(String str) {
            m37627a(str);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: a */
    public static final long m37621a(Reader reader, Writer out, int i10) throws IOException {
        Intrinsics3.m34267g(reader, "<this>");
        Intrinsics3.m34267g(out, "out");
        char[] cArr = new char[i10];
        int i11 = reader.read(cArr);
        long j10 = 0;
        while (i11 >= 0) {
            out.write(cArr, 0, i11);
            j10 += (long) i11;
            i11 = reader.read(cArr);
        }
        return j10;
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ long m37622b(Reader reader, Writer writer, int i10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            i10 = 8192;
        }
        return m37621a(reader, writer, i10);
    }

    /* JADX INFO: renamed from: c */
    public static final void m37623c(Reader reader, Function1<? super String, Unit> action) {
        Intrinsics3.m34267g(reader, "<this>");
        Intrinsics3.m34267g(action, "action");
        BufferedReader bufferedReader = reader instanceof BufferedReader ? (BufferedReader) reader : new BufferedReader(reader, 8192);
        try {
            Iterator<String> it = m37624d(bufferedReader).iterator();
            while (it.hasNext()) {
                action.invoke(it.next());
            }
            Unit unit = Unit.f31232a;
            Closeable.m37581a(bufferedReader, null);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                Closeable.m37581a(bufferedReader, th);
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public static final Sequence2<String> m37624d(BufferedReader bufferedReader) {
        Intrinsics3.m34267g(bufferedReader, "<this>");
        return C1287n.m8209d(new ReadWrite(bufferedReader));
    }

    /* JADX INFO: renamed from: e */
    public static final List<String> m37625e(Reader reader) {
        Intrinsics3.m34267g(reader, "<this>");
        ArrayList arrayList = new ArrayList();
        m37623c(reader, new a(arrayList));
        return arrayList;
    }

    /* JADX INFO: renamed from: f */
    public static final String m37626f(Reader reader) {
        Intrinsics3.m34267g(reader, "<this>");
        StringWriter stringWriter = new StringWriter();
        m37622b(reader, stringWriter, 0, 2, null);
        String string = stringWriter.toString();
        Intrinsics3.m34266f(string, "toString(...)");
        return string;
    }
}
