package p041E4;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import java.io.IOException;
import java.io.InputStream;
import java.nio.CharBuffer;
import java.nio.charset.Charset;
import java.util.Iterator;
import java.util.List;
import p003A2.InputStreamExtensions;
import p197V7.Strings2;
import p386n6.Collections5;
import p444t4.C7191u;
import p444t4.Threader;
import p496y6.Closeable;
import p509F2.Logger2;
import p509F2.LoggerFactory;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: E4.e, reason: use source file name */
/* JADX INFO: compiled from: Scp343.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u000fB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010J\u001b\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\n0\u00112\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u0012\u0010\u0013J#\u0010\u0019\u001a\u00020\u00182\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\n0\u00142\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001c\u0010\u001dR\u0014\u0010\u001f\u001a\u00020\n8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0012\u0010\u001eR\u0014\u0010 \u001a\u00020\n8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0019\u0010\u001eR\u0014\u0010#\u001a\u00020!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\"R\u0014\u0010&\u001a\u00020$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010%R\u0014\u0010)\u001a\u00020'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010(¨\u0006*"}, m19802d2 = {"LE4/e;", "", "<init>", "()V", "LE4/b;", "e", "()LE4/b;", "", "f", "()Z", "", "command", "Ljava/nio/CharBuffer;", "buffer", "LE4/f$a;", "a", "(Ljava/lang/String;Ljava/nio/CharBuffer;)LE4/f$a;", "", "b", "(Ljava/lang/String;)Ljava/util/List;", "", "commandsArray", "LE4/f$c;", "listener", "Lm6/E;", "c", "([Ljava/lang/String;LE4/f$c;)V", "LE4/e$a;", DateTokenConverter.CONVERTER_KEY, "(Ljava/lang/String;)LE4/e$a;", "Ljava/lang/String;", "MAGISK_ROOT_NAME", "KERNELSU_ROOT_NAME", "LF2/n;", "LF2/n;", "LOG", "Lt4/t;", "Lt4/t;", "threader", "LE4/a;", "LE4/a;", "longtimeRootShell", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class Scp343 {

    /* JADX INFO: renamed from: a */
    public static final Scp343 f979a = new Scp343();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final String MAGISK_ROOT_NAME = "MAGISK";

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public static final String KERNELSU_ROOT_NAME = "KERNELSU";

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public static final Logger2 LOG = LoggerFactory.f1319a.m1582b(Reflection.m19809b(Scp343.class));

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public static final Threader threader = new C7191u().m24762a();

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public static final RootShell longtimeRootShell = new RootShell();

    /* JADX INFO: renamed from: E4.e$a */
    /* JADX INFO: compiled from: Scp343.kt */
    @Metadata(m19801d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\b\u0002\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\b\u0010\nR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\u000b\u0010\r¨\u0006\u000e"}, m19802d2 = {"LE4/e$a;", "", "", "exitCode", "", "output", "<init>", "(ILjava/lang/String;)V", "a", "I", "()I", "b", "Ljava/lang/String;", "()Ljava/lang/String;", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class a {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final int exitCode;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public final String output;

        public a(int i9, String str) {
            this.exitCode = i9;
            this.output = str;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final int getExitCode() {
            return this.exitCode;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getOutput() {
            return this.output;
        }
    }

    /* JADX INFO: renamed from: a */
    public final ShellResult.a m1162a(String command, CharBuffer buffer) {
        Intrinsics.m19859f(command, "command");
        Intrinsics.m19859f(buffer, "buffer");
        buffer.clear();
        return Intrinsics.m19854a(m1166e(), RootState.a.f974a) ? new ShellResult.a(buffer) : longtimeRootShell.m1153i(command, buffer);
    }

    /* JADX INFO: renamed from: b */
    public final List<String> m1163b(String command) {
        Intrinsics.m19859f(command, "command");
        return Intrinsics.m19854a(m1166e(), RootState.a.f974a) ? Collections5.m22325m() : longtimeRootShell.m1154j(command).get();
    }

    /* JADX INFO: renamed from: c */
    public final void m1164c(String[] commandsArray, ShellResult.c listener) {
        Intrinsics.m19859f(commandsArray, "commandsArray");
        Intrinsics.m19859f(listener, "listener");
        if (Intrinsics.m19854a(m1166e(), RootState.a.f974a)) {
            return;
        }
        ShellResult.b bVarM1155k = null;
        for (String str : commandsArray) {
            bVarM1155k = longtimeRootShell.m1155k(str, listener);
        }
        if (bVarM1155k != null) {
            bVarM1155k.get();
        }
    }

    /* JADX INFO: renamed from: d */
    public final a m1165d(String command) {
        String str = null;
        int iWaitFor = -1;
        try {
            LOG.debug("Executing command " + command);
            Process processExec = Runtime.getRuntime().exec("su -v");
            iWaitFor = processExec.waitFor();
            InputStream inputStream = processExec.getInputStream();
            try {
                Intrinsics.m19856c(inputStream);
                Charset charsetDefaultCharset = Charset.defaultCharset();
                Intrinsics.m19858e(charsetDefaultCharset, "defaultCharset(...)");
                String strM95a = InputStreamExtensions.m95a(inputStream, charsetDefaultCharset);
                Closeable.m26207a(inputStream, null);
                str = strM95a;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    Closeable.m26207a(inputStream, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            LOG.debug("An error occurred while executing command '" + command + "'", th3);
        }
        return new a(iWaitFor, str);
    }

    /* JADX INFO: renamed from: e */
    public final RootState m1166e() {
        a aVarM1165d = m1165d("su -v");
        if (aVarM1165d.getOutput() != null && Strings2.m7160N(aVarM1165d.getOutput(), MAGISK_ROOT_NAME, true)) {
            return new RootState.c(RootState3.f978a);
        }
        if (aVarM1165d.getOutput() != null && Strings2.m7160N(aVarM1165d.getOutput(), KERNELSU_ROOT_NAME, true)) {
            return new RootState.c(RootState2.f977a);
        }
        if (aVarM1165d.getExitCode() == 0) {
            return new RootState.c(RootState.b.a.f975a);
        }
        Iterator it = Collections5.m22328p("/system/xbin/which su", "/system/bin/which su", "which su").iterator();
        while (it.hasNext()) {
            if (f979a.m1165d((String) it.next()).getExitCode() == 0) {
                return new RootState.c(RootState.b.a.f975a);
            }
        }
        return RootState.a.f974a;
    }

    /* JADX INFO: renamed from: f */
    public final boolean m1167f() {
        if (Intrinsics.m19854a(m1166e(), RootState.a.f974a)) {
            return false;
        }
        try {
            ShellResult.b bVarM1154j = longtimeRootShell.m1154j("id");
            List<String> list = bVarM1154j.get();
            if (bVarM1154j.getCanceled()) {
                throw new IOException("Command id canceled");
            }
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                if (Strings2.m7164P((String) it.next(), "uid=0", false, 2, null)) {
                    return true;
                }
            }
            return false;
        } catch (Throwable th) {
            LOG.warn("Root check failed:", th);
        }
    }
}
