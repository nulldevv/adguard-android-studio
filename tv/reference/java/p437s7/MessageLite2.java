package p437s7;

/* JADX INFO: renamed from: s7.q, reason: use source file name */
/* JADX INFO: compiled from: MessageLite.java */
/* JADX INFO: loaded from: classes3.dex */
public interface MessageLite2 extends MessageLiteOrBuilder2 {

    /* JADX INFO: renamed from: s7.q$a */
    /* JADX INFO: compiled from: MessageLite.java */
    public interface a extends Cloneable, MessageLiteOrBuilder2 {
        /* JADX INFO: renamed from: W */
        a mo20090W(CodedInputStream2 codedInputStream2, ExtensionRegistryLite2 extensionRegistryLite2);

        MessageLite2 build();
    }

    /* JADX INFO: renamed from: b */
    a mo20063b();

    /* JADX INFO: renamed from: c */
    int mo20064c();

    /* JADX INFO: renamed from: d */
    a mo20065d();

    /* JADX INFO: renamed from: e */
    Parser9<? extends MessageLite2> mo20066e();

    /* JADX INFO: renamed from: f */
    void mo20067f(CodedOutputStream2 codedOutputStream2);
}
