.class public final synthetic LZ4/a;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lcom/google/android/material/navigation/NavigationBarView$OnItemReselectedListener;


# instance fields
.field public final synthetic a:LZ4/d;


# direct methods
.method public synthetic constructor <init>(LZ4/d;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LZ4/a;->a:LZ4/d;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final onNavigationItemReselected(Landroid/view/MenuItem;)V
    .locals 1

    .line 1
    iget-object v0, p0, LZ4/a;->a:LZ4/d;

    .line 2
    .line 3
    invoke-static {v0, p1}, LZ4/d;->S(LZ4/d;Landroid/view/MenuItem;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
