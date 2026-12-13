package p284b8;

import p098J7.SourceElement;
import p295c8.KotlinClassHeader;
import p368i8.ClassId;
import p368i8.Name2;
import p434o8.ClassLiteralValue;

/* JADX INFO: renamed from: b8.t, reason: use source file name */
/* JADX INFO: compiled from: KotlinJvmBinaryClass.kt */
/* JADX INFO: loaded from: classes3.dex */
public interface KotlinJvmBinaryClass {

    /* JADX INFO: renamed from: b8.t$a */
    /* JADX INFO: compiled from: KotlinJvmBinaryClass.kt */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo15780a();

        /* JADX INFO: renamed from: b */
        void mo15773b(Name2 name2, ClassId classId, Name2 name3);

        /* JADX INFO: renamed from: c */
        a mo15774c(Name2 name2, ClassId classId);

        /* JADX INFO: renamed from: d */
        void mo15775d(Name2 name2, ClassLiteralValue classLiteralValue);

        /* JADX INFO: renamed from: e */
        b mo15776e(Name2 name2);

        /* JADX INFO: renamed from: f */
        void mo15777f(Name2 name2, Object obj);
    }

    /* JADX INFO: renamed from: b8.t$b */
    /* JADX INFO: compiled from: KotlinJvmBinaryClass.kt */
    public interface b {
        /* JADX INFO: renamed from: a */
        void mo15782a();

        /* JADX INFO: renamed from: b */
        void mo15783b(Object obj);

        /* JADX INFO: renamed from: c */
        void mo15784c(ClassLiteralValue classLiteralValue);

        /* JADX INFO: renamed from: d */
        a mo15785d(ClassId classId);

        /* JADX INFO: renamed from: e */
        void mo15786e(ClassId classId, Name2 name2);
    }

    /* JADX INFO: renamed from: b8.t$c */
    /* JADX INFO: compiled from: KotlinJvmBinaryClass.kt */
    public interface c {
        /* JADX INFO: renamed from: a */
        void mo3292a();

        /* JADX INFO: renamed from: c */
        a mo3293c(ClassId classId, SourceElement sourceElement);
    }

    /* JADX INFO: renamed from: b8.t$d */
    /* JADX INFO: compiled from: KotlinJvmBinaryClass.kt */
    public interface d {
        /* JADX INFO: renamed from: a */
        c mo15730a(Name2 name2, String str, Object obj);

        /* JADX INFO: renamed from: b */
        e mo15731b(Name2 name2, String str);
    }

    /* JADX INFO: renamed from: b8.t$e */
    /* JADX INFO: compiled from: KotlinJvmBinaryClass.kt */
    public interface e extends c {
        /* JADX INFO: renamed from: b */
        a mo15732b(int i10, ClassId classId, SourceElement sourceElement);
    }

    /* JADX INFO: renamed from: a */
    void mo9305a(d dVar, byte[] bArr);

    /* JADX INFO: renamed from: b */
    KotlinClassHeader mo9306b();

    /* JADX INFO: renamed from: c */
    void mo9307c(c cVar, byte[] bArr);

    String getLocation();

    /* JADX INFO: renamed from: j */
    ClassId mo9309j();
}
