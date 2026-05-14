package com.nammaraste.health.ui.directory

import androidx.navigation.NavDirections
import com.nammaraste.health.R

object DirectoryFragmentDirections {
    fun actionDirectoryToDetail(roadId: Long): NavDirections =
        object : NavDirections {
            override val actionId: Int = R.id.action_directory_to_detail
            override val arguments: android.os.Bundle = android.os.Bundle().apply {
                putLong("roadId", roadId)
            }
        }
}
