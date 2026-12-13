.class public final LI2/G$g$b;
.super LI2/G$g;
.source "HomeViewModel.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LI2/G$g;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "b"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0006\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0006\u0010\u0007\u001a\u0004\u0008\u0006\u0010\u0008R\u001a\u0010\u000e\u001a\u00020\t8\u0016X\u0096\u0004\u00a2\u0006\u000c\n\u0004\u0008\n\u0010\u000b\u001a\u0004\u0008\u000c\u0010\r\u00a8\u0006\u000f"
    }
    d2 = {
        "LI2/G$g$b;",
        "LI2/G$g;",
        "LJ/l;",
        "httpsFilteringState",
        "<init>",
        "(LJ/l;)V",
        "c",
        "LJ/l;",
        "()LJ/l;",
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
.field public final c:LJ/l;

.field public final d:Lcom/adguard/android/model/Card;


# direct methods
.method public constructor <init>(LJ/l;)V
    .locals 3

    .line 1
    const-string v0, "httpsFilteringState"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x1

    .line 7
    const/4 v1, 0x0

    .line 8
    const/4 v2, 0x0

    .line 9
    invoke-direct {p0, v2, v0, v1}, LI2/G$g;-><init>(ZILkotlin/jvm/internal/h;)V

    .line 10
    .line 11
    .line 12
    iput-object p1, p0, LI2/G$g$b;->c:LJ/l;

    .line 13
    .line 14
    sget-object p1, Lcom/adguard/android/model/Card;->HttpsFiltering:Lcom/adguard/android/model/Card;

    .line 15
    .line 16
    iput-object p1, p0, LI2/G$g$b;->d:Lcom/adguard/android/model/Card;

    .line 17
    .line 18
    return-void
.end method


# virtual methods
.method public a()Lcom/adguard/android/model/Card;
    .locals 1

    .line 1
    iget-object v0, p0, LI2/G$g$b;->d:Lcom/adguard/android/model/Card;

    .line 2
    .line 3
    return-object v0
.end method

.method public final c()LJ/l;
    .locals 1

    .line 1
    iget-object v0, p0, LI2/G$g$b;->c:LJ/l;

    .line 2
    .line 3
    return-object v0
.end method
