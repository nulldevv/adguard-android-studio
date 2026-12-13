package p568kotlin.reflect;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.util.Collection;
import java.util.List;
import p008A7.KAnnotatedElement;
import p008A7.KCallable;
import p008A7.KClassifier;
import p008A7.KDeclarationContainer;
import p008A7.KFunction;
import p568kotlin.Metadata;

/* JADX INFO: compiled from: KClass.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\b\bf\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u00032\u00020\u00042\u00020\u0005R\u0016\u0010\t\u001a\u0004\u0018\u00010\u00068&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\u0016\u0010\u000b\u001a\u0004\u0018\u00010\u00068&X¦\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\bR$\u0010\u0012\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\r0\f8&X¦\u0004¢\u0006\f\u0012\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u000e\u0010\u000fR&\u0010\u0016\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00130\f8&X¦\u0004¢\u0006\f\u0012\u0004\b\u0015\u0010\u0011\u001a\u0004\b\u0014\u0010\u000fR$\u0010\u0019\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00000\f8&X¦\u0004¢\u0006\f\u0012\u0004\b\u0018\u0010\u0011\u001a\u0004\b\u0017\u0010\u000fR\u001c\u0010\u001d\u001a\u0004\u0018\u00018\u00008&X¦\u0004¢\u0006\f\u0012\u0004\b\u001c\u0010\u0011\u001a\u0004\b\u001a\u0010\u001bR(\u0010\"\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u00000\u001e8&X§\u0004¢\u0006\f\u0012\u0004\b!\u0010\u0011\u001a\u0004\b\u001f\u0010 R\u001a\u0010'\u001a\u00020#8&X§\u0004¢\u0006\f\u0012\u0004\b&\u0010\u0011\u001a\u0004\b$\u0010%R\u001a\u0010*\u001a\u00020#8&X§\u0004¢\u0006\f\u0012\u0004\b)\u0010\u0011\u001a\u0004\b(\u0010%¨\u0006+"}, m34209d2 = {"Lkotlin/reflect/KClass;", "", "T", "LA7/e;", "LA7/b;", "LA7/d;", "", "o", "()Ljava/lang/String;", "simpleName", DateTokenConverter.CONVERTER_KEY, "qualifiedName", "", "LA7/c;", "a", "()Ljava/util/Collection;", "getMembers$annotations", "()V", "members", "LA7/f;", "g", "getConstructors$annotations", "constructors", IntegerTokenConverter.CONVERTER_KEY, "getNestedClasses$annotations", "nestedClasses", "p", "()Ljava/lang/Object;", "getObjectInstance$annotations", "objectInstance", "", "m", "()Ljava/util/List;", "getSealedSubclasses$annotations", "sealedSubclasses", "", "c", "()Z", "isSealed$annotations", "isSealed", "r", "isCompanion$annotations", "isCompanion", "kotlin-stdlib"}, m34210k = 1, m34211mv = {1, 9, 0})
public interface KClass<T> extends KDeclarationContainer, KAnnotatedElement, KClassifier {
    @Override // p008A7.KDeclarationContainer
    /* JADX INFO: renamed from: a */
    Collection<KCallable<?>> mo222a();

    /* JADX INFO: renamed from: c */
    boolean mo2014c();

    /* JADX INFO: renamed from: d */
    String mo2015d();

    /* JADX INFO: renamed from: g */
    Collection<KFunction<T>> mo2016g();

    /* JADX INFO: renamed from: i */
    Collection<KClass<?>> mo2017i();

    /* JADX INFO: renamed from: m */
    List<KClass<? extends T>> mo2018m();

    /* JADX INFO: renamed from: o */
    String mo2019o();

    /* JADX INFO: renamed from: p */
    T mo2020p();

    /* JADX INFO: renamed from: r */
    boolean mo2021r();
}
