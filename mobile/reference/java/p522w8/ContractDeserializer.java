package p522w8;

import p098J7.CallableDescriptor;
import p098J7.FunctionDescriptor;
import p313d8.C7965i;
import p323e7.Tuples;
import p335f8.TypeTable;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: w8.j, reason: use source file name */
/* JADX INFO: compiled from: ContractDeserializer.kt */
/* JADX INFO: loaded from: classes3.dex */
public interface ContractDeserializer {

    /* JADX INFO: renamed from: a */
    public static final a f41597a = a.f41598a;

    /* JADX INFO: renamed from: w8.j$a */
    /* JADX INFO: compiled from: ContractDeserializer.kt */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ a f41598a = new a();

        /* JADX INFO: renamed from: b */
        public static final ContractDeserializer f41599b = new C11736a();

        /* JADX INFO: renamed from: w8.j$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ContractDeserializer.kt */
        public static final class C11736a implements ContractDeserializer {
            @Override // p522w8.ContractDeserializer
            /* JADX INFO: renamed from: a */
            public Tuples mo39644a(C7965i proto, FunctionDescriptor ownerFunction, TypeTable typeTable, TypeDeserializer2 typeDeserializer) {
                Intrinsics3.m34267g(proto, "proto");
                Intrinsics3.m34267g(ownerFunction, "ownerFunction");
                Intrinsics3.m34267g(typeTable, "typeTable");
                Intrinsics3.m34267g(typeDeserializer, "typeDeserializer");
                return null;
            }
        }

        /* JADX INFO: renamed from: a */
        public final ContractDeserializer m39645a() {
            return f41599b;
        }
    }

    /* JADX INFO: renamed from: a */
    Tuples<CallableDescriptor.a<?>, Object> mo39644a(C7965i c7965i, FunctionDescriptor functionDescriptor, TypeTable typeTable, TypeDeserializer2 typeDeserializer2);
}
