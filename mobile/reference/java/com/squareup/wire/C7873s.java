package com.squareup.wire;

import p323e7.Unit;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: com.squareup.wire.s */
/* JADX INFO: compiled from: ProtoAdapter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"E", "Lcom/squareup/wire/u;", "forwardWriter", "Le7/E;", "a", "(Lcom/squareup/wire/u;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
public final class C7873s extends Lambda implements Function1<ProtoWriter, Unit> {

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ AbstractC7871q<Object> f26533e;

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ Object f26534i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7873s(AbstractC7871q<Object> abstractC7871q, Object obj) {
        super(1);
        this.f26533e = abstractC7871q;
        this.f26534i = obj;
    }

    /* JADX INFO: renamed from: a */
    public final void m26260a(ProtoWriter forwardWriter) {
        Intrinsics3.m34267g(forwardWriter, "forwardWriter");
        this.f26533e.encode(forwardWriter, this.f26534i);
    }

    @Override // p568kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(ProtoWriter protoWriter) {
        m26260a(protoWriter);
        return Unit.f31232a;
    }
}
