.class final synthetic Lcom/adguard/flm/FlmAdapterImpl$fetchFilterListMetadataWithBody$1$1;
.super Lkotlin/jvm/internal/B;
.source "FlmAdapterImpl.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/flm/FlmAdapterImpl$fetchFilterListMetadataWithBody$1;->invoke(Lcom/adguard/flm/driver/RustResponse;)Lcom/adguard/flm/protobuf/FilterListMetadataWithBody;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1001
    name = null
.end annotation

.annotation runtime Lkotlin/Metadata;
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field public static final INSTANCE:Lcom/adguard/flm/FlmAdapterImpl$fetchFilterListMetadataWithBody$1$1;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/adguard/flm/FlmAdapterImpl$fetchFilterListMetadataWithBody$1$1;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/adguard/flm/FlmAdapterImpl$fetchFilterListMetadataWithBody$1$1;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/adguard/flm/FlmAdapterImpl$fetchFilterListMetadataWithBody$1$1;->INSTANCE:Lcom/adguard/flm/FlmAdapterImpl$fetchFilterListMetadataWithBody$1$1;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>()V
    .locals 4

    .line 1
    const-string v0, "getError()Lcom/adguard/flm/protobuf/AGOuterError;"

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const-class v2, Lcom/adguard/flm/protobuf/FetchFilterListMetadataWithBodyResponse;

    .line 5
    .line 6
    const-string v3, "error"

    .line 7
    .line 8
    invoke-direct {p0, v2, v3, v0, v1}, Lkotlin/jvm/internal/B;-><init>(Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    .line 9
    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public get(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lcom/adguard/flm/protobuf/FetchFilterListMetadataWithBodyResponse;

    .line 2
    .line 3
    invoke-virtual {p1}, Lcom/adguard/flm/protobuf/FetchFilterListMetadataWithBodyResponse;->getError()Lcom/adguard/flm/protobuf/AGOuterError;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method
