.class final Lcom/adguard/flm/FlmAdapterImpl$getStoredFiltersMetadata$1;
.super Lkotlin/jvm/internal/r;
.source "FlmAdapterImpl.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/flm/FlmAdapterImpl;->getStoredFiltersMetadata()Ljava/util/List;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "Lcom/adguard/flm/driver/RustResponse;",
        "Ljava/util/List<",
        "+",
        "Lcom/adguard/flm/protobuf/StoredFilterMetadata;",
        ">;>;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0012\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00012\u0006\u0010\u0003\u001a\u00020\u0004H\n\u00a2\u0006\u0002\u0008\u0005"
    }
    d2 = {
        "<anonymous>",
        "",
        "Lcom/adguard/flm/protobuf/StoredFilterMetadata;",
        "result",
        "Lcom/adguard/flm/driver/RustResponse;",
        "invoke"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field public static final INSTANCE:Lcom/adguard/flm/FlmAdapterImpl$getStoredFiltersMetadata$1;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/adguard/flm/FlmAdapterImpl$getStoredFiltersMetadata$1;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/adguard/flm/FlmAdapterImpl$getStoredFiltersMetadata$1;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/adguard/flm/FlmAdapterImpl$getStoredFiltersMetadata$1;->INSTANCE:Lcom/adguard/flm/FlmAdapterImpl$getStoredFiltersMetadata$1;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-direct {p0, v0}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 3
    .line 4
    .line 5
    return-void
.end method


# virtual methods
.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lcom/adguard/flm/driver/RustResponse;

    invoke-virtual {p0, p1}, Lcom/adguard/flm/FlmAdapterImpl$getStoredFiltersMetadata$1;->invoke(Lcom/adguard/flm/driver/RustResponse;)Ljava/util/List;

    move-result-object p1

    return-object p1
.end method

.method public final invoke(Lcom/adguard/flm/driver/RustResponse;)Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/adguard/flm/driver/RustResponse;",
            ")",
            "Ljava/util/List<",
            "Lcom/adguard/flm/protobuf/StoredFilterMetadata;",
            ">;"
        }
    .end annotation

    const-string v0, "result"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    sget-object v0, Lcom/adguard/flm/protobuf/GetStoredFiltersMetadataResponse;->ADAPTER:Lcom/squareup/wire/q;

    invoke-static {v0, p1}, Lcom/adguard/flm/extensions/MessageCompanionExtensions_androidKt;->decodeFromResponse(Lcom/squareup/wire/q;Lcom/adguard/flm/driver/RustResponse;)Lcom/squareup/wire/m;

    move-result-object p1

    check-cast p1, Lcom/adguard/flm/protobuf/GetStoredFiltersMetadataResponse;

    if-eqz p1, :cond_0

    .line 3
    sget-object v0, Lcom/adguard/flm/FlmAdapterImpl$getStoredFiltersMetadata$1$1;->INSTANCE:Lcom/adguard/flm/FlmAdapterImpl$getStoredFiltersMetadata$1$1;

    invoke-static {p1, v0}, Lcom/adguard/flm/extensions/MessageCompanionExtensionsKt;->getOrProcessError(Lcom/squareup/wire/m;Lkotlin/jvm/functions/Function1;)Lcom/squareup/wire/m;

    move-result-object p1

    check-cast p1, Lcom/adguard/flm/protobuf/GetStoredFiltersMetadataResponse;

    if-eqz p1, :cond_0

    .line 4
    invoke-virtual {p1}, Lcom/adguard/flm/protobuf/GetStoredFiltersMetadataResponse;->getFilter_lists()Ljava/util/List;

    move-result-object p1

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :goto_0
    return-object p1
.end method
