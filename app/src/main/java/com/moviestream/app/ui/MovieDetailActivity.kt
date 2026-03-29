package com.moviestream.app.ui

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.bumptech.glide.Glide
import com.moviestream.app.data.MovieRepository
import com.moviestream.app.databinding.ActivityMovieDetailBinding

class MovieDetailActivity : AppCompatActivity() {
    
    private lateinit var binding: ActivityMovieDetailBinding
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMovieDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)
        
        val movieId = intent.getIntExtra("MOVIE_ID", -1)
        val movie = MovieRepository.getMovieById(movieId)
        
        movie?.let {
            binding.apply {
                movieTitle.text = it.title
                movieDescription.text = it.description
                movieGenre.text = it.genre
                movieYear.text = it.releaseYear.toString()
                movieDuration.text = it.duration
                movieRating.text = String.format("%.1f", it.rating)
                
                Glide.with(this@MovieDetailActivity)
                    .load(it.thumbnailUrl)
                    .centerCrop()
                    .into(moviePoster)
                
                playButton.setOnClickListener { _ ->
                    val intent = Intent(this@MovieDetailActivity, PlayerActivity::class.java)
                    intent.putExtra("VIDEO_URL", it.videoUrl)
                    intent.putExtra("MOVIE_TITLE", it.title)
                    startActivity(intent)
                }
            }
        }
        
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
    }
    
    override fun onSupportNavigateUp(): Boolean {
        onBackPressed()
        return true
    }
}
