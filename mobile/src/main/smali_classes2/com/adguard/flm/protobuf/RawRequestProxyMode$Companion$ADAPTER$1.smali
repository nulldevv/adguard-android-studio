.class public final Lcom/adguard/flm/protobuf/RawRequestProxyMode$Companion$ADAPTER$1;
.super Lcom/squareup/wire/c;
.source "RawRequestProxyMode.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/adguard/flm/protobuf/RawRequestProxyMode;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/squareup/wire/c<",
        "Lcom/adguard/flm/protobuf/RawRequestProxyMode;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0015\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u0004*\u0001\u0000\u0008\n\u0018\u00002\u0008\u0012\u0004\u0012\u00020\u00020\u0001J\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0004\u001a\u00020\u0003H\u0014\u00a2\u0006\u0004\u0008\u0005\u0010\u0006\u00a8\u0006\u0007"
    }
    d2 = {
        "com/adguard/flm/protobuf/RawRequestProxyMode$Companion$ADAPTER$1",
        "Lcom/squareup/wire/c;",
        "Lcom/adguard/flm/protobuf/RawRequestProxyMode;",
        "",
        "value",
        "fromValue",
        "(I)Lcom/adguard/flm/protobuf/RawRequestProxyMode;",
        "flm_release"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# direct methods
.method public constructor <init>(Lkotlin/reflect/KClass;Lcom/squareup/wire/y;Lcom/adguard/flm/protobuf/RawRequestProxyMode;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/reflect/KClass<",
            "Lcom/adguard/flm/protobuf/RawRequestProxyMode;",
            ">;",
            "Lcom/squareup/wire/y;",
            "Lcom/adguard/flm/protobuf/RawRequestProxyMode;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1, p2, p3}, Lcom/squareup/wire/c;-><init>(Lkotlin/reflect/KClass;Lcom/squareup/wire/y;Lcom/squareup/wire/z;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public fromValue(I)Lcom/adguard/flm/protobuf/RawRequestProxyMode;
    .locals 1

    .line 2
    sget-object v0, Lcom/adguard/flm/protobuf/RawRequestProxyMode;->Companion:Lcom/adguard/flm/protobuf/RawRequestProxyMode$Companion;

    invoke-virtual {v0, p1}, Lcom/adguard/flm/protobuf/RawRequestProxyMode$Companion;->fromValue(I)Lcom/adguard/flm/protobuf/RawRequestProxyMode;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic fromValue(I)Lcom/squareup/wire/z;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/adguard/flm/protobuf/RawRequestProxyMode$Companion$ADAPTER$1;->fromValue(I)Lcom/adguard/flm/protobuf/RawRequestProxyMode;

    move-result-object p1

    return-object p1
.end method
