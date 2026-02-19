package com.wheretogo.app.ui.reviews

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import com.wheretogo.app.R
import com.wheretogo.app.data.PlaceRepository
import com.wheretogo.app.databinding.FragmentReviewsBinding
import com.wheretogo.app.model.Review
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class ReviewsFragment : Fragment() {

    private var _binding: FragmentReviewsBinding? = null
    private val binding get() = _binding!!

    private var placeId: Int = 0
    private lateinit var adapter: ReviewAdapter

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentReviewsBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        
        placeId = arguments?.getInt("placeId") ?: return
        
        setupRecyclerView()
        setupSubmitButton()
    }

    private fun setupRecyclerView() {
        val reviews = PlaceRepository.getReviewsByPlaceId(placeId)
        
        adapter = ReviewAdapter(reviews)
        binding.rvReviews.layoutManager = LinearLayoutManager(requireContext())
        binding.rvReviews.adapter = adapter
    }

    private fun setupSubmitButton() {
        binding.btnSubmit.setOnClickListener {
            val reviewText = binding.etReview.text.toString()
            val rating = binding.ratingBar.rating

            if (reviewText.isBlank()) {
                Toast.makeText(requireContext(), "Введите текст отзыва", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            if (rating == 0f) {
                Toast.makeText(requireContext(), "Выберите оценку", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val dateFormat = SimpleDateFormat("dd.MM.yyyy", Locale.getDefault())
            val currentDate = dateFormat.format(Date())

            val newReview = Review(
                id = (System.currentTimeMillis() % Int.MAX_VALUE).toInt(),
                placeId = placeId,
                userName = "Гость",
                rating = rating,
                comment = reviewText,
                date = currentDate
            )

            PlaceRepository.addReview(newReview)
            
            binding.etReview.text?.clear()
            binding.ratingBar.rating = 0f
            
            setupRecyclerView()
            
            Toast.makeText(requireContext(), "Отзыв добавлен!", Toast.LENGTH_SHORT).show()
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
