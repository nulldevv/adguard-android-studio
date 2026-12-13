package p347j7;

import p044E7.KotlinMetadataFinder;
import p327h7.InterfaceC5530g;
import p407p7.JvmMetadataVersion;
import p417q7.ClassId;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: j7.r, reason: use source file name */
/* JADX INFO: compiled from: KotlinClassFinder.kt */
/* JADX INFO: loaded from: classes3.dex */
public interface KotlinClassFinder extends KotlinMetadataFinder {

    /* JADX INFO: renamed from: j7.r$a */
    /* JADX INFO: compiled from: KotlinClassFinder.kt */
    public static abstract class a {

        /* JADX INFO: renamed from: j7.r$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: KotlinClassFinder.kt */
        public static final class C7813a extends a {

            /* JADX INFO: renamed from: a */
            public final byte[] f16392a;

            /* JADX INFO: renamed from: b */
            public final byte[] m19013b() {
                return this.f16392a;
            }
        }

        /* JADX INFO: renamed from: j7.r$a$b */
        /* JADX INFO: compiled from: KotlinClassFinder.kt */
        public static final class b extends a {

            /* JADX INFO: renamed from: a */
            public final KotlinJvmBinaryClass f16393a;

            /* JADX INFO: renamed from: b */
            public final byte[] f16394b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(KotlinJvmBinaryClass kotlinJvmBinaryClass, byte[] bArr) {
                super(null);
                Intrinsics.m19859f(kotlinJvmBinaryClass, "kotlinJvmBinaryClass");
                this.f16393a = kotlinJvmBinaryClass;
                this.f16394b = bArr;
            }

            /* JADX INFO: renamed from: b */
            public final KotlinJvmBinaryClass m19014b() {
                return this.f16393a;
            }

            public /* synthetic */ b(KotlinJvmBinaryClass kotlinJvmBinaryClass, byte[] bArr, int i9, DefaultConstructorMarker defaultConstructorMarker) {
                this(kotlinJvmBinaryClass, (i9 & 2) != 0 ? null : bArr);
            }
        }

        public a() {
        }

        /* JADX INFO: renamed from: a */
        public final KotlinJvmBinaryClass m19012a() {
            b bVar = this instanceof b ? (b) this : null;
            if (bVar != null) {
                return bVar.m19014b();
            }
            return null;
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: a */
    a mo7380a(ClassId classId, JvmMetadataVersion jvmMetadataVersion);

    /* JADX INFO: renamed from: b */
    a mo7381b(InterfaceC5530g interfaceC5530g, JvmMetadataVersion jvmMetadataVersion);
}
