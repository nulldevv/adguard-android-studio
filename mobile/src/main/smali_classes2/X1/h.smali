.class public final synthetic LX1/h;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic e:LI2/A$a;


# direct methods
.method public synthetic constructor <init>(LI2/A$a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LX1/h;->e:LI2/A$a;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 1

    .line 1
    iget-object v0, p0, LX1/h;->e:LI2/A$a;

    .line 2
    .line 3
    invoke-static {v0, p1}, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersFragment$e;->a(LI2/A$a;Landroid/view/View;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
