.class public final synthetic Lc5/m;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Landroidx/lifecycle/Observer;


# instance fields
.field public final synthetic a:Lc5/n;

.field public final synthetic b:Landroidx/lifecycle/Observer;


# direct methods
.method public synthetic constructor <init>(Lc5/n;Landroidx/lifecycle/Observer;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lc5/m;->a:Lc5/n;

    .line 5
    .line 6
    iput-object p2, p0, Lc5/m;->b:Landroidx/lifecycle/Observer;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final onChanged(Ljava/lang/Object;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lc5/m;->a:Lc5/n;

    .line 2
    .line 3
    iget-object v1, p0, Lc5/m;->b:Landroidx/lifecycle/Observer;

    .line 4
    .line 5
    check-cast p1, Le5/c;

    .line 6
    .line 7
    invoke-static {v0, v1, p1}, Lc5/n;->a(Lc5/n;Landroidx/lifecycle/Observer;Le5/c;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method
