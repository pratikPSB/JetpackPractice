package com.psb.jetpack.practice.features.userRepos

import android.content.Intent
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
import androidx.core.net.toUri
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
        when {
            response.status.isLoading() -> {
                CircularProgressIndicator()
            }

            response.status.isSuccessful() -> {
                LazyColumn {
                    items(response.data.orEmpty()) { repo ->
                        ListItem(
                            headlineContent = { Text(repo.name) },
                            supportingContent = { Text(repo.size.toString()) },
                            modifier = Modifier.clickable {
                                Intent(Intent.ACTION_VIEW, repo.htmlUrl.toUri()).also { intent ->
                                    context.startActivity(intent)
                                }
                            }
                        )
                        if (repo != response.data.orEmpty().last()) {
                            HorizontalDivider()
                        }
                    }
                }
            }

            response.status.isError() -> {
                Text("Error occurred while fetching repositories.")
            }
        }
    }
}