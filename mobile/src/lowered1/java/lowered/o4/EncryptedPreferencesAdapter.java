package lowered.o4;

/** EncryptedPreferencesAdapter.kt (o4.a) */
public final class EncryptedPreferencesAdapter {
    /** Lo4/a$a; */
    public static Object e;
    /** LC3/n; */
    public static Object f;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.o4.EncryptedPreferencesAdapter$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.o4.EncryptedPreferencesAdapter$a) o0).$init(o1);
        api.o4.EncryptedPreferencesAdapter.e = o0;
        o0 = api.C3.LoggerFactory.a;
        o1 = api.o4.EncryptedPreferencesAdapter.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(o1);
        o0 = ((api.C3.LoggerFactory) o0).b(o1);
        api.o4.EncryptedPreferencesAdapter.f = o0;
        return;
    }

    /** <init>(Landroid/content/Context;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V */
    public static void initialize(Object self, Object context, Object name, Object storageChangedBlock) throws Throwable {
        Object o0 = null;
        o0 = "context";
        api.kotlin.jvm.internal.Intrinsics.g(context, o0);
        o0 = "name";
        api.kotlin.jvm.internal.Intrinsics.g(name, o0);
        o0 = "storageChangedBlock";
        api.kotlin.jvm.internal.Intrinsics.g(storageChangedBlock, o0);
        o0 = api.o4.EncryptedPreferencesAdapter.e;
        context = api.o4.EncryptedPreferencesAdapter$a.a(o0, context, name);
        ((api.o4.SharedPreferencesAdapter) self).$init$2(context, storageChangedBlock);
        return;
    }

    /** v()LC3/n; */
    public static Object v() throws Throwable {
        Object o0 = null;
        o0 = api.o4.EncryptedPreferencesAdapter.f;
        return o0;
    }

    /** u()LC3/n; */
    public static Object u(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.o4.EncryptedPreferencesAdapter.f;
        return o0;
    }
}
