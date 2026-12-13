.class public Lcom/adguard/android/management/filtering/b$f;
.super Lp1/d;
.source "FilteringManagerImpl.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/adguard/android/management/filtering/b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "f"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u0004\u0008\u0012\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005\u00a8\u0006\u0006"
    }
    d2 = {
        "Lcom/adguard/android/management/filtering/b$f;",
        "Lp1/d;",
        "",
        "id",
        "<init>",
        "(I)V",
        "base_mobileRelease"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# direct methods
.method public constructor <init>(I)V
    .locals 12

    .line 1
    new-instance v11, Lp1/a;

    .line 2
    .line 3
    invoke-static {}, Lf7/q;->m()Ljava/util/List;

    .line 4
    .line 5
    .line 6
    move-result-object v9

    .line 7
    const/4 v10, 0x0

    .line 8
    const/4 v2, 0x0

    .line 9
    const-string v3, ""

    .line 10
    .line 11
    const/4 v4, 0x0

    .line 12
    const-string v5, ""

    .line 13
    .line 14
    const/4 v6, 0x0

    .line 15
    const/4 v7, 0x0

    .line 16
    const-string v8, ""

    .line 17
    .line 18
    move-object v0, v11

    .line 19
    move v1, p1

    .line 20
    invoke-direct/range {v0 .. v10}, Lp1/a;-><init>(IILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/adguard/android/model/filter/FilterGroup;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/Date;)V

    .line 21
    .line 22
    .line 23
    new-instance v0, Lp1/b;

    .line 24
    .line 25
    const/4 v1, 0x1

    .line 26
    invoke-direct {v0, p1, v1, v1}, Lp1/b;-><init>(IZZ)V

    .line 27
    .line 28
    .line 29
    invoke-direct {p0, v11, v0}, Lp1/d;-><init>(Lp1/a;Lp1/b;)V

    .line 30
    .line 31
    .line 32
    return-void
.end method
