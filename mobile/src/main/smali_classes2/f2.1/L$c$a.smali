.class public final Lf2/L$c$a;
.super Lkotlin/jvm/internal/r;
.source "TabFragment.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lf2/L$c;->a(Landroid/view/View;Ljava/lang/String;II)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "LM4/e;",
        "Le7/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0002\u0010\u0003"
    }
    d2 = {
        "LM4/e;",
        "Le7/E;",
        "a",
        "(LM4/e;)V"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:Lf2/L;

.field public final synthetic i:Ljava/lang/String;

.field public final synthetic j:Landroid/view/View;

.field public final synthetic k:Landroidx/fragment/app/FragmentActivity;


# direct methods
.method public constructor <init>(Lf2/L;Ljava/lang/String;Landroid/view/View;Landroidx/fragment/app/FragmentActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lf2/L$c$a;->e:Lf2/L;

    .line 2
    .line 3
    iput-object p2, p0, Lf2/L$c$a;->i:Ljava/lang/String;

    .line 4
    .line 5
    iput-object p3, p0, Lf2/L$c$a;->j:Landroid/view/View;

    .line 6
    .line 7
    iput-object p4, p0, Lf2/L$c$a;->k:Landroidx/fragment/app/FragmentActivity;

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
.method public final a(LM4/e;)V
    .locals 10

    .line 1
    const-string v0, "$this$popupRecycler"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Lf2/L$c$a$a;

    .line 7
    .line 8
    iget-object v1, p0, Lf2/L$c$a;->e:Lf2/L;

    .line 9
    .line 10
    iget-object v2, p0, Lf2/L$c$a;->i:Ljava/lang/String;

    .line 11
    .line 12
    iget-object v3, p0, Lf2/L$c$a;->j:Landroid/view/View;

    .line 13
    .line 14
    invoke-direct {v0, v1, v2, v3, p1}, Lf2/L$c$a$a;-><init>(Lf2/L;Ljava/lang/String;Landroid/view/View;LM4/e;)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {p1, v0}, LM4/e;->c(Lkotlin/jvm/functions/Function1;)V

    .line 18
    .line 19
    .line 20
    new-instance v0, Lf2/L$c$a$b;

    .line 21
    .line 22
    iget-object v1, p0, Lf2/L$c$a;->j:Landroid/view/View;

    .line 23
    .line 24
    iget-object v2, p0, Lf2/L$c$a;->e:Lf2/L;

    .line 25
    .line 26
    iget-object v3, p0, Lf2/L$c$a;->i:Ljava/lang/String;

    .line 27
    .line 28
    invoke-direct {v0, v1, p1, v2, v3}, Lf2/L$c$a$b;-><init>(Landroid/view/View;LM4/e;Lf2/L;Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    invoke-virtual {p1, v0}, LM4/e;->c(Lkotlin/jvm/functions/Function1;)V

    .line 32
    .line 33
    .line 34
    new-instance v0, Lf2/L$c$a$c;

    .line 35
    .line 36
    iget-object v5, p0, Lf2/L$c$a;->j:Landroid/view/View;

    .line 37
    .line 38
    iget-object v7, p0, Lf2/L$c$a;->e:Lf2/L;

    .line 39
    .line 40
    iget-object v8, p0, Lf2/L$c$a;->k:Landroidx/fragment/app/FragmentActivity;

    .line 41
    .line 42
    iget-object v9, p0, Lf2/L$c$a;->i:Ljava/lang/String;

    .line 43
    .line 44
    move-object v4, v0

    .line 45
    move-object v6, p1

    .line 46
    invoke-direct/range {v4 .. v9}, Lf2/L$c$a$c;-><init>(Landroid/view/View;LM4/e;Lf2/L;Landroidx/fragment/app/FragmentActivity;Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    invoke-virtual {p1, v0}, LM4/e;->c(Lkotlin/jvm/functions/Function1;)V

    .line 50
    .line 51
    .line 52
    new-instance v0, Lf2/L$c$a$d;

    .line 53
    .line 54
    iget-object v1, p0, Lf2/L$c$a;->j:Landroid/view/View;

    .line 55
    .line 56
    iget-object v2, p0, Lf2/L$c$a;->k:Landroidx/fragment/app/FragmentActivity;

    .line 57
    .line 58
    iget-object v3, p0, Lf2/L$c$a;->i:Ljava/lang/String;

    .line 59
    .line 60
    invoke-direct {v0, v1, p1, v2, v3}, Lf2/L$c$a$d;-><init>(Landroid/view/View;LM4/e;Landroidx/fragment/app/FragmentActivity;Ljava/lang/String;)V

    .line 61
    .line 62
    .line 63
    invoke-virtual {p1, v0}, LM4/e;->c(Lkotlin/jvm/functions/Function1;)V

    .line 64
    .line 65
    .line 66
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LM4/e;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lf2/L$c$a;->a(LM4/e;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Le7/E;->a:Le7/E;

    .line 7
    .line 8
    return-object p1
.end method
