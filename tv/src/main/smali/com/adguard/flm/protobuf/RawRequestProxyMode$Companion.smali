.class public final Lcom/adguard/flm/protobuf/RawRequestProxyMode$Companion;
.super Ljava/lang/Object;
.source "RawRequestProxyMode.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/adguard/flm/protobuf/RawRequestProxyMode;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Companion"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0008\u0086\u0003\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007\u00a2\u0006\u0004\u0008\u0007\u0010\u0008R\u001a\u0010\n\u001a\u0008\u0012\u0004\u0012\u00020\u00060\t8\u0006X\u0087\u0004\u00a2\u0006\u0006\n\u0004\u0008\n\u0010\u000b\u00a8\u0006\u000c"
    }
    d2 = {
        "Lcom/adguard/flm/protobuf/RawRequestProxyMode$Companion;",
        "",
        "<init>",
        "()V",
        "",
        "value",
        "Lcom/adguard/flm/protobuf/RawRequestProxyMode;",
        "fromValue",
        "(I)Lcom/adguard/flm/protobuf/RawRequestProxyMode;",
        "Lcom/squareup/wire/q;",
        "ADAPTER",
        "Lcom/squareup/wire/q;",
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
.method private constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lkotlin/jvm/internal/h;)V
    .locals 0

    .line 2
    invoke-direct {p0}, Lcom/adguard/flm/protobuf/RawRequestProxyMode$Companion;-><init>()V

    return-void
.end method


# virtual methods
.method public final fromValue(I)Lcom/adguard/flm/protobuf/RawRequestProxyMode;
    .locals 1
    .annotation runtime LA6/b;
    .end annotation

    .line 1
    if-eqz p1, :cond_2

    .line 2
    .line 3
    const/4 v0, 0x1

    .line 4
    if-eq p1, v0, :cond_1

    .line 5
    .line 6
    const/4 v0, 0x2

    .line 7
    if-eq p1, v0, :cond_0

    .line 8
    .line 9
    const/4 p1, 0x0

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    sget-object p1, Lcom/adguard/flm/protobuf/RawRequestProxyMode;->USE_CUSTOM_PROXY:Lcom/adguard/flm/protobuf/RawRequestProxyMode;

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_1
    sget-object p1, Lcom/adguard/flm/protobuf/RawRequestProxyMode;->NO_PROXY:Lcom/adguard/flm/protobuf/RawRequestProxyMode;

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_2
    sget-object p1, Lcom/adguard/flm/protobuf/RawRequestProxyMode;->USE_SYSTEM_PROXY:Lcom/adguard/flm/protobuf/RawRequestProxyMode;

    .line 18
    .line 19
    :goto_0
    return-object p1
.end method
