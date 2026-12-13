.class public final Lq3/d$a;
.super Lkotlin/jvm/internal/r;
.source "AndroidPlatformMigrationAdapterFactoryImpl.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lq3/d;-><init>(Lo3/a;Lh3/f;Lp2/M;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "Lk3/c;",
        "Lk3/a;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0003\u0010\u0004"
    }
    d2 = {
        "Lk3/c;",
        "it",
        "Lk3/a;",
        "a",
        "(Lk3/c;)Lk3/a;"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:Lo3/a;

.field public final synthetic i:Lh3/f;

.field public final synthetic j:Lp2/M;


# direct methods
.method public constructor <init>(Lo3/a;Lh3/f;Lp2/M;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lq3/d$a;->e:Lo3/a;

    .line 2
    .line 3
    iput-object p2, p0, Lq3/d$a;->i:Lh3/f;

    .line 4
    .line 5
    iput-object p3, p0, Lq3/d$a;->j:Lp2/M;

    .line 6
    .line 7
    const/4 p1, 0x1

    .line 8
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 9
    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final a(Lk3/c;)Lk3/a;
    .locals 4

    .line 1
    const-string v0, "it"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Lk3/b;

    .line 7
    .line 8
    iget-object v1, p0, Lq3/d$a;->e:Lo3/a;

    .line 9
    .line 10
    iget-object v2, p0, Lq3/d$a;->i:Lh3/f;

    .line 11
    .line 12
    iget-object v3, p0, Lq3/d$a;->j:Lp2/M;

    .line 13
    .line 14
    invoke-direct {v0, p1, v1, v2, v3}, Lk3/b;-><init>(Lk3/c;Lo3/a;Lh3/f;Lp2/M;)V

    .line 15
    .line 16
    .line 17
    return-object v0
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lk3/c;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lq3/d$a;->a(Lk3/c;)Lk3/a;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method
