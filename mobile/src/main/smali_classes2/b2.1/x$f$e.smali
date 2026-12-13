.class public final Lb2/x$f$e;
.super Lkotlin/jvm/internal/r;
.source "RelatedToImportExportSettingsExtensions.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lb2/x$f;->c(LC4/h;)V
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

.field public final synthetic i:Landroidx/activity/ComponentActivity;

.field public final synthetic j:Landroid/net/Uri;


# direct methods
.method public constructor <init>(Ljava/lang/String;Landroidx/activity/ComponentActivity;Landroid/net/Uri;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lb2/x$f$e;->e:Ljava/lang/String;

    .line 2
    .line 3
    iput-object p2, p0, Lb2/x$f$e;->i:Landroidx/activity/ComponentActivity;

    .line 4
    .line 5
    iput-object p3, p0, Lb2/x$f$e;->j:Landroid/net/Uri;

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
.method public final a(LF4/c;)V
    .locals 4

    .line 1
    const-string v0, "$this$defaultAct"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget v0, Le/g;->t:I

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
    sget v1, Le/l;->hk:I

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
    new-instance v1, Lb2/x$f$e$a;

    .line 25
    .line 26
    iget-object v2, p0, Lb2/x$f$e;->e:Ljava/lang/String;

    .line 27
    .line 28
    invoke-direct {v1, v2}, Lb2/x$f$e$a;-><init>(Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    invoke-virtual {v0, v1}, LC4/f;->i(Lkotlin/jvm/functions/Function1;)V

    .line 32
    .line 33
    .line 34
    new-instance v0, Lb2/x$f$e$b;

    .line 35
    .line 36
    iget-object v1, p0, Lb2/x$f$e;->i:Landroidx/activity/ComponentActivity;

    .line 37
    .line 38
    iget-object v2, p0, Lb2/x$f$e;->e:Ljava/lang/String;

    .line 39
    .line 40
    iget-object v3, p0, Lb2/x$f$e;->j:Landroid/net/Uri;

    .line 41
    .line 42
    invoke-direct {v0, v1, v2, v3}, Lb2/x$f$e$b;-><init>(Landroidx/activity/ComponentActivity;Ljava/lang/String;Landroid/net/Uri;)V

    .line 43
    .line 44
    .line 45
    invoke-virtual {p1, v0}, LF4/c;->d(Lkotlin/jvm/functions/Function1;)V

    .line 46
    .line 47
    .line 48
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LF4/c;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lb2/x$f$e;->a(LF4/c;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Le7/E;->a:Le7/E;

    .line 7
    .line 8
    return-object p1
.end method
