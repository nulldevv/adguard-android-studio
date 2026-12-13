.class public final Lb2/x$g$g$a$b;
.super Lkotlin/jvm/internal/r;
.source "RelatedToImportExportSettingsExtensions.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lb2/x$g$g$a;->a(LE4/b;)V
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
.field public final synthetic e:LN2/b;


# direct methods
.method public constructor <init>(LN2/b;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lb2/x$g$g$a$b;->e:LN2/b;

    .line 2
    .line 3
    const/4 p1, 0x1

    .line 4
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public static synthetic a(LN2/b;Ly4/p;LD4/j;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lb2/x$g$g$a$b;->c(LN2/b;Ly4/p;LD4/j;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private static final c(LN2/b;Ly4/p;LD4/j;)V
    .locals 6

    .line 1
    const-string v0, "$importViewModel"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "dialog"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "<anonymous parameter 1>"

    .line 12
    .line 13
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    sget-object p2, LO2/i$o;->a:LO2/i$o;

    .line 17
    .line 18
    invoke-virtual {p0, p2}, LN2/b;->k0(LO2/i;)V

    .line 19
    .line 20
    .line 21
    sget-object v0, Lcom/adguard/android/ui/activity/HttpsCaActivationActivity;->x:Lcom/adguard/android/ui/activity/HttpsCaActivationActivity$a;

    .line 22
    .line 23
    move-object v1, p1

    .line 24
    check-cast v1, Landroid/app/Activity;

    .line 25
    .line 26
    const/4 v4, 0x6

    .line 27
    const/4 v5, 0x0

    .line 28
    const/4 v2, 0x0

    .line 29
    const/4 v3, 0x0

    .line 30
    invoke-static/range {v0 .. v5}, Lcom/adguard/android/ui/activity/HttpsCaActivationActivity$a;->c(Lcom/adguard/android/ui/activity/HttpsCaActivationActivity$a;Landroid/app/Activity;ZLJ/q;ILjava/lang/Object;)V

    .line 31
    .line 32
    .line 33
    return-void
.end method


# virtual methods
.method public final b(LE4/i;)V
    .locals 2

    .line 1
    const-string v0, "$this$neutral"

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
    sget v1, Le/l;->El:I

    .line 11
    .line 12
    invoke-virtual {v0, v1}, Li5/d;->h(I)V

    .line 13
    .line 14
    .line 15
    iget-object v0, p0, Lb2/x$g$g$a$b;->e:LN2/b;

    .line 16
    .line 17
    new-instance v1, Lb2/P;

    .line 18
    .line 19
    invoke-direct {v1, v0}, Lb2/P;-><init>(LN2/b;)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {p1, v1}, LE4/i;->d(Ly4/d$b;)V

    .line 23
    .line 24
    .line 25
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LE4/i;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lb2/x$g$g$a$b;->b(LE4/i;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Le7/E;->a:Le7/E;

    .line 7
    .line 8
    return-object p1
.end method
