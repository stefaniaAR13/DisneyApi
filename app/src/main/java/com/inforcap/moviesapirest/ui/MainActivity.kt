package com.inforcap.moviesapirest.ui

import android.os.Bundle
import android.view.View
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.inforcap.moviesapirest.databinding.ActivityMainBinding
import com.inforcap.moviesapirest.models.MovieEntity
import com.inforcap.moviesapirest.viewmodel.MoviesViewModel

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private val viewModel: MoviesViewModel by viewModels()

    private lateinit var adapter: AdapterMovies
    private val movieList: MutableList<MovieEntity> = mutableListOf()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        initRecyclerView()
        initObservers()

        // Texto de la “categoría”
        binding.tvCategory.text = "Personajes Disney"

        // Cargar personajes al iniciar
        viewModel.getMovies()
    }

    private fun initRecyclerView() {
        adapter = AdapterMovies(this, movieList)
        binding.rvMovie.layoutManager = LinearLayoutManager(this)
        binding.rvMovie.adapter = adapter
    }

    private fun initObservers() {
        viewModel.movies.observe(this) { list ->
            movieList.clear()
            movieList.addAll(list)
            adapter.notifyDataSetChanged()
        }

        viewModel.isLoading.observe(this) { loading ->
            binding.pbLoading.visibility = if (loading) View.VISIBLE else View.GONE
        }
    }
}
