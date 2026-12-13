.class public final Lb2/x$g$q;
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
.field public final synthetic e:LO2/l;

.field public final synthetic i:LN2/b;

.field public final synthetic j:Landroid/net/Uri;


# direct methods
.method public constructor <init>(LO2/l;LN2/b;Landroid/net/Uri;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lb2/x$g$q;->e:LO2/l;

    .line 2
    .line 3
    iput-object p2, p0, Lb2/x$g$q;->i:LN2/b;

    .line 4
    .line 5
    iput-object p3, p0, Lb2/x$g$q;->j:Landroid/net/Uri;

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
    .locals 5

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
    sget v1, Le/l;->Nl:I

    .line 11
    .line 12
    invoke-virtual {v0, v1}, Li5/d;->h(I)V

    .line 13
    .line 14
    .line 15
    sget v0, Le/g;->j5:I

    .line 16
    .line 17
    new-instance v1, Lb2/x$g$q$a;

    .line 18
    .line 19
    iget-object v2, p0, Lb2/x$g$q;->e:LO2/l;

    .line 20
    .line 21
    iget-object v3, p0, Lb2/x$g$q;->i:LN2/b;

    .line 22
    .line 23
    iget-object v4, p0, Lb2/x$g$q;->j:Landroid/net/Uri;

    .line 24
    .line 25
    invoke-direct {v1, v2, v3, v4}, Lb2/x$g$q$a;-><init>(LO2/l;LN2/b;Landroid/net/Uri;)V

    .line 26
    .line 27
    .line 28
    invoke-virtual {p1, v0, v1}, LF4/c;->e(ILkotlin/jvm/functions/Function1;)V

    .line 29
    .line 30
    .line 31
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LF4/c;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lb2/x$g$q;->a(LF4/c;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Le7/E;->a:Le7/E;

    .line 7
    .line 8
    return-object p1
.end method
