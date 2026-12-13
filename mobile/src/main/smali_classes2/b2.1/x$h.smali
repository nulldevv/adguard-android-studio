.class public final Lb2/x$h;
.super Lkotlin/jvm/internal/r;
.source "RelatedToImportExportSettingsExtensions.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lb2/x;->m(Landroid/app/Activity;Landroid/view/View;Lb2/p0;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lb2/x$h$c;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "LC4/b;",
        "Le7/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0002\u0010\u0003"
    }
    d2 = {
        "LC4/b;",
        "Le7/E;",
        "a",
        "(LC4/b;)V"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:Lb2/p0;

.field public final synthetic i:Landroid/app/Activity;

.field public final synthetic j:Landroid/view/View;


# direct methods
.method public constructor <init>(Lb2/p0;Landroid/app/Activity;Landroid/view/View;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lb2/x$h;->e:Lb2/p0;

    .line 2
    .line 3
    iput-object p2, p0, Lb2/x$h;->i:Landroid/app/Activity;

    .line 4
    .line 5
    iput-object p3, p0, Lb2/x$h;->j:Landroid/view/View;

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
.method public final a(LC4/b;)V
    .locals 3

    .line 1
    const-string v0, "$this$defaultDialog"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget v0, Le/g;->w:I

    .line 7
    .line 8
    new-instance v1, Lb2/x$h$a;

    .line 9
    .line 10
    iget-object v2, p0, Lb2/x$h;->e:Lb2/p0;

    .line 11
    .line 12
    invoke-direct {v1, v2}, Lb2/x$h$a;-><init>(Lb2/p0;)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {p1, v0, v1}, LC4/b;->D(ILkotlin/jvm/functions/Function1;)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {p1}, LC4/a;->v()Li5/d;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    sget v1, Le/l;->Qj:I

    .line 23
    .line 24
    invoke-virtual {v0, v1}, Li5/d;->h(I)V

    .line 25
    .line 26
    .line 27
    invoke-virtual {p1}, LC4/a;->o()LC4/f;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    iget-object v1, p0, Lb2/x$h;->e:Lb2/p0;

    .line 32
    .line 33
    sget-object v2, Lb2/x$h$c;->a:[I

    .line 34
    .line 35
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 36
    .line 37
    .line 38
    move-result v1

    .line 39
    aget v1, v2, v1

    .line 40
    .line 41
    const/4 v2, 0x1

    .line 42
    if-eq v1, v2, :cond_1

    .line 43
    .line 44
    const/4 v2, 0x2

    .line 45
    if-ne v1, v2, :cond_0

    .line 46
    .line 47
    sget v1, Le/l;->Oj:I

    .line 48
    .line 49
    goto :goto_0

    .line 50
    :cond_0
    new-instance p1, Le7/l;

    .line 51
    .line 52
    invoke-direct {p1}, Le7/l;-><init>()V

    .line 53
    .line 54
    .line 55
    throw p1

    .line 56
    :cond_1
    sget v1, Le/l;->Pj:I

    .line 57
    .line 58
    :goto_0
    invoke-virtual {v0, v1}, LC4/f;->g(I)V

    .line 59
    .line 60
    .line 61
    new-instance v0, Lb2/x$h$b;

    .line 62
    .line 63
    iget-object v1, p0, Lb2/x$h;->i:Landroid/app/Activity;

    .line 64
    .line 65
    iget-object v2, p0, Lb2/x$h;->j:Landroid/view/View;

    .line 66
    .line 67
    invoke-direct {v0, v1, v2}, Lb2/x$h$b;-><init>(Landroid/app/Activity;Landroid/view/View;)V

    .line 68
    .line 69
    .line 70
    invoke-virtual {p1, v0}, LC4/b;->A(Lkotlin/jvm/functions/Function1;)V

    .line 71
    .line 72
    .line 73
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LC4/b;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lb2/x$h;->a(LC4/b;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Le7/E;->a:Le7/E;

    .line 7
    .line 8
    return-object p1
.end method
