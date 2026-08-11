package com.example.splitshare.ui.screens.groups

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.splitshare.data.repository.GroupRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

data class GroupDetailUiState(
    val groupName: String = "",
    val members: List<Pair<String, String>> = emptyList() // uid to displayName
)

@HiltViewModel
class GroupDetailViewModel @Inject constructor(
    private val groupRepository: GroupRepository,
    savedStateHandle: SavedStateHandle
) : ViewModel() {

    private val groupId: String = checkNotNull(savedStateHandle["groupId"])

    private val _groupName = MutableStateFlow("")

    init {
        viewModelScope.launch {
            groupRepository.getGroup(groupId).onSuccess { _groupName.value = it.name }
        }
    }

    val uiState: StateFlow<GroupDetailUiState> = groupRepository.observeMembers(groupId)
        .let { membersFlow ->
            kotlinx.coroutines.flow.combine(_groupName, membersFlow) { name, members ->
                GroupDetailUiState(
                    groupName = name,
                    members = members.map { it.uid to it.displayName }
                )
            }
        }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), GroupDetailUiState())
}
