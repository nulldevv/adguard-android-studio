.class public final Lb2/x$g$l;
.super Lkotlin/jvm/internal/r;
.source "RelatedToImportExportSettingsExtensions.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lb2/x$g;->d(LC4/h;)V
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
.field public final synthetic e:Lkotlin/jvm/internal/D;

.field public final synthetic i:LN2/b;

.field public final synthetic j:Landroidx/activity/ComponentActivity;

.field public final synthetic k:Lkotlin/jvm/internal/D;

.field public final synthetic l:LC5/c;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LC5/c<",
            "Ly4/p;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic m:I


# direct methods
.method public constructor <init>(Lkotlin/jvm/internal/D;LN2/b;Landroidx/activity/ComponentActivity;Lkotlin/jvm/internal/D;LC5/c;I)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/internal/D;",
            "LN2/b;",
            "Landroidx/activity/ComponentActivity;",
            "Lkotlin/jvm/internal/D;",
            "LC5/c<",
            "Ly4/p;",
            ">;I)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lb2/x$g$l;->e:Lkotlin/jvm/internal/D;

    .line 2
    .line 3
    iput-object p2, p0, Lb2/x$g$l;->i:LN2/b;

    .line 4
    .line 5
    iput-object p3, p0, Lb2/x$g$l;->j:Landroidx/activity/ComponentActivity;

    .line 6
    .line 7
    iput-object p4, p0, Lb2/x$g$l;->k:Lkotlin/jvm/internal/D;

    .line 8
    .line 9
    iput-object p5, p0, Lb2/x$g$l;->l:LC5/c;

    .line 10
    .line 11
    iput p6, p0, Lb2/x$g$l;->m:I

    .line 12
    .line 13
    const/4 p1, 0x1

    .line 14
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 15
    .line 16
    .line 17
    return-void
.end method


# virtual methods
.method public final a(LF4/c;)V
    .locals 9

    .line 1
    const-string v0, "$this$defaultAct"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget v0, Le/g;->s:I

    .line 7
    .line 8
    invoke-virtual {p1, v0}, LF4/c;->k(I)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p1}, LF4/c;->j()Li5/d;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    sget v1, Le/l;->Gl:I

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
    sget v1, Le/l;->Fl:I

    .line 25
    .line 26
    invoke-virtual {v0, v1}, LC4/f;->g(I)V

    .line 27
    .line 28
    .line 29
    new-instance v0, Lb2/x$g$l$a;

    .line 30
    .line 31
    iget-object v3, p0, Lb2/x$g$l;->e:Lkotlin/jvm/internal/D;

    .line 32
    .line 33
    iget-object v4, p0, Lb2/x$g$l;->i:LN2/b;

    .line 34
    .line 35
    iget-object v5, p0, Lb2/x$g$l;->j:Landroidx/activity/ComponentActivity;

    .line 36
    .line 37
    iget-object v6, p0, Lb2/x$g$l;->k:Lkotlin/jvm/internal/D;

    .line 38
    .line 39
    iget-object v7, p0, Lb2/x$g$l;->l:LC5/c;

    .line 40
    .line 41
    iget v8, p0, Lb2/x$g$l;->m:I

    .line 42
    .line 43
    move-object v2, v0

    .line 44
    invoke-direct/range {v2 .. v8}, Lb2/x$g$l$a;-><init>(Lkotlin/jvm/internal/D;LN2/b;Landroidx/activity/ComponentActivity;Lkotlin/jvm/internal/D;LC5/c;I)V

    .line 45
    .line 46
    .line 47
    invoke-virtual {p1, v0}, LF4/c;->d(Lkotlin/jvm/functions/Function1;)V

    .line 48
    .line 49
    .line 50
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LF4/c;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lb2/x$g$l;->a(LF4/c;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Le7/E;->a:Le7/E;

    .line 7
    .line 8
    return-object p1
.end method
