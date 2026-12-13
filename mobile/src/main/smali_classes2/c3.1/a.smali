.class public final synthetic Lc3/a;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lcom/adguard/corelibs/logger/NativeLogger$Facade;


# instance fields
.field public final synthetic a:Ljava/lang/Class;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Class;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lc3/a;->a:Ljava/lang/Class;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final log(Lcom/adguard/corelibs/logger/NativeLoggerLogLevel;Ljava/lang/String;[Ljava/lang/Object;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lc3/a;->a:Ljava/lang/Class;

    .line 2
    .line 3
    invoke-static {v0, p1, p2, p3}, Lcom/adguard/corelibs/logger/NativeLogger;->a(Ljava/lang/Class;Lcom/adguard/corelibs/logger/NativeLoggerLogLevel;Ljava/lang/String;[Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
