.class public final Lb2/x$c;
.super Lkotlin/jvm/internal/r;
.source "RelatedToImportExportSettingsExtensions.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lb2/x;->h(Lb2/w;Landroid/app/Activity;Landroidx/fragment/app/Fragment;Landroid/view/View;III[ILt7/a;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lb2/x$c$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "Ly4/o;",
        "Le7/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0003\u0010\u0004"
    }
    d2 = {
        "Ly4/o;",
        "requestResult",
        "Le7/E;",
        "a",
        "(Ly4/o;)V"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:Lb2/w;

.field public final synthetic i:Landroidx/fragment/app/Fragment;

.field public final synthetic j:I

.field public final synthetic k:Landroid/app/Activity;

.field public final synthetic l:Landroid/view/View;


# direct methods
.method public constructor <init>(Lb2/w;Landroidx/fragment/app/Fragment;ILandroid/app/Activity;Landroid/view/View;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lb2/x$c;->e:Lb2/w;

    .line 2
    .line 3
    iput-object p2, p0, Lb2/x$c;->i:Landroidx/fragment/app/Fragment;

    .line 4
    .line 5
    iput p3, p0, Lb2/x$c;->j:I

    .line 6
    .line 7
    iput-object p4, p0, Lb2/x$c;->k:Landroid/app/Activity;

    .line 8
    .line 9
    iput-object p5, p0, Lb2/x$c;->l:Landroid/view/View;

    .line 10
    .line 11
    const/4 p1, 0x1

    .line 12
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 13
    .line 14
    .line 15
    return-void
.end method


# virtual methods
.method public final a(Ly4/o;)V
    .locals 2

    .line 1
    const-string v0, "requestResult"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, Lb2/x$c$a;->a:[I

    .line 7
    .line 8
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    aget p1, v0, p1

    .line 13
    .line 14
    const/4 v0, 0x1

    .line 15
    if-eq p1, v0, :cond_2

    .line 16
    .line 17
    const/4 v0, 0x2

    .line 18
    if-eq p1, v0, :cond_1

    .line 19
    .line 20
    const/4 v0, 0x3

    .line 21
    if-eq p1, v0, :cond_0

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    iget-object p1, p0, Lb2/x$c;->l:Landroid/view/View;

    .line 25
    .line 26
    sget-object v0, Lb2/p0;->Import:Lb2/p0;

    .line 27
    .line 28
    invoke-static {p1, v0}, Lb2/x;->d(Landroid/view/View;Lb2/p0;)V

    .line 29
    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_1
    iget-object p1, p0, Lb2/x$c;->k:Landroid/app/Activity;

    .line 33
    .line 34
    iget-object v0, p0, Lb2/x$c;->l:Landroid/view/View;

    .line 35
    .line 36
    sget-object v1, Lb2/p0;->Import:Lb2/p0;

    .line 37
    .line 38
    invoke-static {p1, v0, v1}, Lb2/x;->e(Landroid/app/Activity;Landroid/view/View;Lb2/p0;)V

    .line 39
    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_2
    iget-object p1, p0, Lb2/x$c;->e:Lb2/w;

    .line 43
    .line 44
    iget-object v0, p0, Lb2/x$c;->i:Landroidx/fragment/app/Fragment;

    .line 45
    .line 46
    iget v1, p0, Lb2/x$c;->j:I

    .line 47
    .line 48
    invoke-static {p1, v0, v1}, Lb2/x;->o(Lb2/w;Landroidx/fragment/app/Fragment;I)V

    .line 49
    .line 50
    .line 51
    :goto_0
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Ly4/o;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lb2/x$c;->a(Ly4/o;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Le7/E;->a:Le7/E;

    .line 7
    .line 8
    return-object p1
.end method
