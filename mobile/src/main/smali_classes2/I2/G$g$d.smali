.class public final LI2/G$g$d;
.super LI2/G$g;
.source "HomeViewModel.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LI2/G$g;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "d"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0006\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0006\u0010\u0007\u001a\u0004\u0008\u0006\u0010\u0008R\u001a\u0010\u000e\u001a\u00020\t8\u0016X\u0096\u0004\u00a2\u0006\u000c\n\u0004\u0008\n\u0010\u000b\u001a\u0004\u0008\u000c\u0010\r\u00a8\u0006\u000f"
    }
    d2 = {
        "LI2/G$g$d;",
        "LI2/G$g;",
        "",
        "privateBrowserOnboardingShouldBeShown",
        "<init>",
        "(Z)V",
        "c",
        "Z",
        "()Z",
        "Lcom/adguard/android/model/Card;",
        "d",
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
.field public final c:Z

.field public final d:Lcom/adguard/android/model/Card;


# direct methods
.method public constructor <init>(Z)V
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
    iput-boolean p1, p0, LI2/G$g$d;->c:Z

    .line 8
    .line 9
    sget-object p1, Lcom/adguard/android/model/Card;->PrivateBrowser:Lcom/adguard/android/model/Card;

    .line 10
    .line 11
    iput-object p1, p0, LI2/G$g$d;->d:Lcom/adguard/android/model/Card;

    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public a()Lcom/adguard/android/model/Card;
    .locals 1

    .line 1
    iget-object v0, p0, LI2/G$g$d;->d:Lcom/adguard/android/model/Card;

    .line 2
    .line 3
    return-object v0
.end method

.method public final c()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, LI2/G$g$d;->c:Z

    .line 2
    .line 3
    return v0
.end method
