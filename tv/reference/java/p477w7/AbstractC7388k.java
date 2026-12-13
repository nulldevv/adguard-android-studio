package p477w7;

import p098K7.ErrorType;
import p098K7.ErrorTypeKind;
import p098K7.ErrorUtils;
import p160R6.ModuleDescriptor;
import p376m6.Unit;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: w7.k */
/* JADX INFO: compiled from: constantValues.kt */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC7388k extends AbstractC7384g<Unit> {

    /* JADX INFO: renamed from: b */
    public static final a f21298b = new a(null);

    /* JADX INFO: renamed from: w7.k$a */
    /* JADX INFO: compiled from: constantValues.kt */
    public static final class a {
        public a() {
        }

        /* JADX INFO: renamed from: a */
        public final AbstractC7388k m25665a(String message) {
            Intrinsics.m19859f(message, "message");
            return new b(message);
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: w7.k$b */
    /* JADX INFO: compiled from: constantValues.kt */
    public static final class b extends AbstractC7388k {

        /* JADX INFO: renamed from: c */
        public final String f21299c;

        public b(String message) {
            Intrinsics.m19859f(message, "message");
            this.f21299c = message;
        }

        @Override // p477w7.AbstractC7384g
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public ErrorType mo25646a(ModuleDescriptor module) {
            Intrinsics.m19859f(module, "module");
            return ErrorUtils.m3455d(ErrorTypeKind.ERROR_CONSTANT_VALUE, this.f21299c);
        }

        @Override // p477w7.AbstractC7384g
        public String toString() {
            return this.f21299c;
        }
    }

    public AbstractC7388k() {
        super(Unit.f18551a);
    }

    @Override // p477w7.AbstractC7384g
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public Unit mo25656b() {
        throw new UnsupportedOperationException();
    }
}
