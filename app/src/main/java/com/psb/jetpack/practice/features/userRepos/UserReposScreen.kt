package com.psb.jetpack.practice.features.userRepos

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.ListItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import com.psb.jetpack.practice.data.network.Resource
import com.psb.jetpack.practice.data.utils.openUrlSafely
import org.koin.androidx.compose.koinViewModel

@Composable
fun UserReposScreen(
    modifier: Modifier = Modifier,
    viewModel: UserReposViewModel = koinViewModel(),
) {
    val response = viewModel.repositoryResponseModel.collectAsState().value
    val context = LocalContext.current

    LaunchedEffect(key1 = null) {
        viewModel.getUserRepos("pratikPSB")
    }
    Box(modifier = modifier) {
        when (response) {
            Resource.Loading -> {
                CircularProgressIndicator()
            }

            is Resource.Success -> {
                LazyColumn {
                    items(response.data) { repo ->
                        ListItem(
                            headlineContent = { Text(repo.name) },
                            supportingContent = { Text(repo.size.toString()) },
                            modifier = Modifier.clickable {
                                context.openUrlSafely(repo.htmlUrl)
                            }
                        )
                        if (repo != response.data.last()) {
                            HorizontalDivider()
                        }
                    }
                }
            }

            is Resource.Error -> {
                Text(response.message)
            }
        }
    }
}