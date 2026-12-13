.class public final synthetic Lb2/y;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements LE4/f;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Lb2/p0;

.field public final synthetic c:I

.field public final synthetic d:Lkotlin/jvm/functions/Function1;


# direct methods
.method public synthetic constructor <init>(ILb2/p0;ILkotlin/jvm/functions/Function1;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput p1, p0, Lb2/y;->a:I

    .line 5
    .line 6
    iput-object p2, p0, Lb2/y;->b:Lb2/p0;

    .line 7
    .line 8
    iput p3, p0, Lb2/y;->c:I

    .line 9
    .line 10
    iput-object p4, p0, Lb2/y;->d:Lkotlin/jvm/functions/Function1;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final a(Landroid/view/View;Ly4/p;)V
    .locals 6

    .line 1
    iget v0, p0, Lb2/y;->a:I

    .line 2
    .line 3
    iget-object v1, p0, Lb2/y;->b:Lb2/p0;

    .line 4
    .line 5
    iget v2, p0, Lb2/y;->c:I

    .line 6
    .line 7
    iget-object v3, p0, Lb2/y;->d:Lkotlin/jvm/functions/Function1;

    .line 8
    .line 9
    move-object v4, p1

    .line 10
    move-object v5, p2

    .line 11
    invoke-static/range {v0 .. v5}, Lb2/x$b;->a(ILb2/p0;ILkotlin/jvm/functions/Function1;Landroid/view/View;Ly4/p;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method
