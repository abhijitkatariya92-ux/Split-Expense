package com.example.splitshare.ui.screens.addexpense;

import androidx.lifecycle.SavedStateHandle;
import com.example.splitshare.data.repository.ExpenseRepository;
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
public final class AddExpenseViewModel_Factory implements Factory<AddExpenseViewModel> {
  private final Provider<ExpenseRepository> expenseRepositoryProvider;

  private final Provider<FirebaseAuth> authProvider;

  private final Provider<SavedStateHandle> savedStateHandleProvider;

  private AddExpenseViewModel_Factory(Provider<ExpenseRepository> expenseRepositoryProvider,
      Provider<FirebaseAuth> authProvider, Provider<SavedStateHandle> savedStateHandleProvider) {
    this.expenseRepositoryProvider = expenseRepositoryProvider;
    this.authProvider = authProvider;
    this.savedStateHandleProvider = savedStateHandleProvider;
  }

  @Override
  public AddExpenseViewModel get() {
    return newInstance(expenseRepositoryProvider.get(), authProvider.get(), savedStateHandleProvider.get());
  }

  public static AddExpenseViewModel_Factory create(
      Provider<ExpenseRepository> expenseRepositoryProvider, Provider<FirebaseAuth> authProvider,
      Provider<SavedStateHandle> savedStateHandleProvider) {
    return new AddExpenseViewModel_Factory(expenseRepositoryProvider, authProvider, savedStateHandleProvider);
  }

  public static AddExpenseViewModel newInstance(ExpenseRepository expenseRepository,
      FirebaseAuth auth, SavedStateHandle savedStateHandle) {
    return new AddExpenseViewModel(expenseRepository, auth, savedStateHandle);
  }
}
