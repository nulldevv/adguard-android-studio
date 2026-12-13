.class public final synthetic Lw2/l;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements LE4/f;


# instance fields
.field public final synthetic a:Lt7/a;

.field public final synthetic b:I

.field public final synthetic c:Landroid/app/Activity;

.field public final synthetic d:Lz/e;


# direct methods
.method public synthetic constructor <init>(Lt7/a;ILandroid/app/Activity;Lz/e;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lw2/l;->a:Lt7/a;

    .line 5
    .line 6
    iput p2, p0, Lw2/l;->b:I

    .line 7
    .line 8
    iput-object p3, p0, Lw2/l;->c:Landroid/app/Activity;

    .line 9
    .line 10
    iput-object p4, p0, Lw2/l;->d:Lz/e;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final a(Landroid/view/View;Ly4/p;)V
    .locals 6

    .line 1
    iget-object v0, p0, Lw2/l;->a:Lt7/a;

    .line 2
    .line 3
    iget v1, p0, Lw2/l;->b:I

    .line 4
    .line 5
    iget-object v2, p0, Lw2/l;->c:Landroid/app/Activity;

    .line 6
    .line 7
    iget-object v3, p0, Lw2/l;->d:Lz/e;

    .line 8
    .line 9
    move-object v4, p1

    .line 10
    move-object v5, p2

    .line 11
    invoke-static/range {v0 .. v5}, Lw2/i$b$a$a;->a(Lt7/a;ILandroid/app/Activity;Lz/e;Landroid/view/View;Ly4/p;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method
