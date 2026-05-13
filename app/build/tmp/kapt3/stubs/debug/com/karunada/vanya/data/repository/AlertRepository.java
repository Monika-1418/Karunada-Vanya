package com.karunada.vanya.data.repository;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0086@\u00a2\u0006\u0002\u0010\bJ\u0016\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0007H\u0086@\u00a2\u0006\u0002\u0010\fR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\r"}, d2 = {"Lcom/karunada/vanya/data/repository/AlertRepository;", "", "()V", "database", "Lcom/google/firebase/database/DatabaseReference;", "getActiveAlerts", "", "Lcom/karunada/vanya/data/model/Alert;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "submitAlert", "", "alert", "(Lcom/karunada/vanya/data/model/Alert;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_debug"})
public final class AlertRepository {
    @org.jetbrains.annotations.NotNull()
    private final com.google.firebase.database.DatabaseReference database = null;
    
    public AlertRepository() {
        super();
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object submitAlert(@org.jetbrains.annotations.NotNull()
    com.karunada.vanya.data.model.Alert alert, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object getActiveAlerts(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.util.List<com.karunada.vanya.data.model.Alert>> $completion) {
        return null;
    }
}