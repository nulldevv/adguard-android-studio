package p044E7;

import p160R6.CallableDescriptor;
import p160R6.FunctionDescriptor;
import p367l7.C6535i;
import p376m6.Tuples;
import p387n7.TypeTable;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: E7.j, reason: use source file name */
/* JADX INFO: compiled from: ContractDeserializer.kt */
/* JADX INFO: loaded from: classes3.dex */
public interface ContractDeserializer {

    /* JADX INFO: renamed from: a */
    public static final a f1055a = a.f1056a;

    /* JADX INFO: renamed from: E7.j$a */
    /* JADX INFO: compiled from: ContractDeserializer.kt */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ a f1056a = new a();

        /* JADX INFO: renamed from: b */
        public static final ContractDeserializer f1057b = new C7665a();

        /* JADX INFO: renamed from: E7.j$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ContractDeserializer.kt */
        public static final class C7665a implements ContractDeserializer {
            @Override // p044E7.ContractDeserializer
            /* JADX INFO: renamed from: a */
            public Tuples mo1280a(C6535i proto, FunctionDescriptor ownerFunction, TypeTable typeTable, TypeDeserializer2 typeDeserializer) {
                Intrinsics.m19859f(proto, "proto");
                Intrinsics.m19859f(ownerFunction, "ownerFunction");
                Intrinsics.m19859f(typeTable, "typeTable");
                Intrinsics.m19859f(typeDeserializer, "typeDeserializer");
                return null;
            }
        }

        /* JADX INFO: renamed from: a */
        public final ContractDeserializer m1281a() {
            return f1057b;
        }
    }

    /* JADX INFO: renamed from: a */
    Tuples<CallableDescriptor.a<?>, Object> mo1280a(C6535i c6535i, FunctionDescriptor functionDescriptor, TypeTable typeTable, TypeDeserializer2 typeDeserializer2);
}
