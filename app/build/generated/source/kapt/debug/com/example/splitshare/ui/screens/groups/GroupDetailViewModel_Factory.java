package com.example.splitshare.ui.screens.groups;

import androidx.lifecycle.SavedStateHandle;
import com.example.splitshare.data.repository.GroupRepository;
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
public final class GroupDetailViewModel_Factory implements Factory<GroupDetailViewModel> {
  private final Provider<GroupRepository> groupRepositoryProvider;

  private final Provider<SavedStateHandle> savedStateHandleProvider;

  private GroupDetailViewModel_Factory(Provider<GroupRepository> groupRepositoryProvider,
      Provider<SavedStateHandle> savedStateHandleProvider) {
    this.groupRepositoryProvider = groupRepositoryProvider;
    this.savedStateHandleProvider = savedStateHandleProvider;
  }

  @Override
  public GroupDetailViewModel get() {
    return newInstance(groupRepositoryProvider.get(), savedStateHandleProvider.get());
  }

  public static GroupDetailViewModel_Factory create(
      Provider<GroupRepository> groupRepositoryProvider,
      Provider<SavedStateHandle> savedStateHandleProvider) {
    return new GroupDetailViewModel_Factory(groupRepositoryProvider, savedStateHandleProvider);
  }

  public static GroupDetailViewModel newInstance(GroupRepository groupRepository,
      SavedStateHandle savedStateHandle) {
    return new GroupDetailViewModel(groupRepository, savedStateHandle);
  }
}
