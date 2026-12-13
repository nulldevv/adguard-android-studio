package p467r8;

import java.util.Collection;
import java.util.List;
import p098J7.ClassConstructorDescriptor;
import p098J7.ClassDescriptor;
import p098J7.SimpleFunctionDescriptor;
import p128M7.PropertyDescriptorImpl;
import p218V7.context4;
import p334f7.Collections4;
import p368i8.Name2;

/* JADX INFO: renamed from: r8.f, reason: use source file name */
/* JADX INFO: compiled from: SyntheticJavaPartsProvider.kt */
/* JADX INFO: loaded from: classes3.dex */
public interface SyntheticJavaPartsProvider2 {

    /* JADX INFO: renamed from: a */
    public static final a f39588a = a.f39589a;

    /* JADX INFO: renamed from: r8.f$a */
    /* JADX INFO: compiled from: SyntheticJavaPartsProvider.kt */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ a f39589a = new a();

        /* JADX INFO: renamed from: b */
        public static final SyntheticJavaPartsProvider f39590b = new SyntheticJavaPartsProvider(Collections4.m28624m());

        /* JADX INFO: renamed from: a */
        public final SyntheticJavaPartsProvider m37802a() {
            return f39590b;
        }
    }

    /* JADX INFO: renamed from: a */
    List<Name2> mo37779a(context4 context4Var, ClassDescriptor classDescriptor);

    /* JADX INFO: renamed from: b */
    PropertyDescriptorImpl mo37780b(context4 context4Var, ClassDescriptor classDescriptor, PropertyDescriptorImpl propertyDescriptorImpl);

    /* JADX INFO: renamed from: c */
    void mo37781c(context4 context4Var, ClassDescriptor classDescriptor, Name2 name2, Collection<SimpleFunctionDescriptor> collection);

    /* JADX INFO: renamed from: d */
    List<Name2> mo37782d(context4 context4Var, ClassDescriptor classDescriptor);

    /* JADX INFO: renamed from: e */
    void mo37783e(context4 context4Var, ClassDescriptor classDescriptor, Name2 name2, List<ClassDescriptor> list);

    /* JADX INFO: renamed from: f */
    List<Name2> mo37784f(context4 context4Var, ClassDescriptor classDescriptor);

    /* JADX INFO: renamed from: g */
    void mo37785g(context4 context4Var, ClassDescriptor classDescriptor, Name2 name2, Collection<SimpleFunctionDescriptor> collection);

    /* JADX INFO: renamed from: h */
    void mo37786h(context4 context4Var, ClassDescriptor classDescriptor, List<ClassConstructorDescriptor> list);
}
