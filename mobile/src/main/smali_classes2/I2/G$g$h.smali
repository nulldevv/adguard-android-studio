.class public final LI2/G$g$h;
.super LI2/G$g;
.source "HomeViewModel.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LI2/G$g;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "h"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0006\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003R\u001a\u0010\t\u001a\u00020\u00048\u0016X\u0096\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0005\u0010\u0006\u001a\u0004\u0008\u0007\u0010\u0008\u00a8\u0006\n"
    }
    d2 = {
        "LI2/G$g$h;",
        "LI2/G$g;",
        "<init>",
        "()V",
        "Lcom/adguard/android/model/Card;",
        "c",
        "Lcom/adguard/android/model/Card;",
        "a",
        "()Lcom/adguard/android/model/Card;",
        "card",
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
.field public final c:Lcom/adguard/android/model/Card;


# direct methods
.method public constructor <init>()V
    .locals 3

    .line 1
    const/4 v0, 0x1

    .line 2
    const/4 v1, 0x0

    .line 3
    const/4 v2, 0x0

    .line 4
    invoke-direct {p0, v2, v0, v1}, LI2/G$g;-><init>(ZILkotlin/jvm/internal/h;)V

    .line 5
    .line 6
    .line 7
    sget-object v0, Lcom/adguard/android/model/Card;->WatchVideosAdFree:Lcom/adguard/android/model/Card;

    .line 8
    .line 9
    iput-object v0, p0, LI2/G$g$h;->c:Lcom/adguard/android/model/Card;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public a()Lcom/adguard/android/model/Card;
    .locals 1

    .line 1
    iget-object v0, p0, LI2/G$g$h;->c:Lcom/adguard/android/model/Card;

    .line 2
    .line 3
    return-object v0
.end method
