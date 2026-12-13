.class public final Lv1/d$b;
.super Lkotlin/jvm/internal/r;
.source "BaseRespawnConfigurator.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lv1/d;->b()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function2<",
        "Lv3/e;",
        "Lv3/g;",
        "Le7/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n\u00a2\u0006\u0004\u0008\u0004\u0010\u0005"
    }
    d2 = {
        "Lv3/e;",
        "Lv3/g;",
        "it",
        "Le7/E;",
        "a",
        "(Lv3/e;Lv3/g;)V"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:Lv1/d;


# direct methods
.method public constructor <init>(Lv1/d;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lv1/d$b;->e:Lv1/d;

    .line 2
    .line 3
    const/4 p1, 0x2

    .line 4
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final a(Lv3/e;Lv3/g;)V
    .locals 1

    .line 1
    const-string v0, "$this$inflate"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "it"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    new-instance p2, Lv1/d$b$a;

    .line 12
    .line 13
    iget-object v0, p0, Lv1/d$b;->e:Lv1/d;

    .line 14
    .line 15
    invoke-direct {p2, p1, v0}, Lv1/d$b$a;-><init>(Lv3/e;Lv1/d;)V

    .line 16
    .line 17
    .line 18
    const-class v0, Lh/k;

    .line 19
    .line 20
    invoke-static {v0}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    invoke-virtual {p1, v0, p2}, Lv3/e;->a(Ljava/lang/Object;Lt7/a;)V

    .line 25
    .line 26
    .line 27
    new-instance p2, Lv1/d$b$b;

    .line 28
    .line 29
    invoke-direct {p2, p1}, Lv1/d$b$b;-><init>(Lv3/e;)V

    .line 30
    .line 31
    .line 32
    const-class v0, LC3/o;

    .line 33
    .line 34
    invoke-static {v0}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    invoke-virtual {p1, v0, p2}, Lv3/e;->a(Ljava/lang/Object;Lt7/a;)V

    .line 39
    .line 40
    .line 41
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lv3/e;

    .line 2
    .line 3
    check-cast p2, Lv3/g;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, Lv1/d$b;->a(Lv3/e;Lv3/g;)V

    .line 6
    .line 7
    .line 8
    sget-object p1, Le7/E;->a:Le7/E;

    .line 9
    .line 10
    return-object p1
.end method
