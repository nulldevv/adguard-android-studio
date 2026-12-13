.class public final LI2/G$g$a;
.super LI2/G$g;
.source "HomeViewModel.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LI2/G$g;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0006\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005R\u001a\u0010\u000b\u001a\u00020\u00068\u0016X\u0096\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0007\u0010\u0008\u001a\u0004\u0008\t\u0010\n\u00a8\u0006\u000c"
    }
    d2 = {
        "LI2/G$g$a;",
        "LI2/G$g;",
        "",
        "shouldBeShown",
        "<init>",
        "(Z)V",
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
.method public constructor <init>(Z)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, p1, v0}, LI2/G$g;-><init>(ZLkotlin/jvm/internal/h;)V

    .line 3
    .line 4
    .line 5
    sget-object p1, Lcom/adguard/android/model/Card;->BackgroundWork:Lcom/adguard/android/model/Card;

    .line 6
    .line 7
    iput-object p1, p0, LI2/G$g$a;->c:Lcom/adguard/android/model/Card;

    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public a()Lcom/adguard/android/model/Card;
    .locals 1

    .line 1
    iget-object v0, p0, LI2/G$g$a;->c:Lcom/adguard/android/model/Card;

    .line 2
    .line 3
    return-object v0
.end method
