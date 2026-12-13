package p284b8;

import p258Z7.InterfaceC2681g;
import p357h8.JvmMetadataVersion;
import p368i8.ClassId;
import p522w8.KotlinMetadataFinder;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: b8.r, reason: use source file name */
/* JADX INFO: compiled from: KotlinClassFinder.kt */
/* JADX INFO: loaded from: classes3.dex */
public interface KotlinClassFinder extends KotlinMetadataFinder {

    /* JADX INFO: renamed from: b8.r$a */
    /* JADX INFO: compiled from: KotlinClassFinder.kt */
    public static abstract class a {

        /* JADX INFO: renamed from: b8.r$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: KotlinClassFinder.kt */
        public static final class C11092a extends a {

            /* JADX INFO: renamed from: a */
            public final byte[] f14427a;

            /* JADX INFO: renamed from: b */
            public final byte[] m15856b() {
                return this.f14427a;
            }
        }

        /* JADX INFO: renamed from: b8.r$a$b */
        /* JADX INFO: compiled from: KotlinClassFinder.kt */
        public static final class b extends a {

            /* JADX INFO: renamed from: a */
            public final KotlinJvmBinaryClass f14428a;

            /* JADX INFO: renamed from: b */
            public final byte[] f14429b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(KotlinJvmBinaryClass kotlinJvmBinaryClass, byte[] bArr) {
                super(null);
                Intrinsics3.m34267g(kotlinJvmBinaryClass, "kotlinJvmBinaryClass");
                this.f14428a = kotlinJvmBinaryClass;
                this.f14429b = bArr;
            }

            /* JADX INFO: renamed from: b */
            public final KotlinJvmBinaryClass m15857b() {
                return this.f14428a;
            }

            public /* synthetic */ b(KotlinJvmBinaryClass kotlinJvmBinaryClass, byte[] bArr, int i10, DefaultConstructorMarker defaultConstructorMarker) {
                this(kotlinJvmBinaryClass, (i10 & 2) != 0 ? null : bArr);
            }
        }

        public a() {
        }

        /* JADX INFO: renamed from: a */
        public final KotlinJvmBinaryClass m15855a() {
            b bVar = this instanceof b ? (b) this : null;
            if (bVar != null) {
                return bVar.m15857b();
            }
            return null;
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: a */
    a mo9311a(InterfaceC2681g interfaceC2681g, JvmMetadataVersion jvmMetadataVersion);

    /* JADX INFO: renamed from: b */
    a mo9312b(ClassId classId, JvmMetadataVersion jvmMetadataVersion);
}
