package p310g0;

import android.content.Context;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.util.Map;
import p016B6.InterfaceC0107a;
import p238a3.JsonDeserializable;
import p238a3.JsonSerializer2;
import p293e3.ObjectValueMapDeserializers;
import p293e3.ObjectValueMapDeserializers2;
import p393o3.InterfaceC6790a;
import p402p2.Threading;
import p451u1.C7239c;
import p453u3.AndroidZipperFactory;
import p461v1.NameDesc_N85_7efee084;
import p509F2.Logger2;
import p509F2.LoggerFactory;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: g0.c, reason: use source file name */
/* JADX INFO: compiled from: TimelineTerminal_N85.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 $2\u00020\u0001:\u0001%B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R6\u0010 \u001a$\u0012 \u0012\u001e\u0012\u0004\u0012\u00020\u001a\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u001c0\u00190\u0019j\u0002`\u001d0\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR6\u0010#\u001a$\u0012 \u0012\u001e\u0012\u0004\u0012\u00020\u001a\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u001c0\u00190\u0019j\u0002`!0\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010\u001f¨\u0006&"}, m19802d2 = {"Lg0/c;", "Lg0/g;", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Lo3/a;", "fsAdapter", "Lu3/b;", "zipperFactory", "La3/c;", "jsonSerializer", "Lp2/M;", "threading", "<init>", "(Landroid/content/Context;Lo3/a;Lu3/b;La3/c;Lp2/M;)V", "h", "Landroid/content/Context;", IntegerTokenConverter.CONVERTER_KEY, "Lo3/a;", "j", "Lu3/b;", "k", "La3/c;", "l", "Lp2/M;", "La3/a;", "", "", "", "Lv1/a;", "Lcom/adguard/android/management/impex/terminal/FiltersI18Dto_7efee084;", "m", "La3/a;", "filtersI18DtoAdapter", "Lcom/adguard/android/management/impex/terminal/FiltersTagI18Dto_7efee084;", "n", "filtersTagI18DtoAdapter", "o", "a", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class TimelineTerminal_N85 extends TimelineZipTerminal {

    /* JADX INFO: renamed from: p */
    public static final Logger2 f13293p = LoggerFactory.f1319a.m1582b(Reflection.m19809b(TimelineTerminal_N85.class));

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public final Context context;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final InterfaceC6790a fsAdapter;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final AndroidZipperFactory zipperFactory;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public final JsonSerializer2 jsonSerializer;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public final Threading threading;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public final JsonDeserializable<Map<Integer, Map<String, NameDesc_N85_7efee084>>> filtersI18DtoAdapter;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public final JsonDeserializable<Map<Integer, Map<String, NameDesc_N85_7efee084>>> filtersTagI18DtoAdapter;

    /* JADX INFO: renamed from: g0.c$b */
    /* JADX INFO: compiled from: TimelineTerminal_N85.kt */
    @Metadata(m19801d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m19802d2 = {"La3/a;", "", "", "Lv1/a;", "a", "()La3/a;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class b extends Lambda implements InterfaceC0107a<JsonDeserializable<Map<String, ? extends NameDesc_N85_7efee084>>> {

        /* JADX INFO: renamed from: e */
        public static final b f13301e = new b();

        /* JADX INFO: renamed from: g0.c$b$a */
        /* JADX INFO: compiled from: TimelineTerminal_N85.kt */
        @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m19802d2 = {"La3/a;", "Lv1/a;", "a", "()La3/a;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC0107a<JsonDeserializable<NameDesc_N85_7efee084>> {

            /* JADX INFO: renamed from: e */
            public static final a f13302e = new a();

            public a() {
                super(0);
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final JsonDeserializable<NameDesc_N85_7efee084> invoke() {
                return NameDesc_N85_7efee084.INSTANCE;
            }
        }

        public b() {
            super(0);
        }

        @Override // p016B6.InterfaceC0107a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final JsonDeserializable<Map<String, NameDesc_N85_7efee084>> invoke() {
            return new ObjectValueMapDeserializers2(a.f13302e);
        }
    }

    /* JADX INFO: renamed from: g0.c$c */
    /* JADX INFO: compiled from: TimelineTerminal_N85.kt */
    @Metadata(m19801d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m19802d2 = {"La3/a;", "", "", "Lv1/a;", "a", "()La3/a;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class c extends Lambda implements InterfaceC0107a<JsonDeserializable<Map<String, ? extends NameDesc_N85_7efee084>>> {

        /* JADX INFO: renamed from: e */
        public static final c f13303e = new c();

        /* JADX INFO: renamed from: g0.c$c$a */
        /* JADX INFO: compiled from: TimelineTerminal_N85.kt */
        @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m19802d2 = {"La3/a;", "Lv1/a;", "a", "()La3/a;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC0107a<JsonDeserializable<NameDesc_N85_7efee084>> {

            /* JADX INFO: renamed from: e */
            public static final a f13304e = new a();

            public a() {
                super(0);
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final JsonDeserializable<NameDesc_N85_7efee084> invoke() {
                return NameDesc_N85_7efee084.INSTANCE;
            }
        }

        public c() {
            super(0);
        }

        @Override // p016B6.InterfaceC0107a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final JsonDeserializable<Map<String, NameDesc_N85_7efee084>> invoke() {
            return new ObjectValueMapDeserializers2(a.f13304e);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TimelineTerminal_N85(Context context, InterfaceC6790a fsAdapter, AndroidZipperFactory zipperFactory, JsonSerializer2 jsonSerializer, Threading threading) {
        super(85, new C7239c(), zipperFactory.mo25107a(fsAdapter));
        Intrinsics.m19859f(context, "context");
        Intrinsics.m19859f(fsAdapter, "fsAdapter");
        Intrinsics.m19859f(zipperFactory, "zipperFactory");
        Intrinsics.m19859f(jsonSerializer, "jsonSerializer");
        Intrinsics.m19859f(threading, "threading");
        this.context = context;
        this.fsAdapter = fsAdapter;
        this.zipperFactory = zipperFactory;
        this.jsonSerializer = jsonSerializer;
        this.threading = threading;
        this.filtersI18DtoAdapter = new ObjectValueMapDeserializers(b.f13301e);
        this.filtersTagI18DtoAdapter = new ObjectValueMapDeserializers(c.f13303e);
    }
}
