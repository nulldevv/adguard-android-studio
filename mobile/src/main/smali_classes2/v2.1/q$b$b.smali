.class public final Lv2/q$b$b;
.super Lkotlin/jvm/internal/r;
.source "RelatedToCreateShorcutXiaomiExtensions.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lv2/q$b;->b(LC4/b;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "LD4/g;",
        "Le7/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0002\u0010\u0003"
    }
    d2 = {
        "LD4/g;",
        "Le7/E;",
        "a",
        "(LD4/g;)V"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:Landroid/app/Activity;

.field public final synthetic i:Lt7/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lt7/a<",
            "Le7/E;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic j:Lkotlin/jvm/internal/D;

.field public final synthetic k:Lt7/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lt7/a<",
            "Le7/E;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Landroid/app/Activity;Lt7/a;Lkotlin/jvm/internal/D;Lt7/a;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/app/Activity;",
            "Lt7/a<",
            "Le7/E;",
            ">;",
            "Lkotlin/jvm/internal/D;",
            "Lt7/a<",
            "Le7/E;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lv2/q$b$b;->e:Landroid/app/Activity;

    .line 2
    .line 3
    iput-object p2, p0, Lv2/q$b$b;->i:Lt7/a;

    .line 4
    .line 5
    iput-object p3, p0, Lv2/q$b$b;->j:Lkotlin/jvm/internal/D;

    .line 6
    .line 7
    iput-object p4, p0, Lv2/q$b$b;->k:Lt7/a;

    .line 8
    .line 9
    const/4 p1, 0x1

    .line 10
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 11
    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public final a(LD4/g;)V
    .locals 4

    .line 1
    const-string v0, "$this$buttons"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Lv2/q$b$b$a;

    .line 7
    .line 8
    iget-object v1, p0, Lv2/q$b$b;->e:Landroid/app/Activity;

    .line 9
    .line 10
    iget-object v2, p0, Lv2/q$b$b;->i:Lt7/a;

    .line 11
    .line 12
    iget-object v3, p0, Lv2/q$b$b;->j:Lkotlin/jvm/internal/D;

    .line 13
    .line 14
    invoke-direct {v0, v1, v2, v3}, Lv2/q$b$b$a;-><init>(Landroid/app/Activity;Lt7/a;Lkotlin/jvm/internal/D;)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {p1, v0}, LD4/g;->q(Lkotlin/jvm/functions/Function1;)Z

    .line 18
    .line 19
    .line 20
    new-instance v0, Lv2/q$b$b$b;

    .line 21
    .line 22
    iget-object v1, p0, Lv2/q$b$b;->k:Lt7/a;

    .line 23
    .line 24
    invoke-direct {v0, v1}, Lv2/q$b$b$b;-><init>(Lt7/a;)V

    .line 25
    .line 26
    .line 27
    invoke-virtual {p1, v0}, LD4/g;->o(Lkotlin/jvm/functions/Function1;)Z

    .line 28
    .line 29
    .line 30
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LD4/g;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lv2/q$b$b;->a(LD4/g;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Le7/E;->a:Le7/E;

    .line 7
    .line 8
    return-object p1
.end method
