.class public final Lw2/i$b$a;
.super Lkotlin/jvm/internal/r;
.source "RelatedToLicenseExtensions.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lw2/i$b;->a(LC4/h;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "LF4/c;",
        "Le7/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0002\u0010\u0003"
    }
    d2 = {
        "LF4/c;",
        "Le7/E;",
        "a",
        "(LF4/c;)V"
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

.field public final synthetic i:I

.field public final synthetic j:Landroid/app/Activity;

.field public final synthetic k:Lz/e;


# direct methods
.method public constructor <init>(Lt7/a;ILandroid/app/Activity;Lz/e;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lt7/a<",
            "+",
            "LN0/c;",
            ">;I",
            "Landroid/app/Activity;",
            "Lz/e;",
            ")V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lw2/i$b$a;->e:Lt7/a;

    .line 2
    .line 3
    iput p2, p0, Lw2/i$b$a;->i:I

    .line 4
    .line 5
    iput-object p3, p0, Lw2/i$b$a;->j:Landroid/app/Activity;

    .line 6
    .line 7
    iput-object p4, p0, Lw2/i$b$a;->k:Lz/e;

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
.method public final a(LF4/c;)V
    .locals 6

    .line 1
    const-string v0, "$this$defaultAct"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget v0, Le/g;->j5:I

    .line 7
    .line 8
    new-instance v1, Lw2/i$b$a$a;

    .line 9
    .line 10
    iget-object v2, p0, Lw2/i$b$a;->e:Lt7/a;

    .line 11
    .line 12
    iget v3, p0, Lw2/i$b$a;->i:I

    .line 13
    .line 14
    iget-object v4, p0, Lw2/i$b$a;->j:Landroid/app/Activity;

    .line 15
    .line 16
    iget-object v5, p0, Lw2/i$b$a;->k:Lz/e;

    .line 17
    .line 18
    invoke-direct {v1, v2, v3, v4, v5}, Lw2/i$b$a$a;-><init>(Lt7/a;ILandroid/app/Activity;Lz/e;)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {p1, v0, v1}, LF4/c;->l(ILkotlin/jvm/functions/Function1;)V

    .line 22
    .line 23
    .line 24
    invoke-virtual {p1}, LF4/c;->j()Li5/d;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    sget v1, Le/l;->p4:I

    .line 29
    .line 30
    invoke-virtual {v0, v1}, Li5/d;->h(I)V

    .line 31
    .line 32
    .line 33
    invoke-virtual {p1}, LF4/c;->h()LC4/f;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    sget v0, Le/l;->o4:I

    .line 38
    .line 39
    invoke-virtual {p1, v0}, LC4/f;->g(I)V

    .line 40
    .line 41
    .line 42
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LF4/c;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lw2/i$b$a;->a(LF4/c;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Le7/E;->a:Le7/E;

    .line 7
    .line 8
    return-object p1
.end method
