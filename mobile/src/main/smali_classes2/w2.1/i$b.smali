.class public final Lw2/i$b;
.super Lkotlin/jvm/internal/r;
.source "RelatedToLicenseExtensions.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lw2/i;->b(Lw2/d;Landroid/app/Activity;Lz/e;Lt7/a;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "LC4/h;",
        "Le7/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0002\u0010\u0003"
    }
    d2 = {
        "LC4/h;",
        "Le7/E;",
        "a",
        "(LC4/h;)V"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:Lt7/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lt7/a<",
            "LN0/c;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic i:Landroid/app/Activity;

.field public final synthetic j:Lz/e;


# direct methods
.method public constructor <init>(Lt7/a;Landroid/app/Activity;Lz/e;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lt7/a<",
            "+",
            "LN0/c;",
            ">;",
            "Landroid/app/Activity;",
            "Lz/e;",
            ")V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lw2/i$b;->e:Lt7/a;

    .line 2
    .line 3
    iput-object p2, p0, Lw2/i$b;->i:Landroid/app/Activity;

    .line 4
    .line 5
    iput-object p3, p0, Lw2/i$b;->j:Lz/e;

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
.method public final a(LC4/h;)V
    .locals 6

    .line 1
    const-string v0, "$this$sceneDialog"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, LC4/h;->e()I

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    invoke-virtual {p1}, LC4/h;->e()I

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    new-instance v2, Lw2/i$b$a;

    .line 15
    .line 16
    iget-object v3, p0, Lw2/i$b;->e:Lt7/a;

    .line 17
    .line 18
    iget-object v4, p0, Lw2/i$b;->i:Landroid/app/Activity;

    .line 19
    .line 20
    iget-object v5, p0, Lw2/i$b;->j:Lz/e;

    .line 21
    .line 22
    invoke-direct {v2, v3, v1, v4, v5}, Lw2/i$b$a;-><init>(Lt7/a;ILandroid/app/Activity;Lz/e;)V

    .line 23
    .line 24
    .line 25
    const-string v3, "Check license act"

    .line 26
    .line 27
    invoke-virtual {p1, v0, v3, v2}, LC4/h;->a(ILjava/lang/String;Lkotlin/jvm/functions/Function1;)V

    .line 28
    .line 29
    .line 30
    const-string v0, "Failed activation license act"

    .line 31
    .line 32
    sget-object v2, Lw2/i$b$b;->e:Lw2/i$b$b;

    .line 33
    .line 34
    invoke-virtual {p1, v1, v0, v2}, LC4/h;->a(ILjava/lang/String;Lkotlin/jvm/functions/Function1;)V

    .line 35
    .line 36
    .line 37
    sget-object v0, Ly4/l;->Close:Ly4/l;

    .line 38
    .line 39
    invoke-virtual {p1, v0}, LC4/h;->k(Ly4/l;)V

    .line 40
    .line 41
    .line 42
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LC4/h;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lw2/i$b;->a(LC4/h;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Le7/E;->a:Le7/E;

    .line 7
    .line 8
    return-object p1
.end method
