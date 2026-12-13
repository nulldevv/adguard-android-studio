.class public final Lw2/i$a$b;
.super Lkotlin/jvm/internal/r;
.source "RelatedToLicenseExtensions.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lw2/i$a;->b(LC4/h;)V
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
.field public final synthetic e:Ljava/lang/String;

.field public final synthetic i:LM5/a;

.field public final synthetic j:Lz/e;

.field public final synthetic k:Lkotlin/jvm/functions/Function1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function1<",
            "Ljava/lang/String;",
            "LN0/f;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic l:Landroid/app/Activity;

.field public final synthetic m:Ljava/lang/String;

.field public final synthetic n:Lz/e;


# direct methods
.method public constructor <init>(Ljava/lang/String;LM5/a;Lz/e;Lkotlin/jvm/functions/Function1;Landroid/app/Activity;Ljava/lang/String;Lz/e;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "LM5/a;",
            "Lz/e;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Ljava/lang/String;",
            "+",
            "LN0/f;",
            ">;",
            "Landroid/app/Activity;",
            "Ljava/lang/String;",
            "Lz/e;",
            ")V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lw2/i$a$b;->e:Ljava/lang/String;

    .line 2
    .line 3
    iput-object p2, p0, Lw2/i$a$b;->i:LM5/a;

    .line 4
    .line 5
    iput-object p3, p0, Lw2/i$a$b;->j:Lz/e;

    .line 6
    .line 7
    iput-object p4, p0, Lw2/i$a$b;->k:Lkotlin/jvm/functions/Function1;

    .line 8
    .line 9
    iput-object p5, p0, Lw2/i$a$b;->l:Landroid/app/Activity;

    .line 10
    .line 11
    iput-object p6, p0, Lw2/i$a$b;->m:Ljava/lang/String;

    .line 12
    .line 13
    iput-object p7, p0, Lw2/i$a$b;->n:Lz/e;

    .line 14
    .line 15
    const/4 p1, 0x1

    .line 16
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 17
    .line 18
    .line 19
    return-void
.end method


# virtual methods
.method public final a(LF4/c;)V
    .locals 10

    .line 1
    const-string v0, "$this$defaultAct"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v2, Lkotlin/jvm/internal/G;

    .line 7
    .line 8
    invoke-direct {v2}, Lkotlin/jvm/internal/G;-><init>()V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p1}, LF4/c;->j()Li5/d;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    sget v1, Le/l;->m:I

    .line 16
    .line 17
    invoke-virtual {v0, v1}, Li5/d;->h(I)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {p1}, LF4/c;->h()LC4/f;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    new-instance v1, Lw2/i$a$b$a;

    .line 25
    .line 26
    iget-object v3, p0, Lw2/i$a$b;->e:Ljava/lang/String;

    .line 27
    .line 28
    invoke-direct {v1, v3}, Lw2/i$a$b$a;-><init>(Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    invoke-virtual {v0, v1}, LC4/f;->i(Lkotlin/jvm/functions/Function1;)V

    .line 32
    .line 33
    .line 34
    sget v0, Le/g;->c5:I

    .line 35
    .line 36
    new-instance v9, Lw2/i$a$b$b;

    .line 37
    .line 38
    iget-object v3, p0, Lw2/i$a$b;->i:LM5/a;

    .line 39
    .line 40
    iget-object v4, p0, Lw2/i$a$b;->j:Lz/e;

    .line 41
    .line 42
    iget-object v5, p0, Lw2/i$a$b;->k:Lkotlin/jvm/functions/Function1;

    .line 43
    .line 44
    iget-object v6, p0, Lw2/i$a$b;->l:Landroid/app/Activity;

    .line 45
    .line 46
    iget-object v7, p0, Lw2/i$a$b;->m:Ljava/lang/String;

    .line 47
    .line 48
    iget-object v8, p0, Lw2/i$a$b;->n:Lz/e;

    .line 49
    .line 50
    move-object v1, v9

    .line 51
    invoke-direct/range {v1 .. v8}, Lw2/i$a$b$b;-><init>(Lkotlin/jvm/internal/G;LM5/a;Lz/e;Lkotlin/jvm/functions/Function1;Landroid/app/Activity;Ljava/lang/String;Lz/e;)V

    .line 52
    .line 53
    .line 54
    invoke-virtual {p1, v0, v9}, LF4/c;->e(ILkotlin/jvm/functions/Function1;)V

    .line 55
    .line 56
    .line 57
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LF4/c;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lw2/i$a$b;->a(LF4/c;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Le7/E;->a:Le7/E;

    .line 7
    .line 8
    return-object p1
.end method
