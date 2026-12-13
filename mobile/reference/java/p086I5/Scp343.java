package p086I5;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import java.io.IOException;
import java.io.InputStream;
import java.nio.CharBuffer;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Logger2;
import kotlin.LoggerFactory;
import p139N8.Strings2;
import p334f7.Collections4;
import p455q7.Closeable;
import p528x3.InputStreamExtensions;
import p530x5.C10621v;
import p530x5.Threader;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: I5.c, reason: use source file name */
/* JADX INFO: compiled from: Scp343.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u000fB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010J\u001b\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\n0\u00112\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u0012\u0010\u0013J)\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\n0\u00112\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\n0\u00142\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0018\u0010\u0019J#\u0010\u001d\u001a\u00020\u001c2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\n0\u00142\u0006\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010 \u001a\u00020\u001f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b \u0010!R\u0014\u0010#\u001a\u00020\n8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0012\u0010\"R\u0014\u0010$\u001a\u00020\n8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0018\u0010\"R\u0014\u0010'\u001a\u00020%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010&R\u0014\u0010*\u001a\u00020(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010)R\u0014\u0010-\u001a\u00020+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010,¨\u0006."}, m34209d2 = {"LI5/c;", "", "<init>", "()V", "LI5/b;", "f", "()LI5/b;", "", "g", "()Z", "", "command", "Ljava/nio/CharBuffer;", "buffer", "LI5/d$a;", "a", "(Ljava/lang/String;Ljava/nio/CharBuffer;)LI5/d$a;", "", "b", "(Ljava/lang/String;)Ljava/util/List;", "", "commandsArray", "", "sleepTime", "c", "([Ljava/lang/String;J)Ljava/util/List;", "LI5/d$c;", "listener", "Le7/E;", DateTokenConverter.CONVERTER_KEY, "([Ljava/lang/String;LI5/d$c;)V", "LI5/c$a;", "e", "(Ljava/lang/String;)LI5/c$a;", "Ljava/lang/String;", "MAGISK_ROOT_NAME", "KERNELSU_ROOT_NAME", "LC3/n;", "LC3/n;", "LOG", "Lx5/u;", "Lx5/u;", "threader", "LI5/a;", "LI5/a;", "longtimeRootShell", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class Scp343 {

    /* JADX INFO: renamed from: a */
    public static final Scp343 f5406a = new Scp343();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final String MAGISK_ROOT_NAME = "MAGISK";

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public static final String KERNELSU_ROOT_NAME = "KERNELSU";

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public static final Logger2 LOG = LoggerFactory.f756a.m1215b(Reflection.m34216b(Scp343.class));

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public static final Threader threader = new C10621v().m39957a();

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public static final RootShell longtimeRootShell = new RootShell();

    /* JADX INFO: renamed from: I5.c$a */
    /* JADX INFO: compiled from: Scp343.kt */
    @Metadata(m34208d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\b\u0002\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\b\u0010\nR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\u000b\u0010\r¨\u0006\u000e"}, m34209d2 = {"LI5/c$a;", "", "", "exitCode", "", "output", "<init>", "(ILjava/lang/String;)V", "a", "I", "()I", "b", "Ljava/lang/String;", "()Ljava/lang/String;", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class a {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final int exitCode;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public final String output;

        public a(int i10, String str) {
            this.exitCode = i10;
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
    public final ShellResult.a m6352a(String command, CharBuffer buffer) {
        Intrinsics3.m34267g(command, "command");
        Intrinsics3.m34267g(buffer, "buffer");
        buffer.clear();
        return Intrinsics3.m34262b(m6357f(), RootState.a.f5401a) ? new ShellResult.a(buffer) : longtimeRootShell.m6342i(command, buffer);
    }

    /* JADX INFO: renamed from: b */
    public final List<String> m6353b(String command) {
        Intrinsics3.m34267g(command, "command");
        return Intrinsics3.m34262b(m6357f(), RootState.a.f5401a) ? Collections4.m28624m() : longtimeRootShell.m6343j(command).get();
    }

    /* JADX INFO: renamed from: c */
    public final List<String> m6354c(String[] commandsArray, long sleepTime) {
        Intrinsics3.m34267g(commandsArray, "commandsArray");
        if (Intrinsics3.m34262b(m6357f(), RootState.a.f5401a)) {
            return Collections4.m28624m();
        }
        ArrayList arrayList = new ArrayList();
        for (String str : commandsArray) {
            ShellResult.b bVarM6343j = longtimeRootShell.m6343j(str);
            threader.mo39895b(sleepTime);
            arrayList.addAll(bVarM6343j.get());
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: d */
    public final void m6355d(String[] commandsArray, ShellResult.c listener) {
        Intrinsics3.m34267g(commandsArray, "commandsArray");
        Intrinsics3.m34267g(listener, "listener");
        if (Intrinsics3.m34262b(m6357f(), RootState.a.f5401a)) {
            return;
        }
        ShellResult.b bVarM6344k = null;
        for (String str : commandsArray) {
            bVarM6344k = longtimeRootShell.m6344k(str, listener);
        }
        if (bVarM6344k != null) {
            bVarM6344k.get();
        }
    }

    /* JADX INFO: renamed from: e */
    public final a m6356e(String command) {
        String str = null;
        int iWaitFor = -1;
        try {
            LOG.debug("Executing command " + command);
            Process processExec = Runtime.getRuntime().exec("su -v");
            iWaitFor = processExec.waitFor();
            InputStream inputStream = processExec.getInputStream();
            try {
                Intrinsics3.m34264d(inputStream);
                Charset charsetDefaultCharset = Charset.defaultCharset();
                Intrinsics3.m34266f(charsetDefaultCharset, "defaultCharset(...)");
                String strM39825a = InputStreamExtensions.m39825a(inputStream, charsetDefaultCharset);
                Closeable.m37581a(inputStream, null);
                str = strM39825a;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    Closeable.m37581a(inputStream, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            LOG.debug("An error occurred while executing command '" + command + "'", th3);
        }
        return new a(iWaitFor, str);
    }

    /* JADX INFO: renamed from: f */
    public final RootState m6357f() {
        a aVarM6356e = m6356e("su -v");
        if (aVarM6356e.getOutput() != null && Strings2.m9014N(aVarM6356e.getOutput(), MAGISK_ROOT_NAME, true)) {
            return new RootState.c(RootState.b.a.C10931b.f5403a);
        }
        if (aVarM6356e.getOutput() != null && Strings2.m9014N(aVarM6356e.getOutput(), KERNELSU_ROOT_NAME, true)) {
            return new RootState.c(RootState.b.a.C10930a.f5402a);
        }
        if (aVarM6356e.getExitCode() == 0) {
            return new RootState.c(RootState.b.C10932b.f5404a);
        }
        Iterator it = Collections4.m28627p("/system/xbin/which su", "/system/bin/which su", "which su").iterator();
        while (it.hasNext()) {
            if (f5406a.m6356e((String) it.next()).getExitCode() == 0) {
                return new RootState.c(RootState.b.C10932b.f5404a);
            }
        }
        return RootState.a.f5401a;
    }

    /* JADX INFO: renamed from: g */
    public final boolean m6358g() {
        if (Intrinsics3.m34262b(m6357f(), RootState.a.f5401a)) {
            return false;
        }
        try {
            ShellResult.b bVarM6343j = longtimeRootShell.m6343j("id");
            List<String> list = bVarM6343j.get();
            if (bVarM6343j.getCanceled()) {
                throw new IOException("Command id canceled");
            }
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                if (Strings2.m9018P((String) it.next(), "uid=0", false, 2, null)) {
                    return true;
                }
            }
            return false;
        } catch (Throwable th) {
            LOG.warn("Root check failed:", th);
        }
    }
}
