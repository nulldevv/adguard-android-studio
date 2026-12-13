.class public final synthetic LZ4/j;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic e:Lt7/a;

.field public final synthetic i:LZ4/k;

.field public final synthetic j:I

.field public final synthetic k:I

.field public final synthetic l:Lkotlin/jvm/functions/Function1;


# direct methods
.method public synthetic constructor <init>(Lt7/a;LZ4/k;IILkotlin/jvm/functions/Function1;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LZ4/j;->e:Lt7/a;

    .line 5
    .line 6
    iput-object p2, p0, LZ4/j;->i:LZ4/k;

    .line 7
    .line 8
    iput p3, p0, LZ4/j;->j:I

    .line 9
    .line 10
    iput p4, p0, LZ4/j;->k:I

    .line 11
    .line 12
    iput-object p5, p0, LZ4/j;->l:Lkotlin/jvm/functions/Function1;

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 6

    .line 1
    iget-object v0, p0, LZ4/j;->e:Lt7/a;

    .line 2
    .line 3
    iget-object v1, p0, LZ4/j;->i:LZ4/k;

    .line 4
    .line 5
    iget v2, p0, LZ4/j;->j:I

    .line 6
    .line 7
    iget v3, p0, LZ4/j;->k:I

    .line 8
    .line 9
    iget-object v4, p0, LZ4/j;->l:Lkotlin/jvm/functions/Function1;

    .line 10
    .line 11
    move-object v5, p1

    .line 12
    invoke-static/range {v0 .. v5}, LZ4/k;->j(Lt7/a;LZ4/k;IILkotlin/jvm/functions/Function1;Landroid/view/View;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method
