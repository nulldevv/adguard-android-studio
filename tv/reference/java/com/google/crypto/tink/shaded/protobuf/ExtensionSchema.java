package com.google.crypto.tink.shaded.protobuf;

import com.google.crypto.tink.shaded.protobuf.FieldSet.b;
import java.util.Map;

/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.q, reason: use source file name */
/* JADX INFO: compiled from: ExtensionSchema.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class ExtensionSchema<T extends FieldSet.b<T>> {
    /* JADX INFO: renamed from: a */
    public abstract int mo13712a(Map.Entry<?, ?> entry);

    /* JADX INFO: renamed from: b */
    public abstract Object mo13713b(ExtensionRegistryLite extensionRegistryLite, MessageLite messageLite, int i9);

    /* JADX INFO: renamed from: c */
    public abstract FieldSet<T> mo13714c(Object obj);

    /* JADX INFO: renamed from: d */
    public abstract FieldSet<T> mo13715d(Object obj);

    /* JADX INFO: renamed from: e */
    public abstract boolean mo13716e(MessageLite messageLite);

    /* JADX INFO: renamed from: f */
    public abstract void mo13717f(Object obj);

    /* JADX INFO: renamed from: g */
    public abstract <UT, UB> UB mo13718g(Object obj, Reader reader, Object obj2, ExtensionRegistryLite extensionRegistryLite, FieldSet<T> fieldSet, UB ub, UnknownFieldSchema<UT, UB> unknownFieldSchema);

    /* JADX INFO: renamed from: h */
    public abstract void mo13719h(Reader reader, Object obj, ExtensionRegistryLite extensionRegistryLite, FieldSet<T> fieldSet);

    /* JADX INFO: renamed from: i */
    public abstract void mo13720i(ByteString byteString, Object obj, ExtensionRegistryLite extensionRegistryLite, FieldSet<T> fieldSet);

    /* JADX INFO: renamed from: j */
    public abstract void mo13721j(Writer writer, Map.Entry<?, ?> entry);
}
