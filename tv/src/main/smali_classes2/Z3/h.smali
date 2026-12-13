.class public final synthetic LZ3/h;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Landroidx/lifecycle/Observer;


# instance fields
.field public final synthetic a:LZ3/i;

.field public final synthetic b:Landroidx/lifecycle/Observer;


# direct methods
.method public synthetic constructor <init>(LZ3/i;Landroidx/lifecycle/Observer;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LZ3/h;->a:LZ3/i;

    .line 5
    .line 6
    iput-object p2, p0, LZ3/h;->b:Landroidx/lifecycle/Observer;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final onChanged(Ljava/lang/Object;)V
    .locals 2

    .line 1
    iget-object v0, p0, LZ3/h;->a:LZ3/i;

    .line 2
    .line 3
    iget-object v1, p0, LZ3/h;->b:Landroidx/lifecycle/Observer;

    .line 4
    .line 5
    check-cast p1, Lb4/a;

    .line 6
    .line 7
    invoke-static {v0, v1, p1}, LZ3/i;->a(LZ3/i;Landroidx/lifecycle/Observer;Lb4/a;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method
