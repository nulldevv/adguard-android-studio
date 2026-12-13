package p120M;

import android.net.Uri;
import androidx.core.os.EnvironmentCompat;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import kotlin.Logger2;
import kotlin.LoggerFactory;
import p016B5.FileType;
import p130N.Manifest_V2;
import p139N8.Charsets;
import p139N8.StringsJVM;
import p160Q.ImpExFileExtension;
import p234X3.JsonSerializer2;
import p291c4.DeserializedJsonView;
import p323e7.NoWhenBranchMatchedException;
import p323e7.Unit;
import p334f7.Collections4;
import p382k0.TimelineTerminal;
import p393l0.ZipperExtensions;
import p397l4.InterfaceC9494c;
import p419n4.TimelinePoint;
import p455q7.Closeable;
import p455q7.ReadWrite2;
import p455q7.Utils4;
import p463r4.AndroidZipperFactory;
import p488t7.InterfaceC10177a;
import p560U3.TablePrinterPackager;
import p560U3.TablePrinterPackager2;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.functions.Function2;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: M.h, reason: use source file name */
/* JADX INFO: compiled from: TimelinePointIdentificationAssistantImpl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u001f2\u00020\u0001:\u0001\u0012B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J7\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J+\u0010\u001a\u001a\u00020\u00192\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0017\u001a\u00020\u00162\b\u0010\u0018\u001a\u0004\u0018\u00010\u000fH\u0002¢\u0006\u0004\b\u001a\u0010\u001bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u001cR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001e¨\u0006 "}, m34209d2 = {"LM/h;", "LM/g;", "Lr4/b;", "zipperFactory", "LX3/c;", "jsonSerializer", "<init>", "(Lr4/b;LX3/c;)V", "Ll4/c;", "fsAdapter", "Landroid/net/Uri;", "uri", "LQ/d;", "extension", "", "Lk0/b;", "terminals", "", "a", "(Ll4/c;Landroid/net/Uri;LQ/d;Ljava/util/List;)Ljava/lang/Integer;", "LN/a;", "manifest", "", "json", "terminal", "Le7/E;", "e", "(LN/a;Ljava/lang/String;Lk0/b;)V", "Lr4/b;", "b", "LX3/c;", "c", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class TimelinePointIdentificationAssistantImpl implements TimelinePointIdentificationAssistant {

    /* JADX INFO: renamed from: d */
    public static final Logger2 f6722d = LoggerFactory.f756a.m1215b(Reflection.m34216b(TimelinePointIdentificationAssistantImpl.class));

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final AndroidZipperFactory zipperFactory;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final JsonSerializer2 jsonSerializer;

    /* JADX INFO: renamed from: M.h$b */
    /* JADX INFO: compiled from: TimelinePointIdentificationAssistantImpl.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f6725a;

        static {
            int[] iArr = new int[ImpExFileExtension.values().length];
            try {
                iArr[ImpExFileExtension.Json.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ImpExFileExtension.Zip.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f6725a = iArr;
        }
    }

    /* JADX INFO: renamed from: M.h$c */
    /* JADX INFO: compiled from: TimelinePointIdentificationAssistantImpl.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/a;", "root", "", "a", "(Lc4/a;)Ljava/lang/Integer;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class c extends Lambda implements Function1<DeserializedJsonView, Integer> {

        /* JADX INFO: renamed from: e */
        public static final c f6726e = new c();

        public c() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Integer invoke(DeserializedJsonView root) {
            Intrinsics3.m34267g(root, "root");
            return root.mo13964b("schemeVersion");
        }
    }

    /* JADX INFO: renamed from: M.h$d */
    /* JADX INFO: compiled from: TimelinePointIdentificationAssistantImpl.kt */
    @Metadata(m34208d1 = {"\u0000\u0018\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, m34209d2 = {"", "path", "Lkotlin/Function0;", "", "readBytes", "", "a", "(Ljava/lang/String;Lt7/a;)Ljava/lang/Integer;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class d extends Lambda implements Function2<String, InterfaceC10177a<? extends byte[]>, Integer> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ List<TimelineTerminal> f6728i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public d(List<? extends TimelineTerminal> list) {
            super(2);
            this.f6728i = list;
        }

        @Override // p568kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Integer mo40893invoke(String path, InterfaceC10177a<byte[]> readBytes) {
            Object next;
            Intrinsics3.m34267g(path, "path");
            Intrinsics3.m34267g(readBytes, "readBytes");
            if (!Intrinsics3.m34262b(Utils4.m37617m(new File(path)), FileType.Manifest.getExtension())) {
                TimelinePointIdentificationAssistantImpl.f6722d.error("Wrong extension found " + Utils4.m37617m(new File(path)) + ", expected '" + FileType.Zip.getExtension() + "'");
                return null;
            }
            String strM8990r = StringsJVM.m8990r(readBytes.invoke());
            Manifest_V2 manifest_V2 = (Manifest_V2) TimelinePointIdentificationAssistantImpl.this.jsonSerializer.mo13517b(strM8990r, new Manifest_V2());
            if (manifest_V2 == null) {
                TimelinePointIdentificationAssistantImpl.f6722d.error("Failed to read json " + strM8990r);
                return null;
            }
            Integer id = manifest_V2.getId();
            if (id == null) {
                TimelinePointIdentificationAssistantImpl.f6722d.error("Id key not found for json " + strM8990r);
                return null;
            }
            int iIntValue = id.intValue();
            Iterator<T> it = this.f6728i.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (((TimelineTerminal) next).getId() != iIntValue);
            TimelineTerminal timelineTerminal = (TimelineTerminal) next;
            if (timelineTerminal != null) {
                TimelinePointIdentificationAssistantImpl.this.m7801e(manifest_V2, strM8990r, timelineTerminal);
                return id;
            }
            TimelinePointIdentificationAssistantImpl.f6722d.error("Terminal not found for json " + strM8990r);
            return null;
        }
    }

    /* JADX INFO: renamed from: M.h$e */
    /* JADX INFO: compiled from: TimelinePointIdentificationAssistantImpl.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "Le7/E;", "a", "(Ljava/lang/String;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class e extends Lambda implements Function1<String, Unit> {

        /* JADX INFO: renamed from: e */
        public static final e f6729e = new e();

        public e() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m7804a(String it) {
            Intrinsics3.m34267g(it, "it");
            TimelinePointIdentificationAssistantImpl.f6722d.info("Manifest V2 found during Timeline point identification: " + it);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(String str) {
            m7804a(str);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: M.h$f */
    /* JADX INFO: compiled from: TimelinePointIdentificationAssistantImpl.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LU3/e;", "Le7/E;", "a", "(LU3/e;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class f extends Lambda implements Function1<TablePrinterPackager, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ TimelineTerminal f6730e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Manifest_V2 f6731i;

        /* JADX INFO: renamed from: M.h$f$a */
        /* JADX INFO: compiled from: TimelinePointIdentificationAssistantImpl.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, m34209d2 = {"<anonymous>", "", "", "invoke"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
        public static final class a extends Lambda implements InterfaceC10177a<List<? extends String>> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ TimelineTerminal f6732e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(TimelineTerminal timelineTerminal) {
                super(0);
                this.f6732e = timelineTerminal;
            }

            @Override // p488t7.InterfaceC10177a
            public final List<? extends String> invoke() {
                String string;
                TimelineTerminal timelineTerminal = this.f6732e;
                if (timelineTerminal == null || (string = Integer.valueOf(timelineTerminal.getId()).toString()) == null) {
                    string = EnvironmentCompat.MEDIA_UNKNOWN;
                }
                return Collections4.m28627p("Terminal ID", string);
            }
        }

        /* JADX INFO: renamed from: M.h$f$b */
        /* JADX INFO: compiled from: TimelinePointIdentificationAssistantImpl.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, m34209d2 = {"<anonymous>", "", "", "invoke"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
        public static final class b extends Lambda implements InterfaceC10177a<List<? extends String>> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ TimelineTerminal f6733e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(TimelineTerminal timelineTerminal) {
                super(0);
                this.f6733e = timelineTerminal;
            }

            @Override // p488t7.InterfaceC10177a
            public final List<? extends String> invoke() {
                String string;
                TimelinePoint point;
                TimelineTerminal timelineTerminal = this.f6733e;
                if (timelineTerminal == null || (point = timelineTerminal.getPoint()) == null || (string = Integer.valueOf(point.getId()).toString()) == null) {
                    string = EnvironmentCompat.MEDIA_UNKNOWN;
                }
                return Collections4.m28627p("Timeline point ID", string);
            }
        }

        /* JADX INFO: renamed from: M.h$f$c */
        /* JADX INFO: compiled from: TimelinePointIdentificationAssistantImpl.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, m34209d2 = {"<anonymous>", "", "", "invoke"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
        public static final class c extends Lambda implements InterfaceC10177a<List<? extends String>> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ Manifest_V2 f6734e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(Manifest_V2 manifest_V2) {
                super(0);
                this.f6734e = manifest_V2;
            }

            @Override // p488t7.InterfaceC10177a
            public final List<? extends String> invoke() {
                String version = this.f6734e.getVersion();
                if (version == null) {
                    version = EnvironmentCompat.MEDIA_UNKNOWN;
                }
                return Collections4.m28627p("App version", version);
            }
        }

        /* JADX INFO: renamed from: M.h$f$d */
        /* JADX INFO: compiled from: TimelinePointIdentificationAssistantImpl.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, m34209d2 = {"<anonymous>", "", "", "invoke"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
        public static final class d extends Lambda implements InterfaceC10177a<List<? extends String>> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ Manifest_V2 f6735e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public d(Manifest_V2 manifest_V2) {
                super(0);
                this.f6735e = manifest_V2;
            }

            @Override // p488t7.InterfaceC10177a
            public final List<? extends String> invoke() {
                String string;
                Date dateExported = this.f6735e.getDateExported();
                if (dateExported == null || (string = dateExported.toString()) == null) {
                    string = EnvironmentCompat.MEDIA_UNKNOWN;
                }
                return Collections4.m28627p("Date when settings exported", string);
            }
        }

        /* JADX INFO: renamed from: M.h$f$e */
        /* JADX INFO: compiled from: TimelinePointIdentificationAssistantImpl.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, m34209d2 = {"<anonymous>", "", "", "invoke"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
        public static final class e extends Lambda implements InterfaceC10177a<List<? extends String>> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ Manifest_V2 f6736e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public e(Manifest_V2 manifest_V2) {
                super(0);
                this.f6736e = manifest_V2;
            }

            @Override // p488t7.InterfaceC10177a
            public final List<? extends String> invoke() {
                String platform = this.f6736e.getPlatform();
                if (platform == null) {
                    platform = EnvironmentCompat.MEDIA_UNKNOWN;
                }
                return Collections4.m28627p("Platform", platform);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(TimelineTerminal timelineTerminal, Manifest_V2 manifest_V2) {
            super(1);
            this.f6730e = timelineTerminal;
            this.f6731i = manifest_V2;
        }

        /* JADX INFO: renamed from: a */
        public final void m7805a(TablePrinterPackager tablePrinter) {
            Intrinsics3.m34267g(tablePrinter, "$this$tablePrinter");
            tablePrinter.m11787h("Meta of the file with settings to import");
            tablePrinter.m11788i(new a(this.f6730e));
            tablePrinter.m11788i(new b(this.f6730e));
            tablePrinter.m11788i(new c(this.f6731i));
            tablePrinter.m11788i(new d(this.f6731i));
            tablePrinter.m11788i(new e(this.f6731i));
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(TablePrinterPackager tablePrinterPackager) {
            m7805a(tablePrinterPackager);
            return Unit.f31232a;
        }
    }

    public TimelinePointIdentificationAssistantImpl(AndroidZipperFactory zipperFactory, JsonSerializer2 jsonSerializer) {
        Intrinsics3.m34267g(zipperFactory, "zipperFactory");
        Intrinsics3.m34267g(jsonSerializer, "jsonSerializer");
        this.zipperFactory = zipperFactory;
        this.jsonSerializer = jsonSerializer;
    }

    @Override // p120M.TimelinePointIdentificationAssistant
    /* JADX INFO: renamed from: a */
    public Integer mo7797a(InterfaceC9494c fsAdapter, Uri uri, ImpExFileExtension extension, List<? extends TimelineTerminal> terminals) throws IOException {
        Intrinsics3.m34267g(fsAdapter, "fsAdapter");
        Intrinsics3.m34267g(uri, "uri");
        Intrinsics3.m34267g(extension, "extension");
        Intrinsics3.m34267g(terminals, "terminals");
        int i10 = b.f6725a[extension.ordinal()];
        if (i10 != 1) {
            if (i10 == 2) {
                return (Integer) ZipperExtensions.m34305a(this.zipperFactory.mo37738a(fsAdapter), f6722d, uri, new d(terminals));
            }
            throw new NoWhenBranchMatchedException();
        }
        InputStream inputStreamMo9406c = fsAdapter.mo9406c(uri);
        if (inputStreamMo9406c != null) {
            try {
                String strM37626f = ReadWrite2.m37626f(new InputStreamReader(inputStreamMo9406c, Charsets.UTF_8));
                Closeable.m37581a(inputStreamMo9406c, null);
                if (strM37626f != null) {
                    Integer num = (Integer) this.jsonSerializer.mo13516a(strM37626f, c.f6726e);
                    if (num != null) {
                        return num;
                    }
                    f6722d.error("SchemeVersion not found for given json");
                }
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    Closeable.m37581a(inputStreamMo9406c, th);
                    throw th2;
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: e */
    public final void m7801e(Manifest_V2 manifest, String json, TimelineTerminal terminal) {
        if (manifest != null) {
            TablePrinterPackager2.m11789a(Collections4.m28627p("Name", "Value"), e.f6729e, new f(terminal, manifest));
            return;
        }
        f6722d.warn("Manifest V2 found but can't be deserialized, json:\n " + json);
    }
}
