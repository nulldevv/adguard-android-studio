package p086I5;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.nio.CharBuffer;
import java.util.Iterator;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Logger2;
import kotlin.LoggerFactory;
import p139N8.Strings2;
import p323e7.Unit;
import p455q7.ReadWrite2;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: I5.a, reason: use source file name */
/* JADX INFO: compiled from: RootShell.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u001b2\u00020\u0001:\u0002\u001f#B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rJ\u001d\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J-\u0010\u0015\u001a\u00028\u0000\"\f\b\u0000\u0010\u0013*\u0006\u0012\u0002\b\u00030\u00122\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00028\u0000H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u001f\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0017\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001d\u0010\u0003J\u000f\u0010\u001e\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001e\u0010\u0003R\u0014\u0010!\u001a\u00020\u00048\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0014\u0010%\u001a\u00020\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u0018\u0010)\u001a\u0004\u0018\u00010&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010(R\u0018\u0010-\u001a\u0004\u0018\u00010*8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010,R\u001c\u00101\u001a\b\u0018\u00010.R\u00020\u00008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u00100R\u001e\u00105\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0012028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00104¨\u00066"}, m34209d2 = {"LI5/a;", "", "<init>", "()V", "", "command", "LI5/d$b;", "j", "(Ljava/lang/String;)LI5/d$b;", "Ljava/nio/CharBuffer;", "buffer", "LI5/d$a;", IntegerTokenConverter.CONVERTER_KEY, "(Ljava/lang/String;Ljava/nio/CharBuffer;)LI5/d$a;", "LI5/d$c;", "listener", "k", "(Ljava/lang/String;LI5/d$c;)LI5/d$b;", "LI5/d;", "T", "instance", "l", "(Ljava/lang/String;LI5/d;)LI5/d;", "text", "", "forceLog", "Le7/E;", "g", "(Ljava/lang/String;Z)V", "h", "m", "a", "Ljava/lang/String;", "commandDelimiter", "Ljava/util/concurrent/atomic/AtomicInteger;", "b", "Ljava/util/concurrent/atomic/AtomicInteger;", "nextShellNumber", "Ljava/lang/Process;", "c", "Ljava/lang/Process;", "process", "Ljava/io/PrintWriter;", DateTokenConverter.CONVERTER_KEY, "Ljava/io/PrintWriter;", "shellInput", "LI5/a$b;", "e", "LI5/a$b;", "handler", "Ljava/util/concurrent/ConcurrentLinkedQueue;", "f", "Ljava/util/concurrent/ConcurrentLinkedQueue;", "outputs", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class RootShell {

    /* JADX INFO: renamed from: h */
    public static final Logger2 f5392h = LoggerFactory.f756a.m1215b(Reflection.m34216b(RootShell.class));

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public Process process;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public PrintWriter shellInput;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public b handler;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final String commandDelimiter = "[]///[]";

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final AtomicInteger nextShellNumber = new AtomicInteger(0);

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final ConcurrentLinkedQueue<ShellResult<?>> outputs = new ConcurrentLinkedQueue<>();

    /* JADX INFO: renamed from: I5.a$b */
    /* JADX INFO: compiled from: RootShell.kt */
    @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0082\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\bJ\u0017\u0010\f\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, m34209d2 = {"LI5/a$b;", "Ljava/lang/Thread;", "", "shellNumber", "<init>", "(LI5/a;I)V", "Le7/E;", "run", "()V", "c", "", "line", "b", "(Ljava/lang/String;)V", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public final class b extends Thread {

        /* JADX INFO: renamed from: I5.a$b$a */
        /* JADX INFO: compiled from: RootShell.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "Le7/E;", "a", "(Ljava/lang/String;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<String, Unit> {
            public a() {
                super(1);
            }

            /* JADX INFO: renamed from: a */
            public final void m6350a(String it) {
                Intrinsics3.m34267g(it, "it");
                b.this.m6348b(it);
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(String str) {
                m6350a(str);
                return Unit.f31232a;
            }
        }

        public b(int i10) {
            super("ShellHandler-" + i10);
            setDaemon(true);
        }

        /* JADX INFO: renamed from: b */
        public final void m6348b(String line) {
            Object objPoll;
            if (line.length() > 0) {
                if (!Strings2.m9018P(line, RootShell.this.commandDelimiter, false, 2, null)) {
                    RootShell.this.m6340g(line, false);
                    return;
                }
                RootShell rootShell = RootShell.this;
                synchronized (this) {
                    objPoll = rootShell.outputs.poll();
                    Unit unit = Unit.f31232a;
                }
                ShellResult shellResult = (ShellResult) objPoll;
                if (shellResult != null) {
                    shellResult.mo6363c();
                }
            }
        }

        /* JADX INFO: renamed from: c */
        public final void m6349c() throws Exception {
            try {
                Process process = RootShell.this.process;
                ReadWrite2.m37623c(new BufferedReader(new InputStreamReader(process != null ? process.getInputStream() : null)), new a());
            } catch (Exception e10) {
                String message = e10.getMessage();
                if (message == null || !Strings2.m9018P(message, "Stream closed", false, 2, null)) {
                    throw e10;
                }
            }
            Process process2 = RootShell.this.process;
            Integer numValueOf = process2 != null ? Integer.valueOf(process2.waitFor()) : null;
            if (numValueOf != null && numValueOf.intValue() == 0) {
                return;
            }
            RootShell.this.m6340g("Root shell exited with non-zero exit status: " + numValueOf, true);
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            Logger2 logger2;
            String name;
            StringBuilder sb;
            try {
                m6349c();
                logger2 = RootShell.f5392h;
                name = getName();
                sb = new StringBuilder();
            } catch (Exception e10) {
                RootShell.this.m6340g("Root shell destroyed: " + e10, true);
                logger2 = RootShell.f5392h;
                name = getName();
                sb = new StringBuilder();
            } finally {
                RootShell.f5392h.warn("Root shell \"" + getName() + "\" closed");
                RootShell.this.m6346m();
            }
            sb.append("Root shell \"");
            sb.append(name);
            sb.append("\" closed");
            logger2.warn(sb.toString());
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m6340g(String text, boolean forceLog) {
        ShellResult<?> shellResultPeek;
        synchronized (this) {
            shellResultPeek = this.outputs.peek();
            Intrinsics3.m34266f(shellResultPeek, "peek(...)");
            Unit unit = Unit.f31232a;
        }
        if (shellResultPeek == null) {
            f5392h.warn("Text didn't add to result: " + text);
            return;
        }
        shellResultPeek.mo6361a(text);
        if (forceLog) {
            f5392h.warn("Text added to result: " + text);
        }
    }

    /* JADX INFO: renamed from: h */
    public final void m6341h() {
        Iterator<T> it = this.outputs.iterator();
        while (it.hasNext()) {
            ShellResult<?> shellResultPoll = this.outputs.poll();
            if (shellResultPoll != null) {
                shellResultPoll.cancel(true);
            }
        }
    }

    /* JADX INFO: renamed from: i */
    public final ShellResult.a m6342i(String command, CharBuffer buffer) {
        Intrinsics3.m34267g(command, "command");
        Intrinsics3.m34267g(buffer, "buffer");
        return (ShellResult.a) m6345l(command, new ShellResult.a(buffer));
    }

    /* JADX INFO: renamed from: j */
    public final ShellResult.b m6343j(String command) {
        Intrinsics3.m34267g(command, "command");
        return (ShellResult.b) m6345l(command, new ShellResult.b(null));
    }

    /* JADX INFO: renamed from: k */
    public final ShellResult.b m6344k(String command, ShellResult.c listener) {
        Intrinsics3.m34267g(command, "command");
        Intrinsics3.m34267g(listener, "listener");
        return (ShellResult.b) m6345l(command, new ShellResult.b(listener));
    }

    /* JADX INFO: renamed from: l */
    public final <T extends ShellResult<?>> T m6345l(String command, T instance) {
        synchronized (this) {
            try {
                if (this.process == null) {
                    Process processStart = new ProcessBuilder(new String[0]).command("su").redirectErrorStream(true).start();
                    this.process = processStart;
                    this.shellInput = new PrintWriter(processStart.getOutputStream(), true);
                }
                if (this.handler == null) {
                    b bVar = new b(this.nextShellNumber.incrementAndGet());
                    this.handler = bVar;
                    bVar.start();
                    Logger2 logger2 = f5392h;
                    b bVar2 = this.handler;
                    logger2.warn("Root shell \"" + (bVar2 != null ? bVar2.getName() : null) + "\" started.");
                }
                this.outputs.add(instance);
                PrintWriter printWriter = this.shellInput;
                if (printWriter != null) {
                    printWriter.println(command);
                }
                PrintWriter printWriter2 = this.shellInput;
                if (printWriter2 != null) {
                    printWriter2.println(this.commandDelimiter);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return instance;
    }

    /* JADX INFO: renamed from: m */
    public final void m6346m() {
        synchronized (this) {
            try {
                m6341h();
                Process process = this.process;
                if (process != null) {
                    process.destroy();
                }
                this.process = null;
                this.handler = null;
                Unit unit = Unit.f31232a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
