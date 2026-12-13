.class public final Ld1/b$c;
.super Lkotlin/jvm/internal/r;
.source "AggregatedCompaniesStatisticsAssistant.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Ld1/b;->e(LL5/l;Ljava/lang/String;)Ljava/util/List;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "Lh4/e;",
        "Le7/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0003\u0010\u0004"
    }
    d2 = {
        "Lh4/e;",
        "row",
        "Le7/E;",
        "a",
        "(Lh4/e;)V"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:Ld1/b;

.field public final synthetic i:Ljava/util/HashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Lc1/b;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Ld1/b;Ljava/util/HashMap;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ld1/b;",
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Lc1/b;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Ld1/b$c;->e:Ld1/b;

    .line 2
    .line 3
    iput-object p2, p0, Ld1/b$c;->i:Ljava/util/HashMap;

    .line 4
    .line 5
    const/4 p1, 0x1

    .line 6
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final a(Lh4/e;)V
    .locals 3

    .line 1
    const-string v0, "row"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    :try_start_0
    iget-object v0, p0, Ld1/b$c;->e:Ld1/b;

    .line 7
    .line 8
    invoke-static {v0, p1}, Ld1/b;->a(Ld1/b;Lh4/e;)Le7/n;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    if-eqz p1, :cond_0

    .line 13
    .line 14
    invoke-virtual {p1}, Le7/n;->a()Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    check-cast v0, Ljava/lang/String;

    .line 19
    .line 20
    invoke-virtual {p1}, Le7/n;->b()Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    check-cast p1, Lc1/b;

    .line 25
    .line 26
    iget-object v1, p0, Ld1/b$c;->i:Ljava/util/HashMap;

    .line 27
    .line 28
    new-instance v2, Ld1/b$c$a;

    .line 29
    .line 30
    invoke-direct {v2, p1}, Ld1/b$c$a;-><init>(Lc1/b;)V

    .line 31
    .line 32
    .line 33
    invoke-static {v1, v0, v2}, Lx3/p;->a(Ljava/util/Map;Ljava/lang/Object;Lt7/a;)Ljava/lang/Object;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 34
    .line 35
    .line 36
    goto :goto_0

    .line 37
    :catchall_0
    move-exception p1

    .line 38
    invoke-static {}, Ld1/b;->b()LC3/n;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    const-string v1, "An error occurred while accessing the cursor\'s row"

    .line 43
    .line 44
    invoke-interface {v0, v1, p1}, LC3/n;->error(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 45
    .line 46
    .line 47
    :cond_0
    :goto_0
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lh4/e;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Ld1/b$c;->a(Lh4/e;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Le7/E;->a:Le7/E;

    .line 7
    .line 8
    return-object p1
.end method
