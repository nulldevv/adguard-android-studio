package p522kotlin.reflect;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import java.util.Collection;
import java.util.List;
import p079I6.KAnnotatedElement;
import p079I6.KCallable;
import p079I6.KClassifier;
import p079I6.KDeclarationContainer;
import p079I6.KFunction;
import p522kotlin.Metadata;

/* JADX INFO: compiled from: KClass.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\b\bf\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u00032\u00020\u00042\u00020\u0005R\u0016\u0010\t\u001a\u0004\u0018\u00010\u00068&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\u0016\u0010\u000b\u001a\u0004\u0018\u00010\u00068&X¦\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\bR$\u0010\u0012\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\r0\f8&X¦\u0004¢\u0006\f\u0012\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u000e\u0010\u000fR&\u0010\u0016\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00130\f8&X¦\u0004¢\u0006\f\u0012\u0004\b\u0015\u0010\u0011\u001a\u0004\b\u0014\u0010\u000fR$\u0010\u0019\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00000\f8&X¦\u0004¢\u0006\f\u0012\u0004\b\u0018\u0010\u0011\u001a\u0004\b\u0017\u0010\u000fR\u001c\u0010\u001d\u001a\u0004\u0018\u00018\u00008&X¦\u0004¢\u0006\f\u0012\u0004\b\u001c\u0010\u0011\u001a\u0004\b\u001a\u0010\u001bR(\u0010\"\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u00000\u001e8&X§\u0004¢\u0006\f\u0012\u0004\b!\u0010\u0011\u001a\u0004\b\u001f\u0010 R\u001a\u0010'\u001a\u00020#8&X§\u0004¢\u0006\f\u0012\u0004\b&\u0010\u0011\u001a\u0004\b$\u0010%R\u001a\u0010*\u001a\u00020#8&X§\u0004¢\u0006\f\u0012\u0004\b)\u0010\u0011\u001a\u0004\b(\u0010%¨\u0006+"}, m19802d2 = {"Lkotlin/reflect/KClass;", "", "T", "LI6/e;", "LI6/b;", "LI6/d;", "", "o", "()Ljava/lang/String;", "simpleName", "b", "qualifiedName", "", "LI6/c;", "a", "()Ljava/util/Collection;", "getMembers$annotations", "()V", "members", "LI6/f;", "g", "getConstructors$annotations", "constructors", DateTokenConverter.CONVERTER_KEY, "getNestedClasses$annotations", "nestedClasses", "p", "()Ljava/lang/Object;", "getObjectInstance$annotations", "objectInstance", "", "l", "()Ljava/util/List;", "getSealedSubclasses$annotations", "sealedSubclasses", "", "c", "()Z", "isSealed$annotations", "isSealed", "r", "isCompanion$annotations", "isCompanion", "kotlin-stdlib"}, m19803k = 1, m19804mv = {1, 9, 0})
public interface KClass<T> extends KDeclarationContainer, KAnnotatedElement, KClassifier {
    @Override // p079I6.KDeclarationContainer
    /* JADX INFO: renamed from: a */
    Collection<KCallable<?>> mo2454a();

    /* JADX INFO: renamed from: b */
    String mo3858b();

    /* JADX INFO: renamed from: c */
    boolean mo3859c();

    /* JADX INFO: renamed from: d */
    Collection<KClass<?>> mo3860d();

    /* JADX INFO: renamed from: g */
    Collection<KFunction<T>> mo3861g();

    /* JADX INFO: renamed from: l */
    List<KClass<? extends T>> mo3862l();

    /* JADX INFO: renamed from: o */
    String mo3863o();

    /* JADX INFO: renamed from: p */
    T mo3864p();

    /* JADX INFO: renamed from: r */
    boolean mo3865r();
}
