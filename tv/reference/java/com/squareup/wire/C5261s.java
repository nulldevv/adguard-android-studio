package com.squareup.wire;

import p376m6.Unit;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: com.squareup.wire.s */
/* JADX INFO: compiled from: ProtoAdapter.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m19802d2 = {"E", "Lcom/squareup/wire/u;", "forwardWriter", "Lm6/E;", "a", "(Lcom/squareup/wire/u;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
public final class C5261s extends Lambda implements Function1<ProtoWriter, Unit> {

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ AbstractC5259q<Object> f12030e;

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ Object f12031i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5261s(AbstractC5259q<Object> abstractC5259q, Object obj) {
        super(1);
        this.f12030e = abstractC5259q;
        this.f12031i = obj;
    }

    /* JADX INFO: renamed from: a */
    public final void m14185a(ProtoWriter forwardWriter) {
        Intrinsics.m19859f(forwardWriter, "forwardWriter");
        this.f12030e.encode(forwardWriter, this.f12031i);
    }

    @Override // p522kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(ProtoWriter protoWriter) {
        m14185a(protoWriter);
        return Unit.f18551a;
    }
}
