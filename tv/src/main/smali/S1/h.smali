.class public final LS1/h;
.super Ljava/lang/Object;
.source "TvThemeResolver.kt"

# interfaces
.implements LS1/a;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LS1/h$a;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016\u00a2\u0006\u0004\u0008\u0007\u0010\u0008R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0007\u0010\t\u00a8\u0006\n"
    }
    d2 = {
        "LS1/h;",
        "LS1/a;",
        "LU0/a;",
        "settingsManager",
        "<init>",
        "(LU0/a;)V",
        "LS1/b;",
        "a",
        "()LS1/b;",
        "LU0/a;",
        "base_tvRelease"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final a:LU0/a;


# direct methods
.method public constructor <init>(LU0/a;)V
    .locals 1

    .line 1
    const-string v0, "settingsManager"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, LS1/h;->a:LU0/a;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public a()LS1/b;
    .locals 4

    .line 1
    iget-object v0, p0, LS1/h;->a:LU0/a;

    .line 2
    .line 3
    invoke-interface {v0}, LU0/a;->y()Lcom/adguard/android/storage/TVTheme;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sget-object v1, LS1/h$a;->a:[I

    .line 8
    .line 9
    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    aget v0, v1, v0

    .line 14
    .line 15
    const/4 v1, 0x1

    .line 16
    if-ne v0, v1, :cond_0

    .line 17
    .line 18
    new-instance v0, LS1/b;

    .line 19
    .line 20
    sget v1, Le/k;->b:I

    .line 21
    .line 22
    const/4 v2, 0x2

    .line 23
    const/4 v3, 0x0

    .line 24
    invoke-direct {v0, v1, v3, v2, v3}, LS1/b;-><init>(ILjava/lang/Integer;ILkotlin/jvm/internal/h;)V

    .line 25
    .line 26
    .line 27
    return-object v0

    .line 28
    :cond_0
    new-instance v0, Lm6/l;

    .line 29
    .line 30
    invoke-direct {v0}, Lm6/l;-><init>()V

    .line 31
    .line 32
    .line 33
    throw v0
.end method
