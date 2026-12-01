package org.example.project

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import org.example.project.data.repository.ArtRepositoryImplement
import org.example.project.data.repository.EstateRepositoryImplement
import org.example.project.data.repository.MovieRepositoryImplement
import org.example.project.data.repository.RecipeRepositoryImplement
import org.example.project.data.repository.StudentRepositoryImplement
import org.example.project.domain.usecase.ArtItems
import org.example.project.domain.usecase.EstateItems
import org.example.project.domain.usecase.MovieItems
import org.example.project.domain.usecase.RecipeItems
import org.example.project.domain.usecase.StudentItems
import org.example.project.models.*
import org.example.project.presentation.viewModels.*
import org.example.project.presentation.views.*

@Composable
fun App() {
    MaterialTheme {
        /* Proyecto 1
        val viewModel: ArtVM = viewModel {
            var repository = ArtRepositoryImplement()
            var usecase = ArtItems(repository)
            ArtVM(usecase)
        }
        ArtView(viewModel = viewModel) */

        /* Proyecto 2
        val viewModel: EstateVM = viewModel {
            var repository = EstateRepositoryImplement()
            var usecase = EstateItems(repository)
            EstateVM(usecase)
        }
        EstateView(viewModel = viewModel) */

        /* Proyecto 3
        val viewModel: StudentVM = viewModel() {
            var repository = StudentRepositoryImplement()
            var usecase = StudentItems(repository)
            StudentVM(usecase)
        }
        StudentView(viewModel = viewModel) */

        /* Proyecto 4
        val viewModel: MovieVM = viewModel() {
            var repository = MovieRepositoryImplement()
            var usecase = MovieItems(repository)
            MovieVM(usecase)
        }
        MovieView(viewModel = viewModel) */

        /* Proyecto 5
        val viewModel: RecipeVM = viewModel {
            var repository = RecipeRepositoryImplement()
            var usecase = RecipeItems(repository)
            RecipeVM(usecase)
        }
        RecipeView(viewModel = viewModel) */
    }
}