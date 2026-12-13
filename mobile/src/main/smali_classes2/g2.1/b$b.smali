.class public final Lg2/b$b;
.super Lkotlin/jvm/internal/r;
.source "RelatedToPrivateBrowserDialogsExtensions.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lg2/b;->e(Landroid/app/Activity;Landroid/graphics/drawable/Drawable;Landroid/webkit/WebView;Ljava/lang/String;Ljava/lang/String;Landroid/webkit/JsResult;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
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
        "b",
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
.field public final synthetic e:Landroid/graphics/drawable/Drawable;

.field public final synthetic i:Ljava/lang/String;

.field public final synthetic j:Landroid/webkit/WebView;

.field public final synthetic k:Ljava/lang/String;

.field public final synthetic l:Landroid/webkit/JsResult;


# direct methods
.method public constructor <init>(Landroid/graphics/drawable/Drawable;Ljava/lang/String;Landroid/webkit/WebView;Ljava/lang/String;Landroid/webkit/JsResult;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lg2/b$b;->e:Landroid/graphics/drawable/Drawable;

    .line 2
    .line 3
    iput-object p2, p0, Lg2/b$b;->i:Ljava/lang/String;

    .line 4
    .line 5
    iput-object p3, p0, Lg2/b$b;->j:Landroid/webkit/WebView;

    .line 6
    .line 7
    iput-object p4, p0, Lg2/b$b;->k:Ljava/lang/String;

    .line 8
    .line 9
    iput-object p5, p0, Lg2/b$b;->l:Landroid/webkit/JsResult;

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

.method public static synthetic a(Landroid/webkit/JsResult;Ly4/b;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lg2/b$b;->c(Landroid/webkit/JsResult;Ly4/b;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final c(Landroid/webkit/JsResult;Ly4/b;)V
    .locals 1

    .line 1
    const-string v0, "it"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    if-eqz p0, :cond_0

    .line 7
    .line 8
    invoke-virtual {p0}, Landroid/webkit/JsResult;->confirm()V

    .line 9
    .line 10
    .line 11
    :cond_0
    return-void
.end method


# virtual methods
.method public final b(LC4/b;)V
    .locals 4

    .line 1
    const-string v0, "$this$defaultDialog"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget v0, Le/g;->u2:I

    .line 7
    .line 8
    new-instance v1, Lg2/b$b$a;

    .line 9
    .line 10
    iget-object v2, p0, Lg2/b$b;->e:Landroid/graphics/drawable/Drawable;

    .line 11
    .line 12
    invoke-direct {v1, v2}, Lg2/b$b$a;-><init>(Landroid/graphics/drawable/Drawable;)V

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
    new-instance v1, Lg2/b$b$b;

    .line 23
    .line 24
    iget-object v2, p0, Lg2/b$b;->i:Ljava/lang/String;

    .line 25
    .line 26
    iget-object v3, p0, Lg2/b$b;->j:Landroid/webkit/WebView;

    .line 27
    .line 28
    invoke-direct {v1, v2, v3}, Lg2/b$b$b;-><init>(Ljava/lang/String;Landroid/webkit/WebView;)V

    .line 29
    .line 30
    .line 31
    invoke-virtual {v0, v1}, Li5/d;->j(Lkotlin/jvm/functions/Function1;)V

    .line 32
    .line 33
    .line 34
    invoke-virtual {p1}, LC4/a;->o()LC4/f;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    new-instance v1, Lg2/b$b$c;

    .line 39
    .line 40
    iget-object v2, p0, Lg2/b$b;->k:Ljava/lang/String;

    .line 41
    .line 42
    invoke-direct {v1, v2}, Lg2/b$b$c;-><init>(Ljava/lang/String;)V

    .line 43
    .line 44
    .line 45
    invoke-virtual {v0, v1}, LC4/f;->i(Lkotlin/jvm/functions/Function1;)V

    .line 46
    .line 47
    .line 48
    sget-object v0, Lg2/b$b$d;->e:Lg2/b$b$d;

    .line 49
    .line 50
    invoke-virtual {p1, v0}, LC4/b;->A(Lkotlin/jvm/functions/Function1;)V

    .line 51
    .line 52
    .line 53
    iget-object v0, p0, Lg2/b$b;->l:Landroid/webkit/JsResult;

    .line 54
    .line 55
    new-instance v1, Lg2/e;

    .line 56
    .line 57
    invoke-direct {v1, v0}, Lg2/e;-><init>(Landroid/webkit/JsResult;)V

    .line 58
    .line 59
    .line 60
    invoke-virtual {p1, v1}, LC4/a;->w(Ly4/d$c;)V

    .line 61
    .line 62
    .line 63
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LC4/b;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lg2/b$b;->b(LC4/b;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Le7/E;->a:Le7/E;

    .line 7
    .line 8
    return-object p1
.end method
