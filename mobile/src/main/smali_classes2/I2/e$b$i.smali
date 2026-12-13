.class public final LI2/e$b$i;
.super Ljava/lang/Object;
.source "AdGuardVPNIntegrationViewModel.kt"

# interfaces
.implements LI2/e$b;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LI2/e$b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "i"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0008\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0006\u0010\u0007\u001a\u0004\u0008\u0008\u0010\t\u00a8\u0006\n"
    }
    d2 = {
        "LI2/e$b$i;",
        "LI2/e$b;",
        "Lcom/adguard/android/storage/UpdateChannel;",
        "updateChanel",
        "<init>",
        "(Lcom/adguard/android/storage/UpdateChannel;)V",
        "a",
        "Lcom/adguard/android/storage/UpdateChannel;",
        "getUpdateChanel",
        "()Lcom/adguard/android/storage/UpdateChannel;",
        "base_mobileRelease"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final a:Lcom/adguard/android/storage/UpdateChannel;


# direct methods
.method public constructor <init>(Lcom/adguard/android/storage/UpdateChannel;)V
    .locals 1

    .line 1
    const-string v0, "updateChanel"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, LI2/e$b$i;->a:Lcom/adguard/android/storage/UpdateChannel;

    .line 10
    .line 11
    return-void
.end method
