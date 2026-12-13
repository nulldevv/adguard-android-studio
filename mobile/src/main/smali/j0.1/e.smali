.class public final Lj0/e;
.super Ljava/lang/Object;
.source "RequisiteForImport.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0008\r\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u000c\u0010\u0008\u001a\u0008\u0012\u0004\u0012\u00020\u00070\u0006\u00a2\u0006\u0004\u0008\t\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u000b\u0010\u000c\u001a\u0004\u0008\r\u0010\u000eR\u0017\u0010\u0005\u001a\u00020\u00048\u0006\u00a2\u0006\u000c\n\u0004\u0008\u000f\u0010\u0010\u001a\u0004\u0008\u000f\u0010\u0011R\u001d\u0010\u0008\u001a\u0008\u0012\u0004\u0012\u00020\u00070\u00068\u0006\u00a2\u0006\u000c\n\u0004\u0008\r\u0010\u0012\u001a\u0004\u0008\u000b\u0010\u0013\u00a8\u0006\u0014"
    }
    d2 = {
        "Lj0/e;",
        "",
        "LL/j;",
        "storage",
        "LL/d;",
        "dataToImport",
        "",
        "LL/a;",
        "categories",
        "<init>",
        "(LL/j;LL/d;Ljava/util/List;)V",
        "a",
        "LL/j;",
        "c",
        "()LL/j;",
        "b",
        "LL/d;",
        "()LL/d;",
        "Ljava/util/List;",
        "()Ljava/util/List;",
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
.field public final a:LL/j;

.field public final b:LL/d;

.field public final c:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "LL/a;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(LL/j;LL/d;Ljava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LL/j;",
            "LL/d;",
            "Ljava/util/List<",
            "LL/a;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "storage"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "dataToImport"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "categories"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 17
    .line 18
    .line 19
    iput-object p1, p0, Lj0/e;->a:LL/j;

    .line 20
    .line 21
    iput-object p2, p0, Lj0/e;->b:LL/d;

    .line 22
    .line 23
    iput-object p3, p0, Lj0/e;->c:Ljava/util/List;

    .line 24
    .line 25
    return-void
.end method


# virtual methods
.method public final a()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "LL/a;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lj0/e;->c:Ljava/util/List;

    .line 2
    .line 3
    return-object v0
.end method

.method public final b()LL/d;
    .locals 1

    .line 1
    iget-object v0, p0, Lj0/e;->b:LL/d;

    .line 2
    .line 3
    return-object v0
.end method

.method public final c()LL/j;
    .locals 1

    .line 1
    iget-object v0, p0, Lj0/e;->a:LL/j;

    .line 2
    .line 3
    return-object v0
.end method
