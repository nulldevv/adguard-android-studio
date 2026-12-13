.class public final Lb2/x$f$e$b$a;
.super Lkotlin/jvm/internal/r;
.source "RelatedToImportExportSettingsExtensions.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lb2/x$f$e$b;->a(LE4/b;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "LE4/i;",
        "Le7/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0002\u0010\u0003"
    }
    d2 = {
        "LE4/i;",
        "Le7/E;",
        "b",
        "(LE4/i;)V"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:Landroidx/activity/ComponentActivity;

.field public final synthetic i:Ljava/lang/String;

.field public final synthetic j:Landroid/net/Uri;


# direct methods
.method public constructor <init>(Landroidx/activity/ComponentActivity;Ljava/lang/String;Landroid/net/Uri;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lb2/x$f$e$b$a;->e:Landroidx/activity/ComponentActivity;

    .line 2
    .line 3
    iput-object p2, p0, Lb2/x$f$e$b$a;->i:Ljava/lang/String;

    .line 4
    .line 5
    iput-object p3, p0, Lb2/x$f$e$b$a;->j:Landroid/net/Uri;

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

.method public static synthetic a(Landroidx/activity/ComponentActivity;Ljava/lang/String;Landroid/net/Uri;Ly4/p;LD4/j;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3, p4}, Lb2/x$f$e$b$a;->c(Landroidx/activity/ComponentActivity;Ljava/lang/String;Landroid/net/Uri;Ly4/p;LD4/j;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final c(Landroidx/activity/ComponentActivity;Ljava/lang/String;Landroid/net/Uri;Ly4/p;LD4/j;)V
    .locals 1

    .line 1
    const-string v0, "$activity"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "$uri"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "dialog"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string v0, "<anonymous parameter 1>"

    .line 17
    .line 18
    invoke-static {p4, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    invoke-interface {p3}, Ly4/d;->dismiss()V

    .line 22
    .line 23
    .line 24
    new-instance p3, Lb2/x$f$e$b$a$a;

    .line 25
    .line 26
    invoke-direct {p3, p0}, Lb2/x$f$e$b$a$a;-><init>(Landroidx/activity/ComponentActivity;)V

    .line 27
    .line 28
    .line 29
    const-string p4, ""

    .line 30
    .line 31
    invoke-static {p0, p1, p2, p4, p3}, Lg/h;->a(Landroid/app/Activity;Ljava/lang/String;Landroid/net/Uri;Ljava/lang/String;Lt7/a;)V

    .line 32
    .line 33
    .line 34
    return-void
.end method


# virtual methods
.method public final b(LE4/i;)V
    .locals 4

    .line 1
    const-string v0, "$this$positive"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, LE4/i;->c()Li5/d;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    sget v1, Le/l;->ik:I

    .line 11
    .line 12
    invoke-virtual {v0, v1}, Li5/d;->h(I)V

    .line 13
    .line 14
    .line 15
    iget-object v0, p0, Lb2/x$f$e$b$a;->e:Landroidx/activity/ComponentActivity;

    .line 16
    .line 17
    iget-object v1, p0, Lb2/x$f$e$b$a;->i:Ljava/lang/String;

    .line 18
    .line 19
    iget-object v2, p0, Lb2/x$f$e$b$a;->j:Landroid/net/Uri;

    .line 20
    .line 21
    new-instance v3, Lb2/E;

    .line 22
    .line 23
    invoke-direct {v3, v0, v1, v2}, Lb2/E;-><init>(Landroidx/activity/ComponentActivity;Ljava/lang/String;Landroid/net/Uri;)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {p1, v3}, LE4/i;->d(Ly4/d$b;)V

    .line 27
    .line 28
    .line 29
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LE4/i;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lb2/x$f$e$b$a;->b(LE4/i;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Le7/E;->a:Le7/E;

    .line 7
    .line 8
    return-object p1
.end method
