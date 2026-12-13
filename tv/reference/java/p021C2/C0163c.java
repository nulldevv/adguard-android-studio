package p021C2;

import ch.qos.logback.core.joran.action.Action;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import java.io.File;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: C2.c */
/* JADX INFO: compiled from: File.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J7\u0010\n\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0006*\u00020\u00002\u0006\u0010\u0007\u001a\u00028\u00002\u0014\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0000\u0012\u0006\u0012\u0004\u0018\u00018\u00000\bH\u0002¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0013\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0017\u001a\u00020\u00148F¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u001a\u001a\u00020\u00188F¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0019¨\u0006\u001b"}, m19802d2 = {"LC2/c;", "", "", "path", "<init>", "(Ljava/lang/String;)V", "T", "defaultValue", "Lkotlin/Function1;", "payload", "c", "(LC2/c;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "a", "Ljava/lang/String;", DateTokenConverter.CONVERTER_KEY, "()Ljava/lang/String;", "Ljava/io/File;", "b", "Ljava/io/File;", Action.FILE_ATTRIBUTE, "", "e", "()Z", "isFile", "", "()J", "fileSize", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class C0163c {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final String path;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final File file;

    /* JADX INFO: renamed from: C2.c$a */
    /* JADX INFO: compiled from: File.android.kt */
    @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m19802d2 = {"LC2/c;", "", "a", "(LC2/c;)Ljava/lang/Long;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class a extends Lambda implements Function1<C0163c, Long> {

        /* JADX INFO: renamed from: e */
        public static final a f469e = new a();

        public a() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Long invoke(C0163c getNotNullValueSafe) {
            Intrinsics.m19859f(getNotNullValueSafe, "$this$getNotNullValueSafe");
            return Long.valueOf(getNotNullValueSafe.file.length());
        }
    }

    /* JADX INFO: renamed from: C2.c$b */
    /* JADX INFO: compiled from: File.android.kt */
    @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m19802d2 = {"LC2/c;", "", "a", "(LC2/c;)Ljava/lang/Boolean;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class b extends Lambda implements Function1<C0163c, Boolean> {

        /* JADX INFO: renamed from: e */
        public static final b f470e = new b();

        public b() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(C0163c getNotNullValueSafe) {
            Intrinsics.m19859f(getNotNullValueSafe, "$this$getNotNullValueSafe");
            return Boolean.valueOf(getNotNullValueSafe.file.isFile());
        }
    }

    public C0163c(String path) {
        Intrinsics.m19859f(path, "path");
        this.path = path;
        this.file = new File(path);
    }

    /* JADX INFO: renamed from: b */
    public final long m604b() {
        return ((Number) m605c(this, 0L, a.f469e)).longValue();
    }

    /* JADX INFO: renamed from: c */
    public final <T> T m605c(C0163c c0163c, T t9, Function1<? super C0163c, ? extends T> function1) {
        try {
            T tInvoke = function1.invoke(c0163c);
            return tInvoke == null ? t9 : tInvoke;
        } catch (Throwable unused) {
            return t9;
        }
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getPath() {
        return this.path;
    }

    /* JADX INFO: renamed from: e */
    public final boolean m607e() {
        return ((Boolean) m605c(this, Boolean.FALSE, b.f470e)).booleanValue();
    }
}
