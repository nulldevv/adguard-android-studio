package p434o8;

import p029C8.ErrorType;
import p029C8.ErrorTypeKind;
import p029C8.ErrorUtils;
import p098J7.ModuleDescriptor;
import p323e7.Unit;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: o8.k */
/* JADX INFO: compiled from: constantValues.kt */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC9878k extends AbstractC9874g<Unit> {

    /* JADX INFO: renamed from: b */
    public static final a f38850b = new a(null);

    /* JADX INFO: renamed from: o8.k$a */
    /* JADX INFO: compiled from: constantValues.kt */
    public static final class a {
        public a() {
        }

        /* JADX INFO: renamed from: a */
        public final AbstractC9878k m36808a(String message) {
            Intrinsics3.m34267g(message, "message");
            return new b(message);
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: o8.k$b */
    /* JADX INFO: compiled from: constantValues.kt */
    public static final class b extends AbstractC9878k {

        /* JADX INFO: renamed from: c */
        public final String f38851c;

        public b(String message) {
            Intrinsics3.m34267g(message, "message");
            this.f38851c = message;
        }

        @Override // p434o8.AbstractC9874g
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public ErrorType mo36789a(ModuleDescriptor module) {
            Intrinsics3.m34267g(module, "module");
            return ErrorUtils.m1470d(ErrorTypeKind.ERROR_CONSTANT_VALUE, this.f38851c);
        }

        @Override // p434o8.AbstractC9874g
        public String toString() {
            return this.f38851c;
        }
    }

    public AbstractC9878k() {
        super(Unit.f31232a);
    }

    @Override // p434o8.AbstractC9874g
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public Unit mo36799b() {
        throw new UnsupportedOperationException();
    }
}
