.class public final Lcom/adguard/flm/FlmAdapterFactory;
.super Ljava/lang/Object;
.source "FlmAdapterFactory.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0008\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\u0008\u0002\u00a2\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u0006\u00a8\u0006\u0007"
    }
    d2 = {
        "Lcom/adguard/flm/FlmAdapterFactory;",
        "",
        "()V",
        "create",
        "Lcom/adguard/flm/FlmAdapter;",
        "configuration",
        "Lcom/adguard/flm/protobuf/Configuration;",
        "flm_release"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field public static final INSTANCE:Lcom/adguard/flm/FlmAdapterFactory;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/adguard/flm/FlmAdapterFactory;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/adguard/flm/FlmAdapterFactory;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/adguard/flm/FlmAdapterFactory;->INSTANCE:Lcom/adguard/flm/FlmAdapterFactory;

    .line 7
    .line 8
    return-void
.end method

.method private constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public final create(Lcom/adguard/flm/protobuf/Configuration;)Lcom/adguard/flm/FlmAdapter;
    .locals 2

    .line 1
    const-string v0, "configuration"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    :try_start_0
    new-instance v0, Lcom/adguard/flm/driver/FilterListManagerDriver;

    .line 7
    .line 8
    invoke-direct {v0, p1}, Lcom/adguard/flm/driver/FilterListManagerDriver;-><init>(Lcom/adguard/flm/protobuf/Configuration;)V

    .line 9
    .line 10
    .line 11
    new-instance p1, Lcom/adguard/flm/FlmAdapterImpl;

    .line 12
    .line 13
    invoke-direct {p1, v0}, Lcom/adguard/flm/FlmAdapterImpl;-><init>(Lcom/adguard/flm/driver/FilterListManagerDriver;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 14
    .line 15
    .line 16
    return-object p1

    .line 17
    :catchall_0
    move-exception p1

    .line 18
    sget-object v0, Lcom/adguard/flm/logging/FlmLogger;->INSTANCE:Lcom/adguard/flm/logging/FlmLogger;

    .line 19
    .line 20
    const-string v1, "The error occurred while creating FlmAdapter"

    .line 21
    .line 22
    invoke-virtual {v0, v1, p1}, Lcom/adguard/flm/logging/FlmLogger;->error$flm_release(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 23
    .line 24
    .line 25
    const/4 p1, 0x0

    .line 26
    return-object p1
.end method
