.class public final LG/n$j;
.super Lkotlin/jvm/internal/r;
.source "FilteringLogManager.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LG/n;-><init>(LA1/c;Lm3/e;LD1/a;Lq4/a;Lr4/b;Lh/l;LX3/c;LG/c;Lm3/N;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lt7/a<",
        "Ljava/util/ArrayDeque<",
        "Le7/n<",
        "+",
        "Ljava/lang/Long;",
        "+",
        "LG/h;",
        ">;>;>;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0004\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00010\u0000H\n\u00a2\u0006\u0004\u0008\u0004\u0010\u0005"
    }
    d2 = {
        "Ljava/util/ArrayDeque;",
        "Le7/n;",
        "",
        "LG/h;",
        "a",
        "()Ljava/util/ArrayDeque;"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:LG/n;


# direct methods
.method public constructor <init>(LG/n;)V
    .locals 0

    .line 1
    iput-object p1, p0, LG/n$j;->e:LG/n;

    .line 2
    .line 3
    const/4 p1, 0x0

    .line 4
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final a()Ljava/util/ArrayDeque;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/ArrayDeque<",
            "Le7/n<",
            "Ljava/lang/Long;",
            "LG/h;",
            ">;>;"
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/util/ArrayDeque;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/ArrayDeque;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, LG/n$j;->e:LG/n;

    .line 7
    .line 8
    :try_start_0
    new-instance v2, LG/n$j$a;

    .line 9
    .line 10
    invoke-direct {v2, v0, v1}, LG/n$j$a;-><init>(Ljava/util/ArrayDeque;LG/n;)V

    .line 11
    .line 12
    .line 13
    const/4 v3, 0x0

    .line 14
    invoke-static {v1, v3, v2}, LG/n;->Hb(LG/n;Ljava/lang/Integer;Lkotlin/jvm/functions/Function1;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 15
    .line 16
    .line 17
    goto :goto_0

    .line 18
    :catchall_0
    move-exception v1

    .line 19
    invoke-static {}, LG/n;->Db()LC3/n;

    .line 20
    .line 21
    .line 22
    move-result-object v2

    .line 23
    const-string v3, "Can\'t init events, when get filtering log data, return empty list"

    .line 24
    .line 25
    invoke-interface {v2, v3, v1}, LC3/n;->error(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 26
    .line 27
    .line 28
    :goto_0
    return-object v0
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, LG/n$j;->a()Ljava/util/ArrayDeque;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method
