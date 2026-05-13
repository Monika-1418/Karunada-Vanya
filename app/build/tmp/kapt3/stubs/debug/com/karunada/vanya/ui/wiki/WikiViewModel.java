package com.karunada.vanya.ui.wiki;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u000e\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013J\b\u0010\u0014\u001a\u00020\u0011H\u0002J\u000e\u0010\u0015\u001a\u00020\u0011H\u0082@\u00a2\u0006\u0002\u0010\u0016R\u0016\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001a\u0010\b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\t0\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0019\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u000b\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u001d\u0010\u000e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\t0\u000b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\r\u00a8\u0006\u0017"}, d2 = {"Lcom/karunada/vanya/ui/wiki/WikiViewModel;", "Landroidx/lifecycle/ViewModel;", "repository", "Lcom/karunada/vanya/data/repository/WikiRepository;", "(Lcom/karunada/vanya/data/repository/WikiRepository;)V", "_selectedAnimal", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/karunada/vanya/data/model/WildlifeData;", "_wildlifeList", "", "selectedAnimal", "Lkotlinx/coroutines/flow/StateFlow;", "getSelectedAnimal", "()Lkotlinx/coroutines/flow/StateFlow;", "wildlifeList", "getWildlifeList", "getAnimalById", "", "id", "", "loadWildlife", "seedInitialData", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_debug"})
public final class WikiViewModel extends androidx.lifecycle.ViewModel {
    @org.jetbrains.annotations.NotNull()
    private final com.karunada.vanya.data.repository.WikiRepository repository = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<java.util.List<com.karunada.vanya.data.model.WildlifeData>> _wildlifeList = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<java.util.List<com.karunada.vanya.data.model.WildlifeData>> wildlifeList = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<com.karunada.vanya.data.model.WildlifeData> _selectedAnimal = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<com.karunada.vanya.data.model.WildlifeData> selectedAnimal = null;
    
    public WikiViewModel(@org.jetbrains.annotations.NotNull()
    com.karunada.vanya.data.repository.WikiRepository repository) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<java.util.List<com.karunada.vanya.data.model.WildlifeData>> getWildlifeList() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<com.karunada.vanya.data.model.WildlifeData> getSelectedAnimal() {
        return null;
    }
    
    private final void loadWildlife() {
    }
    
    public final void getAnimalById(@org.jetbrains.annotations.NotNull()
    java.lang.String id) {
    }
    
    private final java.lang.Object seedInitialData(kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
}