package com.example.splitshare.ui.screens.groupsummary;

import androidx.lifecycle.SavedStateHandle;
import com.example.splitshare.data.repository.ExpenseRepository;
import com.example.splitshare.data.repository.GroupRepository;
import com.example.splitshare.domain.usecase.CalculateGroupBalancesUseCase;
import com.google.firebase.auth.FirebaseAuth;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Provider;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
@Generated(
    value = "dagger.internal.codegen.ComponentProcessor",
    comments = "https://dagger.dev"
)
@SuppressWarnings({
    "unchecked",
    "rawtypes",
    "KotlinInternal",
    "KotlinInternalInJava",
    "cast",
    "deprecation",
    "nullness:initialization.field.uninitialized"
})
public final class GroupSummaryViewModel_Factory implements Factory<GroupSummaryViewModel> {
  private final Provider<CalculateGroupBalancesUseCase> calculateGroupBalancesProvider;

  private final Provider<GroupRepository> groupRepositoryProvider;

  private final Provider<ExpenseRepository> expenseRepositoryProvider;

  private final Provider<FirebaseAuth> authProvider;

  private final Provider<SavedStateHandle> savedStateHandleProvider;

  private GroupSummaryViewModel_Factory(
      Provider<CalculateGroupBalancesUseCase> calculateGroupBalancesProvider,
      Provider<GroupRepository> groupRepositoryProvider,
      Provider<ExpenseRepository> expenseRepositoryProvider, Provider<FirebaseAuth> authProvider,
      Provider<SavedStateHandle> savedStateHandleProvider) {
    this.calculateGroupBalancesProvider = calculateGroupBalancesProvider;
    this.groupRepositoryProvider = groupRepositoryProvider;
    this.expenseRepositoryProvider = expenseRepositoryProvider;
    this.authProvider = authProvider;
    this.savedStateHandleProvider = savedStateHandleProvider;
  }

  @Override
  public GroupSummaryViewModel get() {
    return newInstance(calculateGroupBalancesProvider.get(), groupRepositoryProvider.get(), expenseRepositoryProvider.get(), authProvider.get(), savedStateHandleProvider.get());
  }

  public static GroupSummaryViewModel_Factory create(
      Provider<CalculateGroupBalancesUseCase> calculateGroupBalancesProvider,
      Provider<GroupRepository> groupRepositoryProvider,
      Provider<ExpenseRepository> expenseRepositoryProvider, Provider<FirebaseAuth> authProvider,
      Provider<SavedStateHandle> savedStateHandleProvider) {
    return new GroupSummaryViewModel_Factory(calculateGroupBalancesProvider, groupRepositoryProvider, expenseRepositoryProvider, authProvider, savedStateHandleProvider);
  }

  public static GroupSummaryViewModel newInstance(
      CalculateGroupBalancesUseCase calculateGroupBalances, GroupRepository groupRepository,
      ExpenseRepository expenseRepository, FirebaseAuth auth, SavedStateHandle savedStateHandle) {
    return new GroupSummaryViewModel(calculateGroupBalances, groupRepository, expenseRepository, auth, savedStateHandle);
  }
}
