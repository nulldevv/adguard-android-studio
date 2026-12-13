package p347j7;

import p160R6.SourceElement;
import p357k7.KotlinClassHeader;
import p417q7.ClassId;
import p417q7.Name2;
import p477w7.ClassLiteralValue;

/* JADX INFO: renamed from: j7.t, reason: use source file name */
/* JADX INFO: compiled from: KotlinJvmBinaryClass.kt */
/* JADX INFO: loaded from: classes3.dex */
public interface KotlinJvmBinaryClass {

    /* JADX INFO: renamed from: j7.t$a */
    /* JADX INFO: compiled from: KotlinJvmBinaryClass.kt */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo18940a();

        /* JADX INFO: renamed from: b */
        b mo18933b(Name2 name2);

        /* JADX INFO: renamed from: c */
        void mo18934c(Name2 name2, Object obj);

        /* JADX INFO: renamed from: d */
        a mo18935d(Name2 name2, ClassId classId);

        /* JADX INFO: renamed from: e */
        void mo18936e(Name2 name2, ClassId classId, Name2 name3);

        /* JADX INFO: renamed from: f */
        void mo18937f(Name2 name2, ClassLiteralValue classLiteralValue);
    }

    /* JADX INFO: renamed from: j7.t$b */
    /* JADX INFO: compiled from: KotlinJvmBinaryClass.kt */
    public interface b {
        /* JADX INFO: renamed from: a */
        void mo18942a();

        /* JADX INFO: renamed from: b */
        void mo18943b(Object obj);

        /* JADX INFO: renamed from: c */
        void mo18944c(ClassId classId, Name2 name2);

        /* JADX INFO: renamed from: d */
        a mo18945d(ClassId classId);

        /* JADX INFO: renamed from: e */
        void mo18946e(ClassLiteralValue classLiteralValue);
    }

    /* JADX INFO: renamed from: j7.t$c */
    /* JADX INFO: compiled from: KotlinJvmBinaryClass.kt */
    public interface c {
        /* JADX INFO: renamed from: a */
        void mo4663a();

        /* JADX INFO: renamed from: c */
        a mo4664c(ClassId classId, SourceElement sourceElement);
    }

    /* JADX INFO: renamed from: j7.t$d */
    /* JADX INFO: compiled from: KotlinJvmBinaryClass.kt */
    public interface d {
        /* JADX INFO: renamed from: a */
        c mo18899a(Name2 name2, String str, Object obj);

        /* JADX INFO: renamed from: b */
        e mo18900b(Name2 name2, String str);
    }

    /* JADX INFO: renamed from: j7.t$e */
    /* JADX INFO: compiled from: KotlinJvmBinaryClass.kt */
    public interface e extends c {
        /* JADX INFO: renamed from: b */
        a mo18901b(int i9, ClassId classId, SourceElement sourceElement);
    }

    /* JADX INFO: renamed from: a */
    void mo7374a(d dVar, byte[] bArr);

    /* JADX INFO: renamed from: b */
    KotlinClassHeader mo7375b();

    /* JADX INFO: renamed from: c */
    void mo7376c(c cVar, byte[] bArr);

    String getLocation();

    /* JADX INFO: renamed from: j */
    ClassId mo7378j();
}
