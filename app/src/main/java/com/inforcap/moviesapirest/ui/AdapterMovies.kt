package com.inforcap.moviesapirest.ui

import android.content.Context
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.appcompat.app.AlertDialog
import androidx.core.text.HtmlCompat
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.inforcap.moviesapirest.R
import com.inforcap.moviesapirest.databinding.ItemRvmovieBinding
import com.inforcap.moviesapirest.models.MovieEntity

class AdapterMovies(
    private val context: Context,
    var movieList: List<MovieEntity>
) : RecyclerView.Adapter<AdapterMovies.MoviesViewHolder>() {

    private lateinit var binding: ItemRvmovieBinding

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MoviesViewHolder {
        binding = ItemRvmovieBinding.inflate(LayoutInflater.from(context), parent, false)
        return MoviesViewHolder(binding)
    }

    override fun getItemCount(): Int = movieList.size

    override fun onBindViewHolder(holder: MoviesViewHolder, position: Int) {
        holder.onBind(movieList[position])
    }

    inner class MoviesViewHolder(private val binding: ItemRvmovieBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun onBind(movie: MovieEntity) {
            binding.run {
                // Imagen del personaje (Disney entrega la URL completa en posterPath)
                Glide.with(context)
                    .load(movie.posterPath)
                    .centerCrop()
                    .error(R.drawable.baseline_error_24)
                    .into(ivImage)

                // Texto: nombre + primera(s) película(s)
                val filmsText = movie.films?.joinToString(", ")
                    ?: "Sin películas registradas"

                tvInfo.text = HtmlCompat.fromHtml(
                    "<b>Nombre: </b>${movie.title}" +
                            "<br><b>Películas: </b>$filmsText",
                    HtmlCompat.FROM_HTML_MODE_LEGACY
                )

                // Al hacer click, mostramos un diálogo con la lista de películas
                cvMovie.setOnClickListener {
                    showOverView(movie.title, movie.films)
                }
            }
        }

        private fun showOverView(title: String, films: List<String>?) {
            val builder = AlertDialog.Builder(context)
            builder.setTitle(title)

            val message = if (films.isNullOrEmpty()) {
                "Este personaje no tiene películas registradas en la API."
            } else {
                films.joinToString("\n") { "• $it" }
            }

            builder.setMessage(message)
            builder.show()
        }
    }
}
