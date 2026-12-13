.class public final Lw2/i$a$a;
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
.field public final synthetic e:LM5/a;

.field public final synthetic i:Lz/e;

.field public final synthetic j:Lz/e;

.field public final synthetic k:I

.field public final synthetic l:Lt7/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lt7/a<",
            "Le7/E;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic m:Landroid/app/Activity;

.field public final synthetic n:Ljava/lang/String;


# direct methods
.method public constructor <init>(LM5/a;Lz/e;Lz/e;ILt7/a;Landroid/app/Activity;Ljava/lang/String;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LM5/a;",
            "Lz/e;",
            "Lz/e;",
            "I",
            "Lt7/a<",
            "Le7/E;",
            ">;",
            "Landroid/app/Activity;",
            "Ljava/lang/String;",
            ")V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lw2/i$a$a;->e:LM5/a;

    .line 2
    .line 3
    iput-object p2, p0, Lw2/i$a$a;->i:Lz/e;

    .line 4
    .line 5
    iput-object p3, p0, Lw2/i$a$a;->j:Lz/e;

    .line 6
    .line 7
    iput p4, p0, Lw2/i$a$a;->k:I

    .line 8
    .line 9
    iput-object p5, p0, Lw2/i$a$a;->l:Lt7/a;

    .line 10
    .line 11
    iput-object p6, p0, Lw2/i$a$a;->m:Landroid/app/Activity;

    .line 12
    .line 13
    iput-object p7, p0, Lw2/i$a$a;->n:Ljava/lang/String;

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
    invoke-virtual {p1}, LF4/c;->j()Li5/d;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    sget v1, Le/l;->c:I

    .line 11
    .line 12
    invoke-virtual {v0, v1}, Li5/d;->h(I)V

    .line 13
    .line 14
    .line 15
    sget v0, Le/g;->X4:I

    .line 16
    .line 17
    new-instance v9, Lw2/i$a$a$a;

    .line 18
    .line 19
    iget-object v2, p0, Lw2/i$a$a;->e:LM5/a;

    .line 20
    .line 21
    iget-object v3, p0, Lw2/i$a$a;->i:Lz/e;

    .line 22
    .line 23
    iget-object v4, p0, Lw2/i$a$a;->j:Lz/e;

    .line 24
    .line 25
    iget v5, p0, Lw2/i$a$a;->k:I

    .line 26
    .line 27
    iget-object v6, p0, Lw2/i$a$a;->l:Lt7/a;

    .line 28
    .line 29
    iget-object v7, p0, Lw2/i$a$a;->m:Landroid/app/Activity;

    .line 30
    .line 31
    iget-object v8, p0, Lw2/i$a$a;->n:Ljava/lang/String;

    .line 32
    .line 33
    move-object v1, v9

    .line 34
    invoke-direct/range {v1 .. v8}, Lw2/i$a$a$a;-><init>(LM5/a;Lz/e;Lz/e;ILt7/a;Landroid/app/Activity;Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    invoke-virtual {p1, v0, v9}, LF4/c;->e(ILkotlin/jvm/functions/Function1;)V

    .line 38
    .line 39
    .line 40
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LF4/c;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lw2/i$a$a;->a(LF4/c;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Le7/E;->a:Le7/E;

    .line 7
    .line 8
    return-object p1
.end method
