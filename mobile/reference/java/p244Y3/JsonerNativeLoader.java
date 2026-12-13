package p244Y3;

import ch.qos.logback.core.joran.action.Action;
import p323e7.Unit;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.FunctionReferenceImpl;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: Y3.a, reason: use source file name */
/* JADX INFO: compiled from: JsonerNativeLoader.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0005\u0010\u0003J/\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0014\b\u0002\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00040\bH\u0000¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\r\u001a\u0004\u0018\u00010\nH\u0000¢\u0006\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0013\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0014"}, m34209d2 = {"LY3/a;", "", "<init>", "()V", "Le7/E;", "a", "", Action.NAME_ATTRIBUTE, "Lkotlin/Function1;", "load", "Ljava/lang/UnsatisfiedLinkError;", "c", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)Ljava/lang/UnsatisfiedLinkError;", "error", "e", "(Ljava/lang/String;Ljava/lang/UnsatisfiedLinkError;)V", "b", "Ljava/lang/UnsatisfiedLinkError;", "()Ljava/lang/UnsatisfiedLinkError;", "loadError", "jsoner_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class JsonerNativeLoader {

    /* JADX INFO: renamed from: a */
    public static final JsonerNativeLoader f12376a;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final UnsatisfiedLinkError loadError;

    /* JADX INFO: renamed from: Y3.a$a */
    /* JADX INFO: compiled from: JsonerNativeLoader.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class a extends FunctionReferenceImpl implements Function1<String, Unit> {

        /* JADX INFO: renamed from: e */
        public static final a f12378e = new a();

        public a() {
            super(1, System.class, "loadLibrary", "loadLibrary(Ljava/lang/String;)V", 0);
        }

        /* JADX INFO: renamed from: b */
        public final void m13804b(String str) {
            System.loadLibrary(str);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(String str) {
            m13804b(str);
            return Unit.f31232a;
        }
    }

    static {
        JsonerNativeLoader jsonerNativeLoader = new JsonerNativeLoader();
        f12376a = jsonerNativeLoader;
        loadError = m13799d(jsonerNativeLoader, "jsoner_jni", null, 2, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: d */
    public static /* synthetic */ UnsatisfiedLinkError m13799d(JsonerNativeLoader jsonerNativeLoader, String str, Function1 function1, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            function1 = a.f12378e;
        }
        return jsonerNativeLoader.m13802c(str, function1);
    }

    /* JADX INFO: renamed from: a */
    public final void m13800a() {
        m13803e("jsoner_jni", loadError);
    }

    /* JADX INFO: renamed from: b */
    public final UnsatisfiedLinkError m13801b() {
        return loadError;
    }

    /* JADX INFO: renamed from: c */
    public final UnsatisfiedLinkError m13802c(String name, Function1<? super String, Unit> load) {
        Intrinsics3.m34267g(name, "name");
        Intrinsics3.m34267g(load, "load");
        try {
            load.invoke(name);
            return null;
        } catch (UnsatisfiedLinkError e10) {
            return e10;
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m13803e(String name, UnsatisfiedLinkError error) {
        Intrinsics3.m34267g(name, "name");
        if (error == null) {
            return;
        }
        UnsatisfiedLinkError unsatisfiedLinkError = new UnsatisfiedLinkError("'" + name + "' is not loaded: " + error.getMessage());
        unsatisfiedLinkError.initCause(error);
        throw unsatisfiedLinkError;
    }
}
