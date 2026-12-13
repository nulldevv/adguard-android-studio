package p455q7;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import java.io.File;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.Iterator;
import p129M8.Sequence2;
import p323e7.NoWhenBranchMatchedException;
import p323e7.Unit;
import p334f7.AbstractIterator2;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.functions.Function2;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: q7.g, reason: use source file name */
/* JADX INFO: compiled from: FileTreeWalk.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010(\n\u0002\b\u000e\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0003\u0016\u0018\u001aBm\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\u0014\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\u0014\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\t\u0018\u00010\u0006\u0012\u001a\u0010\r\u001a\u0016\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\t\u0018\u00010\u000b\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011B\u001b\b\u0010\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0010\u0010\u0012J\u0016\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00020\u0013H\u0096\u0002¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\"\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\"\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\t\u0018\u00010\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001bR(\u0010\r\u001a\u0016\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\t\u0018\u00010\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 ¨\u0006!"}, m34209d2 = {"Lq7/g;", "LM8/h;", "Ljava/io/File;", "start", "Lq7/h;", "direction", "Lkotlin/Function1;", "", "onEnter", "Le7/E;", "onLeave", "Lkotlin/Function2;", "Ljava/io/IOException;", "onFail", "", "maxDepth", "<init>", "(Ljava/io/File;Lq7/h;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;I)V", "(Ljava/io/File;Lq7/h;)V", "", "iterator", "()Ljava/util/Iterator;", "a", "Ljava/io/File;", "b", "Lq7/h;", "c", "Lkotlin/jvm/functions/Function1;", DateTokenConverter.CONVERTER_KEY, "e", "Lkotlin/jvm/functions/Function2;", "f", "I", "kotlin-stdlib"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class FileTreeWalk implements Sequence2<File> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final File start;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final FileTreeWalk2 direction;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final Function1<File, Boolean> onEnter;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final Function1<File, Unit> onLeave;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final Function2<File, IOException, Unit> onFail;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final int maxDepth;

    /* JADX INFO: renamed from: q7.g$a */
    /* JADX INFO: compiled from: FileTreeWalk.kt */
    @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\"\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m34209d2 = {"Lq7/g$a;", "Lq7/g$c;", "Ljava/io/File;", "rootDir", "<init>", "(Ljava/io/File;)V", "kotlin-stdlib"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static abstract class a extends c {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(File rootDir) {
            super(rootDir);
            Intrinsics3.m34267g(rootDir, "rootDir");
        }
    }

    /* JADX INFO: renamed from: q7.g$b */
    /* JADX INFO: compiled from: FileTreeWalk.kt */
    @Metadata(m34208d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0082\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0003\u0006\u0013\u0014B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0014¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0012\u0010\f\u001a\u0004\u0018\u00010\u0002H\u0082\u0010¢\u0006\u0004\b\f\u0010\rR\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u0015"}, m34209d2 = {"Lq7/g$b;", "Lf7/b;", "Ljava/io/File;", "<init>", "(Lq7/g;)V", "Le7/E;", "a", "()V", "root", "Lq7/g$a;", "e", "(Ljava/io/File;)Lq7/g$a;", "g", "()Ljava/io/File;", "Ljava/util/ArrayDeque;", "Lq7/g$c;", "j", "Ljava/util/ArrayDeque;", "state", "b", "c", "kotlin-stdlib"}, m34210k = 1, m34211mv = {1, 9, 0})
    public final class b extends AbstractIterator2<File> {

        /* JADX INFO: renamed from: j, reason: from kotlin metadata */
        public final ArrayDeque<c> state;

        /* JADX INFO: renamed from: q7.g$b$a */
        /* JADX INFO: compiled from: FileTreeWalk.kt */
        @Metadata(m34208d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\b\u0082\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0011\u0010\u0006\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007R\u0016\u0010\n\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0006\u0010\tR\u001e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0016\u0010\u0012\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0016\u0010\u0014\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\t¨\u0006\u0015"}, m34209d2 = {"Lq7/g$b$a;", "Lq7/g$a;", "Ljava/io/File;", "rootDir", "<init>", "(Lq7/g$b;Ljava/io/File;)V", "b", "()Ljava/io/File;", "", "Z", "rootVisited", "", "c", "[Ljava/io/File;", "fileList", "", DateTokenConverter.CONVERTER_KEY, "I", "fileIndex", "e", "failed", "kotlin-stdlib"}, m34210k = 1, m34211mv = {1, 9, 0})
        public final class a extends a {

            /* JADX INFO: renamed from: b, reason: from kotlin metadata */
            public boolean rootVisited;

            /* JADX INFO: renamed from: c, reason: from kotlin metadata */
            public File[] fileList;

            /* JADX INFO: renamed from: d, reason: from kotlin metadata */
            public int fileIndex;

            /* JADX INFO: renamed from: e, reason: from kotlin metadata */
            public boolean failed;

            /* JADX INFO: renamed from: f */
            public final /* synthetic */ b f39456f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(b bVar, File rootDir) {
                super(rootDir);
                Intrinsics3.m34267g(rootDir, "rootDir");
                this.f39456f = bVar;
            }

            @Override // p455q7.FileTreeWalk.c
            /* JADX INFO: renamed from: b */
            public File mo37593b() {
                if (!this.failed && this.fileList == null) {
                    Function1 function1 = FileTreeWalk.this.onEnter;
                    if (function1 != null && !((Boolean) function1.invoke(getRoot())).booleanValue()) {
                        return null;
                    }
                    File[] fileArrListFiles = getRoot().listFiles();
                    this.fileList = fileArrListFiles;
                    if (fileArrListFiles == null) {
                        Function2 function2 = FileTreeWalk.this.onFail;
                        if (function2 != null) {
                            function2.mo40893invoke(getRoot(), new C10012a(getRoot(), null, "Cannot list files in a directory", 2, null));
                        }
                        this.failed = true;
                    }
                }
                File[] fileArr = this.fileList;
                if (fileArr != null) {
                    int i10 = this.fileIndex;
                    Intrinsics3.m34264d(fileArr);
                    if (i10 < fileArr.length) {
                        File[] fileArr2 = this.fileList;
                        Intrinsics3.m34264d(fileArr2);
                        int i11 = this.fileIndex;
                        this.fileIndex = i11 + 1;
                        return fileArr2[i11];
                    }
                }
                if (!this.rootVisited) {
                    this.rootVisited = true;
                    return getRoot();
                }
                Function1 function3 = FileTreeWalk.this.onLeave;
                if (function3 != null) {
                    function3.invoke(getRoot());
                }
                return null;
            }
        }

        /* JADX INFO: renamed from: q7.g$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: FileTreeWalk.kt */
        @Metadata(m34208d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0082\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0011\u0010\u0006\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007R\u0016\u0010\n\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0006\u0010\t¨\u0006\u000b"}, m34209d2 = {"Lq7/g$b$b;", "Lq7/g$c;", "Ljava/io/File;", "rootFile", "<init>", "(Lq7/g$b;Ljava/io/File;)V", "b", "()Ljava/io/File;", "", "Z", "visited", "kotlin-stdlib"}, m34210k = 1, m34211mv = {1, 9, 0})
        public final class C11677b extends c {

            /* JADX INFO: renamed from: b, reason: from kotlin metadata */
            public boolean visited;

            /* JADX INFO: renamed from: c */
            public final /* synthetic */ b f39458c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C11677b(b bVar, File rootFile) {
                super(rootFile);
                Intrinsics3.m34267g(rootFile, "rootFile");
                this.f39458c = bVar;
            }

            @Override // p455q7.FileTreeWalk.c
            /* JADX INFO: renamed from: b */
            public File mo37593b() {
                if (this.visited) {
                    return null;
                }
                this.visited = true;
                return getRoot();
            }
        }

        /* JADX INFO: renamed from: q7.g$b$c */
        /* JADX INFO: compiled from: FileTreeWalk.kt */
        @Metadata(m34208d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\b\u0082\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0011\u0010\u0006\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007R\u0016\u0010\n\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0006\u0010\tR\u001e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0016\u0010\u0012\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, m34209d2 = {"Lq7/g$b$c;", "Lq7/g$a;", "Ljava/io/File;", "rootDir", "<init>", "(Lq7/g$b;Ljava/io/File;)V", "b", "()Ljava/io/File;", "", "Z", "rootVisited", "", "c", "[Ljava/io/File;", "fileList", "", DateTokenConverter.CONVERTER_KEY, "I", "fileIndex", "kotlin-stdlib"}, m34210k = 1, m34211mv = {1, 9, 0})
        public final class c extends a {

            /* JADX INFO: renamed from: b, reason: from kotlin metadata */
            public boolean rootVisited;

            /* JADX INFO: renamed from: c, reason: from kotlin metadata */
            public File[] fileList;

            /* JADX INFO: renamed from: d, reason: from kotlin metadata */
            public int fileIndex;

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ b f39462e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(b bVar, File rootDir) {
                super(rootDir);
                Intrinsics3.m34267g(rootDir, "rootDir");
                this.f39462e = bVar;
            }

            /* JADX WARN: Code restructure failed: missing block: B:30:0x007f, code lost:
            
                if (r0.length == 0) goto L31;
             */
            @Override // p455q7.FileTreeWalk.c
            /* JADX INFO: renamed from: b */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public java.io.File mo37593b() {
                /*
                    r10 = this;
                    boolean r0 = r10.rootVisited
                    r1 = 0
                    if (r0 != 0) goto L28
                    q7.g$b r0 = r10.f39462e
                    q7.g r0 = p455q7.FileTreeWalk.this
                    kotlin.jvm.functions.Function1 r0 = p455q7.FileTreeWalk.m37587e(r0)
                    if (r0 == 0) goto L20
                    java.io.File r2 = r10.getRoot()
                    java.lang.Object r0 = r0.invoke(r2)
                    java.lang.Boolean r0 = (java.lang.Boolean) r0
                    boolean r0 = r0.booleanValue()
                    if (r0 != 0) goto L20
                    return r1
                L20:
                    r0 = 1
                    r10.rootVisited = r0
                    java.io.File r0 = r10.getRoot()
                    return r0
                L28:
                    java.io.File[] r0 = r10.fileList
                    if (r0 == 0) goto L47
                    int r2 = r10.fileIndex
                    p568kotlin.jvm.internal.Intrinsics3.m34264d(r0)
                    int r0 = r0.length
                    if (r2 >= r0) goto L35
                    goto L47
                L35:
                    q7.g$b r0 = r10.f39462e
                    q7.g r0 = p455q7.FileTreeWalk.this
                    kotlin.jvm.functions.Function1 r0 = p455q7.FileTreeWalk.m37589g(r0)
                    if (r0 == 0) goto L46
                    java.io.File r2 = r10.getRoot()
                    r0.invoke(r2)
                L46:
                    return r1
                L47:
                    java.io.File[] r0 = r10.fileList
                    if (r0 != 0) goto L93
                    java.io.File r0 = r10.getRoot()
                    java.io.File[] r0 = r0.listFiles()
                    r10.fileList = r0
                    if (r0 != 0) goto L77
                    q7.g$b r0 = r10.f39462e
                    q7.g r0 = p455q7.FileTreeWalk.this
                    kotlin.jvm.functions.Function2 r0 = p455q7.FileTreeWalk.m37588f(r0)
                    if (r0 == 0) goto L77
                    java.io.File r2 = r10.getRoot()
                    q7.a r9 = new q7.a
                    java.io.File r4 = r10.getRoot()
                    r7 = 2
                    r8 = 0
                    r5 = 0
                    java.lang.String r6 = "Cannot list files in a directory"
                    r3 = r9
                    r3.<init>(r4, r5, r6, r7, r8)
                    r0.mo40893invoke(r2, r9)
                L77:
                    java.io.File[] r0 = r10.fileList
                    if (r0 == 0) goto L81
                    p568kotlin.jvm.internal.Intrinsics3.m34264d(r0)
                    int r0 = r0.length
                    if (r0 != 0) goto L93
                L81:
                    q7.g$b r0 = r10.f39462e
                    q7.g r0 = p455q7.FileTreeWalk.this
                    kotlin.jvm.functions.Function1 r0 = p455q7.FileTreeWalk.m37589g(r0)
                    if (r0 == 0) goto L92
                    java.io.File r2 = r10.getRoot()
                    r0.invoke(r2)
                L92:
                    return r1
                L93:
                    java.io.File[] r0 = r10.fileList
                    p568kotlin.jvm.internal.Intrinsics3.m34264d(r0)
                    int r1 = r10.fileIndex
                    int r2 = r1 + 1
                    r10.fileIndex = r2
                    r0 = r0[r1]
                    return r0
                */
                throw new UnsupportedOperationException("Method not decompiled: p455q7.FileTreeWalk.b.c.mo37593b():java.io.File");
            }
        }

        /* JADX INFO: renamed from: q7.g$b$d */
        /* JADX INFO: compiled from: FileTreeWalk.kt */
        @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
        public /* synthetic */ class d {

            /* JADX INFO: renamed from: a */
            public static final /* synthetic */ int[] f39463a;

            static {
                int[] iArr = new int[FileTreeWalk2.values().length];
                try {
                    iArr[FileTreeWalk2.TOP_DOWN.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[FileTreeWalk2.BOTTOM_UP.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                f39463a = iArr;
            }
        }

        public b() {
            ArrayDeque<c> arrayDeque = new ArrayDeque<>();
            this.state = arrayDeque;
            if (FileTreeWalk.this.start.isDirectory()) {
                arrayDeque.push(m37591e(FileTreeWalk.this.start));
            } else if (FileTreeWalk.this.start.isFile()) {
                arrayDeque.push(new C11677b(this, FileTreeWalk.this.start));
            } else {
                m28335b();
            }
        }

        @Override // p334f7.AbstractIterator2
        /* JADX INFO: renamed from: a */
        public void mo4472a() {
            File fileM37592g = m37592g();
            if (fileM37592g != null) {
                m28336c(fileM37592g);
            } else {
                m28335b();
            }
        }

        /* JADX INFO: renamed from: e */
        public final a m37591e(File root) {
            int i10 = d.f39463a[FileTreeWalk.this.direction.ordinal()];
            if (i10 == 1) {
                return new c(this, root);
            }
            if (i10 == 2) {
                return new a(this, root);
            }
            throw new NoWhenBranchMatchedException();
        }

        /* JADX INFO: renamed from: g */
        public final File m37592g() {
            while (true) {
                c cVarPeek = this.state.peek();
                if (cVarPeek == null) {
                    return null;
                }
                File fileMo37593b = cVarPeek.mo37593b();
                if (fileMo37593b == null) {
                    this.state.pop();
                } else {
                    if (Intrinsics3.m34262b(fileMo37593b, cVarPeek.getRoot()) || !fileMo37593b.isDirectory() || this.state.size() >= FileTreeWalk.this.maxDepth) {
                        return fileMo37593b;
                    }
                    this.state.push(m37591e(fileMo37593b));
                }
            }
        }
    }

    /* JADX INFO: renamed from: q7.g$c */
    /* JADX INFO: compiled from: FileTreeWalk.kt */
    @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\"\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0011\u0010\u0006\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\b\u0010\u0007¨\u0006\n"}, m34209d2 = {"Lq7/g$c;", "", "Ljava/io/File;", "root", "<init>", "(Ljava/io/File;)V", "b", "()Ljava/io/File;", "a", "Ljava/io/File;", "kotlin-stdlib"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static abstract class c {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final File root;

        public c(File root) {
            Intrinsics3.m34267g(root, "root");
            this.root = root;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final File getRoot() {
            return this.root;
        }

        /* JADX INFO: renamed from: b */
        public abstract File mo37593b();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public FileTreeWalk(File file, FileTreeWalk2 fileTreeWalk2, Function1<? super File, Boolean> function1, Function1<? super File, Unit> function2, Function2<? super File, ? super IOException, Unit> function3, int i10) {
        this.start = file;
        this.direction = fileTreeWalk2;
        this.onEnter = function1;
        this.onLeave = function2;
        this.onFail = function3;
        this.maxDepth = i10;
    }

    @Override // p129M8.Sequence2
    public Iterator<File> iterator() {
        return new b();
    }

    public /* synthetic */ FileTreeWalk(File file, FileTreeWalk2 fileTreeWalk2, Function1 function1, Function1 function2, Function2 function3, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(file, (i11 & 2) != 0 ? FileTreeWalk2.TOP_DOWN : fileTreeWalk2, function1, function2, function3, (i11 & 32) != 0 ? Integer.MAX_VALUE : i10);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FileTreeWalk(File start, FileTreeWalk2 direction) {
        this(start, direction, null, null, null, 0, 32, null);
        Intrinsics3.m34267g(start, "start");
        Intrinsics3.m34267g(direction, "direction");
    }
}
