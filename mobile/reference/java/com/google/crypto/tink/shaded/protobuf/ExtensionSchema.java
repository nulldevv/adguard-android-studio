package com.google.crypto.tink.shaded.protobuf;

import com.google.crypto.tink.shaded.protobuf.FieldSet.b;
import java.util.Map;

/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.q, reason: use source file name */
/* JADX INFO: compiled from: ExtensionSchema.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class ExtensionSchema<T extends FieldSet.b<T>> {
    /* JADX INFO: renamed from: a */
    public abstract int mo25691a(Map.Entry<?, ?> entry);

    /* JADX INFO: renamed from: b */
    public abstract Object mo25692b(ExtensionRegistryLite extensionRegistryLite, MessageLite messageLite, int i10);

    /* JADX INFO: renamed from: c */
    public abstract FieldSet<T> mo25693c(Object obj);

    /* JADX INFO: renamed from: d */
    public abstract FieldSet<T> mo25694d(Object obj);

    /* JADX INFO: renamed from: e */
    public abstract boolean mo25695e(MessageLite messageLite);

    /* JADX INFO: renamed from: f */
    public abstract void mo25696f(Object obj);

    /* JADX INFO: renamed from: g */
    public abstract <UT, UB> UB mo25697g(Object obj, Reader reader, Object obj2, ExtensionRegistryLite extensionRegistryLite, FieldSet<T> fieldSet, UB ub, UnknownFieldSchema<UT, UB> unknownFieldSchema);

    /* JADX INFO: renamed from: h */
    public abstract void mo25698h(Reader reader, Object obj, ExtensionRegistryLite extensionRegistryLite, FieldSet<T> fieldSet);

    /* JADX INFO: renamed from: i */
    public abstract void mo25699i(ByteString3 byteString3, Object obj, ExtensionRegistryLite extensionRegistryLite, FieldSet<T> fieldSet);

    /* JADX INFO: renamed from: j */
    public abstract void mo25700j(Writer writer, Map.Entry<?, ?> entry);
}
