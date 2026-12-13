.class public final synthetic Lp2/H;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic e:Lp2/J;

.field public final synthetic i:Lp2/r;

.field public final synthetic j:LB6/a;


# direct methods
.method public synthetic constructor <init>(Lp2/J;Lp2/r;LB6/a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lp2/H;->e:Lp2/J;

    .line 5
    .line 6
    iput-object p2, p0, Lp2/H;->i:Lp2/r;

    .line 7
    .line 8
    iput-object p3, p0, Lp2/H;->j:LB6/a;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    .line 1
    iget-object v0, p0, Lp2/H;->e:Lp2/J;

    .line 2
    .line 3
    iget-object v1, p0, Lp2/H;->i:Lp2/r;

    .line 4
    .line 5
    iget-object v2, p0, Lp2/H;->j:LB6/a;

    .line 6
    .line 7
    invoke-static {v0, v1, v2}, Lp2/J;->k(Lp2/J;Lp2/r;LB6/a;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method
