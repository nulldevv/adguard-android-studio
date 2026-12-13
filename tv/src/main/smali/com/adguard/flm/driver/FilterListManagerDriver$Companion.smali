.class public final Lcom/adguard/flm/driver/FilterListManagerDriver$Companion;
.super Ljava/lang/Object;
.source "FilterListManagerDriver.android.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/adguard/flm/driver/FilterListManagerDriver;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Companion"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0008\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\u0008\u0002\u00a2\u0006\u0002\u0010\u0002J\u000b\u0010\u0003\u001a\u0004\u0018\u00010\u0004H\u0086 J\t\u0010\u0005\u001a\u00020\u0006H\u0086 J\u000b\u0010\u0007\u001a\u0004\u0018\u00010\u0004H\u0086 \u00a8\u0006\u0008"
    }
    d2 = {
        "Lcom/adguard/flm/driver/FilterListManagerDriver$Companion;",
        "",
        "()V",
        "generateRandomKey",
        "Lcom/adguard/flm/driver/RustResponse;",
        "getConstants",
        "Lcom/adguard/flm/support/FilterListManagerConstants;",
        "getDefaultConfiguration",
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
    invoke-direct {p0}, Lcom/adguard/flm/driver/FilterListManagerDriver$Companion;-><init>()V

    return-void
.end method


# virtual methods
.method public final native generateRandomKey()Lcom/adguard/flm/driver/RustResponse;
.end method

.method public final native getConstants()Lcom/adguard/flm/support/FilterListManagerConstants;
.end method

.method public final native getDefaultConfiguration()Lcom/adguard/flm/driver/RustResponse;
.end method
